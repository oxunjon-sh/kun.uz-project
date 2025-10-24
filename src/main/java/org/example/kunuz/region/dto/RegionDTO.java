package org.example.kunuz.region.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class RegionDTO {
    private Integer id;
    private Integer orderNumber;
    private String nameUz;
    private String nameRu;
    private String nameEn;
    private String regionKey;
    private Boolean visible = true;
    private LocalDateTime createdDate;

}
