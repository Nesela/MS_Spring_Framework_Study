package backend.springboot.springboot03.service;

import backend.springboot.springboot03.model.dto.BoardDto;
import backend.springboot.springboot03.model.repository.BoardDao;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class BoardServiceImpl implements BoardService{

    private final BoardDao dao;

    public BoardServiceImpl(BoardDao dao) {
        this.dao = dao;
    }

    @Override
    public List<BoardDto> findAll() {
        return dao.findAll();
    }

    @Override
    public BoardDto findById(int id) {
        return dao.findById(id);
    }

    @Override
    public BoardDto save(BoardDto dto) {
        return dao.save(dto);
    }

    @Override
    public BoardDto saveAndFlush(BoardDto dto) {
        return dao.saveAndFlush(dto);
    }

    @Override
    public void deleteById(int id) {
        dao.deleteById(id);
    }
}
