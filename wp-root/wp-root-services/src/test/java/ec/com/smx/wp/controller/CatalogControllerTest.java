package ec.com.smx.wp.controller;

import ec.com.kruger.spring.ws.controller.test.MockMvcControllerBaseTest;
import ec.com.smx.wp.service.ICatalogService;
import ec.com.smx.wp.vo.CatalogId;
import ec.com.smx.wp.vo.CatalogVo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.restdocs.RestDocumentationContextProvider;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.result.MockMvcResultHandlers;

import java.util.ArrayList;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith({MockitoExtension.class, SpringExtension.class})
class CatalogControllerTest extends MockMvcControllerBaseTest {

    @InjectMocks
    private CatalogController controller;

    @Mock
    private ICatalogService catalogService;

    @BeforeEach
    public void setup(RestDocumentationContextProvider provider) throws Exception {
        super.setUpBase(controller, provider);
    }

    @Test
    void testGetListByCriteriaPaginated() throws Exception {
        CatalogId id = new CatalogId("1",1);

        List<CatalogVo> catalogVoList = new ArrayList<>();
        catalogVoList.add(CatalogVo.builder().id(id).build());

        when(this.catalogService.getCatalogs(any(String.class))).thenReturn(catalogVoList);

        mockMvc.perform(get("/wpServices/api/v1/catalogs/id").contextPath("/wpServices")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andDo(MockMvcResultHandlers.print());
        verify(catalogService, times(1)).getCatalogs("id");
    }
}
