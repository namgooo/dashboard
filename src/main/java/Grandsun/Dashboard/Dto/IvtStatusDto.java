package Grandsun.Dashboard.Dto;

import Grandsun.Dashboard.Entity.IvtStatus;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class IvtStatusDto {
    private Integer ivtOn = 0; // 가동 중인 인버터 갯수
    private Integer ivtOff = 0; // 정지/미가동 인버터 갯수
    private Integer ivtTotal = 0; // 총 인버터 갯수
    private List<String> listWork = new ArrayList<>(); // 가동 중 인버터 상세 목록
    private List<String> listStop = new ArrayList<>(); // 정지/미가동 인버터 상세 목록

    public IvtStatusDto() {
    }

    // 인버터 정보 엔티티 리스트를 DTO로 변환
    public IvtStatusDto(List<IvtStatus> infoList) {
        // 총 갯수를 변수로 담음
        ivtTotal = infoList.size();

        for (IvtStatus info : infoList) {
            int outp = info.getOutp() == null ? 0 : info.getOutp();
//            int ivtstatus = info.getIvtstatus();
//            int code = info.getEccode();
//            int pwrstatus = info.getPwrstatus();

//            if (outp > 0) {
//                listWork.add(info.getPwrnm() + " - " + info.getStationno() + "번 인버터");
//            }
//            else if ((ivtstatus & 0x01) > 0 || (code == 56 || code == 57) || outp <= 0) {
//                listStop.add(info.getPwrnm() + " - " + info.getStationno() + "번 인버터");
//            }
//            else if (pwrstatus == 1) {
//                listStop.add(info.getPwrnm() + " - " + info.getStationno() + "번 인버터");
//            }
//            else {
//                listWork.add(info.getPwrnm() + " - " + info.getStationno() + "번 인버터");
//            }

            String device = (info.getPwrnm() == null ? "" : info.getPwrnm()) + " - "
                    + (info.getStationno() == null ? "" : info.getStationno()) + "번 인버터";

            if (outp <= 0) {
                listStop.add(device);
//                listStop.add(info.getPwrnm() + " - " + info.getStationno() + "번 인버터");
            }
            else {
                int ivtstatus = info.getIvtstatus() == null ? 0 : info.getIvtstatus();
                int code = info.getEccode() == null ? 0 : info.getEccode();
                int pwrstatus = info.getPwrstatus() == null ? 0 : info.getPwrstatus();
                if ((ivtstatus & 0x01) > 0 || code == 56 || code == 57 || pwrstatus == 1) {
                    listStop.add(device);
//                    listStop.add(info.getPwrnm() + " - " + info.getStationno() + "번 인버터");
                }
                else {
                    listWork.add(device);
//                    listWork.add(info.getPwrnm() + " - " + info.getStationno() + "번 인버터");
                }
            }

//            if (outp > 0) { // 출력이 있을때.. 출력이 있으면 무조건 가동중으로 판단
//                listWork.add(info.getPwrnm() + " - " + info.getStationno() + "번 인버터");
//            }
//            else { // 출력이 없을때
//                int ivtstatus = info.getIvtstatus();
//                int code = info.getEccode();
//                int pwrstatus = info.getPwrstatus();
//                if ((ivtstatus & 0x01) > 0 || code == 56 || code == 57 || pwrstatus == 1) {
//                    listStop.add(info.getPwrnm() + " - " + info.getStationno() + "번 인버터");
//                }
//                else {
//                    listWork.add(info.getPwrnm() + " - " + info.getStationno() + "번 인버터");
//                }
//            }


//

            // 56, 57 은 tb_alerthis 에서 ECCODE 랑 비교(조인 필요)
            // 0 이면 정상동작 / 비트연산 1 이면 OFF / 56 이면 OFF
            // outp 를 받아서 0 이면 or 조건으로 미가동으로 판단
//            if ((ivtstatus & 0x01) > 0 ) {
//                listStop.add(info.getPwrnm() + " - " + info.getStationno() + "번 인버터");
//            }
//            else if (pwrstatus == 1) {
//                listStop.add(info.getPwrnm() + " - " + info.getStationno() + "번 인버터");
//            }
//            else {
//                listWork.add(info.getPwrnm() + " - " + info.getStationno() + "번 인버터");
//            }
        }

        // 리스트에 담긴 가동 중 인버터 갯수
        ivtOn = listWork.size();
        // 리스트에 담긴 정지/미가동 인버터 갯수
        ivtOff = listStop.size();
    }

    public IvtStatusDto(int ivtTotal, int ivtOn, int ivtOff) {
        this.ivtTotal = ivtTotal;
        this.ivtOn = ivtOn;
        this.ivtOff = ivtOff;
    }
}
