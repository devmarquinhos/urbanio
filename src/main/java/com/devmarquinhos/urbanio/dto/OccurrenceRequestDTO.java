package com.devmarquinhos.urbanio.dto;

import com.devmarquinhos.urbanio.model.enums.OccurrenceCategory;

public record OccurrenceRequestDTO(
        Long citizenId,
        String title,
        String description,
        OccurrenceCategory category,
        String address,
        String neighborhood,
        String city,
        Double latitude,
        Double longitude,
        String image
) {}
