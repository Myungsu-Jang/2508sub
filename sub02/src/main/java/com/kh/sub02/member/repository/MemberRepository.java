package com.kh.sub02.member.repository;

import com.kh.sub02.member.dto.MemberDto;
import com.kh.sub02.member.entity.Member;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class MemberRepository {
    private final EntityManager em;
    public void join(Member entity) {
        em.persist(entity);
    }

    public Member login(MemberDto dto) {
        String jpql = """
                select m from Member m 
                where m.userId = :userId 
                and m.userPwd = :userPwd 
                and m.delYn = 'N'
                """;;
        return em.createQuery(jpql, Member.class)
                .setParameter("userId", dto.getUserId())
                .setParameter("userPwd", dto.getUserPwd())
                .getSingleResult();
    }

    public Member findByNo(Long writerNo) {
        return em.find(Member.class, writerNo);
    }
}
