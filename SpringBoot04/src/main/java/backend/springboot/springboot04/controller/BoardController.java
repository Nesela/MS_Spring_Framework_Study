package backend.springboot.springboot04.controller;

import backend.springboot.springboot04.service.BoardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/board")
public class BoardController {
    private BoardService service;

    @Autowired
    public BoardController(BoardService service) {
        this.service =service;
    }

    @GetMapping("/list")
    public String findAllByOrderByIdDesc(Model model) {
        model.addAttribute("list", service.findAllByOrderByIdDesc());
        return "board/list";
    }
}
