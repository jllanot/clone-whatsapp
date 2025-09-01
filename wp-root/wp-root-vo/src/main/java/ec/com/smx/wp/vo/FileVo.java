package ec.com.smx.wp.vo;

import ec.com.kruger.validation.javax.constraint.NotBlankConstraint;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Class VO for file external process.
 *
 * @author CWC on 05/08/2024.
 * @version 1.0
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class FileVo {
    @NotBlankConstraint
    private String keyId;
    @NotBlankConstraint
    private String fileName;
    @NotBlankConstraint
    private String contentType;
}
