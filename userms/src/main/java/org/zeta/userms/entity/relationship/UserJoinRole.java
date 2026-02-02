package org.zeta.userms.entity.relationship;

import jakarta.persistence.*;
import lombok.*;
import org.zeta.userms.constants.ColumnNamesConstants;
import org.zeta.userms.constants.TableNamesConstants;
import org.zeta.userms.entity.Role;
import org.zeta.userms.entity.SoftDeleteAuditModel;
import org.zeta.userms.entity.User;
import org.zeta.userms.entity.embeddedid.UserRoleId;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name= TableNamesConstants.USER_ROLE)
public class UserJoinRole extends SoftDeleteAuditModel {
    @EmbeddedId
    private UserRoleId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("userId")
    @JoinColumn(name = ColumnNamesConstants.USER_ID)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("roleId")
    @JoinColumn(name = ColumnNamesConstants.ROLE_ID)
    private Role role;
}
