package com.app.contactselection.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "prefecture_master") // Doc: 都道府県Ｍ
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Prefecture {
    @Id
    @Column(name = "prefecture_cd")
    private String prefectureCode;

    @Column(name = "prefecture_nm")
    private String prefectureName;

    @Column(name = "delete_flg")
    private String deleteFlag;
}