package spring.jpa.jpa01;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Member {

    // @Id: primary key
    // @GeneratedValue : 값 자동 생성 (auto increment)
    @Id
    @GeneratedValue
    private Long id;

    private String name;

    public Member() {}
    public Member(String name) {
        this.name = name;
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

    @Override
    public String toString() {
        return String.format("id : %d \t name : %s", id, name);
    }

}
