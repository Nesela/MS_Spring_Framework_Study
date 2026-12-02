package spring.jpa.jpa03;

import jakarta.persistence.*;

@Entity(name = "member03")
public class Member {

    @Id
    @GeneratedValue
    private Long id;
    private String name;
    // many to one : 여러개의 member가 하나의 team 과 연관관계 맵핑
    @ManyToOne
    @JoinColumn(name = "team_id")
    private Team team;

    public Member(){}
    public Member(String name, Team team) {
        this.name = name;
        this.team =team;
    }

    public void setTeam(Team team) {
        this.team = team;
    }

    // team.getName() : 단반향에서는 상관없지만, 양방향이 되면 loop에 빠질 수 있다!
    @Override
    public String toString() {
        return String.format("id : %d \t name : %s \t team : %s", id, name, team.getName());
    }
}
