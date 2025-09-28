package com.app.contactselection.dto.response;


import com.app.contactselection.dto.RegionInfoDto;
import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class InitialDisplayResponseDto {
    private List<RegionInfoDto> rgonInfoList; // 地域M情報リスト
}