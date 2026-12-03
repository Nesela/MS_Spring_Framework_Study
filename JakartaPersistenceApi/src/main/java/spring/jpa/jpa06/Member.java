package spring.jpa.jpa06;


import jakarta.persistence.*;

/*
@Inheritance : entity 상속
InheritanceType.SINGLE_TABLE : 모든 상송 Entity를 하나의 table로 저장
- 자식 엔티티가 사용하는 컬럼들을 모두 nullable 이어야 한다.
- JOINED : 부모와 자식 table 분리, join 필요
  TABLE_PER_CLASS : 자식 table 만 생성
 */

@Entity(name = "member06")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "role")
public class Member {
    @Id
    @GeneratedValue
    private Long id;
    private String name;
    @Embedded
    private Address address;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "team_id")
    private Team team;

    public Member() {
    }

    public Member(String name, Address address, Team team) {
        this.name = name;
        this.address = address;
        this.team = team;
    }

    @Override
    public String toString() {
        return String.format("id : %s \t name : %s \t address : %s \t team : %s",id ,name ,address ,team.getName());
    }
}
