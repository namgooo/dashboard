package Grandsun.Dashboard.Dto;

import Grandsun.Dashboard.Entity.IvtGenStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class IvtGenStatusDto {

    private String untid = "";
    private String ivtid = "";
    private String pwrnm = "";
    private String stationno = "";
    private float inp = 0;
    private float outp = 0;
    private float gentoday = 0;
    private float genaccm = 0;
    private String evtdatme = "";

    public IvtGenStatusDto(IvtGenStatus genStatus) {
        if (genStatus == null)
            return ;

        untid = genStatus.getUntid() == null ? "" : genStatus.getUntid();
        ivtid = genStatus.getIvtid() == null ? "" : genStatus.getIvtid();
        pwrnm = genStatus.getPwrnm() == null ? "" : genStatus.getPwrnm().replace("태양광", "").replace("발전소", "").trim();
        stationno = genStatus.getStationno() == null ? "" : genStatus.getStationno();
        inp = genStatus.getInp() == null ? 0 : genStatus.getInp();
        outp = genStatus.getOutp() == null ? 0 : genStatus.getOutp();
        gentoday = genStatus.getGentoday() == null ? 0 : genStatus.getGentoday();
        genaccm = genStatus.getGenaccm() == null ? 0 : genStatus.getGenaccm();
        evtdatme = genStatus.getEvtdatme() == null ? "" : genStatus.getEvtdatme();
    }
}
