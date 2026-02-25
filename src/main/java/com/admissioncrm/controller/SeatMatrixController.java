package com.admissioncrm.controller;

import org.springframework.web.bind.annotation.*;

import com.admissioncrm.entity.SeatMatrix;
import com.admissioncrm.service.SeatMatrixService;

@RestController
@RequestMapping("/seat-matrix")
public class SeatMatrixController {

    private final SeatMatrixService seatMatrixService;

    public SeatMatrixController(SeatMatrixService seatMatrixService) {
        this.seatMatrixService = seatMatrixService;
    }

    @PostMapping
    public SeatMatrix create(@RequestBody SeatMatrix seatMatrix) {
        return seatMatrixService.createSeatMatrix(seatMatrix);
    }
    @PutMapping("/{id}")
    public SeatMatrix updateSeatMatrix(@PathVariable Long id,
                                       @RequestBody SeatMatrix updated) {
        return seatMatrixService.updateSeatMatrix(id, updated);
        
    }
}