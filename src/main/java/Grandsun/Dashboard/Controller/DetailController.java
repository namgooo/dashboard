package Grandsun.Dashboard.Controller;

import Grandsun.Dashboard.Config.User.WebUserDetails;
import Grandsun.Dashboard.Config.Util.CommonUtil;
import Grandsun.Dashboard.Dto.IvtRawCntDto;
import Grandsun.Dashboard.Dto.IvtRawDto;
import Grandsun.Dashboard.Dto.WeadayhisDto;
import Grandsun.Dashboard.Entity.IvtRaw;
import Grandsun.Dashboard.Service.DetailService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.apache.tomcat.util.file.ConfigurationSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.io.*;
import java.lang.reflect.Field;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

@Controller
@RequiredArgsConstructor
@PreAuthorize("isAuthenticated()")
@RequestMapping(value = "/dashboard")
public class DetailController extends BaseController {

    private final DetailService detailService;

    @GetMapping(value = {"/detail", "/detail/"})
    public String detail(Model model, HttpServletRequest request, HttpServletResponse response, HttpSession session,
                         @RequestParam(value = "today", defaultValue = "#{T(java.time.LocalDate).now()}") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate today,
                         @RequestParam(value = "startDate", defaultValue = "#{T(java.time.LocalDate).now()}") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate startDate,
                         @RequestParam(value = "endDate", defaultValue = "#{T(java.time.LocalDate).now()}") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate endDate,
                         @RequestParam(value = "btnSel", defaultValue = "1") Integer btnSel) {
        WebUserDetails details = (WebUserDetails) SecurityContextHolder.getContext().getAuthentication().getDetails();
        setBasic(model, request, response, session, details);
        LocalDate now = CommonUtil.getToday();
        System.out.println("IVT DETAIL TODAY : " + now);

        model.addAttribute("today", now);
        model.addAttribute("btnSel", btnSel);
        model.addAttribute("startDate", now);
        model.addAttribute("endDate", now);

        // 인버터 개수 상관없이 시간단위로 검색하도록 결정
//        int nCurrentHour = details.getUser().getIvtCount(0) > 5 ? 21 : -1;
        int nCurrentHour = -1;
        model.addAttribute("currentDate", now);
        model.addAttribute("currentHour", nCurrentHour);
        model.addAttribute("weadayhisDto", new WeadayhisDto());

        return "dashboard/detail";
    }

