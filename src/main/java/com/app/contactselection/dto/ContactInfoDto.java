package com.app.contactselection.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ContactInfoDto {
    private String refCd;        // 問合せ先コード
    private String refNm;        // 問合せ先名称
    private String refKn;        // 問合せ先名称カナ
    private String telNo;        // 電話番号
    private String prefectureNm; // 都道府県
    private String rgonNm;       // 地域
    private String urlAddress;   // URL
}