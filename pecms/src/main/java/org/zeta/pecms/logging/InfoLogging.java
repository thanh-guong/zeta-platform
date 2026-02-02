package org.zeta.pecms.logging;

import org.springframework.data.domain.Pageable;
import org.zeta.pecms.enumerations.PecEmailStatus;

import java.util.List;

public class InfoLogging {
    public static final String CREATING_PEC_EMAIL = "Creating PEC Email from {} to {} subject {}";
    public static final String PEC_EMAIL_CREATED = "PEC Email createdi with id {}";
    public static final String RETRIEVING_PEC_EMAILS = "Retrieving PEC Emails from {} to {} body {} subject {} status {} pageable {}";
}
