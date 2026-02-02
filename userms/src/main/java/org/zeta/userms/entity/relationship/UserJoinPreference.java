package org.zeta.userms.entity.relationship;

import jakarta.persistence.*;
import lombok.*;
import org.zeta.userms.constants.ColumnNamesConstants;
import org.zeta.userms.constants.TableNamesConstants;
import org.zeta.userms.entity.Preference;
import org.zeta.userms.entity.SoftDeleteAuditModel;
import org.zeta.userms.entity.User;
import org.zeta.userms.entity.embeddedid.UserPreferenceId;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name= TableNamesConstants.USER_PREFERENCE)
public class UserJoinPreference extends SoftDeleteAuditModel {
    @EmbeddedId
    private UserPreferenceId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("userId")
    @JoinColumn(name = ColumnNamesConstants.USER_ID)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("preferenceId")
    @JoinColumn(name = ColumnNamesConstants.PREFERENCE_ID)
    private Preference preference;
}
