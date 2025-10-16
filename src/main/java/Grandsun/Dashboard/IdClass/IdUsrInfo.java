package Grandsun.Dashboard.IdClass;

import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@NoArgsConstructor
public class IdUsrInfo implements Serializable {

    private static final long serialVersionUID = 4098610941000000001L;

    @EqualsAndHashCode.Include
    public String userid;

    @EqualsAndHashCode.Include
    public String untid;

    @EqualsAndHashCode.Include
    public String cstid;

    @EqualsAndHashCode.Include
    public String pwrid;
}
