package com.app.contactselection.dto.request;

import com.app.contactselection.dto.ContactInfoDto;
import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ContactConfirmRequestDto {
    private List<ContactInfoDto> selectedContacts;
    private String context; // Context để validate single/multiple selection
}
