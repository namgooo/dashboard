package Grandsun.Dashboard.Dto;

import Grandsun.Dashboard.Config.Util.CommonUtil;
import Grandsun.Dashboard.Entity.ChartWeather;
import Grandsun.Dashboard.Entity.GenChart;
import Grandsun.Dashboard.Entity.IvtGenChart;
import Grandsun.Dashboard.Entity.Weadayhis;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;


@Getter
@Setter
public class IvtGenChartDto {
    private String untid = "";
    // AXIS
    private List<String> listAxis;
//    private HashMap< String, ArrayList<Float> > mapSeries = new HashMap<>();

//    private HashMap<String, String> mapIvtPwrnm = new HashMap<>();
//    private HashMap<String, HashMap<String, ArrayList<Float>>> mapIvtChart = new HashMap<>();
    // KEY : IVTID / VALUE : PWRNM
    private HashMap<String, String> mapIvtPwrnm = new HashMap<>();
    // KEY : IVTID / VALUE - KEY : AXIS / VALUE : TPG
    private SortedMap<String, SortedMap<String, Float>> mapIvtChart = new TreeMap<>();
    // IVTID, AXIS, PWRNM(STATIONNO), TPG
    // 발전현황에 Percent
    private SortedMap<String, String> mapWeather = new TreeMap<>();

    public IvtGenChartDto() {

    }

    public IvtGenChartDto(List<IvtGenChart> genList) {
        if (genList == null || genList.isEmpty())
            return;

        // 없는 날짜는 발전량을 0으로 해서 집어넣어줘야 함
        // 새로운 배열을 생성해서 날짜를 우선으로 해서 넣도록 하자.
        // 시작일부터 종료일까지 or 시작 시간부터 종료시간까지
        untid = genList.get(0).getUntid() == null ? "" : genList.get(0).getUntid();
        HashSet<String> setAxis = new HashSet<>();
        //
        for (IvtGenChart gen : genList) {
            setAxis.add(gen.getAxis());
        }
        listAxis = new ArrayList<>(setAxis);
        Collections.sort(listAxis);

        for (IvtGenChart gen : genList) {
            String strId = gen.getIvtid() == null ? "" : gen.getIvtid();
            if (mapIvtPwrnm.get(strId) == null) {
                String strNm = gen.getPwrnm() == null ? "" : gen.getPwrnm().replace("태양광", "")
                        .replace("발전소", "").trim()
                        + "(" + gen.getStationno() + ")";
                mapIvtPwrnm.put(strId, strNm);
            }

            if (mapIvtChart.get(strId) == null) {
                mapIvtChart.put(strId, new TreeMap<>());
                for (String axis : listAxis) {
                    mapIvtChart.get(strId).put(axis, 0.f);
                }
            }

            mapIvtChart.get(strId).put(gen.getAxis() == null ? "" : gen.getAxis(),
                    gen.getTpg() == null ? 0 : gen.getTpg());
        }
    }

//    public List<String> getAxisList(Integer select, LocalDate start, LocalDate end) {
//        HashSet<String> axisSet = new HashSet<>();
//        switch (select) {
//            case 1 :
//                for (int i = 5; i <= 20 ; i++) {
//                    axisSet.add(String.format("%02d:00", i));
//                }
//                break;
//            case 4:
//                int nStart = start.getYear() * 12 + start.getMonthValue();
//                int nEnd = end.getYear() * 12 + end.getMonthValue();
//                for (int i = nStart - 1; i < nEnd; i++) {
//                    axisSet.add(String.format("%04d-%02d", i / 12, i % 12 + 1));
//                }
//                break;
//            default: // 2,3
//                long nGap = ChronoUnit.DAYS.between(start, end);
////                LocalDate offset = start;
//                for (int i = 0; i <= nGap; i++) {
//                    LocalDate offset = start.plusDays(i);
//                    axisSet.add(String.format("%04d-%02d-%02d", offset.getYear(), offset.getMonthValue(), offset.getDayOfMonth()));
//                }
//                break;
//        }
//
//        List<String> axises = new ArrayList<>(axisSet);
//        Collections.sort(axises);
//        return axises;
//    }

    public IvtGenChartDto(List<IvtGenChart> genList, Integer select, LocalDate start, LocalDate end) {
        listAxis = CommonUtil.getChartAxis(select, start, end);
        if (genList == null || genList.isEmpty())
            return;

        untid = genList.get(0).getUntid() == null ? "" : genList.get(0).getUntid();
        for (IvtGenChart gen : genList) {
            String strId = gen.getIvtid() == null ? "" : gen.getIvtid();
            if (mapIvtPwrnm.get(strId) == null) {
                String strNm = gen.getPwrnm() == null ? "" : gen.getPwrnm().replace("태양광", "")
                        .replace("발전소", "").trim()
                        + "(" + gen.getStationno() + ")";
                mapIvtPwrnm.put(strId, strNm);
            }

            if (mapIvtChart.get(strId) == null) {
                mapIvtChart.put(strId, new TreeMap<>());
                for (String axis : listAxis) {
                    mapIvtChart.get(strId).put(axis, 0.f);
                }
            }

            if (mapIvtChart.get(strId) != null) {
                if (mapIvtChart.get(strId).get(gen.getAxis()) != null)
                    mapIvtChart.get(strId).put(gen.getAxis() == null ? "" : gen.getAxis(),
                            gen.getTpg() == null ? 0 : gen.getTpg());
            }
        }
    }

