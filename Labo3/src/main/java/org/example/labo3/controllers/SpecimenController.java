package org.example.labo3.controllers;

import jakarta.servlet.http.HttpServletRequest;
import org.example.labo3.dto.GeneralResponse;
import org.example.labo3.dto.PageableResponse;
import org.example.labo3.dto.SpecimenDTO;
import org.example.labo3.entities.Specimen;
import org.example.labo3.services.SpecimenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/specimens")
public class SpecimenController {

    @Autowired
    private SpecimenService service;

    @GetMapping
    public ResponseEntity<GeneralResponse<PageableResponse<SpecimenDTO>>> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String sortOrder,
            HttpServletRequest request
    ) {

        PageableResponse<SpecimenDTO> response =
                service.getAllSpecimens(page, size, sortBy, sortOrder);

        return buildResponse(
                "Specimens retrieved successfully",
                HttpStatus.OK,
                request.getRequestURI(),
                response
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<GeneralResponse<SpecimenDTO>> getById(
            @PathVariable Long id,
            HttpServletRequest request
    ) {

        return buildResponse(
                "Specimen found",
                HttpStatus.OK,
                request.getRequestURI(),
                service.getById(id)
        );
    }

    @PostMapping
    public ResponseEntity<GeneralResponse<SpecimenDTO>> save(
            @RequestBody Specimen specimen,
            HttpServletRequest request
    ) {

        return buildResponse(
                "Specimen created successfully",
                HttpStatus.CREATED,
                request.getRequestURI(),
                service.save(specimen)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<GeneralResponse<SpecimenDTO>> update(
            @PathVariable Long id,
            @RequestBody Specimen specimen,
            HttpServletRequest request
    ) {

        return buildResponse(
                "Specimen updated successfully",
                HttpStatus.OK,
                request.getRequestURI(),
                service.update(id, specimen)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<GeneralResponse<String>> delete(
            @PathVariable Long id,
            HttpServletRequest request
    ) {

        service.delete(id);

        return buildResponse(
                "Specimen deleted successfully",
                HttpStatus.OK,
                request.getRequestURI(),
                "Deleted"
        );
    }

    private <T> ResponseEntity<GeneralResponse<T>> buildResponse(
            String message,
            HttpStatus status,
            String path,
            T data
    ) {

        GeneralResponse<T> response = new GeneralResponse<>(
                message,
                status.value(),
                LocalDateTime.now(),
                path,
                data
        );

        return new ResponseEntity<>(response, status);
    }
}