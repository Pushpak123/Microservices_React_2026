package com.example.demo.service.impl;

import com.example.demo.dto.OrganizationDto;
import com.example.demo.entity.Organization;
import com.example.demo.exception.OrganizationNotFoundException;
import com.example.demo.repository.OrganizationRepository;
import com.example.demo.service.OrganizationService;
import org.springframework.stereotype.Service;

@Service
public class OrganizationServiceImpl implements OrganizationService {

    private final OrganizationRepository organizationRepository;

    public OrganizationServiceImpl(OrganizationRepository organizationRepository) {
        this.organizationRepository = organizationRepository;
    }

    @Override
    public OrganizationDto saveOrganization(OrganizationDto organizationDto) {

        Organization organization = new Organization();
        organization.setId(organizationDto.id());
        organization.setOrganizationName(organizationDto.organizationName());
        organization.setOrganizationDescription(organizationDto.organizationDescription());
        organization.setOrganizationCode(organizationDto.organizationCode());
        organization.setCreatedDate(organizationDto.createdDate());

        Organization savedOrganization = organizationRepository.save(organization);

        return mapToOrganizationDto(savedOrganization);
    }

    @Override
    public OrganizationDto getOrganizationByCode(String organizationCode) {

        Organization organization = organizationRepository.findByOrganizationCode(organizationCode)
                .orElseThrow(() -> new OrganizationNotFoundException("Organization not found with code: " + organizationCode));

        return mapToOrganizationDto(organization);
    }

    private OrganizationDto mapToOrganizationDto(Organization organization) {
        return new OrganizationDto(
                organization.getId(),
                organization.getOrganizationName(),
                organization.getOrganizationDescription(),
                organization.getOrganizationCode(),
                organization.getCreatedDate()
        );
    }
}
