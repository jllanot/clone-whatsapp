package ec.com.smx.wp.controller;

import ec.com.kruger.spring.ws.controller.test.MockMvcControllerBaseTest;
import ec.com.kruger.ss.model.StorageObject;
import ec.com.smx.wp.connector.FileConnector;
import ec.com.smx.wp.vo.FileVo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.restdocs.RestDocumentationContextProvider;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.result.MockMvcResultHandlers;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith({MockitoExtension.class, SpringExtension.class})
class FileControllerTest extends MockMvcControllerBaseTest {

    @InjectMocks
    private FileController controller;

    @Mock
    private FileConnector fileConnector;

    @BeforeEach
    public void setup(RestDocumentationContextProvider provider) throws Exception {
        super.setUpBase(controller, provider);
    }

    @Test
    void uploadTest() throws Exception {

        MockMultipartFile file = new MockMultipartFile("file", "hello.txt", MediaType.TEXT_PLAIN_VALUE, "Hello, World!".getBytes());
        when(fileConnector.upload(file)).thenReturn(new FileVo());
        mockMvc.perform(multipart("/api/v1/files").file(file)).andExpect(status().isOk());
    }

    @Test
    void downloadTest() throws Exception {
        StorageObject storageObject = new StorageObject("file.txt");
        storageObject.setBytes("Hello, World!".getBytes());
        when(fileConnector.download("1234")).thenReturn(storageObject);
        mockMvc.perform(get("/wpServices/api/v1/files").param("keyId", "1234").contextPath("/wpServices")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andDo(MockMvcResultHandlers.print());
    }

    @Test
    void downloadTestFail() throws Exception {
        when(fileConnector.download("1234")).thenReturn(null);
        mockMvc.perform(get("/wpServices/api/v1/files").param("keyId", "1234").contextPath("/wpServices")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound())
                .andDo(MockMvcResultHandlers.print());
    }
}
