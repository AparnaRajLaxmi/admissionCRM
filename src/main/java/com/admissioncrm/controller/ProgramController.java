package com.admissioncrm.controller;

import org.springframework.web.bind.annotation.*;

import com.admissioncrm.entity.Program;
import com.admissioncrm.service.ProgramService;

@RestController
@RequestMapping("/program")
public class ProgramController {

    private final ProgramService programService;

    public ProgramController(ProgramService programService) {
        this.programService = programService;
    }

    @PostMapping
    public Program create(@RequestBody Program program) {
        return programService.createProgram(program);
    }
}