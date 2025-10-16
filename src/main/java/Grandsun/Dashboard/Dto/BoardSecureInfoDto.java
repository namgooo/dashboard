package Grandsun.Dashboard.Dto;

import Grandsun.Dashboard.Entity.GenSecure;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BoardSecureInfoDto {

    private String area = "";
    private String pwrid = "";
    private String pwrnm = "";
    private String pwraddr = "";
    private String ivtid = "";
    private String stationno = "";
    private float capacity = 0.f;

    public BoardSecureInfoDto(GenSecure secure) {

    }
}
