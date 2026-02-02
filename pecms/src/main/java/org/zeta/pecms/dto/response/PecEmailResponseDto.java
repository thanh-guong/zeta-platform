package org.zeta.pecms.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.zeta.pecms.enumerations.PecEmailStatus;

@Data
@AllArgsConstructor
public class PecEmailResponseDto {
    private Long id;
    private String from;
    private String to;
    private String subject;
    private String body;
    private String attachments; // TODO
    private PecEmailStatus status;
}
