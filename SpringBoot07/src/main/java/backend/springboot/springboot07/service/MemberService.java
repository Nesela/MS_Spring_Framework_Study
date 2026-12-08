package backend.springboot.springboot07.service;

import backend.springboot.springboot07.model.MemberDto;

import java.util.List;

public interface MemberService {

    List<MemberDto> findAll();

    MemberDto findById(int id);

    MemberDto create(MemberDto member);

    MemberDto update(int id, MemberDto member);

    int delete(int id);
}
