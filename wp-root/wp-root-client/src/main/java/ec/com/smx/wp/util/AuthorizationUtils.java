package ec.com.smx.wp.util;

import ec.com.kruger.keycloak.util.KeycloakAuthorization;
import ec.com.smx.wp.common.WpRootConstants;
import ec.com.smx.wp.exception.WpRootRuntimeException;
import org.springframework.http.HttpHeaders;

/**
 * Authorization utils.
 *
 * @author CWC on 05/08/2024.
 * @version 1.0.0
 */
public final class AuthorizationUtils {

    private AuthorizationUtils() {
        super();
    }

    /**
     * Get the token for client secret.
     *
     * @return HttpHeaders instance
     * @author CWC on 05/08/2024.
     */
    public static HttpHeaders getHeaderBySecret() {
        try {
            return KeycloakAuthorization.getAuthorization(WpRootConstants.CLIENT_ID,
                WpRootConstants.SECRET);
        } catch (Exception e) {
            throw new WpRootRuntimeException("Error to get token authorization", e);
        }
    }

}
