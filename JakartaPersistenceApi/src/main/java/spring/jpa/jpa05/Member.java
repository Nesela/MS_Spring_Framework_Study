package spring.jpa.jpa05;

import jakarta.persistence.*;

@Entity(name = "member05")
public class Member {
    @Id
    @GeneratedValue
    private Long id;
    private String name;
    private int age;
    @ManyToOne
    @JoinColumn(name = "team_id")
    private Team team;

    public Member() {}
    public Member(String name, int age, Team team){
        this.name = name;
        this.age = age;
        this.team =team;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public Team getTeam() {
        return team;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
