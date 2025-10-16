package Grandsun.Dashboard.Repository;

import Grandsun.Dashboard.Entity.CstUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.query.Param;
import org.springframework.security.core.parameters.P;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;

// 삭제예정
public interface CstUserRepository extends JpaRepository<CstUser, String> {

//    @Transactional
//    @Procedure(name = "findByCstUserLogin", procedureName = "SP_GET_TBCSTUSRINFO_M_ITEM_TYPE1")

    @Query(value = "CALL SP_GET_TBCSTUSRINFO_M_ITEM_TYPE1(:_USERID, :_USERPW, :_MLOGINKEY);", nativeQuery = true)
    CstUser findByCstUSerLogin(@Param("_USERID") String userId,
                               @Param("_USERPW") String userPw,
                               @Param("_MLOGINKEY") String mLoginKey);


//    @Query(value = "CALL SP_GET_TBCSTUSRINFO_M_ITEM_TYPE1('rems_test', 'BXl6XNTzck26q07LpvO2ZA==', 'bbbbb');", nativeQuery = true)
//    CstUser findByCstUSerLogin();


}
