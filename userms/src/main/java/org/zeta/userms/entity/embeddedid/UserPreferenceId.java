package org.zeta.userms.entity.embeddedid;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.*;
import org.zeta.userms.enumerations.PreferenceEnum;
import org.zeta.userms.enumerations.ServiceEnum;

import java.io.Serializable;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserPreferenceId implements Serializable {

    @Column(name = "userId")
    private Long userId;

    @Enumerated(EnumType.STRING)
    @Column(name = "preferenceId")
    private PreferenceEnum preferenceId;
}
