package Grandsun.Dashboard.Config.Crypto;

import org.springframework.security.crypto.keygen.BytesKeyGenerator;
//import org.springframework.security.crypto.password.Digester;
import org.springframework.security.crypto.password.PasswordEncoder;

// AES 를 PasswordEncoder 로 적용할 수 있으면 사용 가능..
// Hash
public class AESPasswordEncoder implements PasswordEncoder {

    @Override
    public String encode(CharSequence rawPassword) {
        return null;
    }

    @Override
    public boolean matches(CharSequence rawPassword, String encodedPassword) {
        return false;
    }
}
/*
* SecurityFilterChain
* WebAuthenticationProvider
* WebUserDetailsService
* WebUserDetails
* PasswordEncoder
* Handler - Web(Success, Failure) / Sns(Success, Failure)
* SnsUserInfo
*/

