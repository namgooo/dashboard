package Grandsun.Dashboard.IdClass;

import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@NoArgsConstructor
public class IdPwrInfo implements Serializable {
    private static final long serialVersionUID = 4098610941000000002L;

    @EqualsAndHashCode.Include
    public String untid;

    @EqualsAndHashCode.Include
    public String cstid;

    @EqualsAndHashCode.Include
    public String pwrid;

//    @EqualsAndHashCode.Include
//    public String rtuid;

//    @EqualsAndHashCode.Include
//    public String modemid;
//
//    @EqualsAndHashCode.Include
//    public String modtype;

    @EqualsAndHashCode.Include
    public String ivtid;
}
