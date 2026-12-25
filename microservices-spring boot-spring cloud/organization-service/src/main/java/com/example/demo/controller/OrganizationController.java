package com.example.demo.controller;

import com.example.demo.dto.OrganizationDto;
import com.example.demo.service.OrganizationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@Tag(
        name = "Organization Service Organization Controller",
        description = "Organization Controller Exposes REST APIS For Organization-Service"
)
@CrossOrigin
@RestController
@RequestMapping("/api/v1/organizations")
@AllArgsConstructor
public class OrganizationController {

    private OrganizationService organizationService;
    @Operation(
            summary = "Save Organization REST API",
            description = "Save Organization REST APIS is Used to save Organization into database"
    )
    @ApiResponse(
            responseCode = "201",
            description = "HTTP STATUS 201 CREATED"
    )


    @PostMapping()
    public ResponseEntity<OrganizationDto>saveOrganization(@RequestBody OrganizationDto organizationDto)
    {
        OrganizationDto savedOrganization=organizationService.saveOrganization(organizationDto);
        return new ResponseEntity<>(savedOrganization, HttpStatus.CREATED);
    }

    @Operation(
            summary = "GET Organization REST API",
            description = "GET Organization REST APIS is Used to Get Particular Organization Object From Organization database"
    )
    @ApiResponse(
            responseCode = "200",
            description = "HTTP STATUS 200 SUCCESS"
    )
    @GetMapping("/{organizationCode}")
    public ResponseEntity<OrganizationDto>getOrganization(@PathVariable String organizationCode)
    {
        OrganizationDto organizationDto=organizationService.getOrganizationByCode(organizationCode);
        return ResponseEntity.ok(organizationDto);
    }






}
