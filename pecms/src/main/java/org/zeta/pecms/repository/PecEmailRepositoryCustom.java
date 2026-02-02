package org.zeta.pecms.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.zeta.pecms.entity.PecEmail;
import org.zeta.pecms.enumerations.PecEmailStatus;

import java.util.List;

public interface PecEmailRepositoryCustom {
    public Page<PecEmail> findPaginatedBy(
            List<String> from,
            List<String> to,
            String body,
            String subject,
            PecEmailStatus status,
            Pageable pageable
    );
}
