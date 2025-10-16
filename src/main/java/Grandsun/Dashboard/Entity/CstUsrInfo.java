package Grandsun.Dashboard.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDateTime;


// 로그인 시 받아야 할 사용자 정보 정리 -- 검토 후 추후 적용 예정
// 해킹 관련 검색 시 해킹에 취약하다 얘기는 없어서 저장하고 있어도 무방할듯
// 서버에는
/*
< USERINFO >
USERID
USRENM
UNTID
UNTNM
CSTID
CSTNM
    <PWRINFO >
    PWRID
    PWRNM
    ADDR1
    ADDR2
        <RTUINFO >
        RTUID
        MODEMID
        MODTYPE
        IVTID - LIST




*/



@Entity
@Getter
@Setter
@ToString
@Table(name = "tb_cstusrinfo")
public class CstUsrInfo {

    @Column(name = "UNTID")
    private String untId;

    @Column(name = "CSTID")
    private String cstId;

    @Id
    @Column(name = "USERID")
    private String userId;

    @Column(name = "USERPW")
    private String userPw;

    @Column(name = "AUTHID")
    private String authId; // ROLE

    @Column(name = "USERNM")
    private String userNm;

    @Column(name = "USERTEL")
    private String userTel;

    @Column(name = "USEREMAIL")
    private String userEmail;

    @Column(name = "NOTIDAY")
    private String notiDay;

    @Column(name = "NOTISHHMM")
    private String notiShhmm;

    @Column(name = "NOTIEHHMM")
    private String notiEhhmm;

    @Column(name = "REMARK")
    private String remark;

    @Column(name = "USETYPE")
    private String useType;

    @Column(name = "REGUSER")
    private String regUser;

    @Column(name = "EDTUSER")
    private String edtUser;

    @Column(name = "REGDATIME")
    private LocalDateTime regDatime;

    @Column(name = "EDTDATIME")
    private LocalDateTime edtDatime;

    @Column(name = "ZIPNO")
    private String zipNo;

    @Column(name = "ADDR1")
    private String addr1;

    @Column(name = "ADDR2")
    private String addr2;

    @Column(name = "LOGINTYPE")
    private Integer loginType;

    @Column(name = "RECVYN")
    private Integer recvYn;

    @Column(name = "GENDER")
    private Integer gender;

    @Column(name = "SMSRCVYN")
    private Integer smsRcvYn;

    @Column(name = "KAKAORCVYN")
    private Integer kakaoRcvYn;

    @Column(name = "MAILRCVYN")
    private Integer mailRcvYn;

    @Column(name = "LASTLGNDATIME")
    private LocalDateTime lastLgnDatime;

    @Column(name = "BIRTHDAY")
    private String birthday;

    @Column(name = "LOSTMPDATIME")
    private LocalDateTime lostMpDatime;

    @Column(name = "REQLMSDATIME")
    private LocalDateTime ReqLmsDatime;

    @Column(name = "ACCESSKEY")
    private String accessKey;

    @Column(name = "MLOGINKEY")
    private String mLoginKey;

    @Column(name = "MTHEMA")
    private String mThema;

    @Column(name = "ONMMGRTEL")
    private String OnmMgrTel;
}
