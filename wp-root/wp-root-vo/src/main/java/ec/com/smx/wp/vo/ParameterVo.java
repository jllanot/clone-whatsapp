package ec.com.smx.wp.vo;

import ec.com.kruger.validation.javax.constraint.NotBlankConstraint;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

/**
 * Class VO for Parameters external process.
 *
 * @author CWC on 05/08/2024.
 * @version 1.0
 */

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ParameterVo {
    @NotBlankConstraint
    @Size(max = 10, message = "Limit 10 characters")
    private String parameterCode;
    private Integer companyCode;
    @NotBlankConstraint
    private String parameterDescription;
    @NotBlankConstraint
    private String parameterValue;
    private String systemGroup;
    private String parameterStatus;
    private String registerUser;
    private Date registerDate;
    private String modifiderUser;
    private Date modifiderDate;
}
