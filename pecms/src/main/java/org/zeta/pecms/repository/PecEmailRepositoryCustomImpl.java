package org.zeta.pecms.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.*;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.zeta.pecms.entity.PecEmail;
import org.zeta.pecms.enumerations.PecEmailStatus;

import java.util.ArrayList;
import java.util.List;

public class PecEmailRepositoryCustomImpl implements PecEmailRepositoryCustom {
    @PersistenceContext
    private EntityManager em;

    @Override
    public Page<PecEmail> findPaginatedBy(
            List<String> from,
            List<String> to,
            String body,
            String subject,
            PecEmailStatus status,
            Pageable pageable
    ) {
        CriteriaBuilder cb = em.getCriteriaBuilder();

        // Main query
        CriteriaQuery<PecEmail> cq = cb.createQuery(PecEmail.class);
        Root<PecEmail> root = cq.from(PecEmail.class);

        // Predicates build
        Predicate mainPredicate = buildPredicate(cb, root, from, to, body, subject, status);
        cq.where(mainPredicate);

        // Sorting
        if (pageable.getSort().isSorted()) {
            List<Order> orders = new ArrayList<>();
            pageable.getSort().forEach(o ->
                    orders.add(o.isAscending() ? cb.asc(root.get(o.getProperty())) : cb.desc(root.get(o.getProperty())))
            );
            cq.orderBy(orders);
        }

        // Execute paginated query
        TypedQuery<PecEmail> query = em.createQuery(cq);
        query.setFirstResult((int) pageable.getOffset());
        query.setMaxResults(pageable.getPageSize());
        List<PecEmail> resultList = query.getResultList();

        // Count query
        CriteriaQuery<Long> countQuery = cb.createQuery(Long.class);
        Root<PecEmail> countRoot = countQuery.from(PecEmail.class);

        // Execute count query
        Predicate countPredicate = buildPredicate(cb, countRoot, from, to, body, subject, status);
        countQuery.select(cb.count(countRoot)).where(countPredicate);
        Long total = em.createQuery(countQuery).getSingleResult();

        return new PageImpl<>(resultList, pageable, total);
    }

    /**
     * TODO extract singole predicate build for future development
     * @param cb
     * @param root
     * @param from
     * @param to
     * @param body
     * @param subject
     * @param status
     * @return
     */
    private Predicate buildPredicate(
            CriteriaBuilder cb,
            Root<PecEmail> root,
            List<String> from,
            List<String> to,
            String body,
            String subject,
            PecEmailStatus status
    ) {
        Predicate predicate = cb.conjunction();

        if (from != null && !from.isEmpty()) {
            predicate = cb.and(predicate, root.get("from").in(from));
        }

        if (to != null && !to.isEmpty()) {
            predicate = cb.and(predicate, root.get("to").in(to));
        }

        if (subject != null && !subject.isBlank()) {
            predicate = cb.and(predicate, cb.like(cb.lower(root.get("subject")), "%" + subject.toLowerCase() + "%"));
        }

        if (body != null && !body.isBlank()) {
            predicate = cb.and(predicate, cb.like(cb.lower(root.get("body")), "%" + body.toLowerCase() + "%"));
        }

        if (status != null) {
            predicate = cb.and(predicate, cb.equal(root.get("status"), status));
        }

        return predicate;
    }
}
