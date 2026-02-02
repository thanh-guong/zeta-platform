package org.zeta.userms.entity;

import jakarta.persistence.*;
import lombok.*;
import org.zeta.userms.constants.TableNamesConstants;
import org.zeta.userms.entity.relationship.UserJoinRole;
import org.zeta.userms.enumerations.RoleEnum;

import java.util.Set;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name= TableNamesConstants.ROLES)
public class Role extends SoftDeleteAuditModel {
    @Id
    @Enumerated(EnumType.STRING)
    private RoleEnum id;

    private String description;

    @OneToMany(mappedBy = "role")
    private Set<UserJoinRole> users;
}
