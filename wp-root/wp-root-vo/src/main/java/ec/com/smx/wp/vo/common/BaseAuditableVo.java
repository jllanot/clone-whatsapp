package ec.com.smx.wp.vo.common;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.Date;

/**
 * Data to audit BaseAuditableVO.
 *
 * @author CWC on 05/08/2024.
 * @version 1.0
 * @since 1.0.0
 */
@Data
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
public class BaseAuditableVo {

    private Integer companyCode;
    private Boolean status;
    private String createdByUser;
    private Date createdDate;
    private String lastModifiedByUser;
    private Date lastModifiedDate;
    private String userId;
}
