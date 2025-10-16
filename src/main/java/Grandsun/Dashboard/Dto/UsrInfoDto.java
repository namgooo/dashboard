package Grandsun.Dashboard.Dto;

import Grandsun.Dashboard.Entity.PwrInfo;
import Grandsun.Dashboard.Entity.UsrInfo;
import com.nimbusds.openid.connect.sdk.claims.UserInfo;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.SortedMap;
import java.util.TreeMap;

@Getter
@Setter
public class UsrInfoDto {

    // 사용자
    // - USERID
    // - tb_cstusrinfo
    // - USER 마다 하나의 CSTID 를 가짐
    // - 하나의 CSTID 를 많은 유저가 중복해서 가질 수 있음

    // 발전소그룹
    // - UNTID, CSTID
    // - tb_cstmstinfo
    // - 여러개의 발전소를 가질 수 있음
    // - 실제로 발전소 정보가 있지는 않음.
    // - 발전소 종합 정보를 위해서 종합이라는 항목을 임의로 추가
    // - 모든 발전소의 정보를 가져오기 위해서 PWRID 없이 CSTID 로 검색하는 것이 빠름

    // 발전소
    // - PWRID, RTUID, MODEMID, MODTYPE
    // - tb_pwrmstinfo, tb_pwrrtuinfo, tb_rtumodmap
    // - 실제 발전소의 정보

    // tb_modivtmap 으로 modem 과 ivt 를 연결.

    // 인버터
    // - IVTID
    // - tb_invertinfo
    // - 발전소에 해당하는 모든 인버터를 개별로 가짐
    // - 발전소에 해당하는 모든 인버터를 가져오기 위해서는 IVTID 없이 PWRID 로 검색하는 것이 빠름
    // - 발전소 종합(그룹)에 해당하는 인버터를 가져오기 위해서는 CSTID 로 검색하는 것이 빠름
    // - 종합에 할당할때 첫번째 발전소의 인버터들부터 차례대로 종합에 할당하는 건 어떨지..
    // - 모든 발전소 항목에 index 0 번은 IVTID 가 없이 할당.

    private String userid = "";
    private String userpw = "";
    private String usernm = "";
    private String authid = "";
    private String untid = "";
    private String cstid = "";
    private String cstnm = "";
    private String cstaddr = "";
    private String cstzipno = "";

    private SortedMap<Integer, PwrInfoDto> mapPwrDtos = new TreeMap<>();

    public UsrInfoDto() {

    }

    public UsrInfoDto(List<UsrInfo> usrList) {
        if (usrList == null || usrList.isEmpty())
            return ;

        userid = usrList.get(0).getUserid();
        userpw = usrList.get(0).getUserpw();
        usernm = usrList.get(0).getUsernm();
        authid = usrList.get(0).getAuthid();
        untid = usrList.get(0).getUntid();
        cstid = usrList.get(0).getCstid();
        cstnm = usrList.get(0).getCstnm();
        cstaddr = usrList.get(0).getCstaddr();
        cstzipno = usrList.get(0).getCstzipno();

        boolean bGroup = false;
        if (usrList.size() > 1) {
            PwrInfoDto pwrInfo = new PwrInfoDto();
            pwrInfo.setPwrnm(cstnm + "(종합)");
            pwrInfo.setPwraddr(cstaddr);
            pwrInfo.setPwrzipno(cstzipno);
            pwrInfo.setGridX(usrList.get(0).getGridX());
            pwrInfo.setGridY(usrList.get(0).getGridY());
            pwrInfo.setConsdate(usrList.get(0).getConsdate());
            pwrInfo.setConfdate(usrList.get(0).getConfdate());
            pwrInfo.setMonidate(usrList.get(0).getMonidate());
            mapPwrDtos.put(0, pwrInfo);
            pwrInfo.getMapIvtDtos().put(0, new IvtInfoDto());
            bGroup = true;
        }

        int offset = 1;
        for (UsrInfo info : usrList) {
            // TOTAL 은 가장 빠른 날짜를 가지고 있어야 데이터 추출 시 모든 데이터 정상 출력 가능.
            if (bGroup) {
                PwrInfoDto total = mapPwrDtos.get(0);
                if (total.getConsdate() == null || total.getConsdate().isAfter(info.getConsdate())) {
                    total.setConsdate(info.getConsdate());
                }
                if (total.getConfdate() == null || total.getConfdate().isAfter(info.getConfdate())) {
                    total.setConfdate(info.getConfdate());
                }
                if (total.getMonidate() == null || total.getMonidate().isAfter(info.getMonidate())) {
                    total.setMonidate(info.getMonidate());
                }
            }
            PwrInfoDto pwrInfo = new PwrInfoDto(info);
            mapPwrDtos.put(offset++, pwrInfo);
//            mapPwrDtos.values().stream().toList();
        }
    }

