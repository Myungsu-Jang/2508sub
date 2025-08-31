package com.kh.sub02.member.service;

import com.kh.sub02.member.dto.MemberDto;
import com.kh.sub02.member.entity.Member;
import com.kh.sub02.member.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class MemberService {
    private final MemberRepository repository;
    public void join(MemberDto dto) {
        Member entity = Member.from(dto);
        repository.join(entity);
    }

    public MemberDto login(MemberDto dto) {
        Member entity =repository.login(dto);
        return MemberDto.from(entity);
    }
}
