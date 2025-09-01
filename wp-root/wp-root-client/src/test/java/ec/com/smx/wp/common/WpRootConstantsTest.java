package ec.com.smx.wp.common;


import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * WpRoot constants test.
 *
 * @author CWC on 05/08/2024.
 */
public class WpRootConstantsTest {

    /**
     * Test.
     */
    @Test
    public void concatTest() {
        Assertions.assertEquals("/admProcess/api/v1/server/getCatalogList/",
            WpRootConstants.URL_GET_CATALOG_LIST);
    }
}
