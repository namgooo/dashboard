package Grandsun.Dashboard.Repository;

import Grandsun.Dashboard.Entity.PwrInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public interface PwrInfoRepository extends JpaRepository<PwrInfo, String> {

//    PwrInfo findTopByUntidAndCstidOrderByUntidAsc(String untid, String cstid); // PWRNM, MODTYPE, STATIONNO 사용
    List<PwrInfo> findByUntidAndCstidOrderByPwridAscIvtidAsc(String untid, String cstid);

    PwrInfo findTopByUntidAndCstidAndPwridOrderByPwridAscIvtidAsc(String untid, String cstId, String pwrId);

    @Query(value = "CALL DS_GET_PWR_INDEXES(:_UNTID, :_CSTID, :_PWRID, :_IVTID, :_GROUP);", nativeQuery = true)
    List<PwrInfo> getPwrIndexes(@Param("_UNTID") String untId,
                                @Param("_CSTID") String cstId,
                                @Param("_PWRID") String pwrId,
                                @Param("_IVTID") String ivtId,
                                @Param("_GROUP") Integer group);

//    @Query(value = "select * from dv_pwr_indexes where UNTID = :_UNTID and CSTID = :_CSTID group by UNTID, CSTID, PWRID;", nativeQuery = true)
//    List<PwrInfo> getByUntidAndCstidGroupbyUntidCstidPwrid(@Param("_UNTID") String untId, @Param("_CSTID") String cstId);

//    @Query(value = "select distinct TABLETYPE from dv_pwr_indexes where UNTID = :_UNTID and CSTID = :_CSTID ;", nativeQuery = true)
//    List<String> getTabletypeByUntidAndCstid(@Param("_UNTID") String untId, @Param("_CSTID") String cstId);

    @Query(value = "select distinct MODTYPE from dv_pwr_indexes where UNTID = :_UNTID and CSTID = :_CSTID ;", nativeQuery = true)
    List<Integer> getModtypeByUntidAndCstid(@Param("_UNTID") String untId, @Param("_CSTID") String cstId);

    @Query(value = "CALL DS_GET_LOG_TABLE(:_UNTID, :_CSTID, :_PWRID, :_IVTID, :_EVTDATE);", nativeQuery = true)
    List<String> getLogTable(@Param("_UNTID") String untId,
                             @Param("_CSTID") String cstId,
                             @Param("_PWRID") String pwrId,
                             @Param("_IVTID") String ivtId,
                             @Param("_EVTDATE") String evtdate);

    @Query(value = "SELECT DF_GET_PWR_SUNRISESET(:_UNTID, :_CSTID, :_PWRID, :_EVTDATE);", nativeQuery = true)
    String getPwrSunriseset(@Param("_UNTID") String untId,
                             @Param("_CSTID") String cstId,
                             @Param("_PWRID") String pwrId,
                             @Param("_EVTDATE") String evtdate);

//    Long countByUntidAndCstid(String untid, String cstid);

//    Long countByUntidAndCstidAndPwrid(String untid, String cstid, String pwrid);
}
