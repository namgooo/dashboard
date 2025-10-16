package Grandsun.Dashboard.Dto;

import Grandsun.Dashboard.Entity.PwrInfo;
import Grandsun.Dashboard.Entity.UsrInfo;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;
import java.util.SortedMap;
import java.util.TreeMap;

@Getter
@Setter
public class PwrInfoDto {

//    private Integer index = 0;
    private String pwrid = "";
    private String pwrnm = "";
    private String pwraddr = "";
    private String pwrzipno = "";
//    private Integer pwrstatus = 0;
//    private float ratesmp = 0;
//    private float raterec = 0;
//    private float rateweight = 0;
    private LocalDate consdate = null;
    private LocalDate confdate = null;
    private LocalDate monidate = null;
    private Integer gridX = 0;
    private Integer gridY = 0;
    private Double latitude = 0.;
    private Double longitude = 0.;
//    private String rtuid = "";
//    private String modemid = "";
//    private Integer modtype = 0;
//    private String tabletype = "";

    // stationno 을 key 로 사용.
    private SortedMap<Integer, IvtInfoDto> mapIvtDtos = new TreeMap<>();

    // subList(start, end); slice 해서 반환 가능.
    // 생성 시에 개수에 맞게 생성해서 stationno 번호에 맞게 할당.
    // 0 번은 비워둠
    // 종합일 경우 offset 을 사용해서 순번에 맞게 할당.
    // 새로 생성해서 넣지 말고 있는 애를 바로 할당. 주소값만 할당하는 느낌으로 call by reference

    // 기본 생성자
    public PwrInfoDto() {

    }

    // USRINFO 로 발전소 개수만큼 생성
    public PwrInfoDto(UsrInfo info) {
//        index = index;
        pwrid = info.getPwrid() == null ? "" : info.getPwrid();
        pwrnm = info.getPwrnm() == null ? "" : info.getPwrnm();
        pwraddr = info.getPwraddr() == null ? "" : info.getPwraddr();
        pwrzipno = info.getPwrzipno() == null ? "" : info.getPwrzipno();
//        pwrstatus = info.getPwrstatus();
//        ratesmp = info.getRatesmp();
//        raterec = info.getRaterec();
//        rateweight = info.getRateweight();
        consdate = info.getConsdate();
        confdate = info.getConfdate();
        monidate = info.getMonidate();
        gridX = info.getGridX() == null ? 0 : info.getGridX();
        gridY = info.getGridY() == null ? 0 : info.getGridY();
    }

    // PWRINFO 로 검색한 정보를 추가
    public void setPwrInfo(PwrInfo info) {
        latitude = info.getLatitude() == null ? 0 : info.getLatitude();
        longitude = info.getLongitude() == null ? 0 : info.getLongitude();
//        rtuid = info.getRtuid();
//        modemid = info.getModemid();
//        modtype = info.getModtype();
//        tabletype = info.getTabletype();

        // 모든 발전소의 인버터의 0번은 종합을 검색하기 위함
        // 0번으로 검색 요청이 오면 공백으로 반환해서 상위단으로 검색하도록 하기 위함
        mapIvtDtos.put(0, new IvtInfoDto());
    }

    public IvtInfoDto getIvtInfo(String key) {
        return mapIvtDtos.get(Integer.parseInt(key));
    }

    public int getIvtCount() {
        return mapIvtDtos.size() - 1; // 0번을 뺀 개수
    }


}
