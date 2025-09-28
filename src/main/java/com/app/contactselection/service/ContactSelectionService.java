package com.app.contactselection.service;

import com.app.contactselection.dto.RegionInfoDto;
import com.app.contactselection.dto.ContactInfoDto;
import com.app.contactselection.dto.request.ContactConfirmRequestDto;
import com.app.contactselection.dto.request.InitialDisplayRequestDto;
import com.app.contactselection.dto.request.ContactSearchRequestDto;
import com.app.contactselection.dto.response.ContactConfirmResponseDto;
import com.app.contactselection.dto.response.InitialDisplayResponseDto;
import com.app.contactselection.dto.response.ContactSearchResponseDto;
import com.app.contactselection.entity.RegionMaster;
import com.app.contactselection.entity.ContactMaster;
import com.app.contactselection.repository.RegionMasterRepository;
import com.app.contactselection.repository.ContactMasterRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ContactSelectionService {
    private final RegionMasterRepository regionMasterRepository;
    private final ContactMasterRepository contactMasterRepository;

    @Value("${contact.search.max.count:80}")
    private Integer maxSearchCount;

    public ContactSelectionService(RegionMasterRepository regionMasterRepository,
                                   ContactMasterRepository contactMasterRepository) {
        this.regionMasterRepository = regionMasterRepository;
        this.contactMasterRepository = contactMasterRepository;
    }

    /**
     * Document: Initial screen display processing
     * Get core region data from region master table and display initial screen
     */
    public InitialDisplayResponseDto getInitialDisplay(InitialDisplayRequestDto request) {
        InitialDisplayResponseDto response = new InitialDisplayResponseDto();

        // Get core region information from region master table
        List<RegionMaster> regions = regionMasterRepository.findCoreRegionsForDisplay();

        List<RegionInfoDto> regionInfoList = regions.stream()
                .map(region -> new RegionInfoDto(region.getRegionCode(), region.getRegionName()))
                .collect(Collectors.toList());

        response.setRgonInfoList(regionInfoList);

        return response;
    }

    /**
     * Document: Search processing
     * Search contacts based on 5 search criteria with count validation
     */
    public ContactSearchResponseDto searchContacts(ContactSearchRequestDto request) {
        ContactSearchResponseDto response = new ContactSearchResponseDto();

        // Get count and perform validation - 5 search criteria
        Long count = contactMasterRepository.countContactsBySearchCriteria(
                request.getRefNm(),      // Contact name
                request.getRefKn(),      // Contact name (kana)
                request.getTelNo(),      // Phone number search
                request.getUrl(),        // URL search
                request.getRegionCodes() // Region checkbox
        );

        // If count is 0, return error message
        if (count == 0) {
            response.setMessageId("SE4101_00040");
            response.setMessage("No matching values found");
            response.setTotalCount(0);
            return response;
        }

        // If count exceeds maximum limit, return confirmation message
        if (count > maxSearchCount) {
            response.setMessageId("SI4101_00063");
            response.setMessage("Search results exceed " + maxSearchCount + " records. Continue?");
            response.setTotalCount(count.intValue());
            return response;
        }

        // Execute search - JOIN 3 tables (contact, prefecture, region)
        List<ContactMaster> contacts = contactMasterRepository.findContactsBySearchCriteria(
                request.getRefNm(),      // Contact name
                request.getRefKn(),      // Contact name (kana)
                request.getTelNo(),      // Phone number search
                request.getUrl(),        // URL search
                request.getRegionCodes() // Region codes
        );

        // Convert entities to DTOs
        List<ContactInfoDto> contactList = contacts.stream()
                .map(this::convertToContactInfoDto)
                .collect(Collectors.toList());

        response.setContactList(contactList);
        response.setTotalCount(contactList.size());
        return response;
    }

    /**
     * Convert ContactMaster entity to ContactInfoDto
     * Map all required fields including URL address
     */
    private ContactInfoDto convertToContactInfoDto(ContactMaster contact) {
        ContactInfoDto dto = new ContactInfoDto();
        dto.setRefCd(contact.getContactCode());
        dto.setRefNm(contact.getContactName());
        dto.setRefKn(contact.getContactNameKana());
        dto.setTelNo(contact.getPhoneNumber());
        dto.setUrlAddress(contact.getUrlAddress()); // URL field added
        dto.setPrefectureNm(contact.getPrefecture() != null ? contact.getPrefecture().getPrefectureName() : "");
        dto.setRgonNm(contact.getRegion() != null ? contact.getRegion().getRegionName() : "");
        return dto;
    }

    /**
     * Document: Confirm button click processing
     * Validate selection and return selected contact data to previous screen
     */
    public ContactConfirmResponseDto confirmSelection(ContactConfirmRequestDto request) {
        ContactConfirmResponseDto response = new ContactConfirmResponseDto();

        // (1) Validate selection values
        // Check if multiple selection is not allowed based on calling context
        if (isMultipleSelectionNotAllowed(request.getContext()) && request.getSelectedContacts().size() > 1) {
            response.setMessageId("SE4102_00166");
            response.setMessage("Please select only one item");
            response.setSuccess(false);
            return response;
        }

        // (2) Return all fields of selected contact records to previous screen
        response.setSelectedContacts(request.getSelectedContacts());
        response.setSuccess(true);
        return response;
    }

    /**
     * Check if context allows only single selection
     * Based on document: Event registration screen bulk add button OR
     * Contact pattern specification screen (non-bulk add context)
     */
    private boolean isMultipleSelectionNotAllowed(String context) {
        return "SINGLE_SELECT_CONTEXT".equals(context);
    }
}