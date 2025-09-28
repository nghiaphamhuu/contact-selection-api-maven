package com.app.contactselection.repository;

import com.app.contactselection.entity.ContactMaster;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ContactMasterRepository extends JpaRepository<ContactMaster, String> {

    @Query("SELECT COUNT(c) FROM ContactMaster c " +
            "WHERE c.deleteFlag = '0' " +
            "AND (:refNm IS NULL OR c.contactName LIKE CONCAT(:refNm, '%')) " +
            "AND (:refKn IS NULL OR c.contactNameKana LIKE CONCAT(:refKn, '%')) " +
            "AND (:telNo IS NULL OR c.phoneNumber LIKE CONCAT(:telNo, '%')) " +
            "AND (:url IS NULL OR c.urlAddress LIKE CONCAT('%', :url, '%')) " +
            "AND (:regionCodes IS NULL OR c.regionCode IN :regionCodes)")
    Long countContactsBySearchCriteria(@Param("refNm") String refNm,
                                       @Param("refKn") String refKn,
                                       @Param("telNo") String telNo,
                                       @Param("url") String url,
                                       @Param("regionCodes") List<Integer> regionCodes);

    // Doc: 検索実行
    @Query("SELECT c FROM ContactMaster c " +
            "LEFT JOIN FETCH c.region r " +
            "LEFT JOIN FETCH c.prefecture p " +
            "WHERE c.deleteFlag = '0' " +
            "AND (:refNm IS NULL OR c.contactName LIKE CONCAT(:refNm, '%')) " +
            "AND (:refKn IS NULL OR c.contactNameKana LIKE CONCAT(:refKn, '%')) " +
            "AND (:telNo IS NULL OR c.phoneNumber LIKE CONCAT(:telNo, '%')) " +
            "AND (:url IS NULL OR c.urlAddress LIKE CONCAT('%', :url, '%')) " +
            "AND (:regionCodes IS NULL OR c.regionCode IN :regionCodes)")
    List<ContactMaster> findContactsBySearchCriteria(@Param("refNm") String refNm,
                                                     @Param("refKn") String refKn,
                                                     @Param("telNo") String telNo,
                                                     @Param("url") String url,
                                                     @Param("regionCodes") List<Integer> regionCodes);
}