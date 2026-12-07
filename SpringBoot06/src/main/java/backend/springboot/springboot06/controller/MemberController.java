package backend.springboot.springboot06.controller;

import backend.springboot.springboot06.model.dto.MemberDto;
import backend.springboot.springboot06.service.MemberService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Optional;

@Controller
@RequestMapping("/member")
public class MemberController {

    private final MemberService service;

    @Autowired
    public MemberController(MemberService service) {
        this.service =service;
    }

    @GetMapping("/register")
    public String registerFrom() {
        return "member/register";
    }

    @PostMapping("/register")
    public String registerRes(MemberDto dto) {
        service.save(dto);
        return "redirect:login";
    }

    @GetMapping("/login")
    public String loginFrom() {
        return "member/login";
    }

    @PostMapping("/login")

    // SpringSecurity 가 자동으로 처리 -> loadUserByUsername 호출
    // AuthenticationManger -> DaoAuthenticationProvider -> UserDatailsService.loadUserByUsername();

    /*
    public String loginRes(@RequestParam("username") String username, @RequestParam("password") String  password,
                           HttpSession session, Model model) {
        Optional<MemberDto> member = service.findByUsername(username, password);
        if (member.isPresent()) {
            session.setAttribute("member", member.get());
            return "redirect:/board/list";
        }

        model.addAttribute("error", " 아이디 또는 비밀번호가 일치하지 않습니다");

        return "member/login";
    }

     */

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }


}
