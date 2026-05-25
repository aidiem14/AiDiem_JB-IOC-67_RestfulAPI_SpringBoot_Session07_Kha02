package stringbootrestapi.recruitpro.service;

import stringbootrestapi.recruitpro.model.dto.request.CandidateCreateDTO;
import stringbootrestapi.recruitpro.model.dto.response.CandidateResponseDTO;

public interface CandidateService {
    CandidateResponseDTO saveCandidate(CandidateCreateDTO candidateCreateDTO);
}
