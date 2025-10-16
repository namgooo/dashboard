package Grandsun.Dashboard.Entity;

import Grandsun.Dashboard.IdClass.IdIvtRaw;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@IdClass(IdIvtRaw.class)
public class IvtGenStatus {

    @Id
    @Column(name = "UNTID")
    private String untid;

    @Id
    @Column(name = "IVTID")
    private String ivtid;

    @Column(name = "PWRNM")
    private String pwrnm;

    @Column(name = "STATIONNO")
    private String stationno;

    @Column(name = "INP")
    private Float inp;

    @Column(name = "OUTP")
    private Float outp;

    @Column(name = "GENTODAY")
    private Float gentoday;

    @Column(name = "GENACCM")
    private Float genaccm;

    @Id
    @Column(name = "EVTDATME")
    private String evtdatme;
}
