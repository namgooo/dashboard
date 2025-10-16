package Grandsun.Dashboard.Controller.api;

import Grandsun.Dashboard.Dto.BoardGenChartDto;
import Grandsun.Dashboard.Dto.BoardGenDto;
import Grandsun.Dashboard.Dto.BoardSecureGenDto;
import Grandsun.Dashboard.Dto.GenChartDto;
import Grandsun.Dashboard.Service.BoardService;
import Grandsun.Dashboard.Service.MainService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.*;


@RestController
@RequiredArgsConstructor
@RequestMapping(value = "/api/board")
public class BoardController {

    private final BoardService boardService;
    private final MainService mainService;

//    private static final String HashKey = "QG@DHB!##VCV$%";

//    @GetMapping("/login")
//    public ResponseEntity login() {
//        System.out.println("API LOGIN");
//
//        byte[][] key = AESCryptor.GetHashKeys(HashKey);
////        byte[] keyBytes = Decoders.BASE64.decode(HashKey);
////        Key key = Keys.hmacShaKeyFor(keyBytes);
//        System.out.println("1 : " + Arrays.toString(key[0]));
//        System.out.println("2 : " + Arrays.toString(key[1]));
//        return new ResponseEntity("Login", HttpStatus.OK);
//    }

//    @PreAuthorize("isAuthenticated()")
//    @GetMapping("/dashboard/success")
//    public ResponseEntity success() {
//        System.out.println("API 로그인 성공");
//        return new ResponseEntity("hello", HttpStatus.OK);
//    }

    @GetMapping("/ikea")
    public ResponseEntity<BoardGenDto> getIkea() {
        String untid = "4098610941";
        String cstid = "CST-2024072200001";
        String pwrid = "PWR-2024072200736";
        BoardGenDto board = boardService.getBoard(untid, cstid, pwrid, "");
        return new ResponseEntity<>(board, board != null ? HttpStatus.OK : HttpStatus.NO_CONTENT);
    }

    @GetMapping("/denso")
    public ResponseEntity<BoardGenDto> getDenso() {
        String untid = "4098610941";
        String cstid = "CST-2024092700001";
        String pwrid = "PWR-2024092700883"; // 창원발전소만 적용.. 화성 합계일 경우 pwrid 제거
        BoardGenDto board = boardService.getBoard(untid, cstid, pwrid, "");
        return new ResponseEntity<>(board, board != null ? HttpStatus.OK : HttpStatus.NO_CONTENT);
    }

    @GetMapping("/tk")
    public ResponseEntity<List<BoardGenDto>> getTK() {
        String untid = "4098610941";
        String cstid = "CST-2025010300001"; //"CST-2024100200003";
        BoardGenDto total = boardService.getBoard(untid, cstid, "", "");
        if (total == null) return new ResponseEntity<>(null, HttpStatus.NO_CONTENT);
        total.setPwrnm("태광태양광");

        List<BoardGenDto> pwrs = boardService.getBoards(untid, cstid);
        if (pwrs == null) return new ResponseEntity<>(null, HttpStatus.NO_CONTENT);

        List<BoardGenDto> boards = new ArrayList<>();
        boards.add(total);
        boards.addAll(pwrs);
//        if (!pwrs.isEmpty()) { // 발전소 순서별로 정렬 -- 발전소 새로 생성하여 정렬 필요 없어짐.
//            SortedMap<Integer, BoardWedGenOutDto> mapPwrs = new TreeMap<>();
//            for (BoardWedGenOutDto pwr : pwrs) {
//                String pwrIdx = pwr.getPwrnm().substring(2, 3);
//                // String pwrIdx = pwr.getPwrnm().replaceAll("[^0-9]", "");
//                pwr.setPwrnm(pwrIdx);
//                mapPwrs.put(Integer.parseInt(pwrIdx), pwr);
//            }
//            boards.addAll(mapPwrs.values());
//        }

        return new ResponseEntity<>(boards, HttpStatus.OK);
    }

