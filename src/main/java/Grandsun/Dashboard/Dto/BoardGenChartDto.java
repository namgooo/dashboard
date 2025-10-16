package Grandsun.Dashboard.Dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.SortedMap;
import java.util.TreeMap;

@Getter
@Setter
public class BoardGenChartDto {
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

    private String sunrise = "06시 00분";
    private String sunset = "20시 00분";

    private SortedMap<String, Float> mapChart = new TreeMap<>();
    private SortedMap<String, String> mapWeather = new TreeMap<>();

    public BoardGenChartDto() {

    }

    public BoardGenChartDto(BoardGenDto board, GenChartDto chart) {
        if (board == null) return ;
        pwrnm = board.getPwrnm() == null ? "" : board.getPwrnm();
        tempval = board.getTempval() == null ? 0 : board.getTempval();
        tempmin = board.getTempmin() == null ? 0 : board.getTempmin();
        sky = board.getSky() == null ? "" : board.getSky();
        outp = board.getOutp();
        totalco2 = board.getTotalco2();
        capacity = board.getCapacity();
        prevcpg = board.getPrevcpg();
        todaycpg = board.getTodaycpg();
        weekcpg = board.getWeekcpg();
        monthcpg = board.getMonthcpg();
        yearcpg = board.getYearcpg();
        accmcpg = board.getAccmcpg();
        prevgentime = board.getPrevgentime();
        todaygentime = board.getTodaygentime();
        weekgentime = board.getWeekgentime();
        monthgentime = board.getMonthgentime();
        yeargentime = board.getYeargentime();

        if (chart == null) return ;
        mapChart = chart.getMapChart();
        mapWeather = chart.getMapWeather();
    }

    public void setSunriseset(String sValue) {
        if (sValue == null || sValue.isEmpty())
            return ;

        String [] values = sValue.split(",");
        int offset = 0;
        for (String value : values) {
            if (value != null && !value.isEmpty()) {
                switch (offset) {
                    case 0 : sunrise = value; break;
                    case 1 : sunset = value; break;
                }
            }

            offset++;
        }
    }
}
