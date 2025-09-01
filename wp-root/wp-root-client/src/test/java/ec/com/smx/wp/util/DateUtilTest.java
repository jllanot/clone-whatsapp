package ec.com.smx.wp.util;

import java.util.Date;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

/**
 * Date util test.
 *
 * @author CWC on 05/08/2024.
 */
@ExtendWith(MockitoExtension.class)
public class DateUtilTest {

    /**
     * Test.
     */
    @Test
    public void currentDateTest() {
        Date date = DateUtil.currentDate();
        Assertions.assertNotNull(date);
    }
}

