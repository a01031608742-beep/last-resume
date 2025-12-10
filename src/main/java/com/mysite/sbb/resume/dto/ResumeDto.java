package com.mysite.sbb.resume.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ResumeDto {
    @Size(max = 200, message = "제목은 200자 이하로 작성하세요.")
    @NotEmpty(message = "제목은 필수 항목입니다.")
    private String title;

    @NotEmpty(message = "자기소개는 필수 항목입니다.")
    private String intro;

    @NotEmpty(message = "기술 스택은 필수 항목입니다.")
    private String skills;

    @NotEmpty(message = "경력/경험은 필수 항목입니다.")
    private String experience;

    private String profileImageUrl;
}

