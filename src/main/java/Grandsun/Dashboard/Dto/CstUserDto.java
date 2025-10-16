package Grandsun.Dashboard.Dto;

import Grandsun.Dashboard.Entity.CstUser;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class CstUserDto {

    private String untId;

    private String untNm;

    private String cstId;

    private String cstNm;

    private String userId;

    private String userPw;

    private String authId;

    private String userNm;

    private String userTel;

    private String userMail;

    private String notiDay;

    private String notiShhmm;

    private String notiEhhmm;

    private String remark;

    private String useType;

    private String regUser;

    private String edtUser;

    private LocalDateTime regDatime;

    private LocalDateTime edtDatime;

    private String zipNo;

    private String addr1;

    private String addr2;

    private Integer loginType;

    private Integer recvYn;

    private Integer gender;

    private Integer smsRcvYn;

    private Integer kakaoRcvYn;

    private Integer mailRcvYn;

    private LocalDateTime lastLgnDatime;

    private String birthday;

    private LocalDateTime lostMpDatime;

    private String accessKey;

    private String mLoginKey;

    private String mThema;

    private Integer syncState;

    private String stateCode;

    public CstUserDto(CstUser cstUser) {
        untId = cstUser.getUntId();
        untNm = cstUser.getUntNm();
        cstId = cstUser.getCstId();
        cstNm = cstUser.getCstNm();
        userId = cstUser.getUserId();
        userPw = cstUser.getUserPw();
        authId = cstUser.getAuthId();
        userNm = cstUser.getUserNm();
        userTel = cstUser.getUserTel();
        userMail = cstUser.getUserEmail();
        notiDay = cstUser.getNotiDay();
        notiShhmm = cstUser.getNotiShhmm();
        notiEhhmm = cstUser.getNotiEhhmm();
        remark = cstUser.getRemark();
        useType = cstUser.getUseType();
        regUser = cstUser.getRegUser();
        edtUser = cstUser.getEdtUser();
        regDatime = cstUser.getRegDatime();
        edtDatime = cstUser.getEdtDatime();
        zipNo = cstUser.getZipNo();
        addr1 = cstUser.getAddr1();
        addr2 = cstUser.getAddr2();
        loginType = cstUser.getLoginType() == null ? 0 : cstUser.getLoginType();
        recvYn = cstUser.getRecvYn() == null ? 0 : cstUser.getRecvYn();
        gender = cstUser.getGender() == null ? 0 : cstUser.getGender();
        smsRcvYn = cstUser.getSmsRcvYn() == null ? 0 : cstUser.getSmsRcvYn();
        kakaoRcvYn = cstUser.getKakaoRcvYn() == null ? 0 : cstUser.getKakaoRcvYn();
        mailRcvYn = cstUser.getMailRcvYn() == null ? 0 : cstUser.getMailRcvYn();
        lastLgnDatime = cstUser.getLastLgnDatime();
        birthday = cstUser.getBirthday();
        lostMpDatime = cstUser.getLostMpDatime();
        accessKey = cstUser.getAccessKey();
        mLoginKey = cstUser.getMLoginKey();
        mThema = cstUser.getMThema();
        syncState = cstUser.getSyncState() == null ? 0 : cstUser.getSyncState();
        stateCode = cstUser.getStateCode();
    }
}
