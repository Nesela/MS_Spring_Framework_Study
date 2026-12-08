package backend.springboot.springboot08.service;

import backend.springboot.springboot08.model.MemberDto;

import java.util.List;

public interface MemberService {

    List<MemberDto> findAll();

    MemberDto findById(int id);

    MemberDto create(MemberDto member);

    MemberDto update(int id, MemberDto member);

    int delete(int id);

    MemberDto findByUsername(String username);
}
