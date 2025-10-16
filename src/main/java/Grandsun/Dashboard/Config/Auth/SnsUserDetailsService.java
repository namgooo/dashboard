package Grandsun.Dashboard.Config.Auth;


import org.springframework.security.config.oauth2.client.CommonOAuth2Provider;
import org.springframework.security.oauth2.client.OAuth2AuthorizationSuccessHandler;
import org.springframework.security.oauth2.client.endpoint.OAuth2AuthorizationCodeGrantRequestEntityConverter;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserService;
import org.springframework.security.oauth2.client.web.HttpSessionOAuth2AuthorizationRequestRepository;
import org.springframework.security.oauth2.core.AuthenticationMethod;
import org.springframework.security.oauth2.core.ClientAuthenticationMethod;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.user.OAuth2User;

class SnsUserDetailsService extends DefaultOAuth2UserService {

    // SNS 로 로그인하면 MLoginKey 를 발급할 수 없음
    //

    /*
    * DefaultOAuth2UserService(UserDetailsService) - loadUser 함수 재정의 OAuth2User(UserDetails) 재정의해서 반환\
    * - OAuth2UserPrincipal 생성해서 반환
    * OAuth2UserInfo 인터페이스 생성
    * - OAuth2 제공자 별로 리턴하는 사용자 정보 데이틔 구조와 필드 이름이 다르므로 상속받아서 제공자 별로 각각 구현
    * - OAuth2USerInfoFactory - 제공자 등의 정보를 파라미터로 받아서 일치하는 UserInfo 를 반환
    * -- Factory 는 DefaultOAuth2UserService 내부에서 사용(UserInfo 반환)
    * - OAuth2Provider - 제공사 별로 enum 을 정의. registrationId 에 제공사를 넣어서 위의 클래스에서 일치하는지 비교
    * OAuth2USerUnlink 인터페이스 생성
    * - OAuth2 제공자 별로 OAuth2 애플리케이션과 연동 해제하는 방법이 다르므로 연동 해제 방법을 통합하기 위해 구현
    * - OAuth2USerUnlinkManager - unlink 에서 provider(enum) 와 accessToken(String) 파라미터를 받아서 일치하는 제공자 해제
    * -- Manager 는 SuccessHandler 에서 사용(mode 가 login 이냐 unlink 냐 에 따라서 다르게 처리.. 밥먹고 계속 작성하자..
    */
    public OAuth2User loadUser(OAuth2UserRequest userRequest) throws OAuth2AuthenticationException {

        OAuth2User user = super.loadUser(userRequest);


//        CommonOAuth2Provider
//        ClientAuthenticationMethod
//        OAuth2AuthorizationCodeGrantRequestEntityConverter
//        AuthenticationMethod
//        CommonOAuth2Provider
//        HttpSessionOAuth2AuthorizationRequestRepository
//        OAuth2AuthorizationSuccessHandler


//        try {
//
//        }

        return null;
    }



}
