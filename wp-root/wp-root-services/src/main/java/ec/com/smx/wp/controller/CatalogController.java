package ec.com.smx.wp.controller;

import ec.com.kruger.spring.vo.common.BaseResponseVo;
import ec.com.kruger.spring.ws.controller.BaseController;
import ec.com.smx.wp.service.ICatalogService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Class to controller catalog external rest services.
 *
 * @author CWC on 05/08/2024.
 * @version 1.0
 */
@RestController
@RequestMapping("/api/v1/catalogs")
@Lazy
@Tag(name = "Catalog", description = "The Catalogs API")
public class CatalogController extends BaseController {

    @Lazy
    @Autowired
    private ICatalogService catalogService;

    /**
     * Find catalog List by type.
     *
     * @param catalogType catalog type
     * @return BaseResponseVo
     * @author CWC on 05/08/2024.
     */
    @GetMapping(path = "/{catalogType}")
    @Operation(summary = "Get Catalog list by type")
    public ResponseEntity<BaseResponseVo<Object>> getCatalogs(@PathVariable String catalogType) {
        return ResponseEntity.ok(
            BaseResponseVo.builder().data(this.catalogService.getCatalogs(catalogType)).build());
    }
}
