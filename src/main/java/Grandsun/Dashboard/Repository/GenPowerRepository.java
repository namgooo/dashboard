package Grandsun.Dashboard.Repository;

import Grandsun.Dashboard.Entity.GenPower;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface GenPowerRepository extends JpaRepository<GenPower, String> {

    @Query(value = "CALL DS_GET_GEN_POWER(:_UNTID, :_CSTID, :_PWRID, :_IVTID, :_EVTDATE);", nativeQuery = true)
    GenPower getGenPower(@Param("_UNTID") String untId,
                         @Param("_CSTID") String cstId,
                         @Param("_PWRID") String pwrId,
                         @Param("_IVTID") String ivtId,
                         @Param("_EVTDATE") String evtDate);
}
