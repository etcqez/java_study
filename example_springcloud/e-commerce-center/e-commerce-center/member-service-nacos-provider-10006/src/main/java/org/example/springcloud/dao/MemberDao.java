package org.example.springcloud.dao;

import org.apache.ibatis.annotations.Mapper;
import org.example.springcloud.entity.Member;

@Mapper
public interface MemberDao {

    public Member queryMemberById(Long id);
    public int save(Member member);
}
