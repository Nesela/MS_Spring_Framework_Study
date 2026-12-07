package backend.springboot.springboot05.service;

import backend.springboot.springboot05.model.dto.BoardDto;

import java.util.List;

public interface BoardService {
    List<BoardDto> findAllByOrderByIdDesc();
    BoardDto findById(int id);
    BoardDto save(BoardDto dto);
    BoardDto saveAndFlush(BoardDto dto);
    void deleteById(int id);
}
