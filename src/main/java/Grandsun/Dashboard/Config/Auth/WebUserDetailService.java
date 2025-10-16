package Grandsun.Dashboard.Config.Auth;

import Grandsun.Dashboard.Dto.UsrInfoDto;
import Grandsun.Dashboard.Entity.PwrInfo;
import Grandsun.Dashboard.Entity.UsrInfo;
import Grandsun.Dashboard.Repository.PwrInfoRepository;
import Grandsun.Dashboard.Repository.UsrInfoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class WebUserDetailService implements UserDetailsService {


    @Autowired
    private final UsrInfoRepository repository;

    @Autowired
    private final PwrInfoRepository pwrInfoRepository;


    // 외부 호출 함수 ..
    // id, password 검사 후 로그인 인증이 되면 프로시저를 호출해서 기본 데이터를 설정
    // navbar 데이터 : 기본정보, 날씨..
//    @Transactional
//    public CstUser getCstUser(String userId, String userPw, String loginKey) throws UsernameNotFoundException {
//        CstUser user = cstUserRepository.findByCstUSerLogin(userId, userPw, loginKey);
////        CstUser user = cstUserRepository.findByCstUSerLogin();
//        if (user == null)
//            throw new UsernameNotFoundException(userId);
//
//        return user;
//    }

//    @Transactional
//    public UsrInfo getUsrInfo(String userId) throws UsernameNotFoundException {
//        UsrInfo user = repository.findTopByUserid(userId);
////        CstUser user = cstUserRepository.findByCstUSerLogin();
//        if (user == null)
//            throw new UsernameNotFoundException(userId);
//
//        return user;
//    }

//    public CstUsrInfo getCstUsrInfo(String userId) throws UsernameNotFoundException {
//        CstUsrInfo info = repository.findByUserId(userId);
//        if (info == null)
//            throw new UsernameNotFoundException(userId);
//
//        return info;
//    }

    public UsrInfoDto getUsrInfo(String userId) throws UsernameNotFoundException {
        List<UsrInfo> usrList = repository.findByUserid(userId);
        if (usrList == null)
            throw new UsernameNotFoundException(userId);

        UsrInfoDto dto = new UsrInfoDto(usrList);
        List<PwrInfo> pwrList = pwrInfoRepository.findByUntidAndCstidOrderByPwridAscIvtidAsc(usrList.get(0).getUntid(), usrList.get(0).getCstid());
        dto.initPwrList(pwrList);
        return dto;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
//        List<UsrInfo> usrList = repository.findByUserid(username);
        UsrInfo info = repository.findTopByUserid(username);
        if (info == null)
            throw new UsernameNotFoundException("사용자를 찾을 수 없습니다.");

//        mloginKey =
        // id 가 존재할 경우 procedure 를 호출해서 데이터 받아오기
        // - password 넣어서 mloginkey 만들어서 데이터 넣고 호출
        // CstUser 로 정보를 넣어야 하므로 WebUserDetails 를 CstUser 로 바꾸기

        ArrayList<GrantedAuthority> authorities = new ArrayList<>();
        authorities.add(new SimpleGrantedAuthority(info.getAuthid().toUpperCase()));

//        return new WebUserDetails(info);

        return new User(username, info.getUserpw(), authorities);


        // 여기에 USERINFO 를 반환하는 프로시저를 만들어서 쓰면 될듯.
        // -- 프로시저용 엔티티 만들기. 프로시저용 엔티티를 반환하는 프로시저 만들기. repository 만들어서 여기 사용.
//        CstUsrInfo info = repository.findByUserId(username);
//        if (info == null)
//            throw new UsernameNotFoundException(username);
//
////        mloginKey =
//        // id 가 존재할 경우 procedure 를 호출해서 데이터 받아오기
//        // - password 넣어서 mloginkey 만들어서 데이터 넣고 호출
//        // CstUser 로 정보를 넣어야 하므로 WebUserDetails 를 CstUser 로 바꾸기
//
//        ArrayList<GrantedAuthority> authorities = new ArrayList<>();
//        authorities.add(new SimpleGrantedAuthority(info.getAuthId()));
//
//        return new User(username, info.getUserPw(), authorities);
        // UserDetails 를 CstUser 로 생성
        // - ID 가 존재하는지 확인 후 존재하면 CstUser 를 받아옴
        // - 받아와서 처리를 해야 되는데.. passwordEncoder 를 Bean 으로 설정 못하니까.. AES 암호화가 어려움
        // PasswordEncoder 를 상속 받아서 AES 로 암호화가 가능하게 하는게 빠른가..
        // Filter, Token, Provider.. 등등을 생성해서 연결해주는 것이 빠른가..




//        CstUser user = cstUserRepository.findByCstUSerLogin(username);

        // AESCryptor 사용해서 암호화 .. PasswordEncoder 는 AES 를 사용하지 않는 로직으로 수정 후에 다른 암호화 적용 예정.
        // 프로시저에서는 id 와 password 가 일치 할 경우에만 MLoginKey 를 Update 함
        // Password 는 AES 암호화 로직만 사용
        // MLoginKey 는 AES 암호화 로직에 AddPattern 을 넣어서 암호화 해야함
        // 일치하지 않을 경우에도 MLoginKey 는 계속 생성해서 넣어줘야 함
        // -- 로그인 요청이 왔을때는 id 와 password 가 일치하는지 알수가 없는데.. 왜 무조건 생성해야 되는건지.. -_-
        // - UserDetailsService 에서 id 만 찾아보고 존재할 경우 UserDetails 를 생성해서 다음 클래스로 넘겨줌
        // 실제 id 와 password 를 비교하는 Security 내부의 클래스를 찾아서 재정의해야 함
        // 해당 클래스에서 id 와 password 가 불일치 할 경우 fail 에 대한 메세지를 출력하도록 해야 함
        // id 와 password 가 일치할 경우 procedure 에서 받은 정보를 loginproc 에서 처리해서 main 으로 넘겨줘야 함
        // -- success 와 fail handler 를 정의해서 filterchain 에 넣어주는게 맞을지 분석
        // PasswordEncoder 는 AES 를 사용해야 하므로 사용 불가.. 추후 적용 예정..

        // 로그인 실패 관련 메세지는 login page 에 팝업으로 뜨도록 해야 함
        // 평소에는 display : none 로 되어 있다가 errMessage 가 있을 경우에만 보여지도록 해야 함

//        UsernamePasswordAuthenticationFilter
//        ProviderManager
//        DaoAuthenticationProvider >> 제작
//        UserDetailsService >> 제작, web, sns 2개 제작(formlogin, OAuth2)
//        AuthenticationManager >>
//        UserDetails >> 제작
//        User
        // >>>>> 암호화는 AuthenticationProvider 에서 하는게 나을까? 비교 전에 어디서 해도 상관은 없을듯..
        // UserDetails or UserDetailsService 에서 Cryptor 를 사용해서 암호화 후에 넘겨주자 !!
        // Procedure 로는 정보를 가져올 수 없음(파라미터가 3개이고 LoginKey 까지 만들어야 됨)
        // JPA 로 repository 에 함수 하나 만들어서 ID 만으로 정보를 가져올 수 있도록 해야 함.
        // - 여기서 password 만 가져올지 아니면 다 가져와서 비교할지는 구현하면서 결정하자..
        // 추후에 인증이 완료되면 LoginKey 만들어서 정보 가져오도록 해야 할듯

    }


}
