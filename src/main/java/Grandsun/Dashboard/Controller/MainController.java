package Grandsun.Dashboard.Controller;

import Grandsun.Dashboard.Config.User.WebUserDetails;
import Grandsun.Dashboard.Config.Util.CommonUtil;
import Grandsun.Dashboard.Dto.*;
import Grandsun.Dashboard.Entity.ChartWeather;
import Grandsun.Dashboard.Entity.Weadayhis;
import Grandsun.Dashboard.Service.MainService;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sun.tools.javac.Main;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;


@Controller
@RequiredArgsConstructor
@PreAuthorize("isAuthenticated()")
@RequestMapping(value = "/dashboard")
public class MainController extends BaseController {

    private final MainService mainService;

//    @GetMapping(value = {"", "/"})
//    public String index(Model model, HttpServletRequest request,
//                        HttpServletResponse response, HttpSession session,
//                        RedirectAttributes redirectAttributes) {
//        if (SecurityContextHolder.getContext().getAuthentication() != null) {
//            session.setAttribute("session", session);
//            redirectAttributes.addAttribute("request", request);
//            redirectAttributes.addAttribute("response", response);
//            redirectAttributes.addAttribute("servletContext", request.getServletContext());
//            return "redirect:dashboard/main";
//        }
//
//        return "redirect:login";
//    }

    // 1. GET 요청 처리(URL은 "" or /)
    @GetMapping(value = {"", "/"})
    // 2. dashboard/main 템플릿으로 리턴
    public String index() {
        return "redirect:dashboard/main";
    }

    // <대시보드 메인 페이지>
    // 1. 사용자가 /main or /main/ 으로 접속
    // 2. 클라이언트에서 값을 받음(매개변수)
    @GetMapping(value = {"/main", "/main/"})
    public String main(Model model,
                       // HttpServletRequest : 클라이언트에서 서버로 보낸 요청 정보를 다루는 객체
                       HttpServletRequest request,
                       // HttpServletResponse : 서버에서 클라이언트로 보낼 응답 정보를 다루는 객체
                       HttpServletResponse response,
                       // HttpSession : 세션을 다루는 객체(로그인 상태 유지)
                       HttpSession session,
                       // 오늘 날짜
                       @RequestParam(value = "today", defaultValue = "#{T(java.time.LocalDate).now()}") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate today,
                       // 발전현황 그래프 - 시작 날짜
                       @RequestParam(value = "startDateGen", defaultValue = "#{T(java.time.LocalDate).now()}") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate startDateGen,
                       // 발전현황 그래프 - 종료 날짜
                       @RequestParam(value = "endDateGen", defaultValue = "#{T(java.time.LocalDate).now()}") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate endDateGen,
                       // 인버터별 발전현황 그래프 - 시작 날짜
                       @RequestParam(value = "startDateIvt", defaultValue = "#{T(java.time.LocalDate).now()}") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate startDateIvt,
                       // 인버터별 발전현황 그래프 - 종료 날짜
                       @RequestParam(value = "endDateIvt", defaultValue = "#{T(java.time.LocalDate).now()}") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate endDateIvt,
                       // 발전현황 그래프 - 조회 버튼
                       @RequestParam(value = "btnSelGen", defaultValue = "1") Integer btnSelGen,
                       // 인버터별 발전현황 그래프 - 조회 버튼
                       @RequestParam(value = "btnSelIvt", defaultValue = "1") Integer btnSelIvt) {
        // 3. 현재 로그인한 사용자의 상세 정보를 스프링시큐리티에서 꺼냄
        WebUserDetails details = (WebUserDetails) SecurityContextHolder.getContext().getAuthentication().getDetails();
        // 4. 부모 클래스인 BaseController의 setBasic 메서드 호출(전달한 매개변수로 setBasic 메서드 기능 수행)
        setBasic(model, request, response, session, details);

        // 오늘 날짜를 담음
        LocalDate now = CommonUtil.getToday();
        // 오늘 날짜를 "yyyyMMdd" 형식으로 변환해서 담음
        String strToday = now.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        // 오늘 날짜를 뷰로 전달
        model.addAttribute("today", now);
        // 발전현황 그래프 - 시작 날짜를 뷰로 전달
        model.addAttribute("startDateGen", startDateGen);
        // 발전현황 그래프 - 종료 날짜를 뷰로 전달
        model.addAttribute("endDateGen", endDateGen);
        // 인버터별 발전현황 그래프 - 시작 날짜를 뷰로 전달
        model.addAttribute("startDateIvt", startDateIvt);
        // 인버터별 발전현황 그래프 - 종료 날짜를 뷰로 전달
        model.addAttribute("endDateIvt", endDateIvt);
        // 발전현황 그래프 - 조회 버튼을 뷰로 전달
        model.addAttribute("btnSelGen", btnSelGen);
        // 인버터별 발전현황 그래프 - 조회 버튼을 뷰로 전달
        model.addAttribute("btnSelIvt", btnSelIvt);
        // 시간대 날씨 상태 관리 객체를 뷰로 전달
        model.addAttribute("weadayhisDto", new WeadayhisDto());
        // 발전소 출력 데이터 및 인버터 상태 관리 객체를 뷰로 전달
        model.addAttribute("genStatusDto", new GenStatusDto());
        // 발전소 발전량 데이터 객체를 뷰로 전달
        model.addAttribute("genPowerDto", new GenPowerDto());

        System.out.println("인버터 갯수 : " + details.getUser().getIvtCount(0));

        return "dashboard/main";
    }

