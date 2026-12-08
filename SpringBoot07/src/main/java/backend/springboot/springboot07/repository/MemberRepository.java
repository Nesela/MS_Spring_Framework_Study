package backend.springboot.springboot07.repository;

import backend.springboot.springboot07.model.MemberDto;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MemberRepository extends JpaRepository<MemberDto, Integer> {

    Optional<MemberDto> findByUsername(String username);

    // void deleteById(id);

    // 삭제된 행의 갯수를 리턴받고싶어...
    @Modifying
    @Transactional
    @Query("DELETE FROM MemberDto m WHERE m.id = :id")
    int deleteByMemberId(int id);
}
