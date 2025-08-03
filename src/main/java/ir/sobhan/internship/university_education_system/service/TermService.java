package ir.sobhan.internship.university_education_system.service;

import ir.sobhan.internship.university_education_system.Dao.TermRepository;
import ir.sobhan.internship.university_education_system.model.DtoInput.TermInputDto.TermCreateInputDto;
import ir.sobhan.internship.university_education_system.exception.NotFoundExceptions.TermNotFoundExeption;
import ir.sobhan.internship.university_education_system.model.DtoInput.TermInputDto.TermUpdateInputDto;
import ir.sobhan.internship.university_education_system.model.DtoOutput.termOutputDto.TermOutputDto;
import ir.sobhan.internship.university_education_system.exception.duplicateExceptions.DuplicateTermException;
import ir.sobhan.internship.university_education_system.model.entities.Term;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class TermService {

    private final TermRepository termRepository;

    public TermOutputDto create(TermCreateInputDto dto) {
        if (termRepository.existsByTitle(dto.getName())) {
            throw new DuplicateTermException("Term with name already exists: " + dto.getName());
        }

        Term term = new Term();
        term.setTitle(dto.getName());
        term.setStartDate(dto.getStartDate());
        term.setEndDate(dto.getEndDate());
        term.setOpen(dto.isOpen());

        termRepository.save(term);
        return mapToDto(term);
    }

    public List<TermOutputDto> getAll() {
        return termRepository.findAll().stream()
                .map(this::mapToDto)
                .toList();
    }

    public Optional<TermOutputDto> getById(Long id) {
        return termRepository.findById(id)
                .map(this::mapToDto);
    }

    public TermOutputDto update(Long id, TermUpdateInputDto dto) {
        Term term = termRepository.findById(id)
                .orElseThrow(() -> new TermNotFoundExeption("Term not found with id: " + id));

        if (dto.getName() != null) term.setTitle(dto.getName());
        if (dto.getStartDate() != null) term.setStartDate(dto.getStartDate());
        if (dto.getEndDate() != null) term.setEndDate(dto.getEndDate());
        if (dto.getOpen() != null) term.setOpen(dto.getOpen());

        termRepository.save(term);
        return mapToDto(term);
    }

    public boolean delete(Long id) {
        if (!termRepository.existsById(id)) {
            throw new TermNotFoundExeption("Term not found with id: " + id);
        }

        termRepository.deleteById(id);
        return true;
    }

    private TermOutputDto mapToDto(Term term) {
        TermOutputDto dto = new TermOutputDto();
        dto.setId(term.getId());
        dto.setTitle(term.getTitle());
        dto.setStartDate(term.getStartDate());
        dto.setEndDate(term.getEndDate());
        dto.setOpen(term.isOpen());
        return dto;
    }
}

