package com.app.contactselection.repository;

import com.app.contactselection.entity.RegionMaster;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface RegionMasterRepository extends JpaRepository<RegionMaster, Integer> {

    // Doc: 地域Mから Core地域の情報を取得
    @Query("SELECT r FROM RegionMaster r WHERE r.deleteFlag = '0' AND r.regionUseType = '1' ORDER BY r.displayOrder")
    List<RegionMaster> findCoreRegionsForDisplay();
}