package Grandsun.Dashboard.Config.User;

import Grandsun.Dashboard.Dto.UsrInfoDto;
import Grandsun.Dashboard.Entity.CstUser;
import Grandsun.Dashboard.Entity.CstUsrInfo;
import Grandsun.Dashboard.Entity.UsrInfo;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;


public class WebUserDetails implements UserDetails {

    // CSTUSER 의 Entity 변경
    // 
//    private final UsrInfo user; // 발전소 단위까지 나올 수 있게 구성. 데이터를 받아서 DTO 를 구성해서 넣어주자!!
    private final UsrInfoDto user;

    public WebUserDetails(UsrInfoDto user) {
        this.user = user;
    }

    public UsrInfoDto getUser() {
        return user;
    }

//    public WebUserDetails(UsrInfo user) {
//        this.user = user;
//    }

//    public UsrInfo getUser() {
//        return user;
//    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority(user.getAuthid()));
//        ArrayList<GrantedAuthority> authorities = new ArrayList<>();
//        authorities.add(new SimpleGrantedAuthority(user.getAuthid()));
//        return authorities;
    }

    @Override
    public String getPassword() {
        return user.getUserpw();
    }

    @Override
    public String getUsername() {
        return user.getUserid();
    }

    @Override
    public boolean isAccountNonExpired() { // 계정이 만료되지 않았는가?
        return true;
    }

    @Override
    public boolean isAccountNonLocked() { // 계정이 잠겨있지 않은가?
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() { // 계정의 비밀번호가 만료되지 않았는가?
        return true;
    }

    @Override
    public boolean isEnabled() { // 계정이 활성화 되어있는가?
        return true;
    }
}
