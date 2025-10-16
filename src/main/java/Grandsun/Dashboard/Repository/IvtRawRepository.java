package Grandsun.Dashboard.Repository;

import Grandsun.Dashboard.Entity.IvtGenStatus;
import Grandsun.Dashboard.Entity.IvtRaw;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public interface IvtRawRepository extends JpaRepository<IvtRaw, String> {

    @Query(value = "CALL DS_GET_IVT_RAW_DETAIL(:_UNTID, :_CSTID, :_PWRID, :_IVTID, :_EVTDATE, :_TABLE);", nativeQuery = true)
    List<IvtRaw> getIvtRawDetail(@Param("_UNTID") String untId,
                                 @Param("_CSTID") String cstId,
                                 @Param("_PWRID") String pwrId,
                                 @Param("_IVTID") String ivtId,
                                 @Param("_EVTDATE") String evtDate,
                                 @Param("_TABLE") String table);

    @Query(value = "CALL DS_GET_IVT_RAW_PERIOD_DETAIL(:_UNTID, :_CSTID, :_PWRID, :_IVTID, :_STARTDATE, :_ENDDATE, :_TABLE, :_FLAG, :_HOUR);", nativeQuery = true)
    List<IvtRaw> getIvtRawPeriodDetail(@Param("_UNTID") String untId,
                                       @Param("_CSTID") String cstId,
                                       @Param("_PWRID") String pwrId,
                                       @Param("_IVTID") String ivtId,
                                       @Param("_STARTDATE") String startDate,
                                       @Param("_ENDDATE") String endDate,
                                       @Param("_TABLE") String table,
                                       @Param("_FLAG") Integer flag,
                                       @Param("_HOUR") Integer hour);

//    @Query(value = "CALL DS_GET_IVT_RAW_DETAIL_CHECK(:_UNTID, :_CSTID, :_PWRID, :_IVTID, :_EVTDATE, :_TABLE, :_FLAG);", nativeQuery = true)
//    IvtRaw getIvtRawDetailCheck(@Param("_UNTID") String untId,
//                                @Param("_CSTID") String cstId,
//                                @Param("_PWRID") String pwrId,
//                                @Param("_IVTID") String ivtId,
//                                @Param("_EVTDATE") String evtDate,
//                                @Param("_TABLE") String table,
//                                @Param("_FLAG") Integer flag);

//    @Query(value = "CALL DS_GET_IVT_RAW_DETAIL_PERIOD_CHECK(:_UNTID, :_CSTID, :_PWRID, :_IVTID, :_STARTDATE, :_ENDDATE, :_TABLE, :_FLAG, :_HOUR);", nativeQuery = true)
//    IvtRaw getIvtRawDetailPeriodCheck(@Param("_UNTID") String untId,
//                                      @Param("_CSTID") String cstId,
//                                      @Param("_PWRID") String pwrId,
//                                      @Param("_IVTID") String ivtId,
//                                      @Param("_STARTDATE") String startDate,
//                                      @Param("_ENDDATE") String endDate,
//                                      @Param("_TABLE") String table,
//                                      @Param("_FLAG") Integer flag,
//                                      @Param("_HOUR") Integer hour);

//    @Query(value = "CALL DS_GET_IVT_RAW_DETAIL_LIMIT(:_UNTID, :_CSTID, :_PWRID, :_IVTID, :_EVTDATE, :_TABLE, :_FLAG, :_LIMIT);", nativeQuery = true)
//    List<IvtRaw> getIvtRawDetailLimit(@Param("_UNTID") String untId,
//                                @Param("_CSTID") String cstId,
//                                @Param("_PWRID") String pwrId,
//                                @Param("_IVTID") String ivtId,
//                                @Param("_EVTDATE") String evtDate,
//                                @Param("_TABLE") String table,
//                                @Param("_FLAG") Integer flag,
//                                @Param("_LIMIT") Integer limit);




//    @Query(value = "CALL DS_GET_IVT_RAW_DETAIL_CHECK_NEW(:_UNTID, :_CSTID, :_PWRID, :_IVTID, :_EVTDATE, :_TABLE, :_FLAG);", nativeQuery = true)
//    IvtRaw getIvtRawDetailCheckNew(@Param("_UNTID") String untId,
//                                   @Param("_CSTID") String cstId,
//                                   @Param("_PWRID") String pwrId,
//                                   @Param("_IVTID") String ivtId,
//                                   @Param("_EVTDATE") String evtDate,
//                                   @Param("_TABLE") String table,
//                                   @Param("_FLAG") Integer flag);
//
//    @Query(value = "CALL DS_GET_IVT_RAW_DETAIL_JOIN_TEST(:_UNTID, :_CSTID, :_PWRID, :_IVTID, :_EVTDATE, :_TABLE);", nativeQuery = true)
//    List<IvtRaw> getIvtRawDetailJoin(@Param("_UNTID") String untId,
//                                     @Param("_CSTID") String cstId,
//                                     @Param("_PWRID") String pwrId,
//                                     @Param("_IVTID") String ivtId,
//                                     @Param("_EVTDATE") String evtDate,
//                                     @Param("_TABLE") String table);
//
//    @Query(value = "CALL DS_GET_IVT_RAW_DETAIL_CHECK(:_EVTDATE, :_TABLE, :_FLAG);", nativeQuery = true)
//    IvtRaw getIvtRawDetailCheck(@Param("_EVTDATE") String evtDate,
//                                @Param("_TABLE") String table,
//                                @Param("_FLAG") Integer flag);
//
//    @Query(value = "CALL DS_GET_IVT_RAW_DETAIL_CHECK_JOIN_TEST(:_UNTID, :_CSTID, :_PWRID, :_IVTID, :_EVTDATE, :_TABLE, :_FLAG);", nativeQuery = true)
//    IvtRaw getIvtRawDetailCheckJoin(@Param("_UNTID") String untId,
//                                    @Param("_CSTID") String cstId,
//                                    @Param("_PWRID") String pwrId,
//                                    @Param("_IVTID") String ivtId,
//                                    @Param("_EVTDATE") String evtDate,
//                                    @Param("_TABLE") String table,
//                                    @Param("_FLAG") Integer flag);


//    @Query(value = (
//            "select  \
//            ts.UNTID, \
//            ts.IVTID , \
//            ts.EVTDATME , \
//            ts.PHASE , \
//            ts.INV1, ts.INV2, ts.INV3, ts.INV4, ts.INV5, ts.INV6, ts.INV7, ts.INV8, ts.INV9, ts.INV10, \
//            ts.INV11, ts.INV12, ts.INV13, ts.INV14, ts.INV15, ts.INV16, ts.INV17, ts.INV18, ts.INV19, ts.INV20, \
//            ts.INA1, ts.INA2, ts.INA3, ts.INA4, ts.INA5, ts.INA6, ts.INA7, ts.INA8, ts.INA9, ts.INA10, \
//            ts.INA11, ts.INA12, ts.INA13, ts.INA14, ts.INA15, ts.INA16, ts.INA17, ts.INA18, ts.INA19, ts.INA20, \
//            CAST(TRUNCATE(ts.INP, 1) AS CHAR) AS INP,\
//            ts.OUTV, \
//            ts.OUTVR, ts.OURVS, ts.OUTVT, \
//            ts.OUTA, \
//            ts.OUTAR, ts.OUTAS, ts.OUTAT, \
//            CAST(TRUNCATE(ts.OUTP, 1) AS CHAR) AS OUTP, \
//            TRUNCATE((CASE WHEN (ts.PF * 10) >= 64500 THEN (0 - (65536 - (ts.PF * 10))) / 10 ELSE ts.PF END),1) as PF, \
//            ts.FRQ, \
//            ts.TEMP, \
//            ts.ERRCD AS EC, TRUNCATE(ts.CPG / 1000 / 1000, 2) AS CPG, \
//            TRUNCATE(ts.CTPG / 1000 , 2) AS TPG, ts.READTIME, \
//            ts.EVTDATE,  \
//            ts.INVERRCD AS INVERR \
//            from :_TABLE ts \
//            inner join dv_pwr_indexes dpi on dpi.UNTID = ts.UNTID and dpi.IVTID = ts.IVTID \
//            where :_EVTDATE like '2024-04-10 13:%' \
//            and ts.UNTID = '4098610941 \
//            and dpi.CSTID = 'CST-2023120500003' and dpi.PWRID = 'PWR-2023120500109' \
//            and ts.IVTID = 'IVT-2023120500006' \
//            order by ts.EVTDATME desc "), )
}
