package backend.springboot.springboot12.model.dto;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "chat_log")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class ChatLogDto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(columnDefinition = "LONGTEXT")
    private String userMessage;
    @Column
    private String aiResponse;
    private LocalDate timestamp;
}