    @GetMapping("/lottewellyangsan")
    public ResponseEntity<BoardGenChartDto> getLottewellYangsan() {
        String untid = "4098610941";
        String cstid = "CST-2025040400001";
        String pwrid = "PWR-2025040401600";
        BoardGenDto board = boardService.getBoard(untid, cstid, pwrid, "");
        if (board == null) return new ResponseEntity<>(null, HttpStatus.NO_CONTENT);

        GenChartDto chart = mainService.getGenChartDto(untid, cstid, pwrid, "", 1, LocalDate.now(), LocalDate.now());
        BoardGenChartDto dto = new BoardGenChartDto(board, chart);
        String strSun = boardService.getPwrSunriseset(untid, cstid, pwrid);
        dto.setSunriseset(strSun);
        return new ResponseEntity<>(dto, dto.getPwrnm() != null ? HttpStatus.OK : HttpStatus.NO_CONTENT);
    }

    @GetMapping("/lottewellincheon")
    public ResponseEntity<BoardGenChartDto> getLottewellIncheon() {
        String untid = "4098610941";
        String cstid = "CST-2025043000001";
        String pwrid = "PWR-2025043001614";
        BoardGenDto board = boardService.getBoard(untid, cstid, pwrid, "");
        if (board == null) return new ResponseEntity<>(null, HttpStatus.NO_CONTENT);

        GenChartDto chart = mainService.getGenChartDto(untid, cstid, pwrid, "", 1, LocalDate.now(), LocalDate.now());
        BoardGenChartDto dto = new BoardGenChartDto(board, chart);
        String strSun = boardService.getPwrSunriseset(untid, cstid, pwrid);
        dto.setSunriseset(strSun);
        return new ResponseEntity<>(dto, dto.getPwrnm() != null ? HttpStatus.OK : HttpStatus.NO_CONTENT);
    }

    @GetMapping("/lottewellpyeongtaek")
    public ResponseEntity<BoardGenChartDto> getLottewellPyeongtaek() {
        String untid = "4098610941";
        String cstid = "CST-2025061300001";
        String pwrid = "PWR-2025061301643";
        BoardGenDto board = boardService.getBoard(untid, cstid, pwrid, "");
        if (board == null) return new ResponseEntity<>(null, HttpStatus.NO_CONTENT);

        GenChartDto chart = mainService.getGenChartDto(untid, cstid, pwrid, "", 1, LocalDate.now(), LocalDate.now());
        BoardGenChartDto dto = new BoardGenChartDto(board, chart);
        String strSun = boardService.getPwrSunriseset(untid, cstid, pwrid);
        dto.setSunriseset(strSun);
        return new ResponseEntity<>(dto, dto.getPwrnm() != null ? HttpStatus.OK : HttpStatus.NO_CONTENT);
    }

    // 대전 설치 후에 내용 변경해서 업로드 필요.
    @GetMapping("/lottewelldaejeon")
    public ResponseEntity<BoardGenChartDto> getLottewellDaejeon() {
        String untid = "4098610941";
        String cstid = "CST-2025071400002";
        String pwrid = "PWR-2025071401699";
        BoardGenDto board = boardService.getBoard(untid, cstid, pwrid, "");
        if (board == null) return new ResponseEntity<>(null, HttpStatus.NO_CONTENT);

        GenChartDto chart = mainService.getGenChartDto(untid, cstid, pwrid, "", 1, LocalDate.now(), LocalDate.now());
        BoardGenChartDto dto = new BoardGenChartDto(board, chart);
        String strSun = boardService.getPwrSunriseset(untid, cstid, pwrid);
        dto.setSunriseset(strSun);
        return new ResponseEntity<>(dto, dto.getPwrnm() != null ? HttpStatus.OK : HttpStatus.NO_CONTENT);
    }

