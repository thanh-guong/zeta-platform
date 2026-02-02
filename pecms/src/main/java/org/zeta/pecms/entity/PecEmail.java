package org.zeta.pecms.entity;

import jakarta.persistence.*;
import lombok.*;
import org.zeta.pecms.constants.ColumnNamesConstants;
import org.zeta.pecms.constants.TableNamesConstants;
import org.zeta.pecms.enumerations.PecEmailStatus;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name= TableNamesConstants.EMAILS)
public class PecEmail extends SoftDeleteAuditModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = ColumnNamesConstants.FROM_EMAIL, nullable = false, unique = false)
    private String from;

    @Column(name = ColumnNamesConstants.TO_EMAIL, nullable = false, unique = false)
    private String to;

    @Column(name = ColumnNamesConstants.SUBJECT, nullable = false, unique = false)
    private String subject;

    @Column(name = ColumnNamesConstants.BODY, nullable = false, unique = false)
    private String body;

    @Column(name = ColumnNamesConstants.ATTACHMENTS, nullable = true, unique = false)
    private String attachments; // TODO

    @Column(name = ColumnNamesConstants.STATUS, nullable = false, unique = false)
    @Enumerated(EnumType.STRING)
    private PecEmailStatus status;
}
