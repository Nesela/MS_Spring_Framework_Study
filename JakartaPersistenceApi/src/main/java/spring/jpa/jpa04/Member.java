package spring.jpa.jpa04;

import jakarta.persistence.*;

@Entity(name = "member04")
public class Member {
    @Id
    @GeneratedValue
    private Long id;
    private String name;

    // lazy loading : 연관된 객체를 바로 join하지 않고 proxy 객체로 생성만 해 둔다. (필요할 때 조회)
    // fetch의 기본값 : EAGER (연관된 객체를 바로 join)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "team_id")

    private Team team;

    public Member() {}
    public Member(String name, Team team){
        this.name = name;
        this.team = team;
    }

    public Long getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    // team.getName() : 양항뱡(순환 참조)이라 loop 위험 !
    @Override
    public String toString() {
        return String.format("id : %s \t name : %s \t team : %s", id, name, team.getName());
    }
}
