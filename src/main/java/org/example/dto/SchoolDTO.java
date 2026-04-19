package org.example.dto;

import javax.validation.constraints.Min;
import javax.validation.constraints.Max;
import javax.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SchoolDTO {
    private Long id;

    @NotBlank(message = "School name cannot be blank")
    private String name;

    @Min(value = 50, message = "Capacity must be between 50 and 2000")
    @Max(value = 2000, message = "Capacity must be between 50 and 2000")
    private Integer capacity;

    private Integer enrolledCount;
    private List<StudentDTO> students;
}


