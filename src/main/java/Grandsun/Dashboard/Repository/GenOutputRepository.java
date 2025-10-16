package Grandsun.Dashboard.Repository;

import Grandsun.Dashboard.Entity.GenOutput;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface GenOutputRepository extends JpaRepository<GenOutput, String> {

    @Query(value = "CALL DS_GET_GEN_OUTPUT(:_UNTID, :_CSTID, :_PWRID, :_IVTID, :_EVTDATE, :_MODTYPE);", nativeQuery = true)
    GenOutput getGenOutput(@Param("_UNTID") String untId,
                           @Param("_CSTID") String cstId,
                           @Param("_PWRID") String pwrId,
                           @Param("_IVTID") String ivtId,
                           @Param("_EVTDATE") String evtDate,
                           @Param("_MODTYPE") int modType);

//    @Query(value = "CALL DS_GET_GEN_OUTPUT_TEST(:_UNTID, :_CSTID, :_PWRID, :_IVTID, :_EVTDATE, :_MODTYPE);", nativeQuery = true)
//    GenOutput getGenOutputTest(@Param("_UNTID") String untId,
//                           @Param("_CSTID") String cstId,
//                           @Param("_PWRID") String pwrId,
//                           @Param("_IVTID") String ivtId,
//                           @Param("_EVTDATE") String evtDate,
//                           @Param("_MODTYPE") int modType);
}
