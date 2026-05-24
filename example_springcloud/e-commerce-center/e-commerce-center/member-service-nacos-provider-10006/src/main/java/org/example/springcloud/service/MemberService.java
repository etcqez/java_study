package org.example.springcloud.service;

import org.example.springcloud.entity.Member;

public interface MemberService {

    public Member queryMemberById(Long id);

    public int save(Member member);
}
