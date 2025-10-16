package Grandsun.Dashboard.Config.Util;

import Grandsun.Dashboard.Entity.ChartWeather;
import groovyjarjarantlr4.v4.codegen.model.SrcOp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.*;

public class CommonUtil {

    // [ WINDOWS - false or LINUX - true ]
    public static boolean published = false;

    // 윈도우와 리눅스의 시간대가 맞지 않아서 사용하는 임시함수
    public static LocalDate getToday() {
        LocalDate date = LocalDate.now();
//        LocalDate date = LocalDate.of(2024, 11, 3);

//        LocalDate date;
//        if (os.contains("win")) {
//            date = LocalDate.now();
//        }
//        else {
//            LocalDateTime dt = LocalDateTime.now().plusHours(9);
//            date = LocalDate.of(dt.getYear(), dt.getMonthValue(), dt.getDayOfMonth());
//        }

        return date;
    }

    // 윈도우와 리눅스의 시간대가 맞지 않아서 사용하는 임시함수
    public static LocalTime getTime() {
        LocalTime time = LocalTime.now();
//        LocalTime time = LocalTime.of(14, 5);

//        LocalTime time;
//        if (os.contains("win")) {
//            time = LocalTime.now();
//        }
//        else {
//            LocalDateTime dt = LocalDateTime.now().plusHours(9);
//            time = LocalTime.of(dt.getHour(), dt.getMinute());
//        }

        return time;
    }

    public static LocalDate getDate(String datetime) {
        String [] param = datetime.substring(0, 10).split("-");
        return LocalDate.of(Integer.parseInt(param[0]), Integer.parseInt(param[1]), Integer.parseInt(param[2]));
    }

    public static LocalTime getTime(String datetime) {
        String [] param = datetime.substring(11, 19).split(":");
        return LocalTime.of(Integer.parseInt(param[0]), Integer.parseInt(param[1]), Integer.parseInt(param[2]));
    }

    public static List<String> getDateElementList(String datetime) {
        List<String> params = new ArrayList<>(Arrays.stream(datetime.substring(0, 10).split("-")).toList()); // Arrays.stream(datetime.substring(0, 10).split("-")).toList();
        params.addAll(Arrays.stream(datetime.substring(11, 19).split(":")).toList());
        return params;
    }

    public static Integer getDateElement(int index, String datetime) {
        List<String> params = getDateElementList(datetime);
        return Integer.parseInt(params.get(index));
    }

    public static List<String> getChartAxis(int select, LocalDate start, LocalDate end) {
        HashSet<String> axisSet = new HashSet<>();
        switch (select) {
            case 1 :
                for (int i = 5; i <= 20 ; i++) {
                    axisSet.add(String.format("%02d:00", i));
                }
                break;
            case 4:
                int nStart = start.getYear() * 12 + start.getMonthValue();
                int nEnd = end.getYear() * 12 + end.getMonthValue();
                for (int i = nStart - 1; i < nEnd; i++) {
                    axisSet.add(String.format("%04d-%02d", i / 12, i % 12 + 1));
                }
                break;
            default: // 2,3
                long nGap = ChronoUnit.DAYS.between(start, end);
//                LocalDate offset = start;
                for (int i = 0; i <= nGap; i++) {
                    LocalDate offset = start.plusDays(i);
                    axisSet.add(String.format("%04d-%02d-%02d", offset.getYear(), offset.getMonthValue(), offset.getDayOfMonth()));
                }
                break;
        }

        List<String> axises = new ArrayList<>(axisSet);
        Collections.sort(axises);
        return axises;
    }

    // 데이터가 없을 경우 없는 데이터를 채우기 위한 함수..
    public static String checkImageNight(String image, int hour) {
        if (6 < hour && hour < 19)
            image = image.replace("night", "sun");

        return image;
    }

