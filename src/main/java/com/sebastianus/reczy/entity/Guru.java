package com.sebastianus.reczy.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Builder;
import lombok.Data;

@Entity
@Data
@Builder
public class Guru {

    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    private String nama;
    private String nip;
}
