package Grandsun.Dashboard.Entity;

import Grandsun.Dashboard.IdClass.IdUsrInfo;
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
@Table(name = "DV_USR_INDEXES")
@NoArgsConstructor
@AllArgsConstructor
@IdClass(IdUsrInfo.class)
public class UsrInfo {

    @Id
    @Column(name = "USERID")
    private String userid;

    @Column(name = "USERPW")
    private String userpw;

    @Column(name = "USERNM")
    private String usernm;

    @Column(name = "AUTHID")
    private String authid;

    @Id
    @Column(name = "UNTID")
    private String untid;

    @Id
    @Column(name = "CSTID")
    private String cstid;

    @Column(name = "CSTNM")
    private String cstnm;

    @Column(name = "CSTADDR")
    private String cstaddr;

    @Column(name = "CSTZIPNO")
    private String cstzipno;

    @Id
    @Column(name = "PWRID")
    private String pwrid;

    @Column(name = "PWRNM")
    private String pwrnm;

    @Column(name = "PWRADDR")
    private String pwraddr;

    @Column(name = "PWRZIPNO")
    private String pwrzipno;

    @Column(name = "PWRSTATUS")
    private Integer pwrstatus;

    @Column(name = "RATESMP")
    private Float ratesmp;

    @Column(name = "RATEREC")
    private Float raterec;

    @Column(name = "RATEWEIGHT")
    private Float rateweight;

    @Column(name = "CONSDATE")
    private LocalDate consdate;

    @Column(name = "CONFDATE")
    private LocalDate confdate;

    @Column(name = "MONIDATE")
    private LocalDate monidate;

    @Column(name = "GRID_X")
    private Integer gridX;

    @Column(name = "GRID_Y")
    private Integer gridY;
}
