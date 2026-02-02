package org.zeta.userms.constants;

public class RequestMappingConstants {
    // Base
    public static final String REQUEST_MAPPING_USER = "/user";
    public static final String REQUEST_MAPPING_AUTH = "/auth";
    public static final String REQUEST_MAPPING_LOGIN = "/login";
    public static final String REQUEST_MAPPING_AUTHORIZE = "/authorize";
    public static final String REQUEST_MAPPING_H2_CONSOLE = "/h2-console";

    // Joined
    public static final String REQUEST_MAPPING_AUTH_LOGIN = REQUEST_MAPPING_AUTH + REQUEST_MAPPING_LOGIN;
}
