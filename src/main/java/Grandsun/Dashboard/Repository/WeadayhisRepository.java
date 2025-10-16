package Grandsun.Dashboard.Repository;

import Grandsun.Dashboard.Entity.ChartWeather;
import Grandsun.Dashboard.Entity.IvtRaw;
import Grandsun.Dashboard.Entity.Weadayhis;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WeadayhisRepository extends JpaRepository<Weadayhis, String> {

//    Weadayhis findByEvtdate(String evtdate);

    // navbar service, controller 를 만들어서 weather 요청만 받아서 navbar 에 적용하는 getmapping 만들어보기
    Weadayhis findTopByLatXAndLonYAndEvtdateAndEvthour(int gridX, int gridY, String evtdate, String evthour);

    List<Weadayhis> findByLatXAndLonYAndEvtdate(int gridX, int gridY, String evtdate);

    @Query(value = "CALL DS_GET_WEATHER(:_GRIDX, :_GRIDY, :_START, :_END, :_HOUR);", nativeQuery = true)
    List<Weadayhis> getWeather(@Param("_GRIDX") Integer gridX,
                               @Param("_GRIDY") Integer gridY,
                               @Param("_START") String start,
                               @Param("_END") String end,
                               @Param("_HOUR") Integer hour);

}
