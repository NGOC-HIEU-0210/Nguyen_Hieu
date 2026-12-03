package com.hieu.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.hieu.enums.SeatAvailabilityStatus;
import com.hieu.payload.request.SeatInstanceRequest;
import com.hieu.payload.response.SeatInstanceResponse;
import com.hieu.service.SeatInstanceService;

import io.swagger.v3.oas.annotations.parameters.RequestBody;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/seat-instances")
@RequiredArgsConstructor
public class SeatInstanceController {

    private final SeatInstanceService seatInstanceService;

    @PostMapping
    public ResponseEntity<SeatInstanceResponse> createSeatInstance(
            @Valid @RequestBody SeatInstanceRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(seatInstanceService.createSeatInstance(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<SeatInstanceResponse> getSeatInstanceById(@PathVariable Long id) {
        return ResponseEntity.ok(seatInstanceService.getSeatInstanceById(id));
    }

    @PostMapping("/price/total")
    public ResponseEntity<Double> calculateSeatPrice(@RequestBody List<Long> seatInstanceIds) {
        return ResponseEntity.ok(seatInstanceService.calculateSeatPrice(seatInstanceIds));
    }

    @GetMapping("/flight/{flightId}")
    public ResponseEntity<List<SeatInstanceResponse>> getSeatInstancesByFlightId(
            @PathVariable Long flightId) {
        return ResponseEntity.ok(seatInstanceService.getSeatInstancesByFlightId(flightId));
    }

    @GetMapping("/all")
    public ResponseEntity<List<SeatInstanceResponse>> getAllByIds(
            @RequestParam List<Long> Ids) {
        return ResponseEntity.ok(seatInstanceService.getAllByIds(Ids));
    }

    @GetMapping("/flight/{flightId}/available")
    public ResponseEntity<List<SeatInstanceResponse>> getAvailableSeatsByFlightId(
            @PathVariable Long flightId) {
        return ResponseEntity.ok(seatInstanceService.getAvailableSeatsByFlightId(flightId));
    }

    @GetMapping("/flight/{flightId}/available/count")
    public ResponseEntity<Long> countAvailableByFlightId(@PathVariable Long flightId) {
        return ResponseEntity.ok(seatInstanceService.countAvailableByFlightId(flightId));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<SeatInstanceResponse> updateSeatInstanceStatus(
            @PathVariable Long id,
            @RequestParam SeatAvailabilityStatus status) {
        return ResponseEntity.ok(seatInstanceService.updateSeatInstanceStatus(id, status));
    }
}
