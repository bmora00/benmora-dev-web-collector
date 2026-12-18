package com.benmora.webcollector.core.model;

import jakarta.persistence.Column;
import jakarta.validation.constraints.Size;

public class MediaTypeEntity extends BaseEntity {
    
    @Column(length = 255)
    @Size(max = 255)
    private String title;

    @Column(length = 255)
    @Size(max = 255)
    private String timeConsumed;
}
