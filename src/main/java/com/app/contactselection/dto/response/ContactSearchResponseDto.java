package com.app.contactselection.dto.response;

import com.app.contactselection.dto.ContactInfoDto;
import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ContactSearchResponseDto {
    private List<ContactInfoDto> contactList;
    private Integer totalCount;
    private String messageId;
    private String message;
}