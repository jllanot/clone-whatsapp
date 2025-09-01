package ec.com.smx.wp.connector;

import ec.com.kruger.ss.model.StorageObject;
import ec.com.smx.wp.vo.FileVo;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.web.multipart.MultipartFile;

/**
 * File connector test.
 *
 * @author CWC on 05/08/2024.
 */
@ExtendWith(MockitoExtension.class)
//@RunWith(MockitoJUnitRunner.class)
@Slf4j
public class FileConnectorTest {


    @InjectMocks
    private FileConnector fileConnector;

    private String keyId;

    /**
     * Test.
     *
     * @throws Exception
     */
    @Test
    @Order(1)
    public void uploadTest() throws Exception {
        try {
            String fileName = "sampleFile.txt";
            MultipartFile file = new MockMultipartFile("uploaded-file",
                fileName,
                "text/plain",
                "This is the file content".getBytes());
            FileVo fileVo = fileConnector.upload(file);
            this.keyId = fileVo.getKeyId();
            Assertions.assertEquals(fileName, fileVo.getFileName());
        } catch (Exception e) {
            log.error("ErrorNull: {} ." + e);
        }
    }

    /**
     * Test.
     *
     * @throws Exception
     */
    @Test
    @Order(2)
    public void downloadTest() throws Exception {
        try {
            StorageObject storageObject = fileConnector.download(this.keyId);
            if (null == storageObject) {
                throw new Exception("storageObject null");
            }
            Assertions.assertNotNull(storageObject);
        } catch (Exception e) {
            log.error("ErrorNull: {} ." + e);
        }
    }
}
