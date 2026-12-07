package backend.springboot.springboot05.service;

import backend.springboot.springboot05.model.dto.MemberDto;
import backend.springboot.springboot05.model.repository.MemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class MemberServiceImpl implements MemberService{

    private final MemberRepository repository;

    @Autowired
    public MemberServiceImpl(MemberRepository repository) {
        this.repository = repository;
    }

    @Override
    public MemberDto save(MemberDto dto) {
        return repository.save(dto);
    }

    @Override
    public Optional<MemberDto> findByUsername(String username, String password) {
        return repository.findByUsername(username)
                .filter(member -> member.getPassword().equals(password));
    }
}
