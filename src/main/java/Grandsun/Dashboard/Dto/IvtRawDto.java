package Grandsun.Dashboard.Dto;

import Grandsun.Dashboard.Entity.IvtRaw;
import jakarta.persistence.Column;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;

@Getter
@Setter
public class IvtRawDto {

    private String untid = "";
    private String ivtid = "";
    private String pwrnm = "";
    private String stationno = "";
    private String evtdatme = "";
    private Integer phase = 0;
    private String inv = "";
    private String ina = "";
    private String outv = "";
    private String outa = "";
    private float inp = 0;
    private float outp = 0;
    private String pft = "";
    private float pf = 0;
    private float frq = 0;
    private float temp = 0;
    private Integer ec = 0;
    private float cpg = 0;
    private float tpg = 0;
    private String readtime = "";
    private String evtdate = "";
    private Integer inverr = 0;

    public IvtRawDto() {

    }

    public IvtRawDto(IvtRaw ivtRaw) {
        if (ivtRaw == null)
            return ;

        untid = ivtRaw.getUntid() == null ? "" : ivtRaw.getUntid();
        ivtid = ivtRaw.getIvtid() == null ? "" : ivtRaw.getIvtid();
        if (ivtRaw.getPwrnm() != null && !ivtRaw.getPwrnm().isEmpty())
            pwrnm = ivtRaw.getPwrnm().replace("태양광", "").replace("발전소", "").trim();
        stationno = ivtRaw.getStationno() == null ? "" : ivtRaw.getStationno();
        evtdatme = ivtRaw.getEvtdatme() == null ? "" : ivtRaw.getEvtdatme();
        phase = ivtRaw.getPhase() == null ? 0 : ivtRaw.getPhase();
        // inv 와 ina 를 배열로 만들어서 넘겨준 다음 javascript 에서 array.join 을 사용해서 출력해보자 !!
        // .. Procedure 에서 문자열로 합쳐서 하나로 넘겨줘야 가능할듯.. 추후 필요 시 수정.
        if (phase > 1) { // 3상일 경우
            inv = Math.round(ivtRaw.getInv1() == null ? 0. : ivtRaw.getInv1()) + "|"
                    + Math.round(ivtRaw.getInv2() == null ? 0. : ivtRaw.getInv2()) + "|"
                    + Math.round(ivtRaw.getInv3() == null ? 0. : ivtRaw.getInv3()) + "|"
                    + Math.round(ivtRaw.getInv4() == null ? 0. : ivtRaw.getInv4()) + "|"
                    + Math.round(ivtRaw.getInv5() == null ? 0. : ivtRaw.getInv5()) + "|"
                    + Math.round(ivtRaw.getInv6() == null ? 0. : ivtRaw.getInv6()) + "|"
                    + Math.round(ivtRaw.getInv7() == null ? 0. : ivtRaw.getInv7()) + "|"
                    + Math.round(ivtRaw.getInv8() == null ? 0. : ivtRaw.getInv8()) + "|"
                    + Math.round(ivtRaw.getInv9() == null ? 0. : ivtRaw.getInv9()) + "|"
                    + Math.round(ivtRaw.getInv10() == null ? 0. : ivtRaw.getInv10()) + "|"
                    + Math.round(ivtRaw.getInv11() == null ? 0. : ivtRaw.getInv11()) + "|"
                    + Math.round(ivtRaw.getInv12() == null ? 0. : ivtRaw.getInv12());

            ina = (ivtRaw.getIna1() == null ? "0" : ivtRaw.getIna1()) + "|"
                    + (ivtRaw.getIna2() == null ? "0" : ivtRaw.getIna2()) + "|"
                    + (ivtRaw.getIna3() == null ? "0" : ivtRaw.getIna3()) + "|"
                    + (ivtRaw.getIna4() == null ? "0" : ivtRaw.getIna4()) + "|"
                    + (ivtRaw.getIna5() == null ? "0" : ivtRaw.getIna5()) + "|"
                    + (ivtRaw.getIna6() == null ? "0" : ivtRaw.getIna6()) + "|"
                    + (ivtRaw.getIna7() == null ? "0" : ivtRaw.getIna7()) + "|"
                    + (ivtRaw.getIna8() == null ? "0" : ivtRaw.getIna8()) + "|"
                    + (ivtRaw.getIna9() == null ? "0" : ivtRaw.getIna9()) + "|"
                    + (ivtRaw.getIna10() == null ? "0" : ivtRaw.getIna10()) + "|"
                    + (ivtRaw.getIna11() == null ? "0" : ivtRaw.getIna11()) + "|"
                    + (ivtRaw.getIna12() == null ? "0" : ivtRaw.getIna12());

            outv = Math.round(ivtRaw.getOutvr() == null ? 0 : ivtRaw.getOutvr()) + "|"
                    + Math.round(ivtRaw.getOurvs() == null ? 0 : ivtRaw.getOurvs()) + "|"
                    + Math.round(ivtRaw.getOutvt() == null ? 0 : ivtRaw.getOutvt());

            outa = (ivtRaw.getOutar() == null ? "" : ivtRaw.getOutar()) + "|"
                    + (ivtRaw.getOutas() == null ? "" : ivtRaw.getOutas()) + "|"
                    + (ivtRaw.getOutat() == null ? "" : ivtRaw.getOutat());
        }
        else {
            inv = "" + Math.round(ivtRaw.getInv1() == null ? 0 : ivtRaw.getInv1());
            ina = ivtRaw.getIna1() == null ? "0" : ivtRaw.getIna1().toString();
            outv = "" + Math.round(ivtRaw.getOutv() == null ? 0 : ivtRaw.getOutv());
            outa = ivtRaw.getOuta() == null ? "0" : ivtRaw.getOuta().toString();
        }

        pft = (ivtRaw.getPf() == null ? "" : ivtRaw.getPf()) + "|"
                + (ivtRaw.getFrq() == null ? "" : ivtRaw.getFrq()); // + "|" + ivtRaw.getTemp().toString();
        inp = ivtRaw.getInp() == null ? 0 : ivtRaw.getInp();
        outp = ivtRaw.getOutp() == null ? 0 : ivtRaw.getOutp();
        ec = ivtRaw.getEc() == null ? 0 : ivtRaw.getEc();
        cpg = ivtRaw.getCpg() == null ? 0 : ivtRaw.getCpg();
        tpg = ivtRaw.getTpg() == null ? 0 : ivtRaw.getTpg();
        inverr = ivtRaw.getInverr() == null ? 0 : ivtRaw.getInverr();
    }



//    private ArrayList<Float> invs = new ArrayList<>();
//    private ArrayList<Float> inas = new ArrayList<>();

}
