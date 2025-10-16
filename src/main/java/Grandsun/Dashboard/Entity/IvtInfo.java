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
public class IvtInfo {

    @Id
    @Column(name = "IVTID")
    private String ivtid;

    @Column(name = "PWRNM")
    private String pwrnm;

    @Column(name = "STATIONNO")
    private String stationno;

    @Column(name = "IVTSTATUS")
    private Integer ivtstatus;
}
