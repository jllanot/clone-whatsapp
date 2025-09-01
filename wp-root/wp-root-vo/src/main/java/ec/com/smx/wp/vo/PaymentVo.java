package ec.com.smx.wp.vo;

import ec.com.kruger.validation.javax.constraint.NotBlankConstraint;
import ec.com.kruger.validation.javax.constraint.PositiveDouConstraint;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Class VO for payment process.
 *
 * @author CWC on 05/08/2024.
 * @version 1.0
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PaymentVo {
    private String paymentId;
    @PositiveDouConstraint
    private Double paymentValue;
    @NotBlankConstraint
    private String paymentDescription;
    private String personId;
    private String serviceId;
}
