package Grandsun.Dashboard.Entity;

import Grandsun.Dashboard.IdClass.IdGenChart;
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
@IdClass(IdGenChart.class)
public class GenChart {

    @Id
    @Column(name = "UNTID")
    private String untid;

    @Id
    @Column(name = "IVTID")
    private String ivtid;

    @Id
    @Column(name = "AXIS")
    private String axis;

    @Column(name = "TPG")
    private Float tpg;
}
