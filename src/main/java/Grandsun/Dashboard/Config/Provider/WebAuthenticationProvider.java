package Grandsun.Dashboard.Config.Provider;

import Grandsun.Dashboard.Config.Crypto.AESCryptor;
import Grandsun.Dashboard.Dto.UsrInfoDto;
import Grandsun.Dashboard.Entity.CstUser;
import Grandsun.Dashboard.Config.Auth.WebUserDetailService;
import Grandsun.Dashboard.Config.User.WebUserDetails;
import Grandsun.Dashboard.Config.Security.WebAuthenticationToken;
import Grandsun.Dashboard.Entity.UsrInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.util.Objects;

@Component
public class WebAuthenticationProvider implements AuthenticationProvider {

    @Autowired
    private WebUserDetailService userDetailsService;

    @Override
    public Authentication authenticate(Authentication authentication) throws AuthenticationException {
        String userId = authentication.getName();
        String userPw = authentication.getCredentials().toString();
        String encodePw = AESCryptor.Encrypt(userPw);

        // ADMIN 처리
        // - id 가 admin 이고 정해놓은 password 와 일치할 경우 admin 으로 로그인
        // - id 만 할당, untid 부터는 발전소에 따라서 바뀔수 있음.
        // - 시공사(untid) 선택할 수 있도록 해야 하나?
        // - 관리자 페이지에서는 발전소 그룹을 지정하지 않는 이상 untid 로만 검색에 사용.
        // - 발전소를 선택해서 main 화면으로 넘어갈 때는 cstid 를 설정해서 넘겨줌.
        // - navbar 에 id 가 admin 이면 관리자 페이지로 넘어갈 수 있는 메뉴를 하나 만들어주기.
        // - admin 컨트롤러 생성해서 검색, 필터, 선택 등의 처리를 할 수 있도록 페이지 제작.

        UserDetails details = userDetailsService.loadUserByUsername(userId);
        if (Objects.isNull(details))
            throw new BadCredentialsException("사용할 수 없는 계정입니다.");

        if (!details.getPassword().equals(encodePw))
            throw new BadCredentialsException("사용자 비밀번호가 일치하지 않습니다.");

        // 여기서 검색한 정보를 WebUserDetails 로 넘겨줘서 반환하도록 하자.
        // ID 로 검색해서 나오는 List 를 DTO 하나로 만들어서 넣기

//        String loginKey = AESCryptor.EncryptKey(userId);

//        CstUsrInfo info = userDetailsService.getCstUsrInfo(userId);

        // LIST 정보를 받아서 USR, PWR 정보를 가공해서 가지고 있기.. 추후 용이하게 사용될듯..
        // USERINFO - USERID, USERNM, UNTID, CSTID, CSTNM
        // LIST<PWRINFO> - PWRID, PWRNM, ADDR, MODEMID, MODTYPE
//        UsrInfo user = userDetailsService.getUsrInfo(userId);
//        WebUserDetails webUserDetails = new WebUserDetails(user);
        UsrInfoDto user = userDetailsService.getUsrInfo(userId);
        System.out.println("ID : " + details.getUsername());
        System.out.println("NAME : " + user.getCstnm());
        System.out.println("ADDR : " + user.getCstaddr());
        System.out.println("ROLE : " + details.getAuthorities());
//        System.out.println("ID : " + details.getUsername());
//        System.out.println("NAME : " + ((WebUserDetails)details).getUser().getCstnm());
//        System.out.println("ADDR : " + ((WebUserDetails)details).getUser().getCstaddr());
//        System.out.println("ROLE : " + details.getAuthorities());

        // 여기서 프로시저 호출해서 받아오는 부분을 넣어야 할듯.
        // userDetailsService 내부에 함수를 하나 만들어서 데이터 받아오는 구문을 넣어야 함.
        // 프로시저에서 받아오는 데이터는 계속 가지고 있어야 할 데이터임(navbar 에 계속 출력)
        // token 을 상속받아서 재정의한 클래스에 CstUser 변수를 하나 넣어서 계속 가지고 있게 해야 함.
        // WEB TOKEN 으로 변경하자 !!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!

//        return new WebAuthenticationToken(userId, encodePw, details.getAuthorities(), (WebUserDetails) details);
        return new WebAuthenticationToken(userId, encodePw, details.getAuthorities(), new WebUserDetails(user));
    }

    @Override
    public boolean supports(Class<?> authentication) {
        return authentication.equals(UsernamePasswordAuthenticationToken.class);
    }
}
