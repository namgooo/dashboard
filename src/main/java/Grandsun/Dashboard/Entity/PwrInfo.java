package Grandsun.Dashboard.Entity;

import Grandsun.Dashboard.IdClass.IdPwrInfo;
import groovy.transform.Immutable;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Getter
@Immutable
//@Embeddable
@Table(name = "DV_PWR_INDEXES")
@NoArgsConstructor
@AllArgsConstructor
@IdClass(IdPwrInfo.class)
public class PwrInfo {

    @Id
    @Column(name = "UNTID")
    private String untid;

    @Id
    @Column(name = "CSTID")
    private String cstid;

    @Id
    @Column(name = "PWRID")
    private String pwrid;

    @Column(name = "PWRNM")
    private String pwrnm;

    @Column(name = "PWRSTATUS")
    private Integer pwrstatus;

    @Column(name = "PWRADDR")
    private String pwraddr;

    @Column(name = "PWRZIPNO")
    private String pwrzipno;

    @Column(name = "CONSDATE")
    private LocalDate consdate;

    @Column(name = "CONFDATE")
    private LocalDate confdate;

    @Column(name = "MONIDATE")
    private LocalDate monidate;

    @Column(name = "LATITUDE")
    private Double latitude;

    @Column(name = "LONGITUDE")
    private Double longitude;

    @Column(name = "GRID_X")
    private Integer gridX;

    @Column(name = "GRID_Y")
    private Integer gridY;

    @Column(name = "RTUID")
    private String rtuid;

    @Column(name = "RTUSTATUS")
    private String rtustatus;

    @Column(name = "MODEMID")
    private String modemid;

    @Column(name = "MODTYPE")
    private Integer modtype;

    @Column(name = "TABLETYPE")
    private String tabletype;

    @Id
    @Column(name = "IVTID")
    private String ivtid;

    @Column(name = "CAPACITY")
    private Float capacity;

    @Column(name = "IVTSTATUS")
    private Integer ivtstatus;

    @Column(name = "OUTP")
    private Integer outp;

    @Column(name = "STATIONNO")
    private String stationno;
}
