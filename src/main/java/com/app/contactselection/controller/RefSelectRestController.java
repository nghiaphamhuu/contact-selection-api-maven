package com.app.contactselection.controller;

import com.app.contactselection.dto.request.ContactConfirmRequestDto;
import com.app.contactselection.dto.request.InitialDisplayRequestDto;
import com.app.contactselection.dto.request.ContactSearchRequestDto;
import com.app.contactselection.dto.response.ContactConfirmResponseDto;
import com.app.contactselection.dto.response.InitialDisplayResponseDto;
import com.app.contactselection.dto.response.ContactSearchResponseDto;
import com.app.contactselection.service.ContactSelectionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/purchase/event_entry/event_info/ajax")
@RequiredArgsConstructor
public class RefSelectRestController {
    private final ContactSelectionService contactSelectionService;

    @PostMapping("/ref_select_load")
    public ResponseEntity<InitialDisplayResponseDto> refSelectLoad(@RequestBody InitialDisplayRequestDto request) {
        InitialDisplayResponseDto response = contactSelectionService.getInitialDisplay(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/ref_select_search")
    public ResponseEntity<ContactSearchResponseDto> refSelectSearch(@RequestBody ContactSearchRequestDto request) {
        ContactSearchResponseDto response = contactSelectionService.searchContacts(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/ref_select_confirm")
    public ResponseEntity<ContactConfirmResponseDto> refSelectConfirm(@RequestBody ContactConfirmRequestDto request) {
        ContactConfirmResponseDto response = contactSelectionService.confirmSelection(request);
        return ResponseEntity.ok(response);
    }
}