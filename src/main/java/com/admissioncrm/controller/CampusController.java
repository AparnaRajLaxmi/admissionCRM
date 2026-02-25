package com.admissioncrm.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.admissioncrm.entity.Campus;
import com.admissioncrm.service.CampusService;

@RestController
@RequestMapping("/campus")
public class CampusController {

    private final CampusService campusService;

    public CampusController(CampusService campusService) {
        this.campusService = campusService;
    }

    @PostMapping
    public Campus create(@RequestBody Campus campus) {
        return campusService.createCampus(campus);
    }

    @GetMapping
    public List<Campus> getAll() {
        return campusService.getAll();
    }
}