package Grandsun.Dashboard.Dto;

import Grandsun.Dashboard.Config.Util.CommonUtil;
import Grandsun.Dashboard.Entity.GenOutput;
import Grandsun.Dashboard.Entity.GenPower;
import Grandsun.Dashboard.Entity.Weadayhis;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class BoardGenDto {

    private String pwrnm = "";
    private Integer tempval = 0;    // 온도
    private Integer tempmin = 0;
    private String sky = "images/weather/cloud.svg";     // 하늘상태(1:맑음 / 3:구름많음 / 4:흐림) // 없는 이미지로 변경

    private float outp = 0;
    private float totalco2 = 0;

    private float capacity = 0;
    private float prevcpg = 0;
    private float todaycpg = 0;
    private float weekcpg = 0;
    private float monthcpg = 0;
    private float yearcpg = 0;
    private float accmcpg = 0;

    private float prevgentime = 0;
    private float todaygentime = 0;
    private float weekgentime = 0;
    private float monthgentime = 0;
    private float yeargentime = 0;


    // totaldto - 하나로만 전달할때 형태.(ikea, denso)
    // multidto - 2개 이상 발전소 데이터가 전달될때 형태(TK, LOTTE)

    // 발전소별.. 각각 DTO 를 만들어서 multidto 에 각각 list 형태로 넣기.(발전소 개수가 유동적임)
    // 형태를 별도로 만들어서 list 에 담으면 별도의 형태에 데이터 추가가 용이함.(api server 기준)
    // - 날씨정보 : HOUR(시간), SKYVAL(하늘상태), TEMPVAL(온도), PRECVAL(강수형태), mintemp(최저온도)
    // - 현재상태 : OUTP(현재출력), TOTALCO2(CO2저감량)
    // - 발전량 : CAPACITY(설비용량), TODAYCPG(금일발전), ACCMCPG(누적발전)
    public BoardGenDto() {

    }

    public BoardGenDto(String pwrNm, Weadayhis weather, int minTemp, List<GenOutput> outs, GenPower gen) {
        pwrnm = pwrNm;
        tempmin = minTemp;

        if (weather != null) {
            tempval = weather.getTempval() == null ? 0 : weather.getTempval();

            sky = CommonUtil.getWeatherImage(CommonUtil.getTime().getHour()
//                    weather.getEvthour() == null ? 12 : Integer.parseInt(weather.getEvthour()) / 100
                    , weather.getSkyval() == null ? -1 : weather.getSkyval()
                    , weather.getPrecval() == null ? -1 : weather.getPrecval());
            sky = sky.substring(1);
        }

        if (outs != null) {
            for (GenOutput out : outs) {
                if (out == null) continue;
                outp = outp + (out.getOutp() == null ? 0 : out.getOutp());
                totalco2 = totalco2 + (out.getTotalco2() == null ? 0 : out.getTotalco2());
            }
        }

        if (gen != null) {
            capacity = gen.getCapacity() == null ? 0 : gen.getCapacity();
            prevcpg = gen.getPrevcpg() == null ? 0 : gen.getPrevcpg();
            todaycpg = gen.getTodaycpg() == null ? 0 : gen.getTodaycpg();
            weekcpg = gen.getWeekcpg() == null ? 0 : gen.getWeekcpg();
            monthcpg = gen.getMonthcpg() == null ? 0 : gen.getMonthcpg();
            yearcpg = gen.getYearcpg() == null ? 0 : gen.getYearcpg();
            accmcpg = gen.getAccmcpg() == null ? 0 : gen.getAccmcpg();

            prevgentime = gen.getPrevgentime() == null ? 0 : gen.getPrevgentime();
            todaygentime = gen.getTodaygentime() == null ? 0 : gen.getTodaygentime();
            weekgentime = gen.getWeekgentime() == null ? 0 : gen.getWeekgentime();
            monthgentime = gen.getMonthgentime() == null ? 0 : gen.getMonthgentime();
            yeargentime = gen.getYeargentime() == null ? 0 : gen.getYeargentime();
        }
    }
}
