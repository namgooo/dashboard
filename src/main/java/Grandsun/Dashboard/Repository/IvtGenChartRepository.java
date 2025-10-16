package Grandsun.Dashboard.Repository;

import Grandsun.Dashboard.Entity.GenChart;
import Grandsun.Dashboard.Entity.IvtGenChart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IvtGenChartRepository extends JpaRepository<IvtGenChart, String> {

    @Query(value = "CALL DS_GET_IVT_GEN_CHART_DAY(:_UNTID, :_CSTID, :_PWRID, :_IVTID, :_EVTDATE);", nativeQuery = true)
    List<IvtGenChart> getIvtGenChartDay(@Param("_UNTID") String untId,
                                  @Param("_CSTID") String cstId,
                                  @Param("_PWRID") String pwrId,
                                  @Param("_IVTID") String ivtId,
                                  @Param("_EVTDATE") String evtDate);

    @Query(value = "CALL DS_GET_IVT_GEN_CHART_PERIOD(:_UNTID, :_CSTID, :_PWRID, :_IVTID, :_STARTDATE, :_ENDDATE);", nativeQuery = true)
    List<IvtGenChart> getIvtGenChartPeriod(@Param("_UNTID") String untId,
                                     @Param("_CSTID") String cstId,
                                     @Param("_PWRID") String pwrId,
                                     @Param("_IVTID") String ivtId,
                                     @Param("_STARTDATE") String startDate,
                                     @Param("_ENDDATE") String endDate);

    @Query(value = "CALL DS_GET_IVT_GEN_CHART_ACCM(:_UNTID, :_CSTID, :_PWRID, :_IVTID, :_STARTDATE, :_ENDDATE);", nativeQuery = true)
    List<IvtGenChart> getIvtGenChartAccm(@Param("_UNTID") String untId,
                                   @Param("_CSTID") String cstId,
                                   @Param("_PWRID") String pwrId,
                                   @Param("_IVTID") String ivtId,
                                   @Param("_STARTDATE") String startDate,
                                   @Param("_ENDDATE") String endDate);
}
