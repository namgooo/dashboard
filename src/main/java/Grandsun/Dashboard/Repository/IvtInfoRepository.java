package Grandsun.Dashboard.Repository;

import Grandsun.Dashboard.Entity.IvtInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

//public interface IvtInfoRepository extends JpaRepository<IvtInfo, String> {
//
//    // procedure 명부터 차례대로 변경해서 적용해야 함
//    // DS_GET_IVT_STATUS(DB1) 내부 로직을 DS_GET_IVT_INFO(DB1) 내부 로직으로 대체
//    // IVT_INFO 는 USERINFO 내부 변수로 사용할 예정.
//    @Query(value = "CALL DS_GET_IVT_INFO(:_UNTID, :_CSTID, :_PWRID, :_IVTID);", nativeQuery = true)
//    List<IvtInfo> getIvtInfo(@Param("_UNTID") String untId,
//                             @Param("_CSTID") String cstId,
//                             @Param("_PWRID") String pwrId,
//                             @Param("_IVTID") String ivtId);
//}
