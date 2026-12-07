package backend.springboot.springboot06.service;

import backend.springboot.springboot06.model.dto.MemberDto;
import backend.springboot.springboot06.model.repository.MemberRepository;
import backend.springboot.springboot06.service.MemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class MemberServiceImpl implements MemberService, UserDetailsService {

    private final MemberRepository repository;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public MemberServiceImpl(MemberRepository repository, PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public MemberDto save(MemberDto dto) {
        dto.setPassword(passwordEncoder.encode(dto.getPassword()));
        return repository.save(dto);
    }

    @Override
    public Optional<MemberDto> findByUsername(String username, String password) {
        Optional<MemberDto> member = repository.findByUsername(username);

        if(member.isPresent() && passwordEncoder.matches(password, member.get().getPassword())) {
            return member;
        }

        return Optional.empty();
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        MemberDto member = repository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("사용자를 찾을 수 없습니다"));

        return User.builder()
                .username(member.getUsername())
                .password(member.getPassword())
                .roles("USER")
                .build();
    }
}
