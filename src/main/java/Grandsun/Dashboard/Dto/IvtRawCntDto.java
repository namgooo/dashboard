package Grandsun.Dashboard.Dto;

import Grandsun.Dashboard.Entity.IvtRaw;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class IvtRawCntDto {

    private int count;
    private List<IvtRawDto> raws;

    public IvtRawCntDto() {

    }

    public IvtRawCntDto(int cnt, List<IvtRawDto> ivtraws) {
        count = cnt;
        raws = ivtraws;
    }
}
