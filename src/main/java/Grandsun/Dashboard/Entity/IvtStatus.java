package Grandsun.Dashboard.Entity;

import groovyjarjarpicocli.CommandLine;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Getter
@Setter
@ToString
public class IvtStatus {

    @Id
    @Column(name = "IVTID")
    private String ivtid;

//    @Column(name = "PWRID")
//    private String pwrid;

    @Column(name = "PWRNM")
    private String pwrnm;

    @Column(name = "PWRSTATUS")
    private Integer pwrstatus;

    @Column(name = "STATIONNO")
    private String stationno;

    @Column(name = "IVTSTATUS")
    private Integer ivtstatus;

    @Column(name = "OUTP")
    private Integer outp;

    @Column(name = "ECCODE")
    private Integer eccode;

    @Column(name = "ALTLV")
    private String altlv;

    @Column(name = "UPDATIME")
    private String updatime;
}
