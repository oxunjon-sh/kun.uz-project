package org.example.kunuz.region.controller;

import lombok.RequiredArgsConstructor;
import org.example.kunuz.region.dto.RegionDTO;
import org.example.kunuz.region.entity.RegionEntity;
import org.example.kunuz.region.service.RegionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/region")
@RequiredArgsConstructor
public class RegionController {

    private final RegionService  regionService;


    @PostMapping({"","/"})
    public ResponseEntity<RegionDTO> save(@RequestBody RegionEntity regionEntity) {}

}