    public void initPwrList(List<PwrInfo> pwrInfos) {
        if (pwrInfos == null || pwrInfos.isEmpty())
            return ;

        PwrInfoDto totalDto = null;
        if (mapPwrDtos.size() > 1)
            totalDto = mapPwrDtos.get(0);

        int totalIndex = 1;
        for (PwrInfoDto dto : mapPwrDtos.values()) {
            // 종합일 경우 넘어감
            if (dto.getPwrid().isEmpty())
                continue;

            // 발전소 개수만큼 정보 추가
            int offset = 0;
            for (PwrInfo info : pwrInfos) {
                if (offset == 0 && dto.getPwrid().equals(info.getPwrid())) {
                    dto.setPwrInfo(info);
                    offset++;
                }

                if (dto.getPwrid().equals(info.getPwrid())) {
                    IvtInfoDto ivtDto = new IvtInfoDto(info);
                    dto.getMapIvtDtos().put(Integer.parseInt(ivtDto.getStationno()), ivtDto);
                    // 종합일 경우 모든 인버터 정보를 포함
                    if (totalDto != null) {
                        totalDto.getMapIvtDtos().put(totalIndex++, ivtDto);
                    }
                }

                // 인버터 정보 추가

            }
        }
    }

    public String getPwrid(int pwrNo) {
        return mapPwrDtos.get(pwrNo).getPwrid();
    }

    public PwrInfoDto getPwrInfo(int pwrNo) {
        return mapPwrDtos.get(pwrNo);
    }

    public int getPwrCount() { return mapPwrDtos.size(); }

    public int getIvtCount(int pwrNo) {
//        if (pwrNo == 0) {
//            int count = 0;
//            for (PwrInfoDto dto : mapPwrDtos.values()) {
//                count += dto.getIvtCount();
//            }
//
//            return count;
//        }

        return getPwrInfo(pwrNo).getIvtCount();
    }


//    public UsrInfoDto(List<UsrInfo> usrList) {
//        userid = usrList.get(0).getUserid();
//        userpw = usrList.get(0).getUserpw();
//        usernm = usrList.get(0).getUsernm();
//        authid = usrList.get(0).getAuthid();
//        untid = usrList.get(0).getUntid();
//        cstid = usrList.get(0).getCstid();
//        cstnm = usrList.get(0).getCstnm();
//        cstaddr = usrList.get(0).getCstaddr();
//        cstzipno = usrList.get(0).getCstzipno();
////        count = usrList.size();
//        // 발전소는 1 부터 할당.
//        // 발전소의 개수가 2개 이상일 경우 0번에 종합 데이터 할당.
//        // 발전소가 1개일 경우 0번은 비워두는걸로.
//        // 0번은 CSTID 로 검색해서 데이터를 넣고 (UNTID, CSTID)
//        // 1번부터는 PWRID 로 검색해서 데이터를 넣는다. (UNTID, CSTID, PWRID)
//        // PWRID 에 값이 없으면 CSTID 로 검색하도록 하면 발전소종합, 발전소1, 발전소2... 같은 순서로 검색 가능.
//        // 시간이 얼마나 더 걸리느냐가 문젠데..... 일단 해보고 수정하는걸로~
//        if (usrList.size() > 1) {
//            PwrInfoDto pwrInfo = new PwrInfoDto();
//            pwrInfo.setPwrnm(cstnm + "(종합)");
//            pwrInfo.setPwraddr(cstaddr);
//            pwrInfo.setPwrzipno(cstzipno);
//            pwrInfo.setGridX(usrList.get(0).getGridX());
//            pwrInfo.setGridY(usrList.get(0).getGridY());
//            mapPwrDtos.put(0, pwrInfo);
//        }
//
//        int offset = 1;
//        for (UsrInfo info : usrList) {
//            PwrInfoDto pwrInfo = new PwrInfoDto(info);
//            mapPwrDtos.put(offset++, pwrInfo);
//        }
//    }
//
//    public PwrInfoDto getPwrInfo(int index) {
//        return mapPwrDtos.get(index);
//    }
}
