package ec.com.smx.wp.util;

import static org.junit.jupiter.api.Assertions.assertThrows;

import com.fasterxml.jackson.databind.ObjectMapper;
import ec.com.smx.wp.entity.ParametersEntity;
import ec.com.smx.wp.vo.ParameterVo;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Projects util test.
 *
 * @author CWC on 05/08/2024.
 */
public class ProjectUtilTest {

    ParameterVo parameters;

    /**
     * Setup.
     */
    @BeforeEach
    public void setup() {
        parameters = ParameterVo.builder()
            .companyCode(1)
            .parameterCode("PRUB035")
            .parameterDescription("PRU2B5")
            .parameterValue("Num52 = 3452")
            .systemGroup("WP")
            .parameterStatus("ACT")
            .registerUser("FRM0")
            .build();
    }

    /**
     * Test.
     */
    @Test
    public void convertTest() {
        ParametersEntity parameters1 = ProjectUtil.convert(parameters, ParametersEntity.class);
        Assertions.assertEquals(parameters.getParameterCode(), parameters1.getParameterCode());
    }

    /**
     * Test.
     */
    @Test
    public void convertTestFail() {
        Exception thrown = assertThrows(Exception.class, () -> {
            ParametersEntity parameters3 = ProjectUtil.convert(null, ParametersEntity.class);
            Assertions.assertEquals(null, parameters3.getParameterCode());
        });
    }

    /**
     * Test.
     */
    @Test
    public void convertMapperTest() {
        ObjectMapper objectMapper = new ObjectMapper(null);
        ParametersEntity parameters1 = ProjectUtil.convert(parameters, ParametersEntity.class,
            objectMapper);
        Assertions.assertEquals(parameters.getParameterCode(), parameters1.getParameterCode());
    }

    /**
     * Test.
     */
    @Test
    public void convertMapperTestFail() {
        Exception thrown = assertThrows(Exception.class, () -> {
            ObjectMapper objectMapper = new ObjectMapper(null);
            ParametersEntity parameters1 = ProjectUtil.convert(null, ParametersEntity.class,
                objectMapper);
            Assertions.assertEquals(parameters.getParameterCode(), parameters1.getParameterCode());
        });
    }
}
