package com.kh.sub02.member.entity;

import com.kh.sub02.member.dto.MemberDto;
import jakarta.persistence.*;
import lombok.Getter;

import java.time.LocalDateTime;

@Entity
@Table(name = "MEMBER")
@Getter
public class Member {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long no;
    @Column(nullable = false,unique = true, length = 100)
    private String userId;
    @Column(nullable = false,length = 100)
    private String userPwd;
    @Column(length = 100)
    private String userNick;
    private String delYn;
    private LocalDateTime createdAt;

    public Member() {
        delYn = "N";
        createdAt = LocalDateTime.now();
    }

    public static Member from(MemberDto dto){
        Member entity = new Member();
        entity.userId = dto.getUserId();
        entity.userPwd = dto.getUserPwd();
        entity.userNick = dto.getUserNick();
        return entity;
    }
}
