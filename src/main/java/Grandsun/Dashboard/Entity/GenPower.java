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
public class GenPower {

    @Id
    @Column(name = "UNTID")
    private String untid;

    @Column(name = "EVTDATE")
    private String evtdate;

    @Column(name = "PREVCPG")
    private Float prevcpg;

    @Column(name = "PREVGENTIME")
    private Float prevgentime;

    @Column(name = "TODAYCPG")
    private Float todaycpg;

    @Column(name = "TODAYGENTIME")
    private Float todaygentime;

    @Column(name = "WEEKCPG")
    private Float weekcpg;

    @Column(name = "WEEKGENTIME")
    private Float weekgentime;

    @Column(name = "MONTHCPG")
    private Float monthcpg;

    @Column(name = "MONTHDAYS")
    private Integer monthdays;

    @Column(name = "MONTHGENTIME")
    private Float monthgentime;

    @Column(name = "YEARCPG")
    private Float yearcpg;

    @Column(name = "YEARDAYS")
    private Integer yeardays;

    @Column(name = "YEARGENTIME")
    private Float yeargentime;

    @Column(name = "ACCMCPG")
    private Float accmcpg;

    @Column(name = "CAPACITY")
    private Float capacity;

}
