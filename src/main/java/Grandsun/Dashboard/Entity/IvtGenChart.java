package Grandsun.Dashboard.Entity;

import Grandsun.Dashboard.IdClass.IdIvtGenChart;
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
@IdClass(IdIvtGenChart.class)
public class IvtGenChart {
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
    @Column(name = "AXIS")
    private String axis;

    @Column(name = "TPG")
    private Float tpg; // 금일 발전량
}


