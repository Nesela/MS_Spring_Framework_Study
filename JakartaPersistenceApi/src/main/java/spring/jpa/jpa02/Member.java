package spring.jpa.jpa02;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity(name="member02")
@SequenceGenerator(name="member_seq_generator")
public class Member {
    @Id
    // strategy : primary key의 값을 생성하는 전략 설정
    // GenerationType.SEQUENCE : 위에서 생성한 sequence을 가지고 id 값 생성
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "member_seq_generator")
    private Long id;

    // table에서 name column을 만들고, 설정 추가 (NOT NULL, 최대 길이 50)
    @Column(nullable = false, length = 50)
    private String name;

    // @Enumerated : enum type 지정
    @Enumerated(EnumType.STRING)
    private Role role;

    // @embeddable 과 같은 값 타입 지정
    @Embedded
    private Address address;

    private LocalDateTime createdAt;

    public Member() {}
    public Member(String name, Role role, Address address) {
        this.name = name;
        this.role = role;
        this.address = address;
        this.createdAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return String.format("id : %d \t name : %s \t role : %s \t address : %s \t createdAt : %s",
                id, name, role, address ,createdAt);
    }
}
