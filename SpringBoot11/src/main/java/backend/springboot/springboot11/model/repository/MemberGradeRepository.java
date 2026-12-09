package backend.springboot.springboot11.model.repository;

import backend.springboot.springboot11.model.dto.MemberGradeDto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MemberGradeRepository extends JpaRepository<MemberGradeDto, Integer> {
}
