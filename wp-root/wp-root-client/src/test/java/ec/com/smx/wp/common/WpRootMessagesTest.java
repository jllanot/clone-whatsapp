package ec.com.smx.wp.common;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * WpRoot message test.
 *
 * @author CWC on 05/08/2024.
 */
public class WpRootMessagesTest {

    /**
     * Test.
     */
    @Test
    public void initWpRootMessages() {
        Assertions.assertNotNull(WpRootMessages.MESSAGE_RESOLVER);
    }

    /**
     * Test.
     */
    @Test
    public void getUrlFindUniqueCompany() {
        Assertions.assertEquals(
            "/admCorporateData/api/v1/functionary/findUniqueCompania",
            WpRootConstants.URL_GET_COMPANY);
    }
}