    @PostMapping(value = {"/detail/ivtrawdetail", "/detail/ivtrawdetail/"})
    @ResponseBody
    public IvtRawCntDto getIvtRawDetail(Model model,
                                           @RequestParam(value = "pwrno", defaultValue = "1") Integer pwrNo,
                                           @RequestParam(value = "select", defaultValue = "1") Integer btnSel,
                                           @RequestParam(value = "start") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate startDate,
                                           @RequestParam(value = "end") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate endDate) {
        WebUserDetails details = (WebUserDetails) SecurityContextHolder.getContext().getAuthentication().getDetails();
        // check 로직이랑 실제 load 하는 부분 합치기. TABLE 가져오는 부분을 두번 타고 있음.
        // 자바 스크립트에서 refresh 되었을 때 IVT 국번으로 개수 세어서 요청 시에 time 을 -1 로 할지 시간으로 요청할지 결정하는 부분 기능 제작.
        System.out.println("IVT DETAIL REFRESH DATE : " + endDate);
        System.out.println("IVT DETAIL REFRESH START : " + LocalDateTime.now());
        // -1 일 경우 check 필요없을듯



        // endDate 가 이전 데이터이면 하루치 데이터가 다 있을것으로 가정하고 바로 데이터 가져오는 것부터 검색하도록..(처음 검색 속도 느림 방지)
        // getIvtRawDtos <- 여기 함수 내에 아래 구문 생각해서 구현
        // - 시작일과 종료일이 같을때
        // - 종료일이 오늘 날짜와 같을때
        // - 종료일이 오늘 이전일때
        // - append 고려해서 작성.. check 나 limit 를 타지 않고 바로 리턴할 수 있는 상황은 검색 후 그냥 리턴하는 함수를 하나 만들자(daycheck... 함수 수정해서 만들기)
        // - 하루치 데이터를 검색해서 서버에서 가공.. hour 이 -1 이거나 hour 가 일치하는 시간이 있는 경우 해당 값들을 반환
        // - hour 이 -1 이 아니거나 일치하는 시간이 없을 경우 가장 최신의 시간의 값을 추출해서 반환

        // endDate 가 오늘일 경우 현재 시간을 파라미터로 넣으면 더 빠르게 가능할듯.
        // 생각해보고 수정하자 !!!!!
        int count = details.getUser().getIvtCount(pwrNo);
        LocalDate today = LocalDate.now();
        int hour = count > 5 ? (endDate.isEqual(today) ? LocalTime.now().getHour() : 19) : -1;

//        if (startDate.isEqual(endDate) && hour < 0) {
//            List<IvtRawDto> ivtRaws = detailService.getIvtRawDtos(details.getUser(), pwrNo, startDate, endDate, endDate, hour);
//            if (!ivtRaws.isEmpty()) return new IvtRawCntDto(count, ivtRaws);
//        }
//
//        if (startDate.isEqual(endDate)) {
//            return new IvtRawCntDto(count, detailService.getDayIvtRawDtos(details.getUser(), pwrNo, 1, endDate, hour));
//        }

        List<IvtRawDto> ivtRaws = detailService.getIvtRawDtos(details.getUser(), pwrNo, startDate, endDate, endDate, hour);
        if (!ivtRaws.isEmpty() || (startDate.isEqual(endDate) && hour < 0))
            return new IvtRawCntDto(count, ivtRaws);

        ivtRaws = detailService.getDayIvtRawDtos(details.getUser(), pwrNo, 1, endDate, hour);
        if (!ivtRaws.isEmpty() || startDate.isEqual(endDate))
            return new IvtRawCntDto(count, ivtRaws);


//        if ( endDate.isBefore(today) || (endDate.isEqual(today) && (hour == -1 || nowHour == hour)) ) {
//            ivtRaws = detailService.getIvtRawDtos(details.getUser(), pwrNo, startDate, endDate, endDate, hour);
////            if (!ivtRaws.isEmpty())
////                return new IvtRawCntDto(count, ivtRaws);
//        }
//        else {
//            ivtRaws = detailService.getDayIvtRawDtos(details.getUser(), pwrNo, 1, endDate, hour);
////            if (!ivtRaws.isEmpty())
////                return new IvtRawCntDto(count, ivtRaws);
//        }
//
//        if (!ivtRaws.isEmpty() || startDate.isEqual(endDate))
//            return new IvtRawCntDto(count, ivtRaws);

//        return new IvtRawCntDto(count, detailService.getPeriodCheckIvtRawDtos(details.getUser(), pwrNo, 1, startDate, endDate, endDate, hour));
        return new IvtRawCntDto(count, detailService.getPeriodIvtRawDtos(details.getUser(), pwrNo, 1, startDate, endDate, endDate, hour));


//        List<IvtRawDto> ivtRawDtos = new ArrayList<>();

//        if (details.getUser().getIvtCount(pwrNo) > 5) {
//            // 시간 단위로 검색
////            LocalDate nowDate = CommonUtil.getToday();
//            if (startDate.isEqual(endDate)) {
//                // endDate 가 오늘 날짜면 현재 시간으로 검색
//                List<IvtRaw> ivtRaws = detailService.getIvtRawCheck(details.getUser(), pwrNo, 1, endDate, -1);
//                if (ivtRaws.isEmpty())
//                    return ivtRawDtos;
//
//                int hour = CommonUtil.getDateElement(3, ivtRaws.get(0).getEvtdatme());
//                return detailService.getIvtRawDtos(details.getUser(), pwrNo, endDate, hour);
//            }
//
//            List<IvtRaw> ivtRaws = detailService.getIvtRawPeriodCheck(details.getUser(), pwrNo, 1, startDate, endDate);
//            if (ivtRaws.isEmpty())
//                return ivtRawDtos;
//
//            LocalDate currentDate = CommonUtil.getDate(ivtRaws.get(0).getEvtdatme());
//            int hour = CommonUtil.getDateElement(3, ivtRaws.get(0).getEvtdatme());
//            ivtRawDtos = detailService.getIvtRawDtos(details.getUser(), pwrNo, currentDate, hour);
//        }
//        else {
//            // 날짜 단위로 검색
//            // 시작일과 종료일이 같으면 그 날짜로 바로 반환
//            if (startDate.isEqual(endDate))
//                return detailService.getIvtRawDtos(details.getUser(), pwrNo, endDate, -1);
//
////            ivtRawDtos = detailService.getIvtRawDtos(details.getUser(), pwrNo, endDate, -1);
////            if (!ivtRawDtos.isEmpty())
////                return ivtRawDtos;
//
//            List<IvtRaw> ivtRaws = detailService.getIvtRawPeriodCheck(details.getUser(), pwrNo, 1, startDate, endDate);
//            if (ivtRaws.isEmpty())
//                return ivtRawDtos;
//
//            LocalDate currentDate = CommonUtil.getDate(ivtRaws.get(0).getEvtdatme());
//            ivtRawDtos = detailService.getIvtRawDtos(details.getUser(), pwrNo, currentDate, -1);
//        }

//        return ivtRawDtos;
//
////        int nCurrentHour = ivtCount > 5 ? 21 : -1;
//
//        // btn, today, hour 사용.. hour 을 제일 최근 시간으로 요청해야 함
//        // 버튼 선택 시에 초기에 받아와야 할 데이터 요청
//        // ivt 개수가 20개가 넘어갈 경우 시간 사용.. dv_pwr_indexes 에서 검색해서 10개 20개 30개 짜리 아이디로 로그인해서 시간 확인해볼 것.
//        // ivtRawDtos 의 데이터 개수가 1000개가 안될 경우 시간을 줄여가면서 추가 검색 후 데이터를 추가해서 반환(1000개 이상되면)
//        // startDate 를 넘어가지 않도록 해야 함.. append 도 마찬가지
//        // 일단 초기 데이터 받아오는 부분부터 먼저 작성해서 적용한 후 추가 데이터 함수 작성할 것.
//        // 시간은 21시부터 04시까지로 제한.
////        LocalDate now = LocalDate.now();
//
////        int currentHour = -1;
////        int currentHour = getIvtRawDtoHourCheck(details, pwrNo, endDate, 1);
//        // 인버터 개수가 10개를 초과할 경우 한번에 많은 데이터를 담을수 없음.
//        // - 일단위로 검색하지 않고 시간 단위로 검색하도록 함.
////        if (detailService.getIvtCount(details.getUser().getUntid(), details.getUser().getCstid(), details.getUser().getPwrInfo(pwrNo).getPwrid()) > 10) {
////            currentHour = getIvtRawDtoHourCheck(details, pwrNo, endDate, 1);
//////            nCurrentHour = 21;
////        }
//
//        System.out.println("IVT DETAIL REFRESH DATE : " + endDate);
//
//        model.addAttribute("select", btnSel);
//        model.addAttribute("start", startDate);
//        model.addAttribute("end", endDate);
//
//        // end 가 오늘 날짜이면 현재 시간을 파라미터로 넣어서 바로 검색
//        //
//
//        // start 와 end 가 같을때
//        // - current 날짜를 앞으로 넘겨가면서 검색할 필요 없음
//        // start 와 end 가 둘다 오늘 날짜일 경우
//        // - 현재 시간을 파라미터로 넣어서 검색
//        // start 와 end 가 둘다 오늘 날짜가 아닐 경우
//        // - 체크로직 태워서 가장 최신 시간 가져와서 데이터 검색
//
//        // start 와 end 가 다를때
//        // - current 날짜를 start 가 될때까지 앞으로 넘겨가면서 데이터가 나올때까지 검색
//        // end 가 오늘 날짜일 경우
//        // - 현재 시간을 파라미터로 넣어서 검색
//        // - 데이터가 있으면 반환.. 개수가 13개 미만일 경우 1시
//        // - 오늘 현재시간 데이터가 없을 경우 날짜의 데이터가 있는지 앞으로 넘어가면서 체크쿼리로 검색(반복문 실행)
//        //
//        // end 가 오늘 날짜가 아닐 경우
//        // - 해당 날짜의 20부터 검색
//        // -
//        //
//
//        // 여기는 Append 에서 필요할 것으로 예상됨(앞으로 넘어가는게 아니고 뒤로 넘어갈때)
//        // 3~10 까지 5시
//        // 11~2 까지 6시
//        // 종료시간은 20시로
//        // 월을 추출해서 2보다 크고 11보다 작으면 5부터 시작 아니면 6부터 시작
//        // endDate 가 오늘날짜랑 같으면 체크없이 현재 시간을 파라미터로 넣어서 바로 검색하도록
//        // endDate 가 오늘날짜랑 같지 않으면 체크 필요
//        //
//
//
//        // 날짜로 테이블명을 지정했는데.. 검색해야 되는 테이블이 존재하지 않을 경우.. LOG TABLE 쿼리 만든거 사용하도록 만들자 !!
//        // select 에 따라서 가져오는 데이터가 다름.
//        //
//
//        // end 가 오늘 날짜이면 현재 시간을 파라미터로 넣어서 바로 검색.. 불필요한 쿼리 실행 방지
//        int ivtCount = details.getUser().getIvtCount(pwrNo);
//        LocalDate nowDate = CommonUtil.getToday();
//        if (nowDate.isEqual(endDate)) {
//            LocalTime nowTime = CommonUtil.getTime();
//            List<IvtRawDto> ivtRawDto = detailService.getIvtRawDtos(details.getUser(), pwrNo, endDate, ivtCount > 5 ? nowTime.getHour() : -1);
//            if (!ivtRawDto.isEmpty() || nowDate.isEqual(startDate))
//                return ivtRawDto;
//        }
//
//        List<IvtRawDto> ivtRawDtos = new ArrayList<>();
//        LocalDate currentDate = endDate; // LocalDate.parse(endDate.toString());
//
//        // count 가 5보다 크면 시간을 설정하고 5보다 작거나 같으면 시간을 -1 로 해서 시간 검색이 되지 않도록 한다 !!!!!!!!!!
//        // 데이터가 비어있는 구간이 있을 경우 검색을 어떻게 하는 것이 효과적일까..?
//        // hourcheck 에서 가장 최근 날짜와 시간을 받아와서 그 부분을 검색하도록 하는게 나을려나?
//        // 체크없이 제일 최근꺼를 검색해서 데이터가 없을 경우 해당하는 날짜의 전체 데이터를 검색 후 가장 최근의 날짜와 시간을 받아서 데이터를 가져오도록 하는게 제일 나을듯?
//
//        int currentHour = -1;
//        // curr 가 start 보다 과거가 아닐때
//        while (!currentDate.isBefore(startDate)) {
//            currentHour = detailService.getIvtRawHourCheck(details.getUser(), pwrNo, 1, currentDate);
//            if (currentHour > -1)
//                break;
//
//            if (currentHour < -1) {
//                // 테이블이 없으면 이전달 마지막 날로 currentDate 를 설정
//                // 이전달 마지막날이 startDate 보다 작으면 startDate 로 현재 날짜를 설정해야 함
//                LocalDate newDate = currentDate.minusMonths(1);
//                newDate = newDate.withDayOfMonth(newDate.lengthOfMonth());
//                // newDate 보다 startDate 가 작지 않을때
//                if (!newDate.isBefore(startDate))
//                    currentDate = newDate;
//                else
//                    currentDate = startDate;
//            }
//
//            currentDate = currentDate.minusDays(1);
//
//
//
////            if (currentHour == -2) { // SQLERROR(TABLE 이 존재하지 않을 경우)
////                currentDate = currentDate.minusMonths(1);
////                currentDate = currentDate.withDayOfMonth(currentDate.lengthOfMonth());
////                continue;
////            }
//
////            currentDate = currentDate.minusDays(1);
//        }
//
//        if (currentHour > -1) {
//            while (ivtRawDtos.size() < 20) {
//                List<IvtRawDto> ivtRawDto = detailService.getIvtRawDtos(details.getUser(), pwrNo, currentDate, currentHour);
//                ivtRawDtos.addAll(ivtRawDto);
//                if (currentHour <= 5)
//                    break;
////
//                currentHour--;
//            }
//        }
//
//
////        if (currentHour <= 0) {
////            ivtRawDtos = getIvtRawDtos(details, pwrNo, endDate, currentHour);
////        }
////        else {
////            while (ivtRawDtos.size() < 20) {
////                List<IvtRawDto> ivtRawDto = getIvtRawDtos(details, pwrNo, endDate, currentHour);
////                ivtRawDtos.addAll(ivtRawDto);
////                if (currentHour <= 4)
////                    break;
//////
////                currentHour--;
////            }
////        }
//
//        model.addAttribute("date", currentDate);
//        model.addAttribute("hour", currentHour);
//        model.addAttribute("ivtRawDtos", ivtRawDtos);
////        System.out.println("ivtRawDtos : " + ivtRawDtos);
//        return ivtRawDtos;
    }

    @PostMapping(value = {"/detail/ivtrawappend", "/detail/ivtrawappend/"})
    @ResponseBody
    public IvtRawCntDto getIvtRawAppend(Model model,
                                           @RequestParam(value = "pwrno", defaultValue = "1") Integer pwrNo,
                                           @RequestParam(value = "select", defaultValue = "1") Integer btnSel,
                                           @RequestParam(value = "start") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate startDate,
                                           @RequestParam(value = "end") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate endDate,
                                           @RequestParam(value = "date") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate currentDate,
                                           @RequestParam(value = "hour", defaultValue = "-1") Integer currentHour,
                                           @RequestParam(value = "direction", defaultValue = "1") Integer direction) {
        WebUserDetails details = (WebUserDetails) SecurityContextHolder.getContext().getAuthentication().getDetails();
        // btn, currentDate, currentHour 사용해서 추가할 데이터를 받아서 반환
        System.out.println("IVT DETAIL APPEND DATE : " + currentDate);
        System.out.println("IVT DETAIL APPEND HOUR : " + currentHour);
        System.out.println("IVT DETAIL APPEND START : " + LocalDateTime.now());

        // append 시에도 refresh 랑 똑같이 해도 될려나..?
        // date 가 start 와 같으면 당일 데이터 검색으로 반환
        // 다를 경우 period 로 해서 반환 ?

        // 이전 데이터가 없어서 인버터 개수가 맞지 않을 경우 시간 단위로 검색하도록 수정.. 시간 임의 설정 시 오동작 가능성 있어서 삭제.
//        if (currentHour < 0 && details.getUser().getIvtCount(pwrNo) > 5)
//            currentHour = direction == 1 ? 19 : 5;

//        if (details.getUser().getIvtCount(pwrNo) > 5) {
//            switch (direction) {
//                case 1:
////                    currentHour -= 1;
//                    if (currentHour < 5) {
//                        currentDate = currentDate.minusDays(1);
//                        currentHour = 19;
//                    }
//                    break;
//                case 2:
////                    currentHour += 1;
//                    if (currentHour > 19) {
//                        currentDate = currentDate.plusDays(1);
//                        currentHour = 5;
//                    }
//                    break;
//                default:
//                    break;
//            }
//        }
//        else {
//            switch (direction) {
//                case 1:
//                    if (currentHour < 19)
//                        currentDate = currentDate.minusDays(1);
//                    break;
//                case 2:
//                    if (currentHour > 5)
//                        currentDate = currentDate.plusDays(1);
//                    break;
//                default:
//                    break;
//            }
//            currentHour = -1;
//        }

        // 시간단위까지 요청으로 무조건 오도록 함
        // hour 가 5 or 19 일 경우 처리에 대해서 생각해볼 것
        // ivtCount 가 5 보다 크면
        // 시간 요청이 있을 경우 현재 시간에서 direction 에 따라 시간을 변경해 준다.
        // direction = 1 / hour = 5 일 경우 날짜를 앞으로 이동하고 시간을 19로 변경
        // direction = 2 / hour = 19 일 경우
        int count = details.getUser().getIvtCount(pwrNo);

        List<IvtRawDto> ivtRaws = detailService.getIvtRawDtos(details.getUser(), pwrNo, startDate, endDate, currentDate, currentHour);
        if (!ivtRaws.isEmpty()) {
            return new IvtRawCntDto(count, ivtRaws);
        }

//        if ((direction == 1 && startDate.isEqual(currentDate)) || (direction == 2 && endDate.isEqual(currentDate))) {
//            ivtRaws = detailService.getDayCheckIvtRawDtos(details.getUser(), pwrNo, direction, currentDate, currentHour);
//            if (!ivtRaws.isEmpty())
//                return ivtRaws;
//        }

        // 요청한 날짜와 시간에 데이터가 없을 경우 그 시간부터 시작해서 가장 근처의 시간의 데이터를 찾아서 반환
        return new IvtRawCntDto(count, detailService.getPeriodIvtRawDtos(details.getUser(), pwrNo, direction, startDate, endDate, currentDate, currentHour));


//        // 날짜가 넘어갔을 때에 시간을 빠르게 찾기 위해..
//        if (direction == 1 && currentHour < 5 && currentHour > 0) { // 앞으로 넘어가는 방향에 데이터가 없을 시간대
////        if (currentHour < 5 || currentHour > 20) {
//            ivtRaws = detailService.getDayCheckIvtRawDtos(details.getUser(), pwrNo, direction, currentDate.minusDays(1), currentHour);
//
//        } else if (direction == 2 && currentHour > 19) { // 뒤로 넘어가는 방향에 데이터가 없을 시간대
//            ivtRaws = detailService.getDayCheckIvtRawDtos(details.getUser(), pwrNo, direction, currentDate.plusDays(1), currentHour);
//        }
//        else { // 데이터가 있을 시간대
//            ivtRaws = detailService.getIvtRawDtos(details.getUser(), pwrNo, currentDate, currentHour);
//        }
//
//        if (!ivtRaws.isEmpty()) {
//            System.out.println("IVT DETAIL APPEND RAW : " + direction + " / " + ivtRaws.get(0).getEvtdatme());
//            return ivtRaws;
//        }
//
//        // 요청한 날짜와 시간에 데이터가 없을 경우 그 시간부터 시작해서 가장 근처의 시간의 데이터를 찾아서 반환
//        return detailService.getPeriodCheckIvtRawDtos(details.getUser(), pwrNo, direction, startDate, endDate, currentHour);






//        else if (direction == 2 && currentHour > 6) {
//
//        }
        // refresh , append 둘다 startDate, endDate 를 파라미터로 넘겨서 기준일을 넘어가지 않도록 해야함
        // currentDate, currentHour 도 같이 넘겨야 함.
        // 날짜가 넘어가야 하는 경우 자바에서 데이터 유무를 체크하는 것이 더 빠름
        // 자바스크립트로 넘기는 로직을 일단 적용해두고 수정사항 다 수정한 후에 추후 수정할것.
        // 자바스크립트로 넘기는 로직도 start, end 까지 갔을때 이상없이 동작하는지 확인 필요.
//        System.out.println("START TIME : " + LocalTime.now());
//        List<IvtRawDto> ivtRawDtos = new ArrayList<>();
//        if (currentHour <= 0) {
//            ivtRawDtos = getIvtRawDtos(details, currentDate, currentHour);
//        }
//        else {
//            Integer hour = getIvtRawDtoHourCheck(details, currentDate, direction);
////            if (direction == 1) {
////                if (hour > currentHour) {
////                    currentDate = currentDate.minusDays(1);
////                    currentHour = getIvtRawDtoHourCheck(details, currentDate, direction);
////                }
////            }
////            else {
////                if (hour < currentHour) {
////                    currentDate = currentDate.plusDays(1);
////                    currentHour = getIvtRawDtoHourCheck(details, currentDate, direction);
////                }
////            }
//
////            while (ivtRawDtos.size() < 20) {
//            while (true) {
//                List<IvtRawDto> ivtRawDto = getIvtRawDtos(details, currentDate, currentHour);
//                ivtRawDtos.addAll(ivtRawDto);
//                if (ivtRawDtos.size() > 20)
//                    break;
//
//                if (direction == 1) {
//                    if (hour > currentHour) {
//                        currentDate = currentDate.minusDays(1);
//                        currentHour = getIvtRawDtoHourCheck(details, currentDate, direction);
//                    }
//                    else
//                        currentHour--;
//                }
//                else {
//                    if (hour < currentHour) {
//                        currentDate = currentDate.plusDays(1);
//                        currentHour = getIvtRawDtoHourCheck(details, currentDate, direction);
//                    }
//                    else
//                        currentHour++;
//                }
//            }
//        }
//
//        System.out.println("END TIME : " + LocalTime.now());
        // direction 과 currenthour 을 확인해서 시간값 받아오도록
        // 4 or 21 로 오면 시간값을 구해서 다음으로 넘기도록
        // 데이터가 없으면




//        System.out.println("START TIME : " + LocalTime.now());
//        List<IvtRawDto> ivtRawDtos = new ArrayList<>();
//        if (currentHour != -1 && (currentHour < 6 || currentHour > 19)) {
//            // 1년 내내 데이터가 있을 구간에는 체크를 하지 않고 바로 데이터를 가져오도록 한다.
//            // 06 ~ 19 : 겨울에도 데이터가 있는 구간.
//            List<IvtRaw> ivtRaws = detailService.getIvtRawCheck(details.getUser(), pwrNo, direction, currentDate, currentHour);
//            if (ivtRaws == null) {
//                System.out.println("detail append - search table no exist");
//                return null;
//            }
//
//            if (ivtRaws.isEmpty())
//                return ivtRawDtos;
//        }
//
////        List<IvtRawDto> ivtRawDtos = new ArrayList<>();
////        if (currentHour <= 0) {
////            ivtRawDtos = getIvtRawDtos(details, pwrNo, currentDate, currentHour);
////        }
////        else {
////            while (ivtRawDtos.size() < 20) {
////                List<IvtRawDto> ivtRawDto = getIvtRawDtos(details, pwrNo, currentDate, currentHour);
////                ivtRawDtos.addAll(ivtRawDto);
////                if (currentHour <= 4)
////                    break;
//////
////                currentHour--;
////            }
////        }
//
//        ivtRawDtos = detailService.getIvtRawDtos(details.getUser(), pwrNo, currentDate, currentHour);
//        System.out.println("END TIME : " + LocalTime.now());
//
//        model.addAttribute("date", currentDate);
//        model.addAttribute("hour", currentHour);
//        model.addAttribute("ivtRawDtos", ivtRawDtos);
////        System.out.println("ivtRawDtos : " + ivtRawDtos);
//        return ivtRawDtos;
    }

    // 압축이 필요할때 사용(코드 테스트 및 디버깅 한 후에 진행해야 함)
    public void makeZip(String filePath, String fileName) throws Exception {
        File zipFile = new File(filePath, "report.zip");
        byte [] buf = new byte[4096];
        try {
            ZipOutputStream out = new ZipOutputStream(new FileOutputStream(zipFile));
            File file = new File(filePath, fileName);
            FileInputStream in = new FileInputStream(file);
            ZipEntry entry = new ZipEntry(file.getName());
            out.putNextEntry(entry);
            int len = 0;
            while ((len = in.read(buf)) > 0) {
                out.write(buf, 0, len);
            }

            out.closeEntry();
        } catch (Exception e) {
            throw new Exception(e);
        }
    }

    @PostMapping(value = {"/detail/ivtrawreport", "/detail/ivtrawreport/"})
    public ResponseEntity<Resource> getIvtRawReport(Model model,
                                                    @RequestParam(value = "pwrno", defaultValue = "1") Integer pwrNo,
                                                    @RequestParam(value = "start") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate startDate,
                                                    @RequestParam(value = "end") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate endDate) throws IOException {
        WebUserDetails details = (WebUserDetails) SecurityContextHolder.getContext().getAuthentication().getDetails();
        String userId = details.getUsername();
        String date = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
        String fileName = "dashboardreport_" + date + ".csv";

        String strPath = (CommonUtil.published ? "/root/server/download/" : "download/") + fileName;

        // [ WINDOWS ]
//        String strPath = "download/" + fileName;
        // [ LINUX ]
//        String strPath = "/root/server/download/" + fileName;

        detailService.convertCSV(strPath, details.getUser().getUntid(), details.getUser().getCstid(), details.getUser().getPwrid(pwrNo), "", startDate, endDate);
        Path filePath = Paths.get(strPath);
        InputStreamResource resource = new InputStreamResource(new FileInputStream(filePath.toString()));
        
        System.out.println("BEFORE CREATE REPORT : " + fileName);
        ResponseEntity<Resource> result =  ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .cacheControl(CacheControl.noCache())
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + fileName)
                .body(resource);

