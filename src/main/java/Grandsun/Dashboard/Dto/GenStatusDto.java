package Grandsun.Dashboard.Dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GenStatusDto {

    // 발전소 출력 데이터
    private GenOutputDto genOutputDto = new GenOutputDto();
    // 인버터 상태
    private IvtStatusDto ivtStatusDto = new IvtStatusDto();

    public GenStatusDto() {

    }

    public GenStatusDto(GenOutputDto outputDto, IvtStatusDto ivtStatusDto) {
        // outputDto와 ivtStatusDto가 null이면 종료(아래 코드 진행 X)
        if (outputDto == null || ivtStatusDto == null)
            return ;
        this.genOutputDto = outputDto;
        this.ivtStatusDto = ivtStatusDto;
    }

}
