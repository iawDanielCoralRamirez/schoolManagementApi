package org.example.entity;

import javax.persistence.*;
import javax.validation.constraints.Min;
import javax.validation.constraints.Max;
import javax.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "schools", uniqueConstraints = @UniqueConstraint(columnNames = "name"))
@Data
@NoArgsConstructor
@AllArgsConstructor
public class School {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "School name cannot be blank")
    @Column(nullable = false, unique = true)
    private String name;

    @Min(value = 50, message = "Capacity must be between 50 and 2000")
    @Max(value = 2000, message = "Capacity must be between 50 and 2000")
    @Column(nullable = false)
    private Integer capacity;

    @OneToMany(mappedBy = "school", cascade = CascadeType.ALL, orphanRemoval = true)
    @ToString.Exclude
    private List<Student> students = new ArrayList<>();

    public int getEnrolledCount() {
        return students != null ? students.size() : 0;
    }

    public boolean canEnrollStudent() {
        return getEnrolledCount() < capacity;
    }
}


