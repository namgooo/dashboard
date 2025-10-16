package Grandsun.Dashboard.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import javax.transaction.Transactional;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@ToString
//@NamedStoredProcedureQueries({
//    @NamedStoredProcedureQuery(name = "findByCstUserLogin",
//        procedureName = "SP_GET_TBCSTUSRINFO_M_ITEM_TYPE1",
//        resultClasses = CstUser.class,
//        parameters =
//            {
//                @StoredProcedureParameter(mode = ParameterMode.IN, name = "_USERID", type = String.class),
//                @StoredProcedureParameter(mode = ParameterMode.IN, name = "_USERPW", type = String.class),
//                @StoredProcedureParameter(mode = ParameterMode.IN, name = "_MLOGINKEY", type = String.class)
//            }
//    )
//})
public class CstUser {

    //    @Id
    @Column(name = "UNTID")
    private String untId;

    @Column(name = "UNTNM")
    private String untNm;

    //    @Id
    @Column(name = "CSTID")
    private String cstId;

    @Column(name = "CSTNM")
    private String cstNm;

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

    @Column(name = "ACCESSKEY")
    private String accessKey;

    @Column(name = "MLOGINKEY")
    private String mLoginKey;

    @Column(name = "MTHEMA")
    private String mThema;

    @Column(name = "SNYCSTATE")
    private Integer syncState;

    @Column(name = "STATECODE")
    private String stateCode;
}

