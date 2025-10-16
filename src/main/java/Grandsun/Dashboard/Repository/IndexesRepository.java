package Grandsun.Dashboard.Repository;

import Grandsun.Dashboard.Entity.Indexes;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IndexesRepository extends JpaRepository<Indexes, String> {

    List<Indexes> findByUserId(String userId); // 여러개의 레코드 반환(MODTYPE).. 하나만 반환할 경우에도 사용가능할듯..?
    Indexes findByPwrId(String pwrId); // 하나의 레코드 반환(MODTYPE)
}
