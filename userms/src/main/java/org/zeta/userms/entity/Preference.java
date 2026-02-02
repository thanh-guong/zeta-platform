package org.zeta.userms.entity;

import jakarta.persistence.*;
import lombok.*;
import org.zeta.userms.constants.TableNamesConstants;
import org.zeta.userms.entity.relationship.UserJoinPreference;
import org.zeta.userms.enumerations.PreferenceEnum;

import java.util.Set;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name= TableNamesConstants.PREFERENCES)
public class Preference extends SoftDeleteAuditModel {
    @Id
    @Enumerated(EnumType.STRING)
    private PreferenceEnum id;

    private String description;

    @OneToMany(mappedBy = "preference")
    private Set<UserJoinPreference> users;
}