    public static String getWeatherImage(int hour, int skyval, int precval) {
        boolean bNight = false;
//        int hour = Integer.parseInt(evthour);
        if (hour < 7 || hour > 18)
            bNight = true;

        String sky = switch (skyval) {
            case 1, 2 -> switch (precval) {
                case 1, 4 -> bNight ? "/images/weather/night_r.svg" : "/images/weather/sun_r.svg"; // 비
                case 2 -> bNight ? "/images/weather/night_rs.svg" : "/images/weather/sun_rs.svg"; // 비, 눈
                case 3 -> bNight ? "/images/weather/night_s.svg" : "/images/weather/sun_s.svg"; // 눈
                default -> bNight ? "/images/weather/night.svg" : "/images/weather/sun.svg"; // 없음
            };
            case 3 -> switch (precval) {
                case 1, 4 -> bNight ? "/images/weather/nightcloud_r.svg" : "/images/weather/suncloud_r.svg";
                case 2 -> bNight ? "/images/weather/nightcloud_rs.svg" : "/images/weather/suncloud_rs.svg";
                case 3 -> bNight ? "/images/weather/nightcloud_s.svg" : "/images/weather/suncloud_s.svg";
                default -> bNight ? "/images/weather/nightcloud.svg" : "/images/weather/suncloud.svg";
            };
            case 4 -> switch (precval) {
                case 1, 4 -> bNight ? "/images/weather/nightcloud_r.svg" : "/images/weather/cloud_r.svg";
                case 2 -> bNight ? "/images/weather/nightcloud_rs.svg" : "/images/weather/cloud_rs.svg";
                case 3 -> bNight ? "/images/weather/nightcloud_s.svg" : "/images/weather/cloud_s.svg";
                default -> bNight ? "/images/weather/nightcloud.svg" : "/images/weather/cloud.svg";
            };
            // -1 이 왔을때 처리 .. 데이터가 없다는 경고 이미지 추가해야 됨.
            default -> bNight ? "/images/weather/night.svg" : "/images/weather/sun.svg";
        };

        return sky;
    }

    public static void setWeather(int select, List<ChartWeather> list, Map<String, String> mapWeather) {
        if (list == null || list.isEmpty()) {
            mapWeather.clear();
            return ;
        }

        if (select == 1) {
            // 제일 상위의 데이터를 추출
            String tempImage = "/images/weather/sun.svg";
            int sky = -1, prec = -1;
            for (ChartWeather weather : list) {
                if (weather.getSkyval() != null)
                    sky = weather.getSkyval();
                if (weather.getPrecval() != null)
                    prec = weather.getPrecval();

                if (mapWeather.get(weather.getAxis()) == null)
                    continue;

                int hour = Integer.parseInt(weather.getAxis().substring(0, 2));
                String image = CommonUtil.getWeatherImage(hour
                        , weather.getSkyval() == null ? sky : weather.getSkyval()
                        , weather.getPrecval() == null ? prec : weather.getPrecval());

                mapWeather.put(weather.getAxis(), image);
                tempImage = image;

//                if (mapWeather.get(weather.getAxis()) != null) {
//                    mapWeather.put(weather.getAxis(), image);
//                    tempImage = image;
//                }
            }

            // mapWeather 에 비어 있는 부분을 채워야 함
            String maxAxis = list.get(list.size() - 1).getAxis();
            for (String axis : mapWeather.keySet()) {
                if (mapWeather.get(axis).isEmpty()) {
                    int hour = Integer.parseInt(axis.substring(0, 2));
                    mapWeather.put(axis, CommonUtil.checkImageNight(tempImage, hour));
                }
                else {
                    tempImage = mapWeather.get(axis);
                }

                if (axis.equals(maxAxis))
                    break;
            }
        }
        else  {
            for (ChartWeather weather : list) {
                String image = CommonUtil.getWeatherImage(12, weather.getSkyval(), weather.getPrecval());
                if (mapWeather.get(weather.getAxis()) != null)
                    mapWeather.put(weather.getAxis(), image);
            }
        }
    }
}
