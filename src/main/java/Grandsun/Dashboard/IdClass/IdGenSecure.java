package Grandsun.Dashboard.IdClass;

import jakarta.persistence.Column;
import jakarta.persistence.Id;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@NoArgsConstructor
public class IdGenSecure implements Serializable {
    private static final long serialVersionUID = 4098610941000000007L;

    @EqualsAndHashCode.Include
    public String area;

    @EqualsAndHashCode.Include
    public String pwrid;

    @EqualsAndHashCode.Include
    public String ivtid;

    @EqualsAndHashCode.Include
    public String axis;

    @EqualsAndHashCode.Include
    public String evthh;
}
