package backend.springboot.springboot08.model;


import backend.springboot.springboot08.model.Role;
import jakarta.persistence.*;

@Entity
@Table(name = "member")
public class MemberDto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column
    private Integer id;
    @Column(nullable = false, length = 50, unique = true)
    private String username;
    @Column(nullable = false,length = 100)
    private String password;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false,length = 50)
    private Role role;

    public MemberDto() {
    }

    public MemberDto(Integer id, String username, String password, Role role) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.role = role;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    @Override
    public String toString() {
        return "MemberDto{" +
                "id=" + id +
                ", username='" + username + '\'' +
                ", password='" + password + '\'' +
                ", role=" + role +
                '}';
    }
}
