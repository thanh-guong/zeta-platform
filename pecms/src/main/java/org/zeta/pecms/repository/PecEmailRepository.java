package org.zeta.pecms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.zeta.pecms.entity.PecEmail;

public interface PecEmailRepository extends JpaRepository<PecEmail, Long>, PecEmailRepositoryCustom {

}
