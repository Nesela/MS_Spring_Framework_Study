package backend.springboot.springboot03.controller;

import backend.springboot.springboot03.model.dto.BoardDto;
import backend.springboot.springboot03.service.BoardService;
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

    public BoardController(BoardService service) {
        this.service = service;
    }

    @GetMapping("/list")
    public String findAll(Model model) {
        model.addAttribute("list", service.findAll());

        return "board/list";
    }

    @GetMapping("/insert")
    public String insertFrom() {
        return "board/insert";
    }

    @PostMapping("/insert")
    public String insertRes(BoardDto dto){
        service.save(dto);
        return "redirect:list";
    }

    @GetMapping("/detail")
    public String detail(Model model, @RequestParam("id") int id) {
        model.addAttribute("dto", service.findById(id));
        return "board/detail";
    }

    @GetMapping("/update")
    public String updateFrom(Model model, @RequestParam("id") int id) {
        model.addAttribute("dto", service.findById(id));

        return "board/update";
    }

    @PostMapping("/update")
    public String updateRes(BoardDto dto) {
        service.saveAndFlush(dto);
        return "redirect:detail?id="+dto.getId();
    }

    @GetMapping("/delete")
    public String delete(@RequestParam("id") int id) {
        service.deleteById(id);
        return "redirect:list";
    }

}
