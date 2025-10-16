package Grandsun.Dashboard.IdClass;

import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@NoArgsConstructor
public class IdWeadayhis implements Serializable {

    private static final long serialVersionUID = 4098610941000000003L;

    @EqualsAndHashCode.Include
    public String evtdate;

    @EqualsAndHashCode.Include
    public String evthour;

    @EqualsAndHashCode.Include
    public Integer latX;

    @EqualsAndHashCode.Include
    public Integer lonY;

    @EqualsAndHashCode.Include
    public Integer year;

    @EqualsAndHashCode.Include
    public Integer month;

    @EqualsAndHashCode.Include
    public Integer day;

}
