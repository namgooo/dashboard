package Grandsun.Dashboard.Dto;

import Grandsun.Dashboard.Entity.ChartWeather;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.SortedMap;
import java.util.TreeMap;

@Getter
@Setter
public class ChartWeatherDto {

    private SortedMap<String, ChartWeather> mapWeather = new TreeMap<>();

    public ChartWeatherDto() {

    }

    public ChartWeatherDto(List<ChartWeather> weathers) {
        for (ChartWeather weather : weathers) {
            mapWeather.put(weather.getAxis(), weather);
        }
    }
}