    // 1. POST 요청 처리 (URL은 /main/genstatus or /main/genstatus/)
    // 2. 매개변수 받음
    // pwrNo를 정수로 받음(값이 없으면 기본값 1)
    // today를 LocalDate 타입으로 받음(날짜 형식은 yyyy-MM-dd)
    @PostMapping(value = {"/main/genstatus", "/main/genstatus/"})
    public String getGenStatus(Model model,
                               @RequestParam(value = "pwrno", defaultValue = "1") Integer pwrNo,
                               @RequestParam(value = "today", defaultValue = "#{T(java.time.LocalDate).now()}") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate today) {

        // 3. 현재 로그인한 사용자의 정보를 가져옴(현재 로그인한 사용자 확인)
        WebUserDetails details = (WebUserDetails) SecurityContextHolder.getContext().getAuthentication().getDetails();
        // 4. 발전소 상태 정보 조회(로그인 사용자 정보, 발전소 번호, 오늘 날짜)
        GenStatusDto genStatusDto = mainService.getGenStatus(details.getUser(), pwrNo, today);
        // 5. 조회한 정보를 model에 담아 뷰에 전달
        model.addAttribute("genStatusDto", genStatusDto);
        // 6. dashboard/main 템플릿에서 #genstatus 부분만 리턴(화면 전체가 아니라 특정 부분만 업데이트하기 위함)
        return "dashboard/main :: #genstatus";
    }

    // 1. POST 요청 처리(URL은 /main/genpower or /main/genpower/)
    // 2. 매개변수 받음
    // pwrNo를 정수로 받음(값이 없으면 기본값 1)
    // today를 LocalDate 타입으로 받음(날짜 형식은 yyyy-MM-dd)
    @PostMapping(value = {"/main/genpower", "/main/genpower/"})
    public String getGenPower(Model model,
                              @RequestParam(value = "pwrno", defaultValue = "1") Integer pwrNo,
                              @RequestParam(value = "today", defaultValue = "#{T(java.time.LocalDate).now()}") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate today) {
        
        // 3. 현재 로그인한 사용자의 정보를 가져옴(현재 로그인한 사용자 확인)
        WebUserDetails details = (WebUserDetails) SecurityContextHolder.getContext().getAuthentication().getDetails();
        // 4. 발전소 전력 정보 조회(로그인한 사용자 정보, 발전소 번호, 오늘 날짜)
        GenPowerDto genPowerDto = mainService.getGenPower(details.getUser(), pwrNo, today);
        // 5. 조회한 정보를 model에 담아 뷰에 전달
        model.addAttribute("genPowerDto", genPowerDto);
        // 6. dashboard/main 템플릿에서 #genpower 부분만 리턴(화면 전체가 아니라 특정 부분만 업데이트하기 위함)
        return "dashboard/main :: #genpower";
    }

    // 1. POST 요청 처리(URL은 /main/ivtgenstatus or /main/ivtgenstatus/)
    // 2. 매개변수 받음
    // pwrNo를 정수로 받음(값이 없으면 기본값 1)
    // today를 LocalDate 타입으로 받음(날짜 형식은 yyyy-MM-dd)
    @PostMapping(value = {"/main/ivtgenstatus", "/main/ivtgenstatus/"})
    // 리턴값을 템플릿 이름으로 해석하지 않고 DB에서 조회한 값으로 직접 변환
    @ResponseBody
    public List<IvtGenStatusDto> getIvtGenStatus(Model model,
                                                 @RequestParam(value = "pwrno", defaultValue = "1") Integer pwrNo,
                                                 @RequestParam(value = "today", defaultValue = "#{T(java.time.LocalDate).now()}") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate today) {

        // 3. 현재 로그인한 사용자의 정보를 가져옴(현재 로그인한 사용자 확인)
        WebUserDetails details = (WebUserDetails) SecurityContextHolder.getContext().getAuthentication().getDetails();
        // 4. 인버터 발전 상태 목록 조회(로그인한 사용자 정보, 발전소 번호, 오늘 날짜)
        List<IvtGenStatusDto> ivtGenStatusDtos = mainService.getIvtGenStatus(details.getUser(), pwrNo, today);
        // ??? 조죄한 정보를 model에 담아 뷰에 전달(컨트롤러가 템플릿을 해석하지 않기 때문에 용도를 모름...)
        model.addAttribute("ivtGenStatusDtos", ivtGenStatusDtos);
        // 5. ivtGenStatusDtos가 JSON 배열로 변환되어 뷰로 전달
        return ivtGenStatusDtos;
    }

    // 1. POST 요청 처리(URL은 /main/genchart or /main/genchart/)
    // 2. 매개변수 받음
    // pwrNo를 정수로 받음(값이 없으면 기본값 1)
    // btnSelGen을 정수로 받음(값이 없으면 기본값 1)
    // startDateGen을 LocalDate 타입으로 받음(날짜 형식은 yyyy-MM-dd)
    // endDateGen을 LocalDate 타입으로 받음(날짜 형식은 yyyy-MM-dd)
    @PostMapping(value = {"/main/genchart", "/main/genchart/"})
    // 리턴값을 템플릿 이름으로 해석하지 않고 DB에서 조회한 값으로 직접 변환
    @ResponseBody
    public GenChartDto getGenChart(Model model,
                                   @RequestParam(value = "pwrno", defaultValue = "1") Integer pwrNo,
                                   @RequestParam(value = "select", defaultValue = "1") Integer btnSelGen,
                                   @RequestParam(value = "start") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate startDateGen,
                                   @RequestParam(value = "end") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate endDateGen) {

        // 3. 현재 로그인한 사용자의 정보를 가져옴(현재 로그인한 사용자 확인)
        WebUserDetails details = (WebUserDetails) SecurityContextHolder.getContext().getAuthentication().getDetails();
        // ??? 조회한 정보를 model에 담아 뷰에 전달(컨트롤러가 템플릿을 해석하지 않기 때문에 용도를 모름...)
        model.addAttribute("select", btnSelGen);
        model.addAttribute("start", startDateGen);
        model.addAttribute("end", endDateGen);
        // 4. 발전소 발전 정보 차트 조회(로그인 사용자, 발전소 번호, 선택한 버튼, 시작 날짜, 종료 날짜)
        // 해당 값이 JSON 배열로 변환되어 뷰로 전달
        return mainService.getGenChartDto(details.getUser(), pwrNo, btnSelGen, startDateGen, endDateGen);
    }

    // 1. POST 요청 처리(URL은 /main/ivtgenchart or /main/ivtgenchart/)
    // 2. 매개변수 받음
    // pwrNo를 정수로 받음(값이 없으면 기본값 1)
    // btnSelIvt을 정수로 받음(값이 없으면 기본값 1)
    // startDateIvt을 LocalDate 타입으로 받음(날짜 형식은 yyyy-MM-dd)
    // endDateIvt을 LocalDate 타입으로 받음(날짜 형식은 yyyy-MM-dd)
    @PostMapping(value = {"/main/ivtgenchart", "/main/ivtgenchart/"})
    // 리턴값을 템플릿 이름으로 해석하지 않고  DB에서 조회한 값으로 직접 변환
    @ResponseBody
    public IvtGenChartDto getIvtGenChart(Model model,
                                         @RequestParam(value = "pwrno", defaultValue = "1") Integer pwrNo,
                                         @RequestParam(value = "select", defaultValue = "1") Integer btnSelIvt,
                                         @RequestParam(value = "start") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate startDateIvt,
                                         @RequestParam(value = "end") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate endDateIvt) {
        // 3. 현재 로그인한 사용자의 정보를 가져옴(현재 로그인한 사용자 확인)
        WebUserDetails details = (WebUserDetails) SecurityContextHolder.getContext().getAuthentication().getDetails();
        // ??? 조회한 정보를 model에 담아 뷰에 전달(컨트롤러가 템플릿을 해석하지 않기 때문에 용도를 모름...)
        model.addAttribute("select", btnSelIvt);
        model.addAttribute("start", startDateIvt);
        model.addAttribute("end", endDateIvt);
        // 4. 인버터 발전 정보 차트 조회(로그인 사용자, 발전소 번호, 선택한 버튼, 시작 날짜, 종료 날짜)
        // 해당 값이 JSON 배열로 변환되어 뷰로 전달
        return mainService.getIvtGenChartDto(details.getUser(), pwrNo, btnSelIvt, startDateIvt, endDateIvt);
    }

}
