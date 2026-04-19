package org.example.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EnrollmentStatusDTO {
    private String enrollmentId;
    private String status; // PENDING, SUCCESS, FAILED
    private String message;
    private Boolean finished;
    private Boolean successful;
}

