package org.zeta.pecms.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.zeta.pecms.dto.request.PecEmailRequestDto;
import org.zeta.pecms.dto.response.PecEmailResponseDto;
import org.zeta.pecms.entity.PecEmail;
import org.zeta.pecms.enumerations.PecEmailStatus;
import org.zeta.pecms.logging.InfoLogging;
import org.zeta.pecms.mapper.PecEmailMapper;
import org.zeta.pecms.repository.PecEmailRepository;

import java.util.List;

@Service
@Slf4j
public class PecEmailServiceImpl implements PecEmailService {
    private final PecEmailRepository pecEmailRepository;
    private final PecEmailMapper pecEmailMapper;

    public PecEmailServiceImpl(PecEmailRepository pecEmailRepository, PecEmailMapper pecEmailMapper) {
        this.pecEmailRepository = pecEmailRepository;
        this.pecEmailMapper = pecEmailMapper;
    }

    @Override
    public ResponseEntity<Page<PecEmailResponseDto>> findPaginatedBy(
            List<String> from,
            List<String> to,
            String body,
            String subject,
            PecEmailStatus status,
            Pageable pageable
    ) {
        Page<PecEmail> page = pecEmailRepository.findPaginatedBy(
                from,
                to,
                body,
                subject,
                status,
                pageable
        );

        return ResponseEntity.ok(page.map(pecEmailMapper::toDto));
    }

    @Override
    public ResponseEntity<PecEmailResponseDto> create(PecEmailRequestDto pecEmailRequestDto) {
        PecEmail incomingPecEmail = pecEmailMapper.toEntity(pecEmailRequestDto);
        incomingPecEmail.setStatus(PecEmailStatus.OUTBOX); // Set default status
        PecEmail createdPecEmail = pecEmailRepository.save(incomingPecEmail); // TODO orElseThrow
        log.info(InfoLogging.PEC_EMAIL_CREATED, createdPecEmail.getId());
        // TODO publish message for PEC sender
        return ResponseEntity.ok(pecEmailMapper.toDto(createdPecEmail));
    }
}
