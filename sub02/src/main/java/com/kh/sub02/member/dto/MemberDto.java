package com.kh.sub02.member.dto;


import com.kh.sub02.member.entity.Member;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
@Getter
@Setter
public class MemberDto {
    private Long no;
    private String userId;
    private String userPwd;
    private String userNick;
    private String delYn;
    private LocalDateTime createdAt;

    public static MemberDto from(Member entity){
        MemberDto dto = new MemberDto();
        dto.setNo(entity.getNo());
        dto.setUserId(entity.getUserId());
        dto.setUserPwd(entity.getUserPwd());
        dto.setUserNick(entity.getUserNick());
        dto.setDelYn(entity.getDelYn());
        dto.setCreatedAt(entity.getCreatedAt());
        return dto;
    }
}
