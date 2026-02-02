package org.zeta.pecms.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.zeta.pecms.dto.request.PecEmailRequestDto;
import org.zeta.pecms.dto.response.PecEmailResponseDto;
import org.zeta.pecms.enumerations.PecEmailStatus;

import java.util.List;

public interface PecEmailService {
    public ResponseEntity<Page<PecEmailResponseDto>> findPaginatedBy(
            List<String> from,
            List<String> to,
            String body,
            String subject,
            PecEmailStatus status,
            Pageable pageable
    );

    ResponseEntity<PecEmailResponseDto> create(PecEmailRequestDto pecEmailRequestDto);
}
