package Grandsun.Dashboard.Entity;

import Grandsun.Dashboard.IdClass.IdIvtRaw;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import lombok.*;

@Entity
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@IdClass(IdIvtRaw.class)
public class IvtRaw {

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

    @Id
    @Column(name = "EVTDATME")
    private String evtdatme;

    @Column(name = "PHASE")
    private Integer phase;

    @Column(name = "INV1")
    private Float inv1;

    @Column(name = "INV2")
    private Float inv2;

    @Column(name = "INV3")
    private Float inv3;

    @Column(name = "INV4")
    private Float inv4;

    @Column(name = "INV5")
    private Float inv5;

    @Column(name = "INV6")
    private Float inv6;

    @Column(name = "INV7")
    private Float inv7;

    @Column(name = "INV8")
    private Float inv8;

    @Column(name = "INV9")
    private Float inv9;

    @Column(name = "INV10")
    private Float inv10;

    @Column(name = "INV11")
    private Float inv11;

    @Column(name = "INV12")
    private Float inv12;

    @Column(name = "INV13")
    private Float inv13;

    @Column(name = "INV14")
    private Float inv14;

    @Column(name = "INV15")
    private Float inv15;

    @Column(name = "INV16")
    private Float inv16;

    @Column(name = "INV17")
    private Float inv17;

    @Column(name = "INV18")
    private Float inv18;

    @Column(name = "INV19")
    private Float inv19;

    @Column(name = "INV20")
    private Float inv20;

    @Column(name = "INA1")
    private Float ina1;

    @Column(name = "INA2")
    private Float ina2;

    @Column(name = "INA3")
    private Float ina3;

    @Column(name = "INA4")
    private Float ina4;

    @Column(name = "INA5")
    private Float ina5;

    @Column(name = "INA6")
    private Float ina6;

    @Column(name = "INA7")
    private Float ina7;

    @Column(name = "INA8")
    private Float ina8;

    @Column(name = "INA9")
    private Float ina9;

    @Column(name = "INA10")
    private Float ina10;

    @Column(name = "INA11")
    private Float ina11;

    @Column(name = "INA12")
    private Float ina12;

    @Column(name = "INA13")
    private Float ina13;

    @Column(name = "INA14")
    private Float ina14;

    @Column(name = "INA15")
    private Float ina15;

    @Column(name = "INA16")
    private Float ina16;

    @Column(name = "INA17")
    private Float ina17;

    @Column(name = "INA18")
    private Float ina18;

    @Column(name = "INA19")
    private Float ina19;

    @Column(name = "INA20")
    private Float ina20;

    @Column(name = "INP")
    private Float inp;

    @Column(name = "OUTV")
    private Float outv;

    @Column(name = "OUTVR")
    private Float outvr;

    @Column(name = "OURVS")
    private Float ourvs;

    @Column(name = "OUTVT")
    private Float outvt;

    @Column(name = "OUTA")
    private Float outa;

    @Column(name = "OUTAR")
    private Float outar;

    @Column(name = "OUTAS")
    private Float outas;

    @Column(name = "OUTAT")
    private Float outat;

    @Column(name = "OUTP")
    private Float outp;

    @Column(name = "PF")
    private Float pf;

    @Column(name = "FRQ")
    private Float frq;

    @Column(name = "TEMP")
    private Float temp;

    @Column(name = "EC")
    private Integer ec; // ERRCD

    @Column(name = "CPG")
    private Float cpg;

    @Column(name = "TPG")
    private Float tpg;

    @Column(name = "READTIME")
    private String readtime;

    @Column(name = "EVTDATE")
    private String evtdate;

    @Column(name = "INVERR")
    private Integer inverr;
}
