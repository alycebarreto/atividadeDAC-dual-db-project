package com.example.dualdb.controller;

import com.example.dualdb.dto.DataRequest;
import com.example.dualdb.dto.DataResponse;
import com.example.dualdb.service.DataService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/data")
@RequiredArgsConstructor
public class DataController {

    private final DataService dataService;

    @PostMapping
    public ResponseEntity<DataResponse> save(@Valid @RequestBody DataRequest request) {
        DataResponse response = dataService.save(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
