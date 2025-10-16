package Grandsun.Dashboard.IdClass;

import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@NoArgsConstructor
public class IdIvtRaw implements Serializable {

    private static final long serialVersionUID = 4098610941000000004L;

    @EqualsAndHashCode.Include
    public String untid;

    @EqualsAndHashCode.Include
    public String ivtid;

    @EqualsAndHashCode.Include
    public String evtdatme;

}
