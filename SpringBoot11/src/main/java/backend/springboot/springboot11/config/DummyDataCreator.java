package backend.springboot.springboot11.config;

import backend.springboot.springboot11.model.dto.MemberDto;
import backend.springboot.springboot11.model.repository.MemberRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DummyDataCreator implements CommandLineRunner {

    private final MemberRepository repository;

    public DummyDataCreator(MemberRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) throws Exception {
        repository.save(new MemberDto(null, "hong-gd", 1500));
        repository.save(new MemberDto(null, "kim-sd", 5000));
        repository.save(new MemberDto(null, "lee-ss", 9000));
        repository.save(new MemberDto(null, "deadpool", 20000));
        repository.save(new MemberDto(null, "iron-man", 1500));
        repository.save(new MemberDto(null, "captain-america", 5000));
        repository.save(new MemberDto(null, "thor", 9000));
        repository.save(new MemberDto(null, "hulk", 20000));
        repository.save(new MemberDto(null, "spider-man", 2500));
        repository.save(new MemberDto(null, "black-widow", 12000));
        repository.save(new MemberDto(null, "hawkeye", 3500));
        repository.save(new MemberDto(null, "doctor-strange", 18000));
        repository.save(new MemberDto(null, "black-panther", 8000));
        repository.save(new MemberDto(null, "super-man", 1000));

        IO.println("테스트 회원 데이터 생성 완료!");


    }
}
