package Grandsun.Dashboard.Dto;

import Grandsun.Dashboard.Entity.GenChart;
import Grandsun.Dashboard.Entity.GenSecure;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.SortedMap;
import java.util.TreeMap;

@Getter
@Setter
public class BoardSecureGenDto {

    // 조회 데이터목록
    // - 발전소 목록(발전소명, 발전소 주소).. 지역으로 그룹을 지으면 발전소 목록을 뽑을수가 없음..
    // -- 발전소 그룹으로 뽑아서 내부에서 계산을 하도록 할지.. 쿼리를 하나 더 만들어서 2번 돌릴지.. 생각해보기.
    // - 월별 발전시간
    // - 월별 시간벌 발전시간

    // 전체 평균 발전시간 - 차트
    private float gentimeavg = 0.f;
    // 사용된 발전소 목록
    private SortedMap<String, ArrayList<String>> mapPwrs = new TreeMap<>();
    // 발전시간 - 지도, 차트
    private SortedMap<String, Float> mapGentime = new TreeMap<>();
    // 발전량 - 차트
    private SortedMap<String, Float> mapGenCpg = new TreeMap<>();
    // 시간별 발전시간 - 차트
    private SortedMap<String, SortedMap<String, Float>> mapGentimeHour = new TreeMap<>();

//    private float gentimeavg = 0;
//    private float gentpgtotal = 0;
//    private long genpayofftotal = 0;
//    private String weatheravg = "";

//    private SortedMap<String, Float> mapChart = new TreeMap<>();
//    private SortedMap<String, Float> mapTpg = new TreeMap<>();
//    private SortedMap<String, Long> mapPay = new TreeMap<>();
//    private SortedMap<String, String> mapWeather = new TreeMap<>();

    public BoardSecureGenDto() {

    }

    // region, main
    public BoardSecureGenDto(List<GenSecure> genList) {
        setGentime(genList);
    }

    public BoardSecureGenDto(List<GenSecure> gens, List<GenSecure> pwrs) {
        setGentime(gens);
        setPwrs(pwrs);
    }

    public BoardSecureGenDto(List<GenSecure> gens, List<GenSecure> pwrs, List<GenSecure> times) {
        setGentime(gens);
        setPwrs(pwrs);
        setGentimeHour(times);
    }

//    public BoardGenSecureDto(List<GenSecure> genList) {
//        if (genList == null || genList.isEmpty())
//            return ;
//
//        pwraddr = genList.get(0).getPwraddr();
//        gridX = genList.get(0).getGridX();
//        gridY = genList.get(0).getGridY();
//
//        float totalGentime = 0;
//        int totalWeather = 0, count = 0;
//        for (GenSecure gen : genList) {
//            String strAxis = gen.getAxis() == null ? "" : gen.getAxis();
//            if (strAxis.isEmpty())
//                continue;
//
//            Float gentime = gen.getGentime();
//            if (gentime == null)
//                continue;
//
//            float gentpg = gen.getTpg() == null ? 0 : gen.getTpg();
//            gentpgtotal += gentpg;
//            mapTpg.put(strAxis, gentpg);
//
//            long genpayoff =  gen.getPayoff() == null ? 0 : gen.getPayoff();
//            genpayofftotal += genpayoff;
//            mapPay.put(strAxis, genpayoff);
//
//            count++;
//            totalGentime += gentime;
//            totalWeather += gen.getSkyval();
//            mapChart.put(strAxis, gentime);
//            mapWeather.put(strAxis, CommonUtil.getWeatherImage(12, gen.getSkyval(), gen.getPrecval()));
//        }
//
//        gentimeavg = (float) Math.round(totalGentime / count * 100) / 100;
//        weatheravg = CommonUtil.getWeatherImage(12, Math.round((float) totalWeather / count), 0);
//    }

    // 월별 발전시간
    // call DS_GET_SECURE_GENTIME_DAY('경기', '', '', '20240101', '20241231', '', -1, -1, 1, 0);
    public void setGentime(List<GenSecure> genList) {
        if (genList == null || genList.isEmpty())
            return ;

        float total = 0, count = 0;
        for (GenSecure gen : genList) {
            String axis = gen.getAxis();
            if (axis.length() < 5) axis = gen.getArea();
            Float gentime = gen.getGentime();
            mapGentime.put(axis, gentime);

            Float cpg = gen.getCpg();
            mapGenCpg.put(axis, cpg);

            total += gentime;
            count++;
        }

        gentimeavg = total / count;
    }

    // 발전소 정보 설정(발전소명, 발전소 용량, 발전소 주소)
    // call DS_GET_SECURE_GENTIME_DAY('경기', '', '', '20240101', '20241231', '', -1, -1, 0, 1);
    public void setPwrs(List<GenSecure> genList) {
        if (genList == null || genList.isEmpty())
            return ;

        for (GenSecure gen : genList) {
            String pwrnm = gen.getPwrnm();
            if (mapPwrs.get(pwrnm) == null) {
                mapPwrs.put(pwrnm, new ArrayList<>());
            }

            String pwrcapa = gen.getInspwr().toString();
            String pwraddr = gen.getPwraddr();
            mapPwrs.get(pwrnm).add(pwrcapa);
            mapPwrs.get(pwrnm).add(pwraddr);
        }
    }

    // 시간별 발전시간
    // call DS_GET_SECURE_GENTIME_HOUR('부산', '', '', '20240101', '20241231', '', -1, -1, 1, 0);
    public void setGentimeHour(List<GenSecure> genList) {
        if (genList == null || genList.isEmpty())
            return ;

        for (GenSecure gen : genList) {
            String axis = gen.getAxis();
            if (mapGentimeHour.get(axis) == null) {
                mapGentimeHour.put(axis, new TreeMap<>());
            }

            String hour = gen.getEvthh();
            float gentime = gen.getGentime();
            mapGentimeHour.get(axis).put(hour, gentime);
        }
    }
}
