package Grandsun.Dashboard.Service;

import Grandsun.Dashboard.Config.Util.CommonUtil;
import Grandsun.Dashboard.Dto.UsrInfoDto;
import Grandsun.Dashboard.Dto.WeadayhisDto;
import Grandsun.Dashboard.Entity.Weadayhis;
import Grandsun.Dashboard.Repository.WeadayhisRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;

@Slf4j
@Service
@RequiredArgsConstructor
public class NavbarService {
    private final WeadayhisRepository weadayhisRepository;

    public WeadayhisDto getWeadayhis(UsrInfoDto user, Integer pwrNo, LocalDate today) {
        String strDate = today.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        LocalTime hour = CommonUtil.getTime();
        String strHour = hour.format(DateTimeFormatter.ofPattern("HH00"));
        Weadayhis weadayhis;
        try {
            weadayhis = weadayhisRepository.findTopByLatXAndLonYAndEvtdateAndEvthour(user.getPwrInfo(pwrNo).getGridX(), user.getPwrInfo(pwrNo).getGridY(), strDate, strHour);
            // 각 컬럼이 NULL 일수 있어서 사용하는 컬럼 데이터 각각 값이 있을 경우 할당하도록 제작..(너무 하드코딩..)
            // 이전 데이터의 가장 근사치를 넣도록 함.
            if (weadayhis == null || weadayhis.getSkyval() == null || weadayhis.getPrecval() == null
                    || weadayhis.getRainval() == null || weadayhis.getWindval() == null) {
                List<Weadayhis> weathers = weadayhisRepository.getWeather(user.getPwrInfo(pwrNo).getGridX(), user.getPwrInfo(pwrNo).getGridY(), strDate, strDate, hour.getHour());
                List<Weadayhis> revWeathers = new ArrayList<>(weathers);
                Collections.reverse(revWeathers);
                int sky = -1, prec = -1, rain = -1, wind = -1;
                if (weadayhis != null) {
                    sky = weadayhis.getSkyval() == null ? -1 : weadayhis.getSkyval();
                    prec = weadayhis.getPrecval() == null ? -1 : weadayhis.getPrecval();
                    rain = weadayhis.getRainval() == null ? -1 : weadayhis.getRainval();
                    wind = weadayhis.getWindval() == null ? -1 : weadayhis.getWindval();
                }

                for (Weadayhis wed : revWeathers) {
                    if (wed == null) continue;
                    if (weadayhis == null)
                        weadayhis = wed;

                    if (sky < 0 && wed.getSkyval() != null) {
                        sky = wed.getSkyval();
                        weadayhis.setSkyval(sky);
                    }
                    if (prec < 0 && wed.getPrecval() != null) {
                        prec = wed.getPrecval();
                        weadayhis.setPrecval(prec);
                    }
                    if (rain < 0 && wed.getRainval() != null) {
                        rain = wed.getRainval();
                        weadayhis.setRainval(rain);
                    }
                    if (wind < 0 && wed.getWindval() != null) {
                        wind = wed.getWindval();
                        weadayhis.setWindval(wind);
                    }
                    if (sky > -1 && prec > -1 && rain > -1 && wind > -1) {
                        break;
                    }
                }
            }
        }
        catch (Exception e) {
            System.out.println("getWeadayhis ERROR : " + e.getMessage());
            log.error("getWeadayhis ERROR : " + e.getMessage());
            return new WeadayhisDto();
        }

//        Weadayhis weadayhis = weadayhisRepository.findTopByLatXAndLonYAndEvtdateAndEvthour(user.getPwrInfo(pwrNo).getGridX(), user.getPwrInfo(pwrNo).getGridY(), strDate, strHour);
        return weadayhis == null ? new WeadayhisDto() : new WeadayhisDto(weadayhis);
    }

    // 발전소 보고서 출력
    public void createReport(String path, UsrInfoDto user, String pwrId, List<String> ivtIds, LocalDate startDate, LocalDate endDate, String dataType) {
        Runtime rt = Runtime.getRuntime();
        Process p = null;

        String param = "csv " + path + " " + user.getUntid() + " " + user.getCstid() + " "
                + (pwrId.isEmpty() ? "-" : pwrId) + " "
                + (ivtIds.isEmpty() ? "-" : String.join(",", ivtIds)) + " "
                + startDate + " " + endDate + " " + dataType;

        try {
            String exePath = CommonUtil.published ? "/root/server/exe/ReportMaker " : "./exe/ReportMaker ";
            // 실행
            p = rt.exec(exePath + param);

            // [ WINDOWS ]
//            p = rt.exec("./exe/ReportMaker " + param);
            // [ LINUX ]
//            p = rt.exec("/root/server/exe/ReportMaker " + param);

//            if (!p.waitFor(60, TimeUnit.MINUTES)) {
//                p.destroy();
//                System.out.println("[createReport] Process Destroy!!");
//            }
            p.waitFor(2400, TimeUnit.SECONDS);
        } catch (IOException | InterruptedException e) {
            if (p != null) {
                p.destroy();
                System.out.println("[createReport] Catch Destroy!!");
            }

            log.error("createReport ERROR : " + e.getMessage());
//            throw new RuntimeException(e);
        } finally {
            if (p != null && p.exitValue() != 0) {
                p.destroy();
            }
        }
    }
}
