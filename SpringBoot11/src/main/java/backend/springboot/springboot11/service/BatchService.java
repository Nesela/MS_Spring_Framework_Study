package backend.springboot.springboot11.service;

import backend.springboot.springboot11.model.dto.MemberDto;
import backend.springboot.springboot11.model.dto.MemberGradeDto;
import org.springframework.stereotype.Service;

@Service
public class BatchService {
    public MemberGradeDto calculateGrade(MemberDto member) {
        String grade;

        if (member.getScore() >= 15000) {
            grade = "VIP";
        } else if (member.getScore() >= 7000) {
            grade = "GOLD";
        } else if (member.getScore() >= 3000) {
            grade = "SILVER";
        } else {
            grade = "BRONZE";
        }

        MemberGradeDto result = new MemberGradeDto();
        result.setMemberId(member.getId());
        result.setUsername(member.getUsername());
        result.setGrade(grade);

        return result;

    }
}