    @GetMapping("/daekyung")
    public ResponseEntity<BoardGenChartDto> getDaekyung() {
        String untid = "4098610941";
        String cstid = "CST-2025051400001";
        String pwrid = "PWR-2025051401620";
        BoardGenDto board = boardService.getBoard(untid, cstid, pwrid, "");
        if (board == null) return new ResponseEntity<>(null, HttpStatus.NO_CONTENT);

        GenChartDto chart = mainService.getGenChartDto(untid, cstid, pwrid, "", 1, LocalDate.now(), LocalDate.now());
        BoardGenChartDto dto = new BoardGenChartDto(board, chart);
        String strSun = boardService.getPwrSunriseset(untid, cstid, pwrid);
        dto.setSunriseset(strSun);
        return new ResponseEntity<>(dto, dto.getPwrnm() != null ? HttpStatus.OK : HttpStatus.NO_CONTENT);
    }

    @PostMapping("/grandsun/secure/report")
    public ResponseEntity<BoardSecureGenDto> getSecureReport(@RequestBody Map<String, String> params) {
        // DAY 보고서
        return null;
    }

    @PostMapping("/grandsun/secure/reporthour")
    public ResponseEntity<BoardSecureGenDto> getSecureReportHour(@RequestBody Map<String, String> params) {
        // HOUR 보고서
        return null;
    }

    // 이렇게 구분하는게 나을지 .. 프론트앤드에서 요청할때 파라미터를 넣어서 주는게 나은가..
    // - 함수를 여러개 선언하는거보다 프론트앤드에 파라미터를 기능별로 설정하도록 해서 받는게 효율적인듯.
    // - search day, hour 2개만 있으면 됨.(함수명은 생각해볼 것 .. 연간, 월간, 일간 / 시간(연/월/일))
//    @PostMapping("/grandsun/yearly")
//    public ResponseEntity<BoardGenSecureDto> getSecureYearly(@RequestBody Map<String, String> params) {
//        // 해당 지역의 연간 데이터 - AXIS : 2024
//        // 지역이 없으면 전체 - GROUP : AREA
//        return null;
//    }
//
//    @PostMapping("/grandsun/monthly")
//    public ResponseEntity<BoardGenSecureDto> getSecureMonthly(@RequestBody Map<String, String> params) {
//        // 해당 지역의 월별 데이터 - AXIS : 2024-01
//        // 지역이 없으면 전체 - GROUP : AREA
//        // .. 보고서는 어떻게 할 것인지 생각해보기 - 별도의 URL 이 있어야 할듯
//        return null;
//    }

    @PostMapping("/grandsun/secure/gentime")
    public ResponseEntity<BoardSecureGenDto> getSecureGentime(@RequestBody Map<String, String> params) {
        // 지도
        // - 년단위 > DAY 사용(0, 0)
        // PARAM
        // - CITY - 시/도
        // - COUNTY - 구/군
        // - TOWN - 읍/면/동
        // - STARTDATE - 시작일자
        // - ENDDATE - 종료일자
        // - COMPOSE - 설치타입(토지-1 / 건물-2)
        // - LEVELV - 전압종류(저압-1 / 고압-2)
        // - PANVAL - 방위각
        // - TILTVAL - 모듈각도
        // - EXTAXIS - 통계기준(년-0 / 월-1 / 일-2)
        // - EXTGROUP - 그룹기준(지역-0 / 발전소-1 / 인버터-2)
        BoardSecureGenDto secure = boardService.getGenSecureGentime(params);
        return new ResponseEntity<>(secure, secure != null ? HttpStatus.OK : HttpStatus.NO_CONTENT);
    }

    @PostMapping("/grandsun/secure/gentimehour")
    public ResponseEntity<BoardSecureGenDto> getSecureGentimeHour(@RequestBody Map<String, String> params) {
        // 메인
        // 년단위 > DAY 사용(1, 0), 발전소목록 > DAY 사용(0, 1) , 시간단위 > HOUR 사용
        BoardSecureGenDto secure = boardService.getGenSecureGentimeHour(params);
        return new ResponseEntity<>(secure, secure != null ? HttpStatus.OK : HttpStatus.NO_CONTENT);
    }

