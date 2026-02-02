package org.zeta.pecms.conf.utils;

import lombok.extern.slf4j.Slf4j;
import org.springframework.core.convert.converter.Converter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.authentication.BadCredentialsException;
import org.zeta.pecms.logging.ErrorLogging;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@Slf4j
public class PecJwtGrantedAuthoritiesConverter implements Converter<Jwt, Collection<GrantedAuthority>> {
    private final List<String> audiences;

    public PecJwtGrantedAuthoritiesConverter(List<String> audiences) {
        this.audiences = audiences;
    }

    @Override
    public Collection<GrantedAuthority> convert(Jwt jwt) {
        List<String> tokenAudiences = jwt.getAudience();

        // Check audience existence
        if (tokenAudiences == null || tokenAudiences.isEmpty()) {
            throw new BadCredentialsException(ErrorLogging.TOKEN_WITHOUT_AUDIENCE);
        }

        // Check audience permission
        if (tokenAudiences.stream().noneMatch(audiences::contains)) {
            throw new BadCredentialsException(ErrorLogging.TOKEN_WITHOUT_ALLOWED_AUDIENCES);
        }

        Collection<GrantedAuthority> authorities = new ArrayList<>();
        List<String> scopes = jwt.getClaimAsStringList("scope");
        if (scopes != null) {
            for (String scope : scopes) {
                authorities.add(new SimpleGrantedAuthority("SCOPE_" + scope)); // TODO ?
            }
        }
        return authorities;
    }
}
