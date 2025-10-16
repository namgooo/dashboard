package Grandsun.Dashboard.Entity;

import Grandsun.Dashboard.IdClass.IdWeadayhis;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.ColumnDefault;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@ToString
@Table(name = "tb_weadayhis")
@NoArgsConstructor
@AllArgsConstructor
@IdClass(IdWeadayhis.class)
public class Weadayhis {

    @Id
    @Column(name = "EVTDATE")
    private String evtdate;

    @Id
    @Column(name = "EVTHOUR")
    private String evthour;

    @Id
    @Column(name = "LAT_X")
    private Integer latX; 

    @Id
    @Column(name = "LON_Y")
    private Integer lonY;

    @Id
    @Column(name = "YEAR")
    private Integer year;

    @Id
    @Column(name = "MONTH")
    private Integer month;

    @Id
    @Column(name = "DAY")
    private Integer day;

    @Column(name = "TEMPVAL")
    private Integer tempval;

    @Column(name = "RAINVAL")
    private Integer rainval;

    @Column(name = "HUMIVAL")
    private Integer humival;

    @Column(name = "PRECVAL")
    @ColumnDefault(value = "0")
    private Integer precval;

    @Column(name = "WINDVAL")
    private Integer windval;

    @Column(name = "SKYVAL")
    @ColumnDefault(value = "0")
    private Integer skyval;

    @Column(name = "VECVAL")
    private Integer vecval;

    @Column(name = "SNO")
    private String sno; // 시리얼번호

    @Column(name = "USETYPE")
    private String usetype;

    @Column(name = "UPDDATIME")
    private LocalDateTime upddatime;
}
