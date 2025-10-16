package Grandsun.Dashboard.Repository;

import Grandsun.Dashboard.Entity.UsrInfo;
import com.nimbusds.openid.connect.sdk.claims.UserInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UsrInfoRepository extends JpaRepository<UsrInfo, String> {

    UsrInfo findTopByUserid(String userid); // 로그인 시에 사용.. 로그인부터 구조 자체를 변경

    List<UsrInfo> findByUserid(String userid);
}
