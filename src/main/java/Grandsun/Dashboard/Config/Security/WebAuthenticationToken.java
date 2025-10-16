package Grandsun.Dashboard.Config.Security;

import Grandsun.Dashboard.Config.User.WebUserDetails;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;

import java.util.Collection;

public class WebAuthenticationToken extends UsernamePasswordAuthenticationToken {

    private final WebUserDetails details;
    public WebAuthenticationToken(Object principal, Object credentials, Collection<? extends GrantedAuthority> authorities, WebUserDetails details) {
        super(principal, credentials, authorities);

        this.details = details;
    }

    @Override
    public Object getDetails() {
        return details;
    }
}
