package ec.com.smx.wp.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Class VO for catalog id.
 *
 * @author CWC on 17/12/2024.
 * @version 1.0
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CatalogId {
    private String codeCatalogValue;
    private Integer codeCatalogType;
}
