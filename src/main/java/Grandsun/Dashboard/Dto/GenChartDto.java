package Grandsun.Dashboard.Dto;

import Grandsun.Dashboard.Config.Util.CommonUtil;
import Grandsun.Dashboard.Entity.ChartWeather;
import Grandsun.Dashboard.Entity.GenChart;
import Grandsun.Dashboard.Entity.Weadayhis;
import Grandsun.Dashboard.Repository.WeadayhisRepository;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Getter
@Setter
public class GenChartDto {

    private String untid = "";
//    private ArrayList<String> listAxis = new ArrayList<>();
//    private ArrayList<Float> listSeries = new ArrayList<>();
    private SortedMap<String, Float> mapChart = new TreeMap<>();
    private SortedMap<String, String> mapWeather = new TreeMap<>();

    public GenChartDto() {

    }
    public GenChartDto(List<GenChart> genList) {
        if (genList == null || genList.isEmpty())
            return ;

        untid = genList.get(0).getUntid();
        for (GenChart gen : genList) {
            String strAxis = gen.getAxis() == null ? "" : gen.getAxis();
            mapChart.put(strAxis, gen.getTpg() == null ? 0 : gen.getTpg());
        }
    }

    public GenChartDto(List<GenChart> genList, Integer select, LocalDate start, LocalDate end) {
        List<String> listAxis = CommonUtil.getChartAxis(select, start, end);
        for (String axis : listAxis) {
            mapChart.put(axis, 0.f);
        }

        if (genList == null || genList.isEmpty())
            return ;

        untid = genList.get(0).getUntid();
        for (GenChart gen : genList) {
            String strAxis = gen.getAxis() == null ? "" : gen.getAxis();
            if (mapChart.get(strAxis) != null)
                mapChart.put(strAxis, gen.getTpg() == null ? 0 : gen.getTpg());
        }
    }

//    public void setWeather(List<Weadayhis> list) {
//        for (Weadayhis weadayhis : list) {
//            int hour = Integer.parseInt(weadayhis.getEvthour().substring(0, 2));
//            mapWeather.put(weadayhis.getEvthour().substring(0, 2) + ":00",
//                    CommonUtil.getWeatherImage(hour, weadayhis.getSkyval(), weadayhis.getPrecval()));
//        }
//    }

    public void setWeather(List<ChartWeather> list, int select) {
        if (list == null || list.isEmpty())
            return ;

        for (String axis : mapChart.keySet()) {
            mapWeather.put(axis, "");
        }

        CommonUtil.setWeather(select, list, mapWeather);

//        if (select == 1) {
//            // 제일 상위의 데이터를 추출
//            String tempImage = null;
//            int sky = -1, prec = -1;
//            for (ChartWeather weather : list) {
//                if (weather.getSkyval() != null) sky = weather.getSkyval();
//                if (weather.getPrecval() != null) prec = weather.getPrecval();
//
//                int hour = Integer.parseInt(weather.getAxis().substring(0, 2));
//                String image = CommonUtil.getWeatherImage(hour
//                        , weather.getSkyval() == null ? sky : weather.getSkyval()
//                        , weather.getPrecval() == null ? prec : weather.getPrecval());
//                if (mapWeather.get(weather.getAxis()) != null) {
//                    mapWeather.put(weather.getAxis(), image);
//                    tempImage = image;
//                }
//            }
//
//            // mapWeather 에 비어 있는 부분을 채워야 함
//            String maxAxis = list.get(list.size() - 1).getAxis();
//            for (String axis : mapWeather.keySet()) {
//                if (mapWeather.get(axis).isEmpty()) {
//                    int hour = Integer.parseInt(axis.substring(0, 2));
//                    mapWeather.put(axis, CommonUtil.checkImageNight(tempImage, hour));
//                }
//                else {
//                    tempImage = mapWeather.get(axis);
//                }
//
//                if (axis.equals(maxAxis))
//                    break;
//            }
//        }
//        else  {
//            for (ChartWeather weather : list) {
//                String image = CommonUtil.getWeatherImage(12, weather.getSkyval(), weather.getPrecval());
//                if (mapWeather.get(weather.getAxis()) != null)
//                    mapWeather.put(weather.getAxis(), image);
//            }
//        }

//        for (ChartWeather weather : list) {
//            String image;
//            if (weather.getAxis().contains(":")) { // 시간일 경우.. 시간일 경우에만 데이터가 해당됨.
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

//    public void setWeather(List<ChartWeather> list) {
//        for (ChartWeather weather : list) {
//            // axis 가 4자리보다 크면 시간을 임의로 주간으로 설정
////            String image;
////            if (weather.getAxis().contains(":")) {
////                int hour = Integer.parseInt(weather.getAxis().substring(0, 2));
////                image = CommonUtil.getWeatherImage(hour, weather.getSkyval(), weather.getPrecval());
////            }
////            else {
////                image = CommonUtil.getWeatherImage(12, weather.getSkyval(), weather.getPrecval());
////            }
//
//            int hour = 12;
//            if (weather.getAxis().contains(":"))
//                hour = Integer.parseInt(weather.getAxis().substring(0, 2));
//
//            String image = CommonUtil.getWeatherImage(hour, weather.getSkyval(), weather.getPrecval());
//            mapWeather.put(weather.getAxis(), image);
//
////            int hour = Integer.parseInt(weather.getEvthour().substring(0, 2));
////            mapWeather.put(weadayhis.getEvthour().substring(0, 2) + ":00",
////                    CommonUtil.getWeatherImage(hour, weadayhis.getSkyval(), weadayhis.getPrecval()));
//        }
//    }
}