    public void setWeather(List<ChartWeather> list, int select) {
        if (list == null || list.isEmpty())
            return ;

        for (String axis : listAxis) {
            mapWeather.put(axis, "");
        }

        CommonUtil.setWeather(select, list, mapWeather);

//        for (ChartWeather weather : list) {
//            // axis 가 4자리보다 크면 시간을 임의로 주간으로 설정
//            String image;
//            if (weather.getAxis().contains(":")) {
//                int hour = Integer.parseInt(weather.getAxis().substring(0, 2));
//                image = CommonUtil.getWeatherImage(hour, weather.getSkyval(), weather.getPrecval());
//            }
//            else {
//                image = CommonUtil.getWeatherImage(12, weather.getSkyval(), weather.getPrecval());
//            }
//
//            if (mapWeather.get(weather.getAxis()) != null)
//                mapWeather.put(weather.getAxis(), image);
//
////            int hour = Integer.parseInt(weather.getEvthour().substring(0, 2));
////            mapWeather.put(weadayhis.getEvthour().substring(0, 2) + ":00",
////                    CommonUtil.getWeatherImage(hour, weadayhis.getSkyval(), weadayhis.getPrecval()));
//        }
    }

//        System.out.println(listAxis);
//        System.out.println(mapIvtPwrnm);
//        System.out.println(mapIvtChart);

//        for (HashMap<String, Float> mapChart : mapIvtChart.values()) {
//            ArrayList<String> arrKey = new ArrayList<>(mapChart.keySet());
//            Collections.sort(arrKey);
//        }



        // genList 를 한바퀴 돌면서 LISTAXIS 전체를 구한다.

        // MAP 정렬하는 방법
//        List<String> employeeByKey = new ArrayList<>(map.keySet());
//        Collections.sort(employeeByKey);
//        series: [
//            {
//                name: "INV 1",
//                data: [10, 20, 15, 25, 20, 30, 20]
//            },
//            {
//                name: "INV 2",
//                data: [0, 15, 10, 30, 15, 35, 25]
//            },
//            {
//                name: "INV 3",
//                data: [5, 10, 15, 35, 10, 40, 0]
//            }
//        ],


//        xaxis: {
//            type: "string",
//            categories: ["Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"],
//            tooltip: {
//                enabled: !1
//            },
//            axisBorder: {
//                show: !1
//            }
//        },

        // AXIS 가 Key 가 되어야 함.
        // PWRNM 은 subKey 가 되어야 함.
        // tpg 가
//        for (IvtGenChart gen : genList) {
//            String strAxis = gen.getAxis();
//            String strPwrnm = gen.getPwrnm().replace("태양광", "").replace("발전소", "").trim()
//                            + "(" + gen.getStationno() + ")";
//            Float fTpg = gen.getTpg();
//
//
//        }
//
//        HashSet<String> setAxis = new HashSet<>();
//        for (IvtGenChart gen : genList) {
//            String strPwrnm = gen.getPwrnm().replace("태양광", "").replace("발전소", "").trim();
//            String key = strPwrnm + "(" + gen.getStationno() + ")";
////            String key = gen.getIvtid();
//            if (mapSeries.get(key) == null) {
//                mapSeries.put(key, new ArrayList<>());
//            }
//
//            mapSeries.get(key).add(gen.getTpg());
//            setAxis.add(gen.getAxis());
//        }
//        listAxis = new ArrayList<>(setAxis);

//        untid = genList.get(0).getUntid();
//        HashSet<String> setAxis = new HashSet<>();
//        for (IvtGenChart gen : genList) {
//            String strPwrnm = gen.getPwrnm().replace("태양광", "").replace("발전소", "").trim();
//            String key = strPwrnm + "(" + gen.getStationno() + ")";
////            String key = gen.getIvtid();
//            if (mapSeries.get(key) == null) {
//                mapSeries.put(key, new ArrayList<>());
//            }
//
//            mapSeries.get(key).add(gen.getTpg());
//            setAxis.add(gen.getAxis());
//        }
//        listAxis = new ArrayList<>(setAxis);
//    }

//    public void setWeather(List<Weadayhis> list) {
//        for (Weadayhis weadayhis : list) {
//            int hour = Integer.parseInt(weadayhis.getEvthour().substring(0, 2));
//            mapWeather.put(weadayhis.getEvthour().substring(0, 2) + ":00",
//                    CommonUtil.getWeatherImage(hour, weadayhis.getSkyval(), weadayhis.getPrecval()));
//        }
//    }


}
