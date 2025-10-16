package Grandsun.Dashboard.Controller;

import Grandsun.Dashboard.Config.User.WebUserDetails;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

@Controller
@RequiredArgsConstructor
public class BaseController {

    // 1. 자식 클래스에서 필요 값을 받음
    // model : 뷰로 데이터를 전달하는 역할
    // request : 클라이언트가 서버로 요청하는 역할
    // response : 서버에서 클라이언트로 응답을 보내는 역할
    // session : 사용자 정보 저장(로그인 상태 유지)
    // details : 스프링시큐리티에서 관리하는 로그인 사용자 정보
    public void setBasic(Model model, HttpServletRequest request, HttpServletResponse response,
                         HttpSession session, WebUserDetails details) {
        session.setAttribute("session", session);
        model.addAttribute("request", request);
        model.addAttribute("response", response);
        model.addAttribute("servletContext", request.getServletContext());

        // 2. 로그인 정보가 null이면 종료(아래 코드 진행 X)
        if (details == null) return;
        // 2-1. 로그인 사용자 이름 OR 아이디를 뷰로 전달
        model.addAttribute("userid", details.getUsername());
        // 2-2. 로그인 사용자 주소를 뷰로 전달
        model.addAttribute("cstaddr", details.getUser().getCstaddr());
        // 2-3. 로그인 사용자 고객사명?을 뷰로 전달
        model.addAttribute("cstnm", details.getUser().getCstnm());
        // 2-4. 로그인 사용자 발전소 갯수를 뷰로 전달
        int count = details.getUser().getMapPwrDtos().size();
        // 발전소가 1개면 pwrno = 1, 발전소가 1개가 아니면 pwrno = 0
        model.addAttribute("pwrno", count == 1 ? 1 : 0);
        // 2-5. 로그인 사용자 발전소 정보를 뷰로 전달
        model.addAttribute("mapPwrDtos", details.getUser().getMapPwrDtos());

    }
}
