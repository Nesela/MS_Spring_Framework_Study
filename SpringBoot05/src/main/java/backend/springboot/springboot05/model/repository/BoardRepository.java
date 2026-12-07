package backend.springboot.springboot05.model.repository;

import backend.springboot.springboot05.model.dto.BoardDto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


// JpaRepository 를 상속받으면 : jpa 가 만들어놓은 method (CURD,... ) 을 사용 가능 !
@Repository
public interface BoardRepository extends JpaRepository<BoardDto, Integer> {
    List<BoardDto> findAllByOrderByIdDesc();
}
