package backend.springboot.springboot06.controller;

import backend.springboot.springboot06.model.dto.BoardDto;
import backend.springboot.springboot06.service.BoardService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/board")
public class BoardController {
    private BoardService service;

    @Autowired
    public BoardController(BoardService service) {
        this.service =service;
    }

    @GetMapping("/list")
    public String findAllByOrderByIdDesc(Model model, HttpSession session) {
        model.addAttribute("list", service.findAllByOrderByIdDesc());

        Object member = session.getAttribute("member");
        model.addAttribute("member", member);

        return "board/list";
    }

    @GetMapping("/insert")
    public String insertFrom() {
        return "board/insert";
    }

    @PostMapping("/insert")
    public String insertRes(BoardDto dto) {
        service.save(dto);
        return "redirect:list";
    }

    @GetMapping("/detail")
    public String detail(@RequestParam("id") int id, Model model) {
        model.addAttribute("dto", service.findById(id));
        return "board/detail";
    }

    @GetMapping("/update")
    public String updateFrom(@RequestParam("id") int id, Model model) {
        model.addAttribute("dto", service.findById(id));

        return "board/update";
    }

    @PostMapping("/update")
    public String updateRes(BoardDto dto) {
        service.saveAndFlush(dto);
        return "redirect:detail?id=" + dto.getId();
    }

    @GetMapping("/delete")
    public String delete(@RequestParam("id") int id) {
        service.deleteById(id);
        return "redirect:list";
    }

}
