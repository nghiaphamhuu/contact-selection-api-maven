package com.app.contactselection.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table(name = "region_master") // Doc: 地域Ｍ
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RegionMaster {
    @Id
    @Column(name = "rgon_cd")
    private Integer regionCode;

    @Column(name = "rgon_nm")
    private String regionName;

    @Column(name = "delete_flg")
    private String deleteFlag;

    @Column(name = "rgon_use_typ")
    private String regionUseType;

    @Column(name = "disp_order")
    private Integer displayOrder;
}