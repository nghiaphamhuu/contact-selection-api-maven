package com.app.contactselection.dto.request;

import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ContactSearchRequestDto {
    private String refNm;        // 問合せ先名称
    private String refKn;        // 問合せ先名称カナ
    private String telNo;        // 電話番号
    private String url;          // URL
    private List<Integer> regionCodes; // 地域チェックボックス
}