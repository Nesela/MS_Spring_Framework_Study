package backend.springboot.springboot08.service;

import backend.springboot.springboot08.model.MemberDto;
import backend.springboot.springboot08.repository.MemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MemberServiceImpl implements MemberService{

    private final MemberRepository repository;

    @Autowired
    public MemberServiceImpl(MemberRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<MemberDto> findAll() {
        return repository.findAll();
    }

    @Override
    public MemberDto findById(int id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("회원이 존재하지 않습니다.."));
    }

    @Override
    public MemberDto create(MemberDto member) {
        return repository.save(member);
    }

    @Override
    public MemberDto update(int id, MemberDto member) {
        MemberDto findMember = findById(id);

        findMember.setUsername(member.getUsername());
        findMember.setPassword(member.getPassword());
        findMember.setRole(member.getRole());

        return repository.save(findMember);
    }

    @Override
    public int delete(int id) {
        return repository.deleteByMemberId(id);
    }

    @Override
    public MemberDto findByUsername(String username) {
        return repository.findByUsername(username).orElseThrow(()-> new RuntimeException("회원이 존재하지 않습니다..."));
    }
}
