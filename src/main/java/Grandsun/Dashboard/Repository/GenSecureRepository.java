package Grandsun.Dashboard.Repository;

import Grandsun.Dashboard.Entity.GenSecure;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface GenSecureRepository extends JpaRepository<GenSecure, String> {

//    @Query(value = "CALL DS_GET_GEN_TIME_SKY_MONTH(:_UNTID, :_CITY, :_COUNTY, :_TOWN, :_STARTDATE, :_ENDDATE);", nativeQuery = true)
//    List<GenSecure> getGentimeSkyMonth(@Param("_UNTID") String untId,
//                                       @Param("_CITY") String city,
//                                       @Param("_COUNTY") String conuty,
//                                       @Param("_TOWN") String town,
//                                       @Param("_STARTDATE") String startDate,
//                                       @Param("_ENDDATE") String endDate);
//
//    @Query(value = "CALL DS_GET_GEN_TOTAL_SECURE_MONTH(:_UNTID, :_CITY, :_COUNTY, :_TOWN, " +
//            ":_PWRCAPA, :_STARTDATE, :_ENDDATE);", nativeQuery = true)
//    List<GenSecure> getGenTotalSecureMonth(@Param("_UNTID") String untId,
//                                           @Param("_CITY") String city,
//                                           @Param("_COUNTY") String conuty,
//                                           @Param("_TOWN") String town,
//                                           @Param("_PWRCAPA") Float pwrcapa,
//                                           @Param("_STARTDATE") String startDate,
//                                           @Param("_ENDDATE") String endDate);

    @Query(value = "CALL DS_GET_SECURE_GENTIME_DAY(:_CITY, :_COUNTY, :_TOWN, :_STARTDATE, :_ENDDATE, " +
            ":_LEVELV, :_COMPOSE, :_PANVAL, :_TILTVAL, :_EXTAXIS, :_EXTGROUP);", nativeQuery = true)
    List<GenSecure> getSecureGentimeDay(@Param("_CITY") String city,
                                        @Param("_COUNTY") String county,
                                        @Param("_TOWN") String town,
                                        @Param("_STARTDATE") String startDate,
                                        @Param("_ENDDATE") String endDate,
                                        @Param("_LEVELV") Integer levelv,
                                        @Param("_COMPOSE") Integer compose,
                                        @Param("_PANVAL") Float panval,
                                        @Param("_TILTVAL") Float tiltval,
                                        @Param("_EXTAXIS") Integer extAxis,
                                        @Param("_EXTGROUP") Integer extGroup);

    @Query(value = "CALL DS_GET_SECURE_GENTIME_HOUR(:_CITY, :_COUNTY, :_TOWN, :_STARTDATE, :_ENDDATE, " +
            ":_LEVELV, :_COMPOSE, :_PANVAL, :_TILTVAL, :_EXTAXIS, :_EXTGROUP);", nativeQuery = true)
    List<GenSecure> getSecureGentimeHour(@Param("_CITY") String city,
                                         @Param("_COUNTY") String county,
                                         @Param("_TOWN") String town,
                                         @Param("_STARTDATE") String startDate,
                                         @Param("_ENDDATE") String endDate,
                                         @Param("_LEVELV") Integer levelv,
                                         @Param("_COMPOSE") Integer compose,
                                         @Param("_PANVAL") Float panval,
                                         @Param("_TILTVAL") Float tiltval,
                                         @Param("_EXTAXIS") Integer extAxis,
                                         @Param("_EXTGROUP") Integer extGroup);
}
