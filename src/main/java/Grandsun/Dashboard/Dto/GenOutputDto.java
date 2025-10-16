package Grandsun.Dashboard.Dto;

import Grandsun.Dashboard.Entity.GenOutput;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GenOutputDto {

    private String untid = ""; // 발전소id
    private float totalco2 = 0; // 총 CO2
    private String evtdatme = ""; // 발전 시간
    private float outp = 0; // 출력 전력
    private float inv = 0; // 인버터 전압
    private float ina = 0; // 인버터 전류
    private float outv = 0; // 출력 전압
    private float outa = 0; // 출력 전류

    public GenOutputDto() {

    }

    public GenOutputDto(GenOutput status) {
        // status가 null이면 종료(아래 코드 진행 X)
        if (status == null)
            return;
        // DB 값이 null이면 "" 으로 처리
        untid = status.getUntid() == null ? "" : status.getUntid();
        // DB 값이 null이면 "" 으로 처리
        evtdatme = status.getEvtdatme() == null ? "" : status.getEvtdatme();
        // DB 값이 null이면 0 으로 처리
        totalco2 = status.getTotalco2() == null ? 0 : status.getTotalco2();
        // DB 값이 null이면 0 으로 처리
        outp = status.getOutp() == null ? 0 : status.getOutp();
        // DB 값이 null이면 0 으로 처리
        inv = status.getInv() == null ? 0 : status.getInv();
        // DB 값이 null이면 0 으로 처리
        ina = status.getIna() == null ? 0 : status.getIna();
        // DB 값이 null이면 1 으로 처리
        int nPhase = status.getPhase() == null ? 1 : status.getPhase();
        // nPhase(전기 상)이 1이라면 아래 코드 진행
        if (nPhase == 1) {
            // outv(출력 전압)이 null이면 1로 처리
            outv = status.getOutv() == null ? 1 : status.getOutv();
            // outa(출력 전류)가 null이면 1로 처리
            outa = status.getOuta() == null ? 1 : status.getOuta();
        }
        // nPhase(전기 상)이 1이 아니라면 아래 코드 진행
        else {
            // outv3(삼상 출력 전압)이 null이면 1로 처리
            outv = status.getOutv3() == null ? 1 : status.getOutv3();
            // outa3(삼상 출력 전류)이 null이면 1로 처리
            outa = status.getOuta3() == null ? 1 : status.getOuta3();
        }
    }

    public void addGenOutput(GenOutput status) {
        // status가 null이면 종료(아래 코드 진행 X)
        if (status == null)
            return;

        // 데이터 누적 및 평균 구하기
        totalco2 = totalco2 + (status.getTotalco2() == null ? 0 : status.getTotalco2());
        outp = outp + (status.getOutp() == null ? 0 : status.getOutp());
        inv = (inv + (status.getInv() == null ? 0 : status.getInv())) / 2;
        ina = ina + (status.getIna() == null ? 0 : status.getIna());
        int nPhase = status.getPhase() == null ? 1 : status.getPhase();
        if (nPhase == 1) {
            outv = (outv + (status.getOutv() == null ? 0 : status.getOutv())) / 2;
            outa = outa + (status.getOuta() == null ? 0 : status.getOuta());
        }
        else {
            outv = (outv + (status.getOutv3() == null ? 0 : status.getOutv3())) / 2;
            outa = outa + (status.getOuta3() == null ? 0 : status.getOuta3());
        }
    }
}
