package Grandsun.Dashboard.Dto;

import Grandsun.Dashboard.Entity.GenPower;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GenPowerDto {

    private String untid = ""; // 발전소id
    private String evtdate = ""; // 데이터 발생 일자
    private float prevcpg = 0; // 전날 발전량
    private float prevgentime = 0; // 전날 발전 시간
    private float todaycpg = 0; // 금일 발전량
    private float todaygentime = 0; // 금일 발전 시간
    private float weekcpg = 0; // 금주 발전량
    private float weekgentime = 0; // 금주 발전 시간
    private float monthcpg = 0; // 금월 발전량
    private Integer monthdays = 0; // 금월 발전 일
    private float monthgentime = 0; // 금월 발전 시간
    private float yearcpg = 0; // 금년도 발전량
    private Integer yeardays = 0; // 금년도 일
    private float yeargentime = 0; // 금년도 발전 시간
    private float accmcpg = 0; // 누적 발전량
    private float capacity = 0; // 저장 용량

    public GenPowerDto() {

    }

    public GenPowerDto(GenPower genPower) {

        // genPower가 null이면 종료(아래 코드 진행 X)
        if (genPower == null)
            return ;

        untid = genPower.getUntid() == null ? "" : genPower.getUntid();
        evtdate = genPower.getEvtdate() == null ? "" : genPower.getEvtdate();
        prevcpg = genPower.getPrevcpg() == null ? 0 : genPower.getPrevcpg();
        prevgentime = genPower.getPrevgentime() == null ? 0 : genPower.getPrevgentime();
        todaycpg = genPower.getTodaycpg() == null ? 0 : genPower.getTodaycpg();
        todaygentime = genPower.getTodaygentime() == null ? 0 : genPower.getTodaygentime();
        weekcpg = genPower.getWeekcpg() == null ? 0 : genPower.getWeekcpg();
        weekgentime = genPower.getWeekgentime() == null ? 0 : genPower.getWeekgentime();
        monthcpg = genPower.getMonthcpg() == null ? 0 : genPower.getMonthcpg();
        monthgentime = genPower.getMonthgentime() == null ? 0 : genPower.getMonthgentime();
        yearcpg = genPower.getYearcpg() == null ? 0 : genPower.getYearcpg();
        yeargentime = genPower.getYeargentime() == null ? 0 : genPower.getYeargentime();
        accmcpg = genPower.getAccmcpg() == null ? 0 : genPower.getAccmcpg();
        capacity = genPower.getCapacity() == null ? 0 : genPower.getCapacity();
    }
}
