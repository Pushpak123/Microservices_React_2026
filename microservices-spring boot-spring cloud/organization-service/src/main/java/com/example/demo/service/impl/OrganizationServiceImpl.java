package com.example.demo.service.impl;

import com.example.demo.dto.OrganizationDto;
import com.example.demo.entity.Organization;
import com.example.demo.mapper.OrganizationMapper;
import com.example.demo.repository.OrganizationRepository;
import com.example.demo.service.OrganizationService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class OrganizationServiceImpl implements OrganizationService {
    private OrganizationRepository organizationRepository;

    @Override
    public OrganizationDto saveOrganization(OrganizationDto organizationDto) {
        Organization organization= OrganizationMapper.mapToOrganization(organizationDto);
        Organization savedOrganization=organizationRepository.save(organization);
        OrganizationDto savedOrganizationDto=OrganizationMapper.mapToOrganizationDto(savedOrganization);
        return savedOrganizationDto;
    }

    @Override
    public OrganizationDto getOrganizationByCode(String organizationCode) {
       Organization organization=organizationRepository.findByOrganizationCode(organizationCode);
       return OrganizationMapper.mapToOrganizationDto(organization);

    }
}
