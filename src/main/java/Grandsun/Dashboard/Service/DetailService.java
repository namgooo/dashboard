package Grandsun.Dashboard.Service;

import Grandsun.Dashboard.Config.Util.CommonUtil;
import Grandsun.Dashboard.Dto.IvtRawDto;
import Grandsun.Dashboard.Dto.UsrInfoDto;
import Grandsun.Dashboard.Entity.IvtRaw;
import Grandsun.Dashboard.Entity.PwrInfo;
import Grandsun.Dashboard.Repository.IvtRawRepository;
import Grandsun.Dashboard.Repository.PwrInfoRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.TimeUnit;

import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class DetailService {

    private final PwrInfoRepository pwrInfoRepository;
    private final IvtRawRepository ivtRawRepository;

//    public List<String> getLogTables(String untId, String cstId, String pwrId, String ivtId, LocalDate evtDate) {
//        return pwrInfoRepository.getLogTable(untId, cstId, pwrId, ivtId, evtDate.toString());
//    }


//    public Integer getLatestHour(LocalDate date, String table, Integer direction) {
//        String strDate = date.format(DateTimeFormatter.ofPattern("yyyy-MM-dd")) + " %";
//        IvtRaw raw = null;
//        try {
//            raw = ivtRawRepository.getIvtRawDetailCheck(strDate, table, direction);
//        }
//        catch (Exception e) {
//            System.out.println("getLatestHour ERROR : " + e.getMessage());
//            return -2;
//        }
//
//        if (raw == null || raw.getEvtdatme().isEmpty())
//            return -1;
//
//        return Integer.parseInt(raw.getEvtdatme().substring(11, 13));
//    }

    public List<IvtRawDto> getIvtRawDtos(UsrInfoDto user, Integer pwrNo, LocalDate startDate, LocalDate endDate, LocalDate evtDate, Integer hour) {
        String untId = user.getUntid();
        String cstId = user.getCstid();
        String pwrId = user.getPwrid(pwrNo);
        List<IvtRawDto> ivtRawDtos = new ArrayList<>();
//        if (evtDate.isBefore(startDate) || evtDate.isAfter(endDate))
//            return ivtRawDtos;

        String strDate;
        if (hour > 0)
            strDate = evtDate.format(DateTimeFormatter.ofPattern("yyyy-MM-dd")) + " " + String.format("%02d", hour) + ":%";
        else
            strDate = evtDate.format(DateTimeFormatter.ofPattern("yyyy-MM-dd")) + " %";


        List<String> tables = pwrInfoRepository.getLogTable(untId, cstId, pwrId, "", strDate);
        for (String table : tables) {
            List<IvtRaw> ivtRaws;
            try {
                ivtRaws = ivtRawRepository.getIvtRawDetail(untId, cstId, pwrId, "", strDate, table);
            } catch (Exception e) {
                System.out.println("getIvtRawDtos ERROR : " + e.getMessage());
                log.error("getIvtRawDtos ERROR : " + e.getMessage());
                continue;
            }

            List<IvtRawDto> ivtRawDto = ivtRaws.stream().map(IvtRawDto::new).toList();
//            for (IvtRawDto rawDto : ivtRawDto) {
//                rawDto.setPwrnm(mapPwrnm.get(rawDto.getIvtid()).replace("태양광", "").replace("발전소", "").trim());
//                rawDto.setStationno(mapStationno.get(rawDto.getIvtid()));
//            }
            ivtRawDtos.addAll(ivtRawDto);
        }

        return ivtRawDtos;
    }

    // 하루치 데이터 요청
    public List<IvtRawDto> getDayIvtRawDtos(UsrInfoDto user, Integer pwrNo, Integer direction, LocalDate evtDate, Integer hour) {
        String untId = user.getUntid();
        String cstId = user.getCstid();
        String pwrId = user.getPwrid(pwrNo);

        List<IvtRaw> ivtRaws = new ArrayList<>();
        // 테스트 해보기 !!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!
        LocalDate confdate = user.getPwrInfo(pwrNo).getConfdate();
        if (evtDate.isBefore(confdate)) {
            List<IvtRawDto> dtos = new ArrayList<>();
            IvtRawDto raw = new IvtRawDto();
            raw.setEvtdatme(confdate.toString());
            dtos.add(raw);
            return dtos;
        }

        String strDate = evtDate.format(DateTimeFormatter.ofPattern("yyyy-MM-dd")) + " %";
//        List<String> tables = pwrInfoRepository.getLogTable(untId, cstId, pwrId, "", strDate);
        List<String> tables;
        try {
            tables = pwrInfoRepository.getLogTable(untId, cstId, pwrId, "", strDate);
        }
        catch (Exception e) {
            System.out.println("getLogTable ERROR : " + e.getMessage());
            log.error("getLogTable ERROR : " + e.getMessage());
            return ivtRaws.stream().map(IvtRawDto::new).toList();
        }

        if (tables.isEmpty())
            return ivtRaws.stream().map(IvtRawDto::new).toList();

        for (String table : tables) {
            String date = evtDate.format(DateTimeFormatter.ofPattern("yyyy-MM-dd")) + " %";
            List<IvtRaw> raws;
            try {
                raws = ivtRawRepository.getIvtRawDetail(untId, cstId, pwrId, "", date, table);
            } catch (Exception e) {
                System.out.println("getDayIvtRawDtos ERROR : " + e.getMessage());
                log.error("getDayIvtRawDtos ERROR : " + e.getMessage());
                continue;
            }

//            List<IvtRaw> raws = ivtRawRepository.getIvtRawDetail(untId, cstId, pwrId, "", date, table);
            if (raws.isEmpty())
                return ivtRaws.stream().map(IvtRawDto::new).toList();

            // 시간으로 데이터를 나눠야 할때
            List<IvtRaw> filter = new ArrayList<>();
            String param;
            switch (hour) {
                case 5 :
                    param = CommonUtil.getDate(raws.get(raws.size() - 1).getEvtdatme()).format(DateTimeFormatter.ofPattern("yyyy-MM-dd"))
                            + " " + String.format("%02d", CommonUtil.getDateElement(3, raws.get(raws.size() - 1).getEvtdatme()));
                    for (IvtRaw raw : raws) {
                        if (raw.getEvtdatme().contains(param))
                            filter.add(raw);
                    }
                    break;
                case 19 :
                    param = CommonUtil.getDate(raws.get(0).getEvtdatme()).format(DateTimeFormatter.ofPattern("yyyy-MM-dd"))
                            + " " + String.format("%02d", CommonUtil.getDateElement(3, raws.get(0).getEvtdatme()));
                    for (IvtRaw raw : raws) {
                        if (raw.getEvtdatme().contains(param))
                            filter.add(raw);
                    }
                    break;
                default :
                    filter.addAll(raws);
                    break;
            }

            ivtRaws.addAll(filter);
        }

        return ivtRaws.stream().map(IvtRawDto::new).toList();
    }

    public List<IvtRawDto> getPeriodIvtRawDtos(UsrInfoDto user, Integer pwrNo, Integer direction, LocalDate startDate, LocalDate endDate, LocalDate date, Integer hour) {
        String untId = user.getUntid();
        String cstId = user.getCstid();
        String pwrId = user.getPwrid(pwrNo);
        List<IvtRaw> ivtRaws = new ArrayList<>();

        LocalDate confdate = user.getPwrInfo(pwrNo).getConfdate();
        LocalDate start = LocalDate.of(startDate.getYear(), startDate.getMonthValue(), startDate.getDayOfMonth());
        LocalDate end = LocalDate.of(endDate.getYear(), endDate.getMonthValue(), endDate.getDayOfMonth());
        if (direction == 1)
            end = date;
        else
            start = date;

        // 월이 변경 되었을 때 검색 기간을 줄여 속도향상을 하기 위해 사용.. 필요시 적용
//        int moveMonth = 0;
        LocalDate currentDate = date;
        while (true) {
            if (currentDate.isBefore(confdate)) {
                List<IvtRawDto> dtos = new ArrayList<>();
                IvtRawDto raw = new IvtRawDto();
                raw.setEvtdatme(confdate.toString());
                dtos.add(raw);
                return dtos;
            }

            if (currentDate.isBefore(startDate)) {
                List<IvtRawDto> dtos = new ArrayList<>();
                IvtRawDto raw = new IvtRawDto();
                raw.setEvtdatme(startDate.toString());
                dtos.add(raw);
                return dtos;
            }

            if (currentDate.isAfter(endDate)) {
                List<IvtRawDto> dtos = new ArrayList<>();
                IvtRawDto raw = new IvtRawDto();
                raw.setEvtdatme(endDate.toString());
                dtos.add(raw);
                return dtos;
            }

//            List<String> tables = pwrInfoRepository.getLogTable(untId, cstId, pwrId, "", currentDate.toString());
            List<String> tables;
            try {
                tables = pwrInfoRepository.getLogTable(untId, cstId, pwrId, "", currentDate.toString());
            }
            catch (Exception e) {
                System.out.println("getLogTable ERROR : " + e.getMessage());
                log.error("getLogTable ERROR : " + e.getMessage());
                return ivtRaws.stream().map(IvtRawDto::new).toList();
            }

            if (tables.isEmpty()) {
                if (direction == 1) {
                    LocalDate temp = currentDate.minusMonths(1);
                    currentDate = LocalDate.of(temp.getYear(), temp.getMonthValue(), temp.lengthOfMonth());
                } else {
                    LocalDate temp = currentDate.plusMonths(1);
                    currentDate = LocalDate.of(temp.getYear(), temp.getMonthValue(), 1);
                }

                continue;
            }

            for (String table : tables) {
//                try {
//                    System.out.println("PERIOD TB : " + table);
//                    System.out.println("PERIOD DATE : " + currentDate);

                    // tabletype 에 따라서 가져오는 개수를 다르게 가야함.
                    // - gsrems 는 인버터 개수 * 60
                    // - 다른 애들은 시간당이면 60 하루치면 60 * 15 = 900
//                    Integer limit = table.contains("gsrems")
//                            ? user.getIvtCount(pwrNo) * 60 * (hour < 0 ? 15 : 1)
//                            : user.getPwrCount() * 60 * (hour < 0 ? 15 : 1);
//                    List<IvtRaw> raws = ivtRawRepository.getIvtRawPeriodDetail(untId, cstId, pwrId, "",
//                            moveMonth == 1 ? currentDate.toString() : start.toString(),
//                            moveMonth == 2 ? currentDate.toString() : end.toString(),
//                            table, direction, hour);

                    List<IvtRaw> raws;
                    try {
                        raws = ivtRawRepository.getIvtRawPeriodDetail(untId, cstId, pwrId, "",
                                start.toString(), end.toString(), table, direction, hour);
                    }
                    catch (Exception e) {
                        System.out.println("getPeriodIvtRawDtos ERROR : " + e.getMessage());
                        log.error("getPeriodIvtRawDtos ERROR : " + e.getMessage());
                        continue;
                    }
//                    List<IvtRaw> raws = ivtRawRepository.getIvtRawPeriodDetail(untId, cstId, pwrId, "",
//                            start.toString(), end.toString(), table, direction, hour);
                    if (!raws.isEmpty()) {
                        String evtDate;
                        if (direction == 1) {
                            evtDate = CommonUtil.getDate(raws.get(0).getEvtdatme()).format(DateTimeFormatter.ofPattern("yyyy-MM-dd")) + " "
                                    + (hour > 0 ? String.format("%02d", CommonUtil.getDateElement(3, raws.get(0).getEvtdatme())) : "");
                        }
                        else {
                            evtDate = CommonUtil.getDate(raws.get(0).getEvtdatme()).format(DateTimeFormatter.ofPattern("yyyy-MM-dd")) + " "
                                    + (hour > 0 ? String.format("%02d", CommonUtil.getDateElement(3, raws.get(0).getEvtdatme())) : "");
                        }

                        List<IvtRaw> filter = new ArrayList<>();
                        for (IvtRaw raw : raws) {
                            if (raw.getEvtdatme().contains(evtDate))
                                filter.add(raw);
                        }

                        ivtRaws.addAll(filter);
                    }
//                } catch (Exception e) {
//                    System.out.println("getPeriodIvtRawDtos ERROR : " + e.getMessage());
//                    log.error("getPeriodIvtRawDtos ERROR : " + e.getMessage());
//                }
            }

            if (!ivtRaws.isEmpty())
                return ivtRaws.stream().map(IvtRawDto::new).toList();

//            if (moveMonth > 0) {
//                moveMonth = 0;
//                continue;
//            }

            if (direction == 1) {
                LocalDate temp = currentDate.minusMonths(1);
                currentDate = LocalDate.of(temp.getYear(), temp.getMonthValue(), temp.lengthOfMonth());
//                moveMonth = 1;
            } else {
                LocalDate temp = currentDate.plusMonths(1);
                currentDate = LocalDate.of(temp.getYear(), temp.getMonthValue(), 1);
//                moveMonth = 2;
            }
            System.out.println("PERIOD MOVE : " + currentDate);
        }
    }

    // 기간 데이터 요청
//    public List<IvtRawDto> getPeriodCheckIvtRawDtos(UsrInfoDto user, Integer pwrNo, Integer direction, LocalDate startDate, LocalDate endDate, LocalDate date, Integer hour) {
//        String untId = user.getUntid();
//        String cstId = user.getCstid();
//        String pwrId = user.getPwrid(pwrNo);
//        List<IvtRaw> ivtRaws = new ArrayList<>();
//        // 종료일의 월부터 시작일의 월까지 검색
//        // 가장 빠르게 검색되는 것을 반환
//        LocalDate confdate = user.getPwrInfo(pwrNo).getConfdate();
//        // 데이터가 없을때 consdate 만 넣어서 레코드 1개 반환.
//
////        if (date.isBefore(consdate)) {
////            List<IvtRawDto> dtos = new ArrayList<>();
////            IvtRawDto raw = new IvtRawDto();
////            raw.setEvtdatme(consdate.toString());
////            dtos.add(raw);
////            return dtos;
////        }
//
//        // start 와 end 는 direction 에 따라서 한번 설정 후 고정
//        // 테이블이 없을 경우 테이블을 이동할 변수 필요.
//        LocalDate start = LocalDate.of(startDate.getYear(), startDate.getMonthValue(), startDate.getDayOfMonth());
//        LocalDate end = LocalDate.of(endDate.getYear(), endDate.getMonthValue(), endDate.getDayOfMonth());
//        if (direction == 1)
//            end = date;
//        else
//            start = date;
//
//        LocalDate currentDate = date;
//        while (true) {
//            if (currentDate.isBefore(confdate)) {
//                List<IvtRawDto> dtos = new ArrayList<>();
//                IvtRawDto raw = new IvtRawDto();
//                raw.setEvtdatme(confdate.toString());
//                dtos.add(raw);
//                return dtos;
//            }
//
//            if (currentDate.isBefore(startDate)) {
//                List<IvtRawDto> dtos = new ArrayList<>();
//                IvtRawDto raw = new IvtRawDto();
//                raw.setEvtdatme(startDate.toString());
//                dtos.add(raw);
//                return dtos;
//            }
//
//            if (currentDate.isAfter(endDate)) {
//                List<IvtRawDto> dtos = new ArrayList<>();
//                IvtRawDto raw = new IvtRawDto();
//                raw.setEvtdatme(endDate.toString());
//                dtos.add(raw);
//                return dtos;
//            }
//
////            if (currentDate.isBefore(consdate) || currentDate.isBefore(startDate.minusDays(1)) || currentDate.isAfter(endDate.plusDays(1))) {
////                List<IvtRawDto> dtos = new ArrayList<>();
////                IvtRawDto raw = new IvtRawDto();
////                if (currentDate.isBefore(consdate))
////                    raw.setEvtdatme(consdate.toString());
////                else if (currentDate.isBefore(startDate.minusDays(1)))
////                    raw.setEvtdatme(startDate.toString());
////                else if (currentDate.isAfter(endDate.plusDays(1)))
////                    raw.setEvtdatme(endDate.toString());
////                dtos.add(raw);
////                return dtos;
////            }
//
////            if (currentDate.isBefore(consdate)) {
////                List<IvtRawDto> dtos = new ArrayList<>();
////                IvtRawDto raw = new IvtRawDto();
////                raw.setEvtdatme(consdate.toString());
////                dtos.add(raw);
////                return dtos;
////            }
////
////            if (currentDate.isBefore(startDate) || currentDate.isAfter(endDate))
////                break;
//
//            List<String> tables = pwrInfoRepository.getLogTable(untId, cstId, pwrId, "", currentDate.toString());
//            if (tables.isEmpty()) {
//                if (direction == 1) {
//                    LocalDate temp = currentDate.minusMonths(1);
//                    currentDate = LocalDate.of(temp.getYear(), temp.getMonthValue(), temp.lengthOfMonth());
//                } else {
//                    LocalDate temp = currentDate.plusMonths(1);
//                    currentDate = LocalDate.of(temp.getYear(), temp.getMonthValue(), 1);
//                }
//
//                continue;
//            }
////
//            for (String table : tables) {
//                try {
//                    System.out.println("PERIOD TB : " + table);
//                    System.out.println("PERIOD DATE : " + currentDate);
//
////                    String strDate = currentDate.format(DateTimeFormatter.ofPattern("yyyy-MM-dd")) + " "
////                            + (hour > 0 ? String.format("%02d", hour) + ":%" : "%");
////                    String strDate = currentDate.format(DateTimeFormatter.ofPattern("yyyy-MM-dd")) + " %";
//                    IvtRaw raw = ivtRawRepository.getIvtRawDetailPeriodCheck(untId, cstId, pwrId, "",
//                            start.toString(), end.toString(), table, direction, hour);
//
////                    IvtRaw raw = ivtRawRepository.getIvtRawDetailPeriodCheck(untId, cstId, pwrId, "",
////                                                    direction == 1 ? startDate.toString() : strDate,
////                                                    direction == 2 ? endDate.toString() : strDate,
////                                                    table, direction, hour);
//                    if (raw != null) {
//
//                        String evtDate = CommonUtil.getDate(raw.getEvtdatme()).format(DateTimeFormatter.ofPattern("yyyy-MM-dd")) + " "
//                                + (hour > 0 ? String.format("%02d", CommonUtil.getDateElement(3, raw.getEvtdatme())) + ":%" : "%");
////                            LocalDate evtdate = CommonUtil.getDate(raw.getEvtdatme());
////                            strDate = evtdate.format(DateTimeFormatter.ofPattern("yyyy-MM-dd")) + " %";
////                            // 인버터 개수가 5개 이상이면 시간으로 검색하도록 파라미터 변경.
////                            if (hour > 0) {
////                                hour = CommonUtil.getDateElement(3, raw.getEvtdatme());
////                                strDate = date.format(DateTimeFormatter.ofPattern("yyyy-MM-dd")) + " " + String.format("%02d", hour) + ":%";
////                            }
//
//                        System.out.println("PERIOD DETAIL : " + evtDate);
//                        List<IvtRaw> raws = ivtRawRepository.getIvtRawDetail(untId, cstId, pwrId, "", evtDate, table);
//                        ivtRaws.addAll(raws);
//                    }
//
//
//                } catch (Exception e) {
//                    System.out.println("getIvtRawPeriodCheck ERROR : " + e.getMessage());
//                }
//            }
//
//            if (!ivtRaws.isEmpty())
//                return ivtRaws.stream().map(IvtRawDto::new).toList();
//
//
//            if (direction == 1) {
//                LocalDate temp = currentDate.minusMonths(1);
//                currentDate = LocalDate.of(temp.getYear(), temp.getMonthValue(), temp.lengthOfMonth());
//            } else {
//                LocalDate temp = currentDate.plusMonths(1);
//                currentDate = LocalDate.of(temp.getYear(), temp.getMonthValue(), 1);
//            }
//            System.out.println("PERIOD MOVE : " + currentDate);
////            currentDate = direction == 1 ? currentDate.minusDays(1) : currentDate.plusDays(1);
//        }
//
////        System.out.println("PERIOD RETURN : " + currentDate);
////        return ivtRaws.stream().map(IvtRawDto::new).toList();
//    }

    // 여기서 테이블이 존재하지 않을 경우에 대한 값을 넘겨줘야 할듯.
//    public List<IvtRaw> getIvtRawCheck(UsrInfoDto user, Integer pwrNo, Integer direction, LocalDate evtDate, Integer hour) {
//        String untId = user.getUntid();
//        String cstId = user.getCstid();
//        String pwrId = user.getPwrid(pwrNo);
//        String strDate = evtDate.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"))
//                        + " " + (hour > -1 ? String.format("%02d", hour) + ":%" : "%");
//
////        if (hour > -1)
////            strDate = strDate + " " + String.format("%02d", hour) + ":";
////        else
////            strDate = evtDate.format(DateTimeFormatter.ofPattern("yyyy-MM-dd")) + " %";
//
//        List<String> tables = pwrInfoRepository.getLogTable(untId, cstId, pwrId, "", strDate);
//        if (tables.isEmpty())
//            return null;
//
//        // tables 가 empty 이면 검색할 테이블 자체가 존재하지 않는 것이므로 월을 이동해야 함.
//        // 어떤 데이터를 넘겨줘서 확인이 가능하도록 할지 생각해보자 !!
//        List<IvtRaw> raws = new ArrayList<>();
//        for (String table : tables) {
//            try {
//                IvtRaw ivtRaw = ivtRawRepository.getIvtRawDetailCheck(untId, cstId, pwrId, "", strDate, table, direction);
//                // 속도 테스트 시에 다르게 나와서 적용했다가 보류
////                if (table.length() > 20)
////                    ivtRaw = ivtRawRepository.getIvtRawDetailCheckNew(untId, cstId, pwrId, "", strDate, table, direction);
////                else
////                    ivtRaw = ivtRawRepository.getIvtRawDetailCheckJoin(untId, cstId, pwrId, "", strDate, table, direction);
//
//                if (ivtRaw != null) {
//                    raws.add(ivtRaw);
//                    return raws;
//                }
//
//            } catch (Exception e) {
//                System.out.println("getIvtRawHourCheck ERROR : " + e.getMessage());
//            }
//        }
//
//        return raws;
//    }
//
//    public Integer getIvtRawHourCheck(UsrInfoDto user, Integer pwrNo, Integer direction, LocalDate evtDate) {
//        List<IvtRaw> raws = getIvtRawCheck(user, pwrNo, direction, evtDate, -1);
//        if (raws == null) return -2;
//        if (raws.isEmpty()) return -1;
//
//        return Integer.parseInt(raws.get(0).getEvtdatme().substring(11, 13));
//    }

    // endDate 를 검색했는데 데이터가 없을 경우 데이터가 존재하는 가장 최근은 언제인지 확인하기 위함.
//    public List<IvtRaw> getIvtRawPeriodCheck(UsrInfoDto user, Integer pwrNo, Integer direction, LocalDate startDate, LocalDate endDate) {
//        String untId = user.getUntid();
//        String cstId = user.getCstid();
//        String pwrId = user.getPwrid(pwrNo);
//        // 종료일의 월부터 시작일의 월까지 검색
//        // 가장 빠르게 검색되는 것을 반환
//
//        LocalDate currentDate = endDate;
//        LocalDate limitDate = LocalDate.of(startDate.getYear(), startDate.getMonthValue(), 1);
//
//        List<IvtRaw> raws = new ArrayList<>();
//        boolean isTables = false;
//        while (!currentDate.isBefore(limitDate)) {
//            List<String> tables = pwrInfoRepository.getLogTable(untId, cstId, pwrId, "", currentDate.toString());
//            if (!tables.isEmpty()) {
//                isTables = true;
//                for (String table : tables) {
//                    try {
//                        IvtRaw ivtRaw = ivtRawRepository.getIVtRawDetailPeriodCheck(untId, cstId, pwrId, "", startDate.toString(), endDate.toString(), table, direction);
//
//                        if (ivtRaw != null) {
//                            raws.add(ivtRaw);
//                            return raws;
//                        }
//                    } catch (Exception e) {
//                        System.out.println("getIvtRawPeriodCheck ERROR : " + e.getMessage());
//                    }
//                }
//            }
//
//            currentDate = currentDate.minusMonths(1);
//        }
//
//        if (!isTables)
//            return null;
//
//        return raws;
//    }


//    @Async
    public void convertCSV(String path, String untId, String cstId, String pwrId, String ivtId, LocalDate startDate, LocalDate endDate) {
        Runtime rt = Runtime.getRuntime();
        Process p = null;

        // export 폴더 만들어서 거기에 파일 생성
        // javascript 에서 revoke 가 오면 임시파일 삭제하도록..
        // 파일 이름은 생성한 날짜까지 포함해서 경로 설정하기
        String param = "csv " + path + " " + untId + " " + cstId + " "
                        + (pwrId.isEmpty() ? "-" : pwrId) + " "
                        + (ivtId.isEmpty() ? "-" : ivtId) + " " + " "
                        + startDate + " " + endDate;

        try {
            String exePath = CommonUtil.published ? "/root/server/exe/mysqltocsv " : "./exe/mysqltocsv ";
            p = rt.exec(exePath + param);

            // [ WINDOWS ]
//            p = rt.exec("./exe/mysqltocsv " + param);
            // [ LINUX ]
//            p = rt.exec("/root/server/exe/mysqltocsv " + param);

//            if (!p.waitFor(60, TimeUnit.MINUTES)) {
//                p.destroy();
//                System.out.println("[convertCSV] Process Destroy");
//            }
            p.waitFor(2400, TimeUnit.SECONDS);
        } catch (IOException | InterruptedException e) {
            if (p != null) {
                p.destroy();
                System.out.println("[convertCSV] Catch Destroy");
            }
            log.error("convertCSV ERROR : " + e.getMessage());
//            throw new RuntimeException(e);
        } finally {
            if (p != null && p.exitValue() != 0) {
                p.destroy();
            }
        }
    }

    @Scheduled(cron = "0 0 01 1 * *", zone = "Asia/Seoul")
    public void removeReportFiles() {
        // 매일 1시에 다운로드 파일 모두 삭제
        String strPath = CommonUtil.published ? "/root/server/download/" : "download/";

        // [ WINDOWS ]
//        String strPath = "download/";
        // [ LINUX ]
//        String strPath = "/root/server/download/";

        Path path = Paths.get(strPath);
        if (!Files.exists(path) && !Files.isDirectory(path))
            return ;

        try {
//            String sToday = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
            File folder = new File(strPath);
            File[] files = folder.listFiles();
            for (File file : Objects.requireNonNull(files)) {
                if (file.isFile() && file.getName().contains("dashboardreport")) {
//                    if (file.getName().contains(sToday))
//                        continue;

                    if (!file.delete()) {
                        throw new IOException(file.getName());
                    }
                }
            }
        }
        catch (Exception e) {
            System.out.println("removeReportFiles ERROR : " + e.getMessage());
            log.error("removeReportFiles ERROR : " + e.getMessage());
        }
    }

    // process 가 남아있는 경우 스케쥴 돌려서 report 관련 process kill 하도록..
//    @Scheduled(cron = "0 0 01 * * *", zone = "Asia/Seoul")
//    public void killProcess() {
//        if (!CommonUtil.published)
//            return ;
//
//        Runtime rt = Runtime.getRuntime();
//        Process p = null;
//
//        try {
//            while (true){
//                p = rt.exec(new String[] {"sh", "-c", "ps -ef | grep ReportMaker"});
//                if (p == null)
//                    break;
//
//                p.destroy();
//                p = null;
//            }
//
//            while (true){
//                p = rt.exec(new String[] {"sh", "-c", "ps -ef | grep mysqltocsv"});
//                if (p == null)
//                    break;
//
//                p.destroy();
//                p = null;
//            }
//
//        } catch (IOException e) {
//            if (p != null) {
//                p.destroy();
//                System.out.println("[Scheduled] Report Process Destroy");
//            }
//            log.error("Scheduled Report Kill ERROR : " + e.getMessage());
////            throw new RuntimeException(e);
//        }
//    }
}
