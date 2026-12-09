package backend.springboot.springboot11.model.dto;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "member_grade")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class MemberGradeDto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private Integer memberId;
    private String username;
    private String grade;
}
