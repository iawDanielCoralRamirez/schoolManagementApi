package org.example.service;

import org.example.dto.SchoolDTO;
import org.example.entity.School;
import org.example.repository.SchoolRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@Transactional
public class SchoolService {
    private final SchoolRepository schoolRepository;

    public SchoolService(SchoolRepository schoolRepository) {
        this.schoolRepository = schoolRepository;
    }

    public SchoolDTO createSchool(SchoolDTO dto) {
        if (schoolRepository.findByName(dto.getName()).isPresent()) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "School with name '" + dto.getName() + "' already exists"
            );
        }

        School school = new School();
        school.setName(dto.getName());
        school.setCapacity(dto.getCapacity());

        School savedSchool = schoolRepository.save(school);
        return mapToDTO(savedSchool);
    }

    public SchoolDTO getSchoolById(Long id) {
        School school = schoolRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "School not found with id: " + id
                ));
        return mapToDTO(school);
    }

    public Page<SchoolDTO> searchSchools(String name, Pageable pageable) {
        return schoolRepository.findByNameContainingIgnoreCase(name, pageable)
                .map(this::mapToDTO);
    }

    public Page<SchoolDTO> getAllSchools(Pageable pageable) {
        return schoolRepository.findAll(pageable)
                .map(this::mapToDTO);
    }

    public SchoolDTO updateSchool(Long id, SchoolDTO dto) {
        School school = schoolRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "School not found with id: " + id
                ));

        if (!school.getName().equals(dto.getName()) && 
            schoolRepository.findByName(dto.getName()).isPresent()) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "School with name '" + dto.getName() + "' already exists"
            );
        }

        school.setName(dto.getName());
        school.setCapacity(dto.getCapacity());

        School updatedSchool = schoolRepository.save(school);
        return mapToDTO(updatedSchool);
    }

    public void deleteSchool(Long id) {
        School school = schoolRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "School not found with id: " + id
                ));
        schoolRepository.delete(school);
    }

    private SchoolDTO mapToDTO(School school) {
        SchoolDTO dto = new SchoolDTO();
        dto.setId(school.getId());
        dto.setName(school.getName());
        dto.setCapacity(school.getCapacity());
        dto.setEnrolledCount(school.getEnrolledCount());
        return dto;
    }
}

