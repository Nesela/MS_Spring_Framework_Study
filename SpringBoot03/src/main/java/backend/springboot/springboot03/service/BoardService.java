package backend.springboot.springboot03.service;

import backend.springboot.springboot03.model.dto.BoardDto;

import java.util.List;

public interface BoardService {
        List<BoardDto> findAll();
        BoardDto findById(int id);
        // save = insert
        BoardDto save(BoardDto dto);
        // saveAndFlush = update
        BoardDto saveAndFlush(BoardDto dto);
        void deleteById(int id);
}
