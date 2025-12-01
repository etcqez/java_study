package org.example.springcloud;

import lombok.extern.slf4j.Slf4j;
import org.example.springcloud.dao.MemberDao;
import org.example.springcloud.entity.Member;
import org.example.springcloud.service.MemberService;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import javax.annotation.Resource;

@SpringBootTest
@Slf4j
public class MemberApplicationTest {

    @Resource
    private MemberDao memberDao;

    @Resource
    private MemberService memberService;

    @Test
    public void queryMemberById() {

//        Member member = memberDao.queryMemberById(1l);
        Member member = memberService.queryMemberById(1l);
        log.info("member = {}", member);
    }

    @Test
    public void save() {

        Member member = new Member(null, "孙悟空", "123", "110", "110@qq.com", 1);
//        int affected = memberDao.save(member);
        int affected  = memberService.save(member);
        log.info("affected = {}", affected);
    }
}
