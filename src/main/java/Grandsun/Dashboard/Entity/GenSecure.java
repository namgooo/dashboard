package Grandsun.Dashboard.Entity;

import Grandsun.Dashboard.IdClass.IdGenChart;
import Grandsun.Dashboard.IdClass.IdGenSecure;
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
@IdClass(IdGenSecure.class)
public class GenSecure {

    @Id
    @Column(name = "AREA")
    private String area;

    @Column(name = "UNTID")
    private String untid;

    @Id
    @Column(name = "PWRID")
    private String pwrid;

    @Column(name = "PWRNM")
    private String pwrnm;

    @Column(name = "PWRADDR")
    private String pwraddr;

    @Column(name = "INSTYPE")
    private Integer instype;

    @Column(name = "INSPWR")
    private Integer inspwr;

    @Id
    @Column(name = "IVTID")
    private String ivtid;

    @Column(name = "STATIONNO")
    private String stationno;

    @Column(name = "CAPACITY")
    private Float gridX;

    @Id
    @Column(name = "AXIS")
    private String axis;

    @Id
    @Column(name = "EVTHH")
    private String evthh;

    @Column(name = "CPG")
    private Float cpg;

    @Column(name = "GENTIME")
    private Float gentime;
}
