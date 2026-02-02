package org.zeta.pecms.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.zeta.pecms.dto.request.PecEmailRequestDto;
import org.zeta.pecms.dto.response.PecEmailResponseDto;
import org.zeta.pecms.enumerations.PecEmailStatus;
import org.zeta.pecms.logging.InfoLogging;
import org.zeta.pecms.service.PecEmailService;

import java.util.List;

@RestController
@Slf4j
public class PecEmailControllerImpl implements PecEmailController {

    private final PecEmailService pecEmailService;

    public PecEmailControllerImpl(PecEmailService pecEmailService) {
        this.pecEmailService = pecEmailService;
    }

    @Override
    public ResponseEntity<Page<PecEmailResponseDto>> get(
            List<String> from,
            List<String> to,
            String body,
            String subject,
            PecEmailStatus status,
            Pageable pageable
    ) {
        log.info(InfoLogging.RETRIEVING_PEC_EMAILS, from, to, body, subject, status, pageable);

        return pecEmailService.findPaginatedBy(
                from,
                to,
                body,
                subject,
                status,
                pageable
        );
    }

    @Override
    public ResponseEntity<PecEmailResponseDto> post(PecEmailRequestDto pecEmailRequestDto) {
        log.info(InfoLogging.CREATING_PEC_EMAIL, pecEmailRequestDto.getFrom(), pecEmailRequestDto.getTo(), pecEmailRequestDto.getBody());

        return pecEmailService.create(pecEmailRequestDto);
    }
}
