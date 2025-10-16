package Grandsun.Dashboard.Dto;

import Grandsun.Dashboard.Entity.IvtInfo;
import Grandsun.Dashboard.Entity.PwrInfo;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class IvtInfoDto {

    private String ivtid = ""; // 인버터id
    private Float capacity = 0.f; // 용량
    private Integer ivtstatus = 0; // 인버터 상태 코드
    private String stationno = ""; // 국번

    // 기본 생성자
    public IvtInfoDto() {

    }

    public IvtInfoDto(PwrInfo info) {
        if (info == null) return ;

        ivtid = info.getIvtid() == null ? "" : info.getIvtid();
        capacity = info.getCapacity() == null ? 0 : info.getCapacity();
        ivtstatus = info.getIvtstatus() == null ? 0 : info.getIvtstatus();
        stationno = info.getStationno() == null ? "" : info.getStationno();
    }
}
