package ec.com.smx.wp.util;

import static org.junit.jupiter.api.Assertions.assertThrows;

import ec.com.kruger.keycloak.util.KeycloakAuthorization;
import ec.com.kruger.security.sso.spring.util.SecurityKeycloakUtil;
import ec.com.smx.wp.common.WpRootConstants;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpHeaders;
import org.springframework.util.MultiValueMap;

/**
 * Authorization utils test.
 *
 * @author CWC on 05/08/2024.
 */
//@RunWith(MockitoJUnitRunner.class)
@ExtendWith(MockitoExtension.class)
public class AuthorizationUtilsTest {

    /**
     * Test.
     *
     * @throws Exception
     */
    @Test
    public void buildHeaderWithKeycloakAuthTest() throws Exception {
        HttpHeaders headers = new HttpHeaders();
        try (MockedStatic<KeycloakAuthorization> utilities = Mockito.mockStatic(
            KeycloakAuthorization.class)) {
            utilities.when(() -> KeycloakAuthorization.getAuthorization(WpRootConstants.CLIENT_ID,
                    WpRootConstants.SECRET))
                .thenReturn(headers);
            MultiValueMap<String, String> headers2 = AuthorizationUtils.getHeaderBySecret();
            Assertions.assertNotNull(headers2);
        }
    }

    /**
     * Test.
     */
    @Test
    public void keycloakAuthTestFail() {
        Exception thrown = assertThrows(Exception.class, () -> {
            HttpHeaders headers = new HttpHeaders();
            try (MockedStatic<KeycloakAuthorization> utilities = Mockito.mockStatic(
                KeycloakAuthorization.class)) {
                utilities.when(() -> KeycloakAuthorization.getAuthorization(WpRootConstants.CLIENT_ID,
                        WpRootConstants.SECRET))
                    .thenThrow(new Exception());
                MultiValueMap<String, String> headers2 = AuthorizationUtils.getHeaderBySecret();
                Assertions.assertNotNull(headers2);
            }
        });
    }

}
