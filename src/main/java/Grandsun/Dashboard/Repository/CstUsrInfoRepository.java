package Grandsun.Dashboard.Repository;

import Grandsun.Dashboard.Entity.CstUsrInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


// 삭제예정
public interface CstUsrInfoRepository extends JpaRepository<CstUsrInfo, String> {

    CstUsrInfo findByUserId(String userId);

}
