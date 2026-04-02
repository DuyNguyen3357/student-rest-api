package com.example.desktop.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.Nationalized;

@Getter
@Setter
@Entity
@Table(name = "Student", schema = "dbo")
public class Student {
    @Id
    @Size(max = 50)
    @Nationalized
    @Column(name = "id", nullable = false, length = 50)
    private String id;

    @Size(max = 50)
    @Nationalized
    @Column(name = "name", length = 50)
    private String name;

    @Column(name = "mark")
    private Double mark;

    @Column(name = "gender")
    private Boolean gender;

}