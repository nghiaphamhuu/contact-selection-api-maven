package com.app.contactselection.dto.request;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class InitialDisplayRequestDto {
    // Common data shared across functions - as per detail design doc
    private String sessionId;
    private String userId;
}