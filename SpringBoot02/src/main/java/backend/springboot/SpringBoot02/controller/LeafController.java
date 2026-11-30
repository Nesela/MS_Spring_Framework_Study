package backend.springboot.SpringBoot02.controller;

import backend.springboot.SpringBoot02.dto.LeafDto;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class LeafController {

    @GetMapping("/hello")
    public String hello(Model model) {
        model.addAttribute("nmae", "jaebeom");


        return "thyme01";
    }

    @GetMapping("/util")
    public String utilPage() {
        return "thyme02";
    }

    @GetMapping("/expr")
    public String expression(Model model) {

        model.addAttribute("name", "jaebeom");

        LeafDto dto = new LeafDto("java", 1);
        model.addAttribute("dto", dto);

        List<LeafDto> list = List.of(
                new LeafDto("springboot", 2),
                new LeafDto("doker", 3)
        );

        model.addAttribute("list", list);

        return "thyme03";
    }

    @GetMapping("/params")
    public String parameters(@RequestParam(name = "id", required = false) String id, Model model, HttpSession session) {
        model.addAttribute("id", id);
        session.setAttribute("pw", "session value");

        return "thyme04";
    }

    @GetMapping("/static")
    public String staticPage(Model model) {
        model.addAttribute("age", 100);

        return "thyme05";
    }
}
