package org.zeta.userms.entity.relationship;

import jakarta.persistence.*;
import lombok.*;
import org.zeta.userms.constants.ColumnNamesConstants;
import org.zeta.userms.constants.TableNamesConstants;
import org.zeta.userms.entity.Service;
import org.zeta.userms.entity.SoftDeleteAuditModel;
import org.zeta.userms.entity.User;
import org.zeta.userms.entity.embeddedid.UserServiceId;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name= TableNamesConstants.USER_SERVICE)
public class UserJoinService extends SoftDeleteAuditModel {
    @EmbeddedId
    private UserServiceId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("userId")
    @JoinColumn(name = ColumnNamesConstants.USER_ID)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("serviceId")
    @JoinColumn(name = ColumnNamesConstants.SERVICE_ID)
    private Service service;
}
