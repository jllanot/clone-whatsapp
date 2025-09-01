package ec.com.smx.wp.common;

import ec.com.kruger.utilitario.loggin.resources.MessageResolver;

/**
 * Values by environment.
 *
 * @author CWC on 05/08/2024.
 * @version 1.0
 */
public final class WpRootMessages {

    public static final MessageResolver MESSAGE_RESOLVER = new MessageResolver(
        "ec.com.smx.wp.WpRoot");

    private WpRootMessages() {
        super();
    }

    /**
     * Get string value by key.
     *
     * @param key key propertie
     * @return value
     */
    public static String getString(String key) {
        return MESSAGE_RESOLVER.getString(key);
    }

}
