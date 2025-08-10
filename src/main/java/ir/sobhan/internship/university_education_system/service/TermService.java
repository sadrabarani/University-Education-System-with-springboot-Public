package ir.sobhan.internship.university_education_system.service;

import ir.sobhan.internship.university_education_system.Dao.TermRepository;
import ir.sobhan.internship.university_education_system.exception.NotFoundExceptions.TermNotFoundExeption;
import ir.sobhan.internship.university_education_system.exception.duplicateExceptions.DuplicateTermException;
import ir.sobhan.internship.university_education_system.model.DtoInput.TermInputDto.TermCreateInputDto;
import ir.sobhan.internship.university_education_system.model.DtoInput.TermInputDto.TermUpdateInputDto;
import ir.sobhan.internship.university_education_system.model.DtoOutput.termOutputDto.TermOutputDto;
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

    public TermOutputDto create(TermCreateInputDto dto) throws DuplicateTermException {
        if (termRepository.existsByTitle(dto.getName())) {
            throw new DuplicateTermException("Term with name already exists: " + dto.getName());
        }

        Term term = Term.builder()
                .title(dto.getName())
                .startDate(dto.getStartDate())
                .endDate(dto.getEndDate())
                .open(dto.isOpen())
                
                .build();
        termRepository.save(term);
        return Term.of(term);
    }

    public List<TermOutputDto> getAll() {
        return termRepository.findAll().stream()
                .map(Term::of)
                .toList();
    }

    public Optional<TermOutputDto> getById(Long id) {
        return termRepository.findById(id)
                .map(Term::of);
    }

    public TermOutputDto update(Long id, TermUpdateInputDto dto) throws TermNotFoundExeption {
        Term term = termRepository.findById(id)
                .orElseThrow(() -> new TermNotFoundExeption("Term not found with id: " + id));

        if (dto.getName() != null) term.setTitle(dto.getName());
        if (dto.getStartDate() != null) term.setStartDate(dto.getStartDate());
        if (dto.getEndDate() != null) term.setEndDate(dto.getEndDate());
        if (dto.getOpen() != null) term.setOpen(dto.getOpen());

        termRepository.save(term);
        return Term.of(term);
    }

    public boolean delete(Long id) throws TermNotFoundExeption {
        if (!termRepository.existsById(id)) {
            throw new TermNotFoundExeption("Term not found with id: " + id);
        }

        termRepository.deleteById(id);
        return true;
    }
}

