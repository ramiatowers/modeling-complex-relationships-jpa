package com.ironhack.modeling_complex_relationships.repository;

import com.ironhack.modeling_complex_relationships.model.Member;
import com.ironhack.modeling_complex_relationships.model.MemberStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MemberRepository extends JpaRepository<Member, Integer> {
    List<Member> findByStatus(MemberStatus status);
    List<Member> findByChapter_Id(Integer chapterId);
}
