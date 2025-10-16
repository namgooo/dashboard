package Grandsun.Dashboard.Config.Security;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.boot.web.servlet.error.ErrorController;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Map;

@Controller
public class CustomErrorController implements ErrorController {

    @GetMapping("/error")
    public String handleError(HttpServletRequest request, Model model) {
        if (SecurityContextHolder.getContext().getAuthentication() == null)
            return "dashboard/login";

        // 각 filterChain 별로 FailureHandler 만들어서 할당해주기.

        Object status = request.getAttribute(RequestDispatcher.ERROR_STATUS_CODE);
//        Object message = request.getAttribute(RequestDispatcher.ERROR_MESSAGE);
//        Object ex = request.getAttribute(RequestDispatcher.ERROR_EXCEPTION);
//        Object uri = request.getAttribute(RequestDispatcher.ERROR_REQUEST_URI);
//        Object name = request.getAttribute(RequestDispatcher.ERROR_SERVLET_NAME);
//        Object type = request.getAttribute(RequestDispatcher.ERROR_EXCEPTION_TYPE);
//        System.out.println("Error Handler - Status Code : " + status.toString());

        HttpStatus httpStatus = HttpStatus.valueOf(Integer.parseInt(status.toString()));

        if (status != null) {
            int statusCode = Integer.parseInt(status.toString());
            model.addAttribute("code", status.toString());
//            System.out.println("ERROR CONTROLLER : " + statusCode);

            if (statusCode == HttpStatus.BAD_REQUEST.value()) { // 400
                model.addAttribute("message", "Bad Request");
            }
            else if (statusCode == HttpStatus.UNAUTHORIZED.value()) { // 401
                model.addAttribute("message", "Unauthorized");
            }
            else if (statusCode == HttpStatus.FORBIDDEN.value()) { // 403
                model.addAttribute("message", "Forbidden");
            }
            else if (statusCode == HttpStatus.NOT_FOUND.value()) { // 404
                model.addAttribute("message", "Page is Not Found");
            }
            else if (statusCode == HttpStatus.INTERNAL_SERVER_ERROR.value()) { // 500
                model.addAttribute("message", "Server Error");
            }
            else if (statusCode == HttpStatus.SERVICE_UNAVAILABLE.value()) { // 503
                model.addAttribute("message", "Service Unavailable");
            }
            else  {
                model.addAttribute("message", "Unknown Error");
            }

            return "error/error";
        }
//        SecurityContextHolder.getContext().getAuthentication().isAuthenticated()
        return "dashboard/main";
    }

//    @Override
//    public String getErrorPath() {
//        return "/error";
//    }
}
