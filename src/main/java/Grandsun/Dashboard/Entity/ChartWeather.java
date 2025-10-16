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
public class ChartWeather {

    @Id
    @Column(name = "AXIS")
    private String axis; // 기준(시간, 날짜)

    @Column(name = "SKYVAL")
    private Integer skyval; // 날씨 상태

    @Column(name = "PRECVAL")
    private Integer precval; // 강수 형태

}
