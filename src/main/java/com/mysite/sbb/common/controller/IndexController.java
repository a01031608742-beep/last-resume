package com.mysite.sbb.common.controller;

import com.mysite.sbb.member.repository.MemberRepository;
import com.mysite.sbb.question.repository.QuestionRepository;
import com.mysite.sbb.resume.repository.ResumeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class IndexController {

    private final ResumeRepository resumeRepository;
    private final QuestionRepository questionRepository;
    private final MemberRepository memberRepository;

    @GetMapping("/")
    public String index(Model model){
        long resumeCount = resumeRepository.count();
        long questionCount = questionRepository.count();
        long memberCount = memberRepository.count();
        
        model.addAttribute("resumeCount", resumeCount);
        model.addAttribute("questionCount", questionCount);
        model.addAttribute("memberCount", memberCount);
        
        return "index";
    }

    @GetMapping("/abc/test")
    public String test(){
        return "temp/test";
    }

    @GetMapping("/test/aban")
    public String aban() {
        return "temp/aban";
    }
}
