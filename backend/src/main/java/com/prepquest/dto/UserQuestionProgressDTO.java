package com.prepquest.dto;

import lombok.*;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserQuestionProgressDTO {
    private Long id;
    private Long questionId;
    private String questionTitle;
    private Boolean solved;
    private Integer attemptCount;
    private Boolean correct;
    private LocalDateTime startedAt;
    private LocalDateTime solvedAt;
    private LocalDateTime updatedAt;
}
