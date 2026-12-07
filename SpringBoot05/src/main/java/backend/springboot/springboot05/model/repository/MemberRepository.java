package backend.springboot.springboot05.model.repository;

import backend.springboot.springboot05.model.dto.MemberDto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MemberRepository extends JpaRepository<MemberDto, Integer> {
    Optional<MemberDto> findByUsername(String username);
}
