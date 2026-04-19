package org.example.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import javax.validation.Valid;
import org.example.dto.SchoolDTO;
import org.example.service.SchoolService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/schools")
@Tag(name = "Schools", description = "API for managing schools")
public class SchoolController {
    private final SchoolService schoolService;

    public SchoolController(SchoolService schoolService) {
        this.schoolService = schoolService;
    }

    @PostMapping
    @Operation(summary = "Create a new school")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "School created successfully"),
            @ApiResponse(responseCode = "409", description = "School with this name already exists")
    })
    public ResponseEntity<SchoolDTO> createSchool(@Valid @RequestBody SchoolDTO dto) {
        SchoolDTO created = schoolService.createSchool(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get school by ID")
    @ApiResponse(responseCode = "404", description = "School not found")
    public ResponseEntity<SchoolDTO> getSchool(
            @Parameter(description = "School ID") @PathVariable Long id) {
        SchoolDTO school = schoolService.getSchoolById(id);
        return ResponseEntity.ok(school);
    }

    @GetMapping
    @Operation(summary = "Get all schools with pagination")
    public ResponseEntity<Page<SchoolDTO>> getAllSchools(
            @Parameter(description = "Page number (0-indexed)") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Page size") @RequestParam(defaultValue = "20") int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<SchoolDTO> schools = schoolService.getAllSchools(pageable);
        return ResponseEntity.ok(schools);
    }

    @GetMapping("/search")
    @Operation(summary = "Search schools by name (case-insensitive partial match)")
    public ResponseEntity<Page<SchoolDTO>> searchSchools(
            @Parameter(description = "Search term") @RequestParam String name,
            @Parameter(description = "Page number (0-indexed)") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Page size") @RequestParam(defaultValue = "20") int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<SchoolDTO> schools = schoolService.searchSchools(name, pageable);
        return ResponseEntity.ok(schools);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a school")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "School updated successfully"),
            @ApiResponse(responseCode = "404", description = "School not found"),
            @ApiResponse(responseCode = "409", description = "School with this name already exists")
    })
    public ResponseEntity<SchoolDTO> updateSchool(
            @Parameter(description = "School ID") @PathVariable Long id,
            @Valid @RequestBody SchoolDTO dto) {
        SchoolDTO updated = schoolService.updateSchool(id, dto);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a school")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "School deleted successfully"),
            @ApiResponse(responseCode = "404", description = "School not found")
    })
    public ResponseEntity<Void> deleteSchool(
            @Parameter(description = "School ID") @PathVariable Long id) {
        schoolService.deleteSchool(id);
        return ResponseEntity.noContent().build();
    }
}


