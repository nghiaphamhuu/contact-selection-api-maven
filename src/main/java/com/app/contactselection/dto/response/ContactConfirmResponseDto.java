package com.app.contactselection.dto.response;

import com.app.contactselection.dto.ContactInfoDto;
import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ContactConfirmResponseDto {
    private boolean success;
    private String messageId;
    private String message;
    private List<ContactInfoDto> selectedContacts;
}
