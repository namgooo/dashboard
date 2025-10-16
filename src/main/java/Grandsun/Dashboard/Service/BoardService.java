package Grandsun.Dashboard.Service;

import Grandsun.Dashboard.Config.Util.CommonUtil;
import Grandsun.Dashboard.Dto.BoardGenDto;
import Grandsun.Dashboard.Dto.BoardSecureGenDto;
import Grandsun.Dashboard.Entity.*;
import Grandsun.Dashboard.Repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class BoardService {

    public class SecureParam {
        public String city = "";
        public String county = "";
        public String town = "";
        public String startDate;
        public String endDate;
        public Integer levelv = 0;
        public Integer compose = 0;
        public Float panval = -1.f;
        public Float tiltval = -1.f;
        public Integer extAxis = 0;
        public Integer extGroup = 0;

        public SecureParam() {

        }

        public SecureParam(Map<String, String> params) {
            city = params.get("city") == null ? "" : params.get("city");
//            if (city.contains("전라북도")) city = "전%북";
            county = params.get("county") == null ? "" : params.get("county");
//            if (county.contains("전라북도")) county = "전%북";
            town = params.get("town") == null ? "" : params.get("town");
//            if (town.contains("전라북도")) town = "전%북";
            startDate = params.get("startdate") == null ? "" : params.get("startdate");
            endDate = params.get("enddate") == null ? "" : params.get("enddate");
            levelv = Integer.parseInt(params.get("levelv") == null ? "0" : params.get("levelv"));
            compose = Integer.parseInt(params.get("compose") == null ? "0" : params.get("compose"));
            panval = Float.parseFloat(params.get("panval") == null ? "-1" : params.get("panval"));
            tiltval = Float.parseFloat(params.get("tiltval") == null ? "-1" : params.get("tiltval"));
            extAxis = Integer.parseInt(params.get("extaxis") == null ? "0" : params.get("extaxis"));
            extGroup = Integer.parseInt(params.get("extgroup") == null ? "0" : params.get("extgroup"));
        }
    }

    private final WeadayhisRepository weadayhisRepository;
    private final PwrInfoRepository pwrInfoRepository;
    private final GenOutputRepository genOutputRepository;
    private final GenPowerRepository genPowerRepository;
    private final GenSecureRepository genSecureRepository;

    public List<PwrInfo> getPwrs(String untId, String cstId, String pwrId, String ivtId, boolean bIvtGroup) {
        try {
            return pwrInfoRepository.getPwrIndexes(untId, cstId, pwrId, ivtId, bIvtGroup ? 1 : 0);
        } catch (RuntimeException e) {
            System.out.println("getPwrs ERROR : " + e.getMessage());
            log.error("getPwrs ERROR : " + e.getMessage());
        }

        return null;
    }

    public String getPwrSunriseset(String untId, String cstId, String pwrId) {
        String strDate = CommonUtil.getToday().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        String result = pwrInfoRepository.getPwrSunriseset(untId, cstId, pwrId, strDate);
        // DB 상에 좌표값과 주소가 일치하지 않는 데이터가 많아 일출일몰 데이터를 사용할 수 없음
        // 일치하는 데이터가 없을 경우 당일 저장된 값들 중에서 임의 데이터 추출(우리나라 일출일몰 시간 비슷하니..)
        if (result == null || result.length() < 10) {
            result = pwrInfoRepository.getPwrSunriseset(untId, "", "", strDate);
            if (result == null || result.length() < 10)
                result = "06시 12분|18시 23분";
        }

        return result;
    }

    // 파라미터에 따라서 BoardSecureGenDto 의 생성자 호출이 달라짐. !!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!
    // 지도(1) : axis - 0 / group - 0
    // 메인(3) : axis - 1 / group - 0
    // -- 함수를 3가지 만들어서 각각 다르게 호출해서 DTO 에 합치도록 해야 될듯.
    // getGentime, getInfo, getGentimeHour
    // 파라미터를 다 뽑아서 받도록 해야 될듯.. 함수 새로 작성.
    // .. 아니면 뒤에 axis, group 만 더 받도록 해서 적용해도 될듯.

    public List<GenSecure> getSecureGentime(SecureParam param) {
//        if (param.startDate.isEmpty())
//            return null;

        try {
            List<GenSecure> datas = genSecureRepository.getSecureGentimeDay(param.city, param.county, param.town,
                param.startDate, param.endDate, param.compose, param.levelv, param.panval, param.tiltval, param.extAxis, param.extGroup);
            return datas;
        } catch (Exception e) {
            System.out.println("getSecureDays ERROR : " + e.getMessage());
            log.error("getSecureDays ERROR : " + e.getMessage());
        }

        return null;
    }

    public List<GenSecure> getSecureGentimeHour(SecureParam param) {
//        if (param.startDate.isEmpty())
//            return null;

        try {
            List<GenSecure> datas = genSecureRepository.getSecureGentimeHour(param.city, param.county, param.town,
                    param.startDate, param.endDate, param.compose, param.levelv, param.panval, param.tiltval, param.extAxis, param.extGroup);
            return datas;
        } catch (Exception e) {
            System.out.println("getSecureDays ERROR : " + e.getMessage());
            log.error("getSecureDays ERROR : " + e.getMessage());
        }

        return null;
    }

    public List<GenSecure> getSecurePwrs(SecureParam param) {
//        if (param.startDate.isEmpty())
//            return null;

        try {
            List<GenSecure> datas = genSecureRepository.getSecureGentimeDay(param.city, param.county, param.town,
                param.startDate, param.endDate, param.compose, param.levelv, param.panval, param.tiltval, 0, 1);
            return datas;
        } catch (Exception e) {
            System.out.println("getSecureDays ERROR : " + e.getMessage());
            log.error("getSecureDays ERROR : " + e.getMessage());
        }

        return null;
    }

//    public BoardSecureGenDto getGenSecureRegion(Map<String, String> params) {
//        SecureParam param = new SecureParam(params);
//        if (param.startDate == null) // 요부분 다시 생각해보기.. axis, group 안받을 수 있고.. 더..
//            return null;
//
//        List<GenSecure> days = getSecureGentime(param);
//        if (days == null) return null;
//
//        return new BoardSecureGenDto(days);
//    }

    public BoardSecureGenDto getGenSecureGentime(Map<String, String> params) {
        SecureParam param = new SecureParam(params);
        if (param.startDate.isEmpty()) // 요부분 다시 생각해보기.. axis, group 안받을 수 있고.. 더..
            return null;

        BoardSecureGenDto dto = new BoardSecureGenDto();
        dto.setGentime(getSecureGentime(param));
        return dto;

//        List<GenSecure> days = getSecureGentime(param);
//        if (days == null) return null;
//
//        BoardSecureGenDto dto = new BoardSecureGenDto();
//        dto.setGentime(days);
//        return dto;
    }

    public BoardSecureGenDto getGenSecureGentimeHour(Map<String, String> params) {
        SecureParam param = new SecureParam(params);
        if (param.startDate.isEmpty()) // 요부분 다시 생각해보기.. axis, group 안받을 수 있고.. 더..
            return null;

        BoardSecureGenDto dto = new BoardSecureGenDto();
        dto.setGentimeHour(getSecureGentimeHour(param));
        return dto;

//        List<GenSecure> hours = getSecureGentimeHour(param);
//        if (hours == null) return null;
//
//        BoardSecureGenDto dto = new BoardSecureGenDto();
//        dto.setGentimeHour(hours);
//        return dto;
    }

    public BoardSecureGenDto getGenSecurePwrs(Map<String, String> params) {
        SecureParam param = new SecureParam(params);
        if (param.startDate.isEmpty()) // 요부분 다시 생각해보기.. axis, group 안받을 수 있고.. 더..
            return null;

        BoardSecureGenDto dto = new BoardSecureGenDto();
        dto.setPwrs(getSecurePwrs(param));
        return dto;

//        List<GenSecure> days = getSecurePwrs(param);
//        if (days == null) return null;
//
//        BoardSecureGenDto dto = new BoardSecureGenDto();
//        dto.setPwrs(days);
//        return dto;
    }

    public BoardSecureGenDto getGenSecureMain(Map<String, String> params) {
        SecureParam param = new SecureParam(params);
        if (param.startDate.isEmpty()) // 요부분 다시 생각해보기.. axis, group 안받을 수 있고.. 더..
            return null;

        return new BoardSecureGenDto(getSecureGentime(param),
                                     getSecurePwrs(param),
                                     getSecureGentimeHour(param));

//        List<GenSecure> days = getSecureGentime(param);
//        if (days == null) return null;
//
//        List<GenSecure> hours = getSecureGentimeHour(param);
//        if (hours == null) return null;
//
//        List<GenSecure> pwrs = getSecurePwrs(param);
//        if (pwrs == null) return null;
//
//        return new BoardSecureGenDto(days, pwrs, hours);
    }

//    public BoardSecureGenDto getGenSecure(Map<String, String> params) {
//        SecureParam param = new SecureParam(params);
//        if (param.startDate == null) // 요부분 다시 생각해보기.. axis, group 안받을 수 있고.. 더..
//            return null;
//
//
//        try {
//            String city = "", county = "", town = "";
//            if (params.get("address") != null) {
//                List<String> addrList = List.of(params.get("address").split(" "));
//                int offset = 0;
//                for (String value : addrList) {
//                    switch (offset) {
//                        case 0 : city = value; break;
//                        case 1 : county = value; break;
//                        case 2 : town = value; break;
//                    }
//                    offset++;
//                }
//            }
//
//            int year = LocalDate.now().getYear() - 1;
//            String startDate = params.get("startdate") == null ? year + "0101" : params.get("startdate");
//            String endDate = params.get("enddate") == null ? year + "1231" : params.get("enddate");
//
//            String insType = params.get("instype");
//            float panval = Float.parseFloat(params.get("panval"));
//            float tiltval = Float.parseFloat(params.get("tiltval"));
//            int extAxis = Integer.parseInt(params.get("extaxis"));
//            int extGroup = Integer.parseInt(params.get("extgroup"));
//
//            List<GenSecure> listSecure = genSecureRepository.getSecureGentimeDay(city, county, town,
//                    startDate, endDate, insType, panval, tiltval, extAxis, extGroup);
//
//
//
//        } catch (Exception e) {
//            System.out.println("getIvtRawDtos ERROR : " + e.getMessage());
//            log.error("getIvtRawDtos ERROR : " + e.getMessage());
//        }
//
//        return null;
//    }
//
//    public BoardSecureGenDto getGenSecureHourly(Map<String, String> params) {
//        if (params == null || params.size() < 10)
//            return null;
//
//        try {
//            String city = "", county = "", town = "";
//            if (params.get("address") != null) {
//                List<String> addrList = List.of(params.get("address").split(" "));
//                int offset = 0;
//                for (String value : addrList) {
//                    switch (offset) {
//                        case 0 : city = value; break;
//                        case 1 : county = value; break;
//                        case 2 : town = value; break;
//                    }
//                    offset++;
//                }
//            }
//
//            int year = LocalDate.now().getYear() - 1;
//            String startDate = params.get("startdate") == null ? year + "0101" : params.get("startdate");
//            String endDate = params.get("enddate") == null ? year + "1231" : params.get("enddate");
//
//            String insType = params.get("instype");
//            float panval = Float.parseFloat(params.get("panval"));
//            float tiltval = Float.parseFloat(params.get("tiltval"));
//            int extAxis = Integer.parseInt(params.get("extaxis"));
//            int extGroup = Integer.parseInt(params.get("extgroup"));
//
//            List<GenSecure> listSecure = genSecureRepository.getSecureGentimeHour(city, county, town,
//                    startDate, endDate, insType, panval, tiltval, extAxis, extGroup);
//
//
//
//        } catch (Exception e) {
//            System.out.println("getIvtRawDtos ERROR : " + e.getMessage());
//            log.error("getIvtRawDtos ERROR : " + e.getMessage());
//        }
//
//        return null;
//    }

//    public BoardGenSecureDto getGenSecure(Map<String, String> params) {
//        try {
//            String city = "", county = "", town = "";
//            if (params.get("address") != null) {
//                List<String> addrList = List.of(params.get("address").split(" "));
//                int offset = 0;
//                for (String value : addrList) {
//                    switch (offset) {
//                        case 0 : city = value; break;
//                        case 1 : county = value; break;
//                        case 2 : town = value; break;
//                    }
//                    offset++;
//                }
//            }
//
//            String untid = params.get("UNTID");
//            float pwrCapa = Float.parseFloat(params.get("pwrcapa") == null ? "100" : params.get("pwrcapa"));
////            String insType = params.get("instype") == null ? "001" : params.get("instype");
//
//            int year = LocalDate.now().getYear() - 1;
//            String startDate = params.get("startdate") == null ? year + "0101" : params.get("startdate");
//            String endDate = params.get("enddate") == null ? year + "1231" : params.get("enddate");
//
//            List<GenSecure> genSecureList = genSecureRepository.getGenTotalSecureMonth(untid, city, county, town,pwrCapa, startDate, endDate);
//            return new BoardGenSecureDto(genSecureList,
//                    LocalDate.parse(startDate, DateTimeFormatter.ofPattern("yyyyMMdd")),
//                    LocalDate.parse(endDate, DateTimeFormatter.ofPattern("yyyyMMdd")));
//        }
//        catch (Exception e) {
//            System.out.println("getIvtRawDtos ERROR : " + e.getMessage());
//            log.error("getIvtRawDtos ERROR : " + e.getMessage());
//        }
//
//        return null;
//    }

    // 발전소가 1개일 경우 사용
    // 사용처 : 이케아, 덴소(창원)
    // 인버터 별로 뽑는건 함수를 별도로 제작해야 함
    public BoardGenDto getBoard(String untId, String cstId, String pwrId, String ivtId) {
        String strDate = CommonUtil.getToday().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        String strHour = CommonUtil.getTime().format(DateTimeFormatter.ofPattern("HH00"));
        List<GenOutput> outs = new ArrayList<>();
//        Weadayhis weather = null;
//        GenPower gen = null;

        try {
            List<PwrInfo> pwrInfos = pwrInfoRepository.getPwrIndexes(untId, cstId, "", "", 0);
            if (pwrInfos == null || pwrInfos.isEmpty())
                return null;

            PwrInfo pwr = pwrInfos.get(0);
            if (pwr == null)
                return null;

            int minTemp = 40;
            Weadayhis weather = weadayhisRepository.findTopByLatXAndLonYAndEvtdateAndEvthour(pwr.getGridX(), pwr.getGridY(), strDate, strHour);
            List<Weadayhis> weathers = weadayhisRepository.getWeather(pwr.getGridX(), pwr.getGridY(), strDate, strDate, 9);
            if (weathers != null && !weathers.isEmpty()) {
                for (Weadayhis wed : weathers) {
                    if (wed != null)
                        minTemp = Math.min(minTemp, wed.getTempval());
                }

                // 현재 시간의 날씨 데이터가 없을때 이전값 중에 가장 최근의 값으로 대체.
                List<Weadayhis> revWeathers = new ArrayList<>(weathers);
                Collections.reverse(revWeathers);
                for (Weadayhis wed : revWeathers) {
                    if (wed == null) continue;
                    if (weather == null)
                        weather = wed;

                    if (weather.getTempval() == null && wed.getTempval() != null)
                        weather.setTempval(wed.getTempval());

                    if (weather.getSkyval() == null && wed.getSkyval() != null)
                        weather.setSkyval(wed.getSkyval());

                    if (weather.getPrecval() == null && wed.getPrecval() != null)
                        weather.setPrecval(wed.getPrecval());

                    if (weather.getTempval() != null && weather.getSkyval() != null && weather.getPrecval() != null)
                        break;
                }
            }

            // 검색한 날씨 데이터가 모두 NULL 이면 0 으로 처리..
            minTemp = minTemp == 40 ? ((weather != null && weather.getTempval() != null) ? weather.getTempval() : 0) : minTemp;

            List<Integer> modtypes = pwrInfoRepository.getModtypeByUntidAndCstid(untId, cstId);
            for (Integer modtype : modtypes) {
                GenOutput output = genOutputRepository.getGenOutput(untId, cstId, pwrId, ivtId, strDate, modtype);
                outs.add(output);
            }

            GenPower gen = genPowerRepository.getGenPower(untId, cstId, pwrId, ivtId, strDate);
            return new BoardGenDto(pwr.getPwrnm(), weather, minTemp, outs, gen);
        }
        catch (RuntimeException e) {
            System.out.println("getBoardWedGenOut ERROR : " + e.getMessage());
            log.error("getBoardWedGenOut ERROR : " + e.getMessage());
        }

//        Weadayhis weather = weadayhisRepository.findTopByLatXAndLonYAndEvtdateAndEvthour(gridX, gridY, strDate, strHour);

//        int minTemp = 40;
//        List<Weadayhis> weathers = weadayhisRepository.getWeather(gridX, gridY, today.toString(), today.toString(), 9);
//        for (Weadayhis wed : weathers) {
//            minTemp = Math.min(minTemp, wed.getTempval());
//        }
//
//        // 현재 시간의 날씨 데이터가 없을때 이전값 중에 가장 최근의 값으로 대체.
//        if (weather == null) {
//            List<Weadayhis> revWeathers = new ArrayList<>(weathers);
//            Collections.reverse(revWeathers);
//            for (Weadayhis wed : revWeathers) {
//                if (wed == null) continue;
//                weather = wed;
//                break;
//            }
//        }

//        List<Integer> modtypes = pwrInfoRepository.getModtypeByUntidAndCstid(untId, cstId);
//        List<GenOutput> outs = new ArrayList<>();
//        for (Integer modtype : modtypes) {
//            GenOutput output = genOutputRepository.getGenOutput(untId, cstId, pwrId, "", strDate, modtype);
//            outs.add(output);
//        }
//
//        GenPower gen = genPowerRepository.getGenPower(untId, cstId, pwrId, "", strDate);
        return null;
//      return new BoardWedGenOutDto(pwr.getPwrnm(), null, 0, null, null);
    }

    public List<BoardGenDto> getBoards(String untId, String cstId) {
        List<PwrInfo> pwrInfos = pwrInfoRepository.getPwrIndexes(untId, cstId, "", "", 0);
        if (pwrInfos == null || pwrInfos.isEmpty())
            return null;

        List<BoardGenDto> boards = new ArrayList<>();
        for (PwrInfo pwr : pwrInfos) {
            BoardGenDto dto = getBoard(untId, cstId, pwr.getPwrid(), "");
            boards.add(dto == null ? new BoardGenDto() : dto);
        }

        return boards;
    }
}
