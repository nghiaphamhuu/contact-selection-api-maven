package com.app.contactselection.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "contact_master") // Doc: 問合せ先Ｍ
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ContactMaster {
    @Id
    @Column(name = "ref_cd")
    private String contactCode;

    @Column(name = "ref_nm")
    private String contactName;

    @Column(name = "ref_kn")
    private String contactNameKana;

    @Column(name = "tel_no")
    private String phoneNumber;

    @Column(name = "prefecture_cd")
    private String prefectureCode;

    @Column(name = "rgon_cd")
    private Integer regionCode;

    @Column(name = "url_address")
    private String urlAddress;

    @Column(name = "delete_flg")
    private String deleteFlag;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "rgon_cd", insertable = false, updatable = false)
    private RegionMaster region;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "prefecture_cd", insertable = false, updatable = false)
    private Prefecture prefecture;
}