        System.out.println("AFTER CREATE REPORT : " + fileName);
        return result;
    }
    // 자바에서 파일을 생성하는 것은 불가능함
    // - 십만단위만 가도 데이터베이스가 뻗어버림
    // python 을 사용하여 csv 파일 생성 프로그램 별도 제작
    // runtime 을 사용해서 프로세스를 비동기로 실행하여 서버에 부하가 가지 않도록 한다.
    // runtime 사용시 넘겨줘야 할 파라미터 설정
    // - DB connection 정보를 플래그로 값을 넘겨서 파이썬에서 정해진 플래그에 따른 내용으로 연결
    // - 프로시저 호출도 플래그로 사용
    // - 파라미터는 모두 넘겨줘야 함
    // - db 상의 프로시저에 union all 을 하여서 한번에 데이터를 받아올 수 있을지 테스트 필요
    // - 한번에 못 받아올 경우 테이블 하나씩 읽어서 csv 파일에 추가로 쓰도록 해야함.
    // - Report 프로시저에 시작일자와 끝일자 파라미터에 시간단위 붙여줘야 함(00:00:01 ~ 23:59:59)
//    @GetMapping(value = {"/detail/ivtrawreport", "/detail/ivtrawreport/"})
//    @ResponseBody
//    public String getIvtRawReport(Model model, @RequestParam(value = "btnSel", defaultValue = "1") Integer btnSel,
//                                                    @RequestParam(value = "startDate") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate startDate,
//                                                    @RequestParam(value = "endDate") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate endDate) throws IOException {
//        WebUserDetails details = (WebUserDetails) SecurityContextHolder.getContext().getAuthentication().getDetails();
////        URL url = getClass().getClassLoader().getResource("report");
////        Path path = new File(url.getPath()).toPath();
//        String userId = details.getUsername();
//        String strUrl = "/report/dashboardreport.csv";
//
//        Resource resource = resourceLoader.getResource("classpath:/static");
//        String strPath = "src/main/resources/static/report/dashboardreport.csv";
//        detailService.convertCSV(strPath, details.getUser().getUntid(), details.getUser().getCstid(), "", "", startDate, endDate);
////        UrlResource resource;
////        try {
////            resource = new UrlResource("file:" + strPath);
////        } catch (MalformedURLException e) {
////            throw new RuntimeException(e);
////        }
////
////        return ResponseEntity.ok().body(resource);
//        // URL 1234
//        // 로 생성될 파일 경로를 반환해야 함.
//        return strUrl;
//    }
}
