package com.mysite.sbb.resume.controller;

import com.mysite.sbb.member.entity.Member;
import com.mysite.sbb.member.service.MemberService;
import com.mysite.sbb.resume.dto.ResumeDto;
import com.mysite.sbb.resume.entity.Resume;
import com.mysite.sbb.resume.service.ResumeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.security.Principal;
import java.util.List;

@Controller
@RequestMapping(value = "/resume")
@RequiredArgsConstructor
@Slf4j
public class ResumeController {

    private final ResumeService resumeService;
    private final MemberService memberService;

    @GetMapping("/list")
    @PreAuthorize("isAuthenticated()")
    public String list(Model model, Principal principal) {
        Member member = memberService.getMember(principal.getName());
        List<Resume> resumeList = resumeService.getResumeListByAuthor(member.getId());
        model.addAttribute("resumeList", resumeList);
        return "resume/list";
    }

    @GetMapping("/detail/{id}")
    public String detail(@PathVariable("id") Long id, Model model) {
        Resume resume = resumeService.getResume(id);
        model.addAttribute("resume", resume);
        return "resume/detail";
    }

    @GetMapping("/create")
    @PreAuthorize("isAuthenticated()")
    public String createForm(Model model) {
        model.addAttribute("resumeDto", new ResumeDto()); // Explicitly create new DTO
        return "resume/form";
    }

    @PostMapping("/create")
    @PreAuthorize("isAuthenticated()")
    public String create(@Valid ResumeDto resumeDto,
                        BindingResult bindingResult,
                        Principal principal,
                        Model model) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("resumeDto", resumeDto);
            return "resume/form";
        }

        Member member = memberService.getMember(principal.getName());
        resumeService.create(resumeDto, member);

        return "redirect:/resume/list";
    }

    @GetMapping("/modify/{id}")
    @PreAuthorize("isAuthenticated()")
    public String modify(@PathVariable("id") Long id, Model model, Principal principal) {
        Resume resume = resumeService.getResume(id);

        if (!resume.getAuthor().getUsername().equals(principal.getName())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "수정 권한이 없습니다.");
        }

        ResumeDto resumeDto = ResumeDto.builder()
                .title(resume.getTitle())
                .intro(resume.getIntro())
                .skills(resume.getSkills())
                .experience(resume.getExperience())
                .profileImageUrl(resume.getProfileImageUrl())
                .build();

        model.addAttribute("resumeDto", resumeDto);
        model.addAttribute("resumeId", id);
        return "resume/form";
    }

    @PostMapping("/modify/{id}")
    @PreAuthorize("isAuthenticated()")
    public String modify(@PathVariable("id") Long id,
                        @Valid ResumeDto resumeDto,
                        BindingResult bindingResult,
                        Principal principal,
                        Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("resumeDto", resumeDto);
            model.addAttribute("resumeId", id);
            return "resume/form";
        }

        Resume resume = resumeService.getResume(id);

        if (!resume.getAuthor().getUsername().equals(principal.getName())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "수정 권한이 없습니다.");
        }

        resumeService.modify(resume, resumeDto);
        return "redirect:/resume/detail/" + id;
    }

    @GetMapping("/delete/{id}")
    @PreAuthorize("isAuthenticated()")
    public String delete(@PathVariable("id") Long id, Principal principal) {
        Resume resume = resumeService.getResume(id);

        if (!resume.getAuthor().getUsername().equals(principal.getName())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "삭제 권한이 없습니다.");
        }

        resumeService.delete(resume);
        return "redirect:/resume/list";
    }
}

