package backend.springboot.springboot06.service;

import backend.springboot.springboot06.model.dto.BoardDto;
import backend.springboot.springboot06.model.repository.BoardRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BoardServiceImpl implements BoardService{

    public final BoardRepository repository;

    @Autowired
    public BoardServiceImpl(BoardRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<BoardDto> findAllByOrderByIdDesc() {
        return repository.findAllByOrderByIdDesc();
    }

    @Override
    public BoardDto findById(int id) {
        return repository.findById(id).orElseThrow(()-> new RuntimeException("해당 글이 존재하지 않습니다!"));
    }

    @Override
    public BoardDto save(BoardDto dto) {
        return repository.save(dto);
    }

    @Override
    public BoardDto saveAndFlush(BoardDto dto) {
        return repository.saveAndFlush(dto);
    }

    @Override
    public void deleteById(int id) {
        repository.deleteById(id);
    }
}
