package backend.springboot.springboot06.service;

import backend.springboot.springboot06.model.dto.MemberDto;

import java.util.Optional;

public interface MemberService {
    MemberDto save(MemberDto dto);
    Optional<MemberDto> findByUsername(String username, String password);
}
