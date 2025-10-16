package Grandsun.Dashboard.IdClass;

import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@NoArgsConstructor
public class IdIvtGenChart implements Serializable {
    private static final long serialVersionUID = 4098610941000000006L;

    @EqualsAndHashCode.Include
    public String untid;

    @EqualsAndHashCode.Include
    public String ivtid;

    @EqualsAndHashCode.Include
    public String axis;
}
