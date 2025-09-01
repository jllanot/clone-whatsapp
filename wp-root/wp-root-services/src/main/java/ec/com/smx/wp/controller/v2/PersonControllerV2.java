package ec.com.smx.wp.controller.v2;

import ec.com.kruger.security.sso.spring.util.KeycloakUserDTO;
import ec.com.kruger.security.sso.spring.util.SecurityKeycloakUtil;
import ec.com.kruger.spring.vo.common.BaseResponseVo;
import ec.com.kruger.spring.ws.controller.BaseController;
import ec.com.smx.wp.service.IPersonService;
import ec.com.smx.wp.vo.common.FilterVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Class to controller person rest services.
 *
 * @author CWC on 05/08/2024.
 * @version 1.0
 */
@RestController
@RequestMapping("/api/v2/persons")
@Lazy
@Slf4j
@Tag(name = "Person", description = "The Persons API v2")
public class PersonControllerV2 extends BaseController {

    @Lazy
    @Autowired
    private IPersonService service;

    /**
     * Get list of persons by filter and paginated.
     *
     * @param request FilterVo
     * @return BaseResponseVo
     * @author CWC on 05/08/2024.
     */
    @PostMapping(path = "")
    @Operation(summary = "Get list of persons by filter and paginated")
    public ResponseEntity<BaseResponseVo<Object>> findByFilter(
        @RequestBody FilterVo request) {
        KeycloakUserDTO userDTO = SecurityKeycloakUtil.getCurrentUserLogin();
        return ResponseEntity.ok(BaseResponseVo.builder()
            .data(this.service.findByFilter(request, userDTO.getCompanyID())).build());
    }
}
