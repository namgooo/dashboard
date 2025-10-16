package Grandsun.Dashboard.Repository;

import Grandsun.Dashboard.Entity.IvtStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IvtStatusRepository extends JpaRepository<IvtStatus, Integer> {

//    @Query(value = "CALL DS_GET_IVT_STATUS(:_UNTID, :_CSTID, :_PWRID, :_IVTID);", nativeQuery = true)
//    List<IvtStatus> getIvtStatus(@Param("_UNTID") String untId,
//                                 @Param("_CSTID") String cstId,
//                                 @Param("_PWRID") String pwrId,
//                                 @Param("_IVTID") String ivtId);

    @Query(value = "CALL DS_GET_IVT_ALERT_STATUS(:_UNTID, :_CSTID, :_PWRID, :_IVTID, :_EVTDATE);", nativeQuery = true)
    List<IvtStatus> getIvtAlertStatus(@Param("_UNTID") String untId,
                                      @Param("_CSTID") String cstId,
                                      @Param("_PWRID") String pwrId,
                                      @Param("_IVTID") String ivtId,
                                      @Param("_EVTDATE") String evtDate);

}
