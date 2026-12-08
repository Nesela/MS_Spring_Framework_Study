package backend.springboot.springboot08.controller;

import backend.springboot.springboot08.model.MemberDto;
import backend.springboot.springboot08.service.MemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/member")
public class MemberController {

    private final MemberService service;


    @Autowired
    public MemberController(MemberService service) {
        this.service = service;
    }

    /*
    @GetMapping
    public List<MemberDto> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public MemberDto findById(@PathVariable int id) {
        return service.findById(id);
    }*

    @PostMapping
    public MemberDto create(@RequestBody MemberDto member) {
        return service.create(member);
    }

    @PutMapping("/{id}")
    public MemberDto update(@PathVariable int id, @RequestBody MemberDto member) {
        return service.update(id, member);
    }

    @DeleteMapping("/{id}")
    public int delete(@PathVariable int id) {
        return service.delete(id);
    }
    */

    // DTO + ResponseEntity + 상태코드 + JSON

    @GetMapping
    public ResponseEntity<List<MemberDto>> findAll() {

        var auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        String role = auth.getAuthorities().iterator().next().getAuthority().replace("ROLE_", "");

        if (role.equals("ADMIN")) {
            return ResponseEntity.ok(service.findAll());
        } else {
            MemberDto member = service.findByUsername(username);
            return ResponseEntity.ok(List.of(member));
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<MemberDto> findById(@PathVariable int id){
        return ResponseEntity.ok(service.findById(id));
    }

    @PostMapping
    public ResponseEntity<MemberDto> create(@RequestBody MemberDto member) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(member));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MemberDto> update(@PathVariable int id, @RequestBody MemberDto member) {
        return ResponseEntity.ok(service.update(id, member));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id) {
        int res = service.delete(id);
        IO.println("삭제된 멤버의 수 : " +  res);
        return ResponseEntity.noContent().build();
    }
}
