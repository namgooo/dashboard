package Grandsun.Dashboard.Repository;

import Grandsun.Dashboard.Entity.ChartWeather;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ChartWeatherRepository extends JpaRepository<ChartWeather, String> {

    @Query(value = "CALL DS_GET_CHART_WEATHER(:_GRIDX, :_GRIDY, :_START, :_END, :_FLAG);", nativeQuery = true)
    List<ChartWeather> getChartWeather(@Param("_GRIDX") int gridx,
                                       @Param("_GRIDY") int gridy,
                                       @Param("_START") String start,
                                       @Param("_END") String end,
                                       @Param("_FLAG") int flag);
}
