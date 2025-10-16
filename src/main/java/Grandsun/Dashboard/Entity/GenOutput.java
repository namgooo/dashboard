package Grandsun.Dashboard.Entity;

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
public class GenOutput {

    @Id
    @Column(name = "UNTID")
    private String untid; // 발전소 아이디

    @Column(name = "PHASE")
    private Integer phase; // 전기 상

    @Column(name = "TOTALCO2")
    private Float totalco2; // CO2 총량

    @Column(name = "EVTDATME")
    private String evtdatme; // 측정 시간

    @Column(name = "OUTP")
    private Float outp; // 출력 전력

    @Column(name = "INV")
    private Float inv; // 인버터

    @Column(name = "INA")
    private Float ina; // 입력 전류

    @Column(name = "OUTV")
    private Float outv; // 출력 전압

    @Column(name = "OUTA")
    private Float outa; // 출력 전류

    @Column(name = "OUTV3")
    private Float outv3; // 삼상 출력 전압

    @Column(name = "OUTA3")
    private Float outa3; // 삼상 출력 전류

}
