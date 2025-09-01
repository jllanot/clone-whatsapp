package ec.com.smx.wp.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Class VO for catalog external process.
 *
 * @author CWC on 05/08/2024.
 * @version 1.0
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CatalogVo{
    private CatalogId id;
    private String nameCatalogValue;
    private Integer order;
    private String status;
    private String description;
    private String visible;
}
