package Grandsun.Dashboard.Controller;


import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequiredArgsConstructor
public class LoginController {

    // LOGIN 을 요청하는 부분
    // LOGIN 요청 후 SUCCESS 했을때 데이터를 받는 부분
    //
    @GetMapping(value = {"", "/", "/login", "/login/"})
    public String index() {
//        if (SecurityContextHolder.getContext().getAuthentication() != null) {
//            session.setAttribute("session", session);
//            redirectAttributes.addAttribute("request", request);
//            redirectAttributes.addAttribute("response", response);
//            redirectAttributes.addAttribute("servletContext", request.getServletContext());
//            return "redirect:dashboard/main";
//        }

        return "redirect:dashboard/login";
    }

    // LOGIN 화면 출력
    @GetMapping(value = {"/dashboard/login", "/dashboard/login/"})
    public String login(Model model) {
        return "dashboard/login";
    }

    // SNS LOGIN
    // OAuth2 사용
    //
}
