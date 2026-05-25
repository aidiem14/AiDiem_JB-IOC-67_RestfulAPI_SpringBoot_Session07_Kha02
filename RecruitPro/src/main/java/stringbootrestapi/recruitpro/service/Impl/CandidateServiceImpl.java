package stringbootrestapi.recruitpro.service.Impl;

import org.springframework.stereotype.Service;
import stringbootrestapi.recruitpro.model.dto.request.CandidateCreateDTO;
import stringbootrestapi.recruitpro.model.dto.response.CandidateResponseDTO;
import stringbootrestapi.recruitpro.model.entity.Candidate;
import stringbootrestapi.recruitpro.repository.CandidateRepository;
import stringbootrestapi.recruitpro.service.CandidateService;

@Service
public class CandidateServiceImpl implements CandidateService {

    private final CandidateRepository candidateRepository;

    public CandidateServiceImpl(CandidateRepository candidateRepository) {
        this.candidateRepository = candidateRepository;
    }

    @Override
    public CandidateResponseDTO saveCandidate(CandidateCreateDTO dto) {
        Candidate candidate = new Candidate();
        candidate.setFullName(dto.getFullName());
        candidate.setEmail(dto.getEmail());
        candidate.setAge(dto.getAge());
        candidate.setYearsOfExperience(dto.getYearsOfExperience());

        Candidate savedCandidate = candidateRepository.save(candidate);

        CandidateResponseDTO responseDTO = new CandidateResponseDTO();
        responseDTO.setId(savedCandidate.getId());
        responseDTO.setFullName(savedCandidate.getFullName());
        responseDTO.setEmail(savedCandidate.getEmail());
        responseDTO.setAge(savedCandidate.getAge());
        responseDTO.setYearsOfExperience(savedCandidate.getYearsOfExperience());

        return responseDTO;
    }
}
