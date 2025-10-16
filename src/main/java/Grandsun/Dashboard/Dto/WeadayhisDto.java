package Grandsun.Dashboard.Dto;

import Grandsun.Dashboard.Config.Util.CommonUtil;
import Grandsun.Dashboard.Entity.Weadayhis;
import jakarta.persistence.Column;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

@Getter
@Setter
public class WeadayhisDto {

    private String evtdate = ""; 
    private String evthour = "";
    private Integer latX = 0; // 경도
    private Integer lonY = 0; // 위도
    private Integer year = 0; // 년
    private Integer month = 0; // 월
    private Integer day = 0; // 일
    private Integer tempval = 0; // 온도
    private Integer rainval = 0; // 1시간 강수량
    private Integer humival = 0; // 습도
    private Integer precval = 0; // 강수형태
    private Integer windval = 0; // 풍속
    private Integer skyval = 0; // 하늘상태(1:맑음 / 3:구름많음 / 4:흐림)
    private Integer vecval = 0; // 풍향
    private String sno = ""; // 1시간 적설량
    private String usetype = ""; // 사용 타입
    private LocalDateTime upddatime = null; // 업데이트 일시
    private String sky = "/images/weather/sun.svg"; // 날씨 아이콘


    public WeadayhisDto() {
        // "yyyyMMdd" 형식으로 오늘 날짜 가져오기
        evtdate = CommonUtil.getToday().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        // 오늘 날짜에서 시(hour)만 가져오기
        int hour = LocalTime.now().getHour();
        // 시간이 7보다 작거나 18보다 크면 해당 이미지
        if (hour < 7 || hour > 18)
            sky = "/images/weather/night.svg";
        // 아니면 해당 이미지
        else
            sky = "/images/weather/sun.svg";
    }

    public WeadayhisDto(Weadayhis weadayhis) {
        // weadayhis 객체가 null이면 종료(아래 코드 진행 X)
        if (weadayhis == null)
            return ;
        // DB 값이 null이면 "" 으로 처리
        evtdate = weadayhis.getEvtdate() == null ? "" : weadayhis.getEvtdate();
        // DB 값이 null이면 "" 으로 처리하고 문자열에서 시(hour)만 추출
        evthour = weadayhis.getEvthour() == null ? "" : weadayhis.getEvthour().substring(0, 2);
        // DB 값이 null이면 0 으로 처리
        latX = weadayhis.getLatX() == null ? 0 : weadayhis.getLatX();
        // DB 값이 null이면 0 으로 처리
        lonY = weadayhis.getLonY() == null ? 0 : weadayhis.getLonY();
        // DB 값이 null이면 0 으로 처리
        year = weadayhis.getYear() == null ? 0 : weadayhis.getYear();
        // DB 값이 null이면 0 으로 처리
        month = weadayhis.getMonth() == null ? 0 : weadayhis.getMonth();
        // DB 값이 null이면 0 으로 처리
        day = weadayhis.getDay() == null ? 0 : weadayhis.getDay();
        // DB 값이 null이면 0 으로 처리
        tempval = weadayhis.getTempval() == null ? 0 : weadayhis.getTempval();
        // DB 값이 null이면 0 으로 처리
        rainval = weadayhis.getRainval() == null ? 0 : weadayhis.getRainval();
        // DB 값이 null이면 0 으로 처리
        humival = weadayhis.getHumival() == null ? 0 : weadayhis.getHumival();
        // DB 값이 null이면 0 으로 처리
        precval = weadayhis.getPrecval() == null ? 0 : weadayhis.getPrecval();
        // DB 값이 null이면 0 으로 처리
        windval = weadayhis.getWindval() == null ? 0 : weadayhis.getWindval();
        // DB 값이 null이면 0 으로 처리
        skyval = weadayhis.getSkyval() == null ? 0 : weadayhis.getSkyval();
        // DB 값이 null이면 0 으로 처리
        vecval = weadayhis.getVecval() == null ? 0 : weadayhis.getVecval();
        // DB 값이 null이면 - 으로 처리
        sno = weadayhis.getSno() == null ? "-" : weadayhis.getSno();
        // DB 값이 null이면 "" 으로 처리
        usetype = weadayhis.getUsetype() == null ? "" : weadayhis.getUsetype();
        // 업데이트 시간 가져오기
        upddatime = weadayhis.getUpddatime();
        // 시간대와 날씨 상태를 기준으로 적절한 이미지 경로 변경
        sky = CommonUtil.getWeatherImage(Integer.parseInt(evthour), skyval, precval);

    }
}
