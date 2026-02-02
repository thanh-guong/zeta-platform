package org.zeta.userms.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.zeta.userms.enumerations.PreferenceEnum;

import java.util.List;

@Data
@AllArgsConstructor
public class PreferencesPatchRequestDto {
    private List<PreferenceEnum> add;
    private List<PreferenceEnum> remove;
}
