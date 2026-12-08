package backend.springboot.springboot08.controller;

import backend.springboot.springboot08.config.JwtUtil;
import backend.springboot.springboot08.model.MemberDto;
import backend.springboot.springboot08.repository.MemberRepository;
import backend.springboot.springboot08.service.MemberService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthController {
    private final MemberService memberService;
    private final MemberRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthController(MemberService memberService, MemberRepository repository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.memberService = memberService;
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/signup")
    public MemberDto signup(@RequestBody MemberDto member) {
        member.setPassword(passwordEncoder.encode(member.getPassword()));

        return memberService.create(member);
    }

    @PostMapping("/login")
    public String login(@RequestBody MemberDto request) {
        MemberDto member = repository.findByUsername(request.getUsername()).orElseThrow(() -> new RuntimeException("사용자가 없습니다..."));

        if (!passwordEncoder.matches(request.getPassword(), member.getPassword())) {
            throw new RuntimeException("비밀번호를 다시 확인해 주세요...");
        }

        return jwtUtil.generateToken(member.getUsername(), member.getRole().name());
    }
}
