package id.shadowyn.level.hooks;

import id.shadowyn.level.ShadowynLevelPlugin;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedHashMap;
import java.util.Map;
import org.bukkit.Bukkit;
import org.bukkit.event.Listener;

/**
 * Loads optional third-party integrations, one at a time and never fatally.
 *
 * <p>Four gates stand between a missing plugin and a broken server: the dependency is
 * compile-only so it is never shaded in, the target plugin must actually be enabled, the
 * server owner must leave the integration on in config, and construction runs inside a
 * {@code catch (Throwable)}. The last one matters most — a missing class surfaces as
 * {@link NoClassDefFoundError}, which is an {@link Error} rather than an
 * {@link Exception}, so catching {@code Exception} here would not hold. One failing hook
 * is logged and skipped; the others, and the plugin, carry on.
 *
 * <p>Hooks are named by class-name string and built via {@link Class#forName}, never by
 * class literal or method reference. A {@code PacketEventsHook::new} at the call site
 * would make the JVM verify {@code PacketEventsHook} the moment {@code registerAll} runs
 * — before the enabled-check, before the try — and verification resolves the packetevents
 * types its constructor touches. On a server without packetevents that is a
 * {@link NoClassDefFoundError} thrown outside every guard this class has. The string
 * keeps the class untouched until all gates have passed and the catch is armed.
 */
public final class HookManager {
    private final ShadowynLevelPlugin plugin;
    private final Map<Class<? extends Hook>, Hook> hooks = new LinkedHashMap<>();

    public HookManager(ShadowynLevelPlugin plugin) {
        this.plugin = plugin;
    }

    /**
     * Registers every integration whose plugin is present and whose config toggle is on.
     * Called once on enable; safe to call again, as already-loaded hooks are skipped.
     */
    public void registerAll() {
        register("MythicMobs", "id.shadowyn.level.hooks.MythicMobsHook");
        register("MMOItems", "id.shadowyn.level.hooks.MmoItemsHook");
        // Both packet hooks rewrite the same two packets, so only one may be live.
        // PacketEvents goes first: it hooks the network layer in a way that survives
        // forks whose patched internals ProtocolLib's injector misses.
        register("packetevents", "id.shadowyn.level.hooks.PacketEventsHook");
        if (!isRegistered("packetevents")) {
            register("ProtocolLib", "id.shadowyn.level.hooks.ProtocolLibHook");
        }
    }

    private void register(String pluginName, String className) {
        if (!plugin.getConfig().getBoolean("hooks." + pluginName + ".enabled", true)) return;
        if (!Bukkit.getPluginManager().isPluginEnabled(pluginName)) return;
        try {
            Class<? extends Hook> type = Class.forName(className).asSubclass(Hook.class);
            if (hooks.containsKey(type)) return;
            Hook hook = type.getDeclaredConstructor(ShadowynLevelPlugin.class).newInstance(plugin);
            if (hook instanceof Listener listener) {
                Bukkit.getPluginManager().registerEvents(listener, plugin);
            }
            hooks.put(type, hook);
            plugin.getLogger().info("Hooked into " + pluginName + ".");
        } catch (Throwable ex) {
            // Reflective construction wraps the constructor's own failure.
            Throwable cause = ex instanceof InvocationTargetException ite && ite.getCause() != null
                    ? ite.getCause() : ex;
            plugin.getLogger().warning("Could not hook into " + pluginName + ": " + cause);
        }
    }

    /** Returns the hook, or {@code null} when the integration is not loaded. */
    public <T extends Hook> T get(Class<T> type) {
        Hook hook = hooks.get(type);
        return hook == null ? null : type.cast(hook);
    }

    /**
     * Whether the integration for the named plugin is live. Callers that must not touch
     * a hook class carrying third-party imports (the packet hooks) check by name.
     */
    public boolean isRegistered(String pluginName) {
        for (Hook hook : hooks.values()) {
            if (hook.pluginName().equals(pluginName)) return true;
        }
        return false;
    }
}
