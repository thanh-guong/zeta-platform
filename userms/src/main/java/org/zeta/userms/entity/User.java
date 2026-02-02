package org.zeta.userms.entity;

import jakarta.persistence.*;
import lombok.*;
import org.zeta.userms.constants.TableNamesConstants;
import org.zeta.userms.entity.relationship.UserJoinPreference;
import org.zeta.userms.entity.relationship.UserJoinRole;
import org.zeta.userms.entity.relationship.UserJoinService;

import java.util.Set;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name= TableNamesConstants.USERS)
public class User extends SoftDeleteAuditModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @OneToMany(
            mappedBy = "user",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private Set<UserJoinRole> roles;

    @OneToMany(
            mappedBy = "user",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private Set<UserJoinService> services;

    @OneToMany(
            mappedBy = "user",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private Set<UserJoinPreference> preferences;
}