    @PostMapping("/grandsun/secure/genpwrs")
    public ResponseEntity<BoardSecureGenDto> getSecureGenPwrs(@RequestBody Map<String, String> params) {
        // 메인
        // 년단위 > DAY 사용(1, 0), 발전소목록 > DAY 사용(0, 1) , 시간단위 > HOUR 사용
        BoardSecureGenDto secure = boardService.getGenSecurePwrs(params);
        return new ResponseEntity<>(secure, secure != null ? HttpStatus.OK : HttpStatus.NO_CONTENT);
    }

    @PostMapping("/grandsun/secure/main")
    public ResponseEntity<BoardSecureGenDto> getSecureMain(@RequestBody Map<String, String> params) {
        // 메인
        // 년단위 > DAY 사용(1, 0), 발전소목록 > DAY 사용(0, 1) , 시간단위 > HOUR 사용
        BoardSecureGenDto secure = boardService.getGenSecureMain(params);
        return new ResponseEntity<>(secure, secure != null ? HttpStatus.OK : HttpStatus.NO_CONTENT);
    }



//    @PostMapping("/grandsun/secure/report")

//    @PostMapping("/grandsun/secure/reporthourly")



    // 발전량 보증(내부용)
//    @PostMapping("/grandsunsecure")
//    public ResponseEntity<BoardGenSecureDto> getSecure(@RequestBody Map<String, String> params)
////    public ResponseEntity<BoardGenTimeDto> getSecure(@RequestParam(value = "address", defaultValue = "") String address,
//////                                                     @RequestParam(value = "startdate") @DateTimeFormat(pattern = "yyyyMMdd") LocalDate startDate,
//////                                                     @RequestParam(value = "enddate") @DateTimeFormat(pattern = "yyyyMMdd") LocalDate endDate)
////                                                     @RequestParam(value = "startdate", defaultValue = "") String startdate,
////                                                     @RequestParam(value = "enddate", defaultValue = "") String enddate)
//    {
//        if (params == null || params.size() < 3)
//            return new ResponseEntity<>(null, HttpStatus.NO_CONTENT);
//
//        params.put("UNTID", "4098610941");
//        BoardGenSecureDto dto = boardService.getGenSecure(params);
//        return new ResponseEntity<>(dto, dto != null ? HttpStatus.OK : HttpStatus.NO_CONTENT);
//
//
////        List<String> addrList = List.of(param.get("address").split(" "));
////        String city = "", county = "", town = "";
////        int offset = 0;
////        for (String value : addrList) {
////            switch (offset) {
////                case 0 : city = value; break;
////                case 1 : county = value; break;
////                case 2 : town = value; break;
////            }
////            offset++;
////        }
////
////        String untid = "4098610941";
////        BoardGenSecureDto dto = boardService.getGentime(untid, city, county, town,
////                Float.parseFloat(param.get("pwrcapa")), "005", param.get("startdate"), param.get("enddate"));
//
////        return new ResponseEntity<>(dto, dto != null ? HttpStatus.OK : HttpStatus.NO_CONTENT);
//    }
//
//    @PostMapping("/grandsun/search")
//    public ResponseEntity<BoardGenSecureDto> getGSSearch(@RequestBody Map<String, String> params) {
//        return null;
//    }
//


    // 동적 함수 만들기(발전소 그룹 이름 등 받아서 쿼리)
    // 발전소 개수나 차트 여부에 따라서 API 를 다르게 개발 필요.
    // - Request(method : post)
    // -- url : ../total?company=lottewellyangsan&cstname=롯데웰푸드양산태양광
    // -- param : company = lottewellyangsan
    // -- param : cstname = 롯데웰푸드양산태양광

    // - total : 발전소 종합정보(발전소 1개 or 종합정보)
    // - totalpwrs : 발전소 종합정보 + 개별 발전소 정보(발전소 개별정보 요청 시)
    // - totalchart : 발전소 종합정보 + 일간발전량 차트(발전량 차트 요청 시 )
    // - totalivtchart : 발전소 종합정보 + 인버터 일간발전량 차트(인버터별 발전량 차트 요청 시)
}
