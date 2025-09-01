package ec.com.smx.wp.controller;

import ec.com.kruger.spring.vo.common.BaseResponseVo;
import ec.com.kruger.spring.ws.controller.BaseController;
import ec.com.smx.wp.service.ICompanyService;
import ec.com.smx.wp.vo.CompanyVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

/**
 * Class to controller companies external rest services.
 *
 * @author CWC on 05/08/2024.
 * @version 1.0
 */
@RestController
@RequestMapping("/api/v1/inet/companies")
@Lazy
@Tag(name = "Company", description = "The Companies API")
public class CompanyController extends BaseController {

    @Lazy
    @Autowired
    private ICompanyService companyService;

    /**
     * Find company.
     *
     * @return BaseResponseVo
     * @author CWC on 05/08/2024.
     */
    @GetMapping(path = "")
    @Operation(summary = "Get company object")
    public ResponseEntity<BaseResponseVo<Object>> findUniqueCompany(@Valid @RequestBody CompanyVo request) {
        return ResponseEntity.ok(
            BaseResponseVo.builder().data(this.companyService.findUniqueCompany(request)).build());
    }

}
