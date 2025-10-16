package Grandsun.Dashboard.Repository;

import Grandsun.Dashboard.Entity.IvtGenStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IvtGenStatusRepository extends JpaRepository<IvtGenStatus, String> {

    @Query(value = "CALL DS_GET_IVT_GEN_STATUS(:_UNTID, :_CSTID, :_PWRID, :_IVTID, :_EVTDATE, :_MODTYPE);", nativeQuery = true)
    List<IvtGenStatus> getIvtGenStatus(@Param("_UNTID") String untId,
                                      @Param("_CSTID") String cstId,
                                      @Param("_PWRID") String pwrId,
                                      @Param("_IVTID") String ivtId,
                                      @Param("_EVTDATE") String evtDate,
                                      @Param("_MODTYPE") int modType);

//    @Query(value = "CALL DS_GET_IVT_GEN_STATUS_JOIN(:_UNTID, :_CSTID, :_PWRID, :_IVTID, :_EVTDATE, :_MODTYPE);", nativeQuery = true)
//    List<IvtGenStatus> getIvtGenStatusJoin(@Param("_UNTID") String untId,
//                                           @Param("_CSTID") String cstId,
//                                           @Param("_PWRID") String pwrId,
//                                           @Param("_IVTID") String ivtId,
//                                           @Param("_EVTDATE") String evtDate,
//                                           @Param("_MODTYPE") int modType);
}
