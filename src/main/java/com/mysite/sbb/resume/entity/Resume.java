package com.mysite.sbb.resume.entity;

import com.mysite.sbb.audit.BaseTimeEntity;
import com.mysite.sbb.member.entity.Member;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Resume extends BaseTimeEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "resume_id")
    private Long id;

    @Column(length = 200, nullable = false)
    private String title; // 이력서 제목

    @Column(columnDefinition = "TEXT")
    private String intro; // 자기소개

    @Column(columnDefinition = "TEXT")
    private String skills; // 기술 스택

    @Column(columnDefinition = "TEXT")
    private String experience; // 경력/경험

    @Column(length = 500)
    private String profileImageUrl; // 프로필 이미지 URL

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "member_id", nullable = false)
    private Member author;
}

