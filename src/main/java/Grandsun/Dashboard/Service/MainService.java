package Grandsun.Dashboard.Service;

import Grandsun.Dashboard.Dto.*;
import Grandsun.Dashboard.Entity.*;
import Grandsun.Dashboard.Repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class MainService {

    private final PwrInfoRepository pwrInfoRepository;
    private final GenOutputRepository genStatusRepository;
    private final GenPowerRepository genPowerRepository;
    private final WeadayhisRepository weadayhisRepository;
    private final ChartWeatherRepository chartWeatherRepository;
    private final IvtStatusRepository ivtStatusRepository;
    private final IvtGenStatusRepository ivtGenStatusRepository;
    private final GenChartRepository genChartRepository;
    private final IvtGenChartRepository ivtGenChartRepository;

    public List<ChartWeather> getChartWeather(int gridX, int gridY, LocalDate start, LocalDate end, int select) {
        List<ChartWeather> weathers = new ArrayList<>();
        try {
            if (select == 1) {
                String strDate = end.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
                List<Weadayhis> weadayhisList = weadayhisRepository.findByLatXAndLonYAndEvtdate(gridX, gridY, strDate);
                for (Weadayhis weadayhis : weadayhisList) {
                    ChartWeather weather = new ChartWeather();
                    weather.setAxis(weadayhis.getEvthour().substring(0, 2) + ":00");
                    weather.setSkyval(weadayhis.getSkyval());
                    weather.setPrecval(weadayhis.getPrecval());
                    weathers.add(weather);
                }
            } else {
                String strStart = start.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
                String strEnd = end.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
                weathers = chartWeatherRepository.getChartWeather(gridX, gridY, strStart, strEnd, select);
            }
        }
        catch (Exception e) {
            System.out.println("getChartWeather ERROR : " + e.getMessage());
            log.error("getChartWeather ERROR : " + e.getMessage());
//            return null;
        }

//        switch (select) {
//            case 1 :
//                String strDate = end.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
//                List<Weadayhis> weadayhisList = weadayhisRepository.findByLatXAndLonYAndEvtdate(gridX, gridY, strDate);
//                for (Weadayhis weadayhis : weadayhisList) {
//                    ChartWeather weather = new ChartWeather();
//                    weather.setAxis(weadayhis.getEvthour().substring(0,2) + ":00");
//                    weather.setSkyval(weadayhis.getSkyval() == null ? 0 : weadayhis.getSkyval());
//                    weather.setPrecval(weadayhis.getPrecval() == null ? 0 : weadayhis.getPrecval());
//                    weathers.add(weather);
//                }
//                break;
//            default :
//                String strStart = start.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
//                String strEnd = end.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
//                weathers = chartWeatherRepository.getChartWeather(gridX, gridY, strStart, strEnd, select);
//                break;
//        }

        return weathers;
    }

    public GenStatusDto getGenStatus(UsrInfoDto user, Integer pwrNo, LocalDate evtDate) {
        String strDate = evtDate.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        String untId = user.getUntid();
        String cstId = user.getCstid();
        String pwrId = user.getPwrid(pwrNo);
        List<Integer> modtypes = pwrInfoRepository.getModtypeByUntidAndCstid(untId, cstId);
        GenOutputDto genOutputDto = null;
        List<IvtStatus> ivtStatuses;
        try {
            for (Integer modtype : modtypes) {
//            GenOutput output = genStatusRepository.getGenOutputTest(untId, cstId, pwrId, "", strDate, modtype);
                GenOutput output = genStatusRepository.getGenOutput(untId, cstId, pwrId, "", strDate, modtype);
                if (genOutputDto == null)
                    genOutputDto = new GenOutputDto(output);
                else
                    genOutputDto.addGenOutput(output);
            }

//        List<IvtStatus> ivtStatuses = ivtStatusRepository.getIvtStatus(untId, cstId, pwrId, "");
            ivtStatuses = ivtStatusRepository.getIvtAlertStatus(untId, cstId, pwrId, "", strDate);
        }
        catch (Exception e) {
            System.out.println("getGenStatus ERROR : " + e.getMessage());
            log.error("getGenStatus ERROR : " + e.getMessage());
            return new GenStatusDto(null, null);
        }

        return new GenStatusDto(genOutputDto, new IvtStatusDto(ivtStatuses));
    }

    public GenPowerDto getGenPower(UsrInfoDto user, Integer pwrNo, LocalDate evtDate) {
        String strDate = evtDate.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        GenPower power;
        try {
            power = genPowerRepository.getGenPower(user.getUntid(), user.getCstid(), user.getPwrid(pwrNo), "", strDate);
        }
        catch (Exception e) {
            System.out.println("getGenPower ERROR : " + e.getMessage());
            log.error("getGenPower ERROR : " + e.getMessage());
            return new GenPowerDto(null);
        }

        return new GenPowerDto(power);
    }

    public List<IvtGenStatusDto> getIvtGenStatus(UsrInfoDto user, Integer pwrNo, LocalDate evtDate) {
        String strDate = evtDate.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        String untId = user.getUntid();
        String cstId = user.getCstid();
        String pwrId = user.getPwrid(pwrNo);
        List<Integer> modtypes = pwrInfoRepository.getModtypeByUntidAndCstid(untId, cstId);
        List<IvtGenStatus> genStatuses = new ArrayList<>();
        try {
            for (Integer modtype : modtypes) {
                List<IvtGenStatus> genStatus = ivtGenStatusRepository.getIvtGenStatus(untId, cstId, pwrId, "", strDate, modtype);
                genStatuses.addAll(genStatus);
            }
        }
        catch (Exception e) {
            System.out.println("getIvtGenStatus ERROR : " + e.getMessage());
            log.error("getIvtGenStatus ERROR : " + e.getMessage());
//            return genStatuses.stream().map(IvtGenStatusDto::new).toList();
        }

        return genStatuses.stream().map(IvtGenStatusDto::new).toList();
    }

    public List<GenChart> getGenChartDay(String untId, String cstId, String pwrId, String ivtId, LocalDate evtDate) {
        String strDate = evtDate.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        List<GenChart> genCharts;
        try {
            genCharts = genChartRepository.getGenChartDay(untId, cstId, pwrId, ivtId, strDate);
        }
        catch (Exception e) {
            System.out.println("getGenChartDay ERROR : " + e.getMessage());
            log.error("getGenChartDay ERROR : " + e.getMessage());
            return null;
        }
        return genCharts;

//        return genChartRepository.getGenChartDay(untId, cstId, pwrId, ivtId, strDate);
    }

    public List<GenChart> getGenChartPeriod(String untId, String cstId, String pwrId, String ivtId, LocalDate startDate, LocalDate endDate) {
        String strStart = startDate.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        String strEnd = endDate.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        List<GenChart> genCharts;
        try {
            genCharts = genChartRepository.getGenChartPeriod(untId, cstId, pwrId, ivtId, strStart, strEnd);
        }
        catch (Exception e) {
            System.out.println("getGenChartPeriod ERROR : " + e.getMessage());
            log.error("getGenChartPeriod ERROR : " + e.getMessage());
            return null;
        }
        return genCharts;

//        return genChartRepository.getGenChartPeriod(untId, cstId, pwrId, ivtId, strStart, strEnd);
    }

    public List<GenChart> getGenChartAccm(String untId, String cstId, String pwrId, String ivtId, LocalDate startDate, LocalDate endDate) {
        String strStart = startDate.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        String strEnd = endDate.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        List<GenChart> genCharts;
        try {
            genCharts = genChartRepository.getGenChartAccm(untId, cstId, pwrId, ivtId, strStart, strEnd);
        }
        catch (Exception e) {
            System.out.println("getGenChartAccm ERROR : " + e.getMessage());
            log.error("getGenChartAccm ERROR : " + e.getMessage());
            return null;
        }
        return genCharts;

//        return genChartRepository.getGenChartAccm(untId, cstId, pwrId, ivtId, strStart, strEnd);

//        return new GenChartDto(genCharts);
//        return genCharts.stream().map(GenChartDto::new).collect(Collectors.toList());
    }

    public GenChartDto getGenChartDto(UsrInfoDto user, Integer pwrNo, Integer selBtn, LocalDate start, LocalDate end) {

        String untId = user.getUntid();
        String cstId = user.getCstid();
        String pwrId = user.getPwrInfo(pwrNo).getPwrid();
        String ivtId = "";
        List<GenChart> genCharts;
        switch (selBtn) {
            case 1 :
                genCharts = getGenChartDay(untId, cstId, pwrId, ivtId, end);
                break;
            case 2:
            case 3:
                genCharts = getGenChartPeriod(untId, cstId, pwrId, ivtId, start, end);
                break;
            case 4:
                genCharts = getGenChartAccm(untId, cstId, pwrId, ivtId, start, end);
                break;
            default : { // 날짜로 요청해서 일수 계산해서 JS 에서 버튼 선택해서 요청하도록 수정해서 하위 사용안함
//                Integer nStart = Integer.parseInt(start.format(DateTimeFormatter.ofPattern("yyyyMMdd")));
//                Integer nEnd =  Integer.parseInt(end.format(DateTimeFormatter.ofPattern("yyyyMMdd")));
                long nGap = ChronoUnit.DAYS.between(start, end);
                if (nGap <= 0) { // 하루일 경우
                    genCharts = getGenChartDay(untId, cstId, pwrId, ivtId, end);
                } else if (nGap < 185) { // 6개월 이하
                    genCharts = getGenChartPeriod(untId, cstId, pwrId, ivtId, start, end);
                } else { // 6개월 이상일 경우 월단위로 표시
                    genCharts = getGenChartAccm(untId, cstId, pwrId, ivtId, start, end);
                }
            }
        }

        GenChartDto genChartDto = new GenChartDto(genCharts, selBtn, start, end);
        PwrInfoDto dto = user.getPwrInfo(pwrNo);
        if (dto != null && dto.getGridX() > 0) {
            List<ChartWeather> listWeather = getChartWeather(dto.getGridX(), dto.getGridY(), start, end, selBtn);
            genChartDto.setWeather(listWeather, selBtn);
        }

        return genChartDto;
    }

    public GenChartDto getGenChartDto(String untId, String cstId, String pwrId, String ivtId, int period, LocalDate start, LocalDate end) {
        List<GenChart> genCharts;
        switch (period) {
            case 1 :
                genCharts = getGenChartDay(untId, cstId, pwrId, ivtId, end);
                break;
            case 2:
            case 3:
                genCharts = getGenChartPeriod(untId, cstId, pwrId, ivtId, start, end);
                break;
            case 4:
                genCharts = getGenChartAccm(untId, cstId, pwrId, ivtId, start, end);
                break;
            default : { // 날짜로 요청해서 일수 계산해서 JS 에서 버튼 선택해서 요청하도록 수정해서 하위 사용안함
//                Integer nStart = Integer.parseInt(start.format(DateTimeFormatter.ofPattern("yyyyMMdd")));
//                Integer nEnd =  Integer.parseInt(end.format(DateTimeFormatter.ofPattern("yyyyMMdd")));
                long nGap = ChronoUnit.DAYS.between(start, end);
                if (nGap <= 0) { // 하루일 경우
                    genCharts = getGenChartDay(untId, cstId, pwrId, ivtId, end);
                } else if (nGap < 185) { // 6개월 이하
                    genCharts = getGenChartPeriod(untId, cstId, pwrId, ivtId, start, end);
                } else { // 6개월 이상일 경우 월단위로 표시
                    genCharts = getGenChartAccm(untId, cstId, pwrId, ivtId, start, end);
                }
            }
        }

        GenChartDto genChartDto = new GenChartDto(genCharts, period, start, end);
        PwrInfo pwr = pwrInfoRepository.findTopByUntidAndCstidAndPwridOrderByPwridAscIvtidAsc(untId, cstId, pwrId);
        if (pwr != null && pwr.getGridX() > 0) {
            List<ChartWeather> listWeather = getChartWeather(pwr.getGridX(), pwr.getGridY(), start, end, period);
            genChartDto.setWeather(listWeather, period);
        }

        return genChartDto;
    }

    public List<IvtGenChart> getIvtGenChartDay(String untId, String cstId, String pwrId, String ivtId, LocalDate evtDate) {
        String strDate = evtDate.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        List<IvtGenChart> genCharts;
        try {
            genCharts = ivtGenChartRepository.getIvtGenChartDay(untId, cstId, pwrId, ivtId, strDate);
        }
        catch (Exception e) {
            System.out.println("getIvtGenChartDay ERROR : " + e.getMessage());
            log.error("getIvtGenChartDay ERROR : " + e.getMessage());
            return null;
        }
        return genCharts;

//        return ivtGenChartRepository.getIvtGenChartDay(untId, cstId, pwrId, ivtId, strDate);

        // 데이터가 비는 구간 작업은.. 여기서 하는게 나을듯.. 당일 시간단위
//        return new IvtGenChartDto(ivtGenCharts);
//        return genCharts.stream().map(GenChartDto::new).collect(Collectors.toList());
    }

    public List<IvtGenChart> getIvtGenChartPeriod(String untId, String cstId, String pwrId, String ivtId, LocalDate startDate, LocalDate endDate) {
        String strStart = startDate.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        String strEnd = endDate.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        List<IvtGenChart> genCharts;
        try {
            genCharts = ivtGenChartRepository.getIvtGenChartPeriod(untId, cstId, pwrId, ivtId, strStart, strEnd);
        }
        catch (Exception e) {
            System.out.println("getIvtGenChartPeriod ERROR : " + e.getMessage());
            log.error("getIvtGenChartPeriod ERROR : " + e.getMessage());
            return null;
        }
        return genCharts;

//        return ivtGenChartRepository.getIvtGenChartPeriod(untId, cstId, pwrId, ivtId, strStart, strEnd);
        // 데이터가 비는 구간 작업은.. 여기서 하는게 나을듯.. 기간 일단위
        // for end - start 로 해서 없는 구간은 startDate.plusdays(count) 로 해서 집어넣도록 한다.
        // 기간으로 loop 를 돌면서 data 가 맞지 않으면 레코드를 생성해서 넣도록 한다.
        // IvtGenChartDto 내부에서 startDate 와 endDate 를 받아서 작업을 해야할듯
        // ivtid 가 여러개면..
//        return new IvtGenChartDto(ivtGenCharts);
//        return genCharts.stream().map(GenChartDto::new).collect(Collectors.toList());
    }

    public List<IvtGenChart> getIvtGenChartAccm(String untId, String cstId, String pwrId, String ivtId, LocalDate startDate, LocalDate endDate) {
        String strStart = startDate.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        String strEnd = endDate.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        List<IvtGenChart> genCharts;
        try {
            genCharts = ivtGenChartRepository.getIvtGenChartAccm(untId, cstId, pwrId, ivtId, strStart, strEnd);
        }
        catch (Exception e) {
            System.out.println("getIvtGenChartAccm ERROR : " + e.getMessage());
            log.error("getIvtGenChartAccm ERROR : " + e.getMessage());
            return null;
        }
        return genCharts;

//        return ivtGenChartRepository.getIvtGenChartAccm(untId, cstId, pwrId, ivtId, strStart, strEnd);
        // 데이터가 비는 구간 작업은.. 여기서 하는게 나을듯.. 기간 월단위
//        return new IvtGenChartDto(ivtGenCharts);
//        return genCharts.stream().map(GenChartDto::new).collect(Collectors.toList());
    }

    public IvtGenChartDto getIvtGenChartDto(UsrInfoDto user, Integer pwrNo, Integer selBtn, LocalDate start, LocalDate end) {

        String untId = user.getUntid();
        String cstId = user.getCstid();
        String pwrId = user.getPwrInfo(pwrNo).getPwrid();
        String ivtId = "";
        List<IvtGenChart> ivtGenCharts;
        switch (selBtn) {
            case 1 :
                ivtGenCharts = getIvtGenChartDay(untId, cstId, pwrId, ivtId, end);
                break;
            case 2:
            case 3:
                ivtGenCharts = getIvtGenChartPeriod(untId, cstId, pwrId, ivtId, start, end);
                break;
            case 4:
                ivtGenCharts = getIvtGenChartAccm(untId, cstId, pwrId, ivtId, start, end);
                break;
            default : { // 날짜로 요청해서 일수 계산해서 JS 에서 버튼 선택해서 요청하도록 수정해서 하위 사용안함
                long nGap = ChronoUnit.DAYS.between(start, end);
                if (nGap <= 0) { // 하루일 경우
                    ivtGenCharts = getIvtGenChartDay(untId, cstId, pwrId, ivtId, end);
                } else if (nGap < 185) { // 6개월 이하
                    ivtGenCharts = getIvtGenChartPeriod(untId, cstId, pwrId, ivtId, start, end);
                } else { // 6개월 이상일 경우 월단위로 표시
                    ivtGenCharts = getIvtGenChartAccm(untId, cstId, pwrId, ivtId, start, end);
                }
            }
        }

        IvtGenChartDto ivtGenChartDto = new IvtGenChartDto(ivtGenCharts, selBtn, start, end);
        PwrInfoDto dto = user.getPwrInfo(pwrNo);
        if (dto != null && dto.getGridX() > 0) {
            List<ChartWeather> listWeather = getChartWeather(dto.getGridX(), dto.getGridY(), start, end, selBtn);
            ivtGenChartDto.setWeather(listWeather, selBtn);
        }

        return ivtGenChartDto;
    }
}
