package org.zeta.userms.entity;

import jakarta.persistence.*;
import lombok.*;
import org.zeta.userms.constants.TableNamesConstants;
import org.zeta.userms.entity.relationship.UserJoinService;
import org.zeta.userms.enumerations.ServiceEnum;

import java.util.Set;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name= TableNamesConstants.SERVICES)
public class Service extends SoftDeleteAuditModel {
    @Id
    @Enumerated(EnumType.STRING)
    private ServiceEnum id;

    private String description;

    @OneToMany(mappedBy = "service")
    private Set<UserJoinService> users;
}
