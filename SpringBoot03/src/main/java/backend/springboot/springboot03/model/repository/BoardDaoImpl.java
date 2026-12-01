package backend.springboot.springboot03.model.repository;

import backend.springboot.springboot03.model.dto.BoardDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public class BoardDaoImpl implements BoardDao {

    //    @Autowired
    private final JdbcTemplate jdbcTemplate;

    /*
    private final RowMapper<BoardDto> rowMapper = (rs, rowNum) -> {
        BoardDto board = new BoardDto();

        board.setId(rs.getInt("id"));
        board.setWriter(rs.getString("writer"));
        board.setTitle(rs.getString("title"));
        board.setContent(rs.getString("content"));
        board.setCreatedAt(rs.getObject("createdAt", LocalDateTime.class));

        return board;
    };
    */
    private final RowMapper<BoardDto> rowMapper = (rs, rowNum) -> new BoardDto(
            rs.getInt("id"),
            rs.getString("writer"),
            rs.getString("title"),
            rs.getString("content"),
            rs.getObject("createdAt", LocalDateTime.class)
    );

    public BoardDaoImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<BoardDto> findAll() {
        String sql = "SELECT id, writer, title, content, createdAt FROM board";


        return jdbcTemplate.query(sql, rowMapper);
    }

    @Override
    public BoardDto findById(int id) {
        String sql = "SELECT id, writer, title, content, createdAt FROM board WHERE id = ?";

        return jdbcTemplate.queryForObject(sql, rowMapper, id);
    }

    @Override
    public BoardDto save(BoardDto dto) {
        String sql = "INSERT INTO board (writer, title, content) VALUES (?, ? ,?)";
        jdbcTemplate.update(sql, dto.getWriter(), dto.getTitle(), dto.getContent());

        return dto;
    }

    @Override
    public BoardDto saveAndFlush(BoardDto dto) {
        String sql = "UPDATE board SET title = ?, content = ? WHERE id = ?";
        jdbcTemplate.update(sql, dto.getTitle(), dto.getContent(), dto.getId());
        return dto;
    }

    @Override
    public void deleteById(int id) {
        String sql = "DELETE FROM board WHERE id =?";
        jdbcTemplate.update(sql, id);
    }
}
