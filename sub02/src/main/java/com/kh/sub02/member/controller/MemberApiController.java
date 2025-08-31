package com.kh.sub02.member.controller;

import com.kh.sub02.member.dto.MemberDto;
import com.kh.sub02.member.service.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/member")
public class MemberApiController {
    private final MemberService service;

    @PostMapping("join")
    public void join(@RequestBody MemberDto dto){
        service.join(dto);
    }

    @PostMapping("login")
    public MemberDto login(@RequestBody MemberDto dto){
        return service.login(dto);
    }
}
