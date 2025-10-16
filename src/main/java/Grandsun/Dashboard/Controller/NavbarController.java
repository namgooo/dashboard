package Grandsun.Dashboard.Controller;

import Grandsun.Dashboard.Config.User.WebUserDetails;
import Grandsun.Dashboard.Config.Util.CommonUtil;
import Grandsun.Dashboard.Dto.WeadayhisDto;
import Grandsun.Dashboard.Service.NavbarService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.InputStreamResource;
import org.springframework.core.io.Resource;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequiredArgsConstructor
@PreAuthorize("isAuthenticated()")
public class NavbarController extends BaseController {

    private final NavbarService navbarService;

    @PostMapping(value = {"/dashboard/nav/weadayhis", "/dashboard/nav/weadayhis/"})
    public String getWeadayhis(Model model,
                               @RequestParam(value = "pwrno", defaultValue = "1") Integer pwrNo)
            throws RuntimeException {
        if (SecurityContextHolder.getContext().getAuthentication() == null)
            return null;

        WebUserDetails details = (WebUserDetails) SecurityContextHolder.getContext().getAuthentication().getDetails();
        LocalDate today = CommonUtil.getToday();
        System.out.println("WEADAYHIS TODAY : " + today);
        WeadayhisDto weadayhisDto = navbarService.getWeadayhis(details.getUser(), pwrNo, today);
        model.addAttribute("weadayhisDto", weadayhisDto);
        System.out.println("weadayhisDto : " + weadayhisDto);
        return "dashboard/navbar :: #weadayhis";
    }

    // 발전소 보고서 출력
    @PostMapping(value = {"/dashboard/nav/report", "/dashboard/nav/report/"})
    public ResponseEntity<Resource> getReport(Model model,
                                              // pwrNo - 발전소id
                                              @RequestParam(value = "pwrno", defaultValue = "0") Integer pwrNo,
                                                // unitType - 데이터 추출 타입(발전소, 인버터)
//                                              @RequestParam(value = "unitType", defaultValue = "0") Integer unitType,
                                                // ivtNos - 인버터id(배열)
//                                              @RequestParam(value = "ivtNos") List<String> ivtNos,
                                              // startDate - 시작일
                                              @RequestParam(value = "reportStart") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate startDate,
                                              // endDate - 종료일
                                              @RequestParam(value = "reportEnd") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate endDate,
                                              // dataType - 데이터 타입
                                              @RequestParam(value = "dataType", defaultValue = "raw") String dataType
    ) throws IOException {
        // 로그인 사용자 정보(객체)
        WebUserDetails details = (WebUserDetails) SecurityContextHolder.getContext().getAuthentication().getDetails();
        // 로그인 사용자 이름
        String userId = details.getUsername();
        // 오늘 날짜 기준으로 데이터 가공(yyyyMMddHHmmss)
        String date = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
        // 출력된 파일명
        String fileName = "dashboardreport_" + dataType + "_" + date + ".csv";
        // 저장될 경로(윈도우 환경은 false로 지정했기 때문에 download/ 위치에 저장됨)
        String strPath = (CommonUtil.published ? "/root/server/download/" : "download/") + fileName;

        // [ WINDOWS ]
//        String strPath = "download/" + fileName;
        // [ LINUX ]
//        String strPath = "/root/server/download/" + fileName;

        // 기존 csv 추출하는 프로그램 수정(아예 모두 수용 가능한 프로그램을 따로 만들도록 하는게 나을듯)
        // - 모든 파라미터를 프로그램으로 넘겨주고 프로그램에서 어떤 procedure 를 사용해서 추출할지 결정하도록 하자 !!!!!
        // - 일단 인버터 리스트는 생각하지 말고 발전소 리스트만 생각해서 만들자(발전소로 데이터 가져와서 ivtid 는 비교해서 더하거나 빼면 됨)
        // - pwrid 는 integer 로 받도록 함(radio 버튼으로 변경해서 하나의 값만 받도록)
        // - 추후 ivtid 를 list 로 받도록 수정
        // - unitType 에 따라서 ivtid 를 볼지 pwrid 를 볼지 결정해야 함
        // - pwrid list 와 ivtid list 를 같이 넘길지
        // - 아니면 선택된 값에 따라 하나의 리스트만 넘겨서 첫번째 id 의 값을 확인해서 pwr 인지 ivt 인지 보고 분기하도록 할지 생각해볼 것
        // - dataType 에 따라서 어느 테이블에서 추출해서 어떻게 가공해서 엑셀파일을 생성할지 결정됨
        // - raw : loghis 테이블 사용(기존 ivt raw report 사용)
        // - hour : hourhis 테이블 사용(yyyy-mm-dd hh:00 으로 해서 추출 procedure 는 day 참고)
        // - day : dayhis 테이블 사용(yyyy-mm-dd 으로 해서 추출 procedure 는 period 참고)
        // - month : dayhis 테이블 사용(yyyy-mm 으로 해서 추출 procedure 는 accm 참고)

        List<String> ivtIds = new ArrayList<>();
//        for (String ivtNo : ivtNos) {
//            ivtIds.add(details.getUser().getPwrInfo(pwrNo).getIvtInfo(ivtNo).getIvtid());
//        }

        LocalDate confdate = details.getUser().getPwrInfo(pwrNo).getConfdate();
        if (startDate.isBefore(confdate))
            startDate = confdate;

        // 리포트 생성 서비스 호출(저장될 경로, 로그인한 사용자, 로그인한 사용자의 발전소 번호, 인터버id, 시작일, 종료일, 데이터 타입)
        navbarService.createReport(strPath, details.getUser(), details.getUser().getPwrid(pwrNo), ivtIds, startDate, endDate, dataType);
//        detailService.convertCSV(strPath, details.getUser().getUntid(), details.getUser().getCstid(), details.getUser().getPwrid(pwrNo), "", startDate, endDate);
//        Path filePath = Paths.get(strPath);
        File file = new File(strPath);
        if (!file.exists()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body(null);
        }

        InputStreamResource resource = new InputStreamResource(new FileInputStream(file.toString()));
        System.out.println("BEFORE CREATE REPORT : " + fileName);
        ResponseEntity<Resource> result =  ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .cacheControl(CacheControl.noCache())
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + fileName)
                .body(resource);

        System.out.println("AFTER CREATE REPORT : " + fileName);
        return result;
    }

//    public WeadayhisDto getWeadayhisDto(WebUserDetails details, Integer pwrNo, LocalDate today) {
//        LocalTime hour = CommonUtil.getTime();
//        return navbarService.getWeadayhis(details.getUser().getPwrInfo(pwrNo).getGridX(), details.getUser().getPwrInfo(pwrNo).getGridY(), today, hour);
//    }

//    _______________________________________________________________________________________________________________________________________
    
}
