package Grandsun.Dashboard.Entity;

import groovy.transform.Immutable;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@Immutable
@Embeddable
@Table(name = "DV_GEN_INDEXES")
@NoArgsConstructor
@AllArgsConstructor
public class Indexes {

    @Column(name = "UNTID")
    private String untId;

    @Column(name = "CSTID")
    private String cstId;

    @Id
    @Column(name = "USERID")
    private String userId;

    @Column(name = "PWRID")
    private String pwrId;

    @Column(name = "RTUID")
    private String rtuId;

    @Column(name = "MODEMID")
    private String modemId;

    @Column(name = "MODTYPE")
    private String modType;

    @Column(name = "IVTID")
    private String ivtId;
}
