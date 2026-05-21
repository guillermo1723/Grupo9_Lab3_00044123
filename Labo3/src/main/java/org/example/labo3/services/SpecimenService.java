package org.example.labo3.services;

import org.example.labo3.dto.PageableResponse;
import org.example.labo3.dto.SpecimenDTO;
import org.example.labo3.entities.Specimen;
import org.example.labo3.exceptions.ResourceNotFoundException;
import org.example.labo3.repositories.SpecimenRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SpecimenService {

    @Autowired
    private SpecimenRepository repository;

    public PageableResponse<SpecimenDTO> getAllSpecimens(
            int page,
            int size,
            String sortBy,
            String sortOrder
    ) {

        Sort sort = sortOrder.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<Specimen> specimenPage = repository.findAll(pageable);

        List<SpecimenDTO> data = specimenPage.getContent()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());

        return new PageableResponse<>(
                data,
                specimenPage.getNumber(),
                specimenPage.getSize(),
                specimenPage.getTotalElements(),
                specimenPage.getTotalPages()
        );
    }

    public SpecimenDTO getById(Long id) {

        Specimen specimen = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Specimen not found in Sheikah Slate records"
                        ));

        return toDTO(specimen);
    }

    public SpecimenDTO save(Specimen specimen) {
        return toDTO(repository.save(specimen));
    }

    public SpecimenDTO update(Long id, Specimen specimenData) {

        Specimen specimen = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Specimen not found in Sheikah Slate records"
                        ));

        specimen.setName(specimenData.getName());
        specimen.setSpecies(specimenData.getSpecies());
        specimen.setRegion(specimenData.getRegion());
        specimen.setDangerLevel(specimenData.getDangerLevel());

        return toDTO(repository.save(specimen));
    }

    public void delete(Long id) {

        Specimen specimen = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Specimen not found in Sheikah Slate records"
                        ));

        repository.delete(specimen);
    }

    private SpecimenDTO toDTO(Specimen specimen) {

        return new SpecimenDTO(
                specimen.getId(),
                specimen.getName(),
                specimen.getSpecies(),
                specimen.getRegion(),
                specimen.getDangerLevel()
        );
    }
}