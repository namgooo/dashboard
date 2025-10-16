package Grandsun.Dashboard.Repository;

import Grandsun.Dashboard.Entity.GenChart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GenChartRepository extends JpaRepository<GenChart, String> {

    @Query(value = "CALL DS_GET_GEN_CHART_DAY(:_UNTID, :_CSTID, :_PWRID, :_IVTID, :_EVTDATE);", nativeQuery = true)
    List<GenChart> getGenChartDay(@Param("_UNTID") String untId,
                                  @Param("_CSTID") String cstId,
                                  @Param("_PWRID") String pwrId,
                                  @Param("_IVTID") String ivtId,
                                  @Param("_EVTDATE") String evtDate);

    @Query(value = "CALL DS_GET_GEN_CHART_PERIOD(:_UNTID, :_CSTID, :_PWRID, :_IVTID, :_STARTDATE, :_ENDDATE);", nativeQuery = true)
    List<GenChart> getGenChartPeriod(@Param("_UNTID") String untId,
                                     @Param("_CSTID") String cstId,
                                     @Param("_PWRID") String pwrId,
                                     @Param("_IVTID") String ivtId,
                                     @Param("_STARTDATE") String startDate,
                                     @Param("_ENDDATE") String endDate);

    @Query(value = "CALL DS_GET_GEN_CHART_ACCM(:_UNTID, :_CSTID, :_PWRID, :_IVTID, :_STARTDATE, :_ENDDATE);", nativeQuery = true)
    List<GenChart> getGenChartAccm(@Param("_UNTID") String untId,
                                   @Param("_CSTID") String cstId,
                                   @Param("_PWRID") String pwrId,
                                   @Param("_IVTID") String ivtId,
                                   @Param("_STARTDATE") String startDate,
                                   @Param("_ENDDATE") String endDate);

//    @Query(value = "CALL DS_GET_GEN_CHART_DAY_JOIN(:_UNTID, :_CSTID, :_PWRID, :_IVTID, :_EVTDATE);", nativeQuery = true)
//    List<GenChart> getGenChartDayJoin(@Param("_UNTID") String untId,
//                                  @Param("_CSTID") String cstId,
//                                  @Param("_PWRID") String pwrId,
//                                  @Param("_IVTID") String ivtId,
//                                  @Param("_EVTDATE") String evtDate);
//
//    @Query(value = "CALL DS_GET_GEN_CHART_PERIOD_JOIN(:_UNTID, :_CSTID, :_PWRID, :_IVTID, :_STARTDATE, :_ENDDATE);", nativeQuery = true)
//    List<GenChart> getGenChartPeriodJoin(@Param("_UNTID") String untId,
//                                     @Param("_CSTID") String cstId,
//                                     @Param("_PWRID") String pwrId,
//                                     @Param("_IVTID") String ivtId,
//                                     @Param("_STARTDATE") String startDate,
//                                     @Param("_ENDDATE") String endDate);
//
//    @Query(value = "CALL DS_GET_GEN_CHART_ACCM_JOIN(:_UNTID, :_CSTID, :_PWRID, :_IVTID, :_STARTDATE, :_ENDDATE);", nativeQuery = true)
//    List<GenChart> getGenChartAccmJoin(@Param("_UNTID") String untId,
//                                   @Param("_CSTID") String cstId,
//                                   @Param("_PWRID") String pwrId,
//                                   @Param("_IVTID") String ivtId,
//                                   @Param("_STARTDATE") String startDate,
//                                   @Param("_ENDDATE") String endDate);
}
