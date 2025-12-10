package com.mysite.sbb.member.service;

import com.mysite.sbb.member.entity.Member;
import com.mysite.sbb.member.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class MemberSecurityService implements UserDetailsService {
    private final MemberRepository memberRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        log.info("========== Login attempt for username: {}", username);
        System.out.println("========== Login attempt for username: " + username);
        
        Optional<Member> memberOptional = memberRepository.findByUsername(username);
        
        if (memberOptional.isEmpty()) {
            log.error("========== Member NOT found for username: {}", username);
            System.out.println("========== Member NOT found for username: " + username);
            throw new UsernameNotFoundException("해당 사용자가 존재하지 않습니다. : " + username);
        }
        
        Member member = memberOptional.get();
        log.info("========== Member found: {}", member.toString());
        log.info("========== Member password hash: {}", member.getPassword());
        System.out.println("========== Member found: " + member.toString());
        System.out.println("========== Member password hash: " + member.getPassword());

        List<GrantedAuthority> authList = new ArrayList<>();
        if("admin".equals(username)){
            authList.add(new SimpleGrantedAuthority("ROLE_ADMIN"));
        } else {
            authList.add(new SimpleGrantedAuthority("ROLE_USER"));
        }

        return new User(member.getUsername(), member.getPassword(), authList);
    }
}
