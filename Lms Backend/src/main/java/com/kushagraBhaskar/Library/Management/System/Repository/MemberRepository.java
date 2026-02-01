package com.kushagraBhaskar.Library.Management.System.Repository;

import com.kushagraBhaskar.Library.Management.System.Entitiy.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MemberRepository extends JpaRepository<Member,Long> {
    public List<Member> findByMemberNameContainingIgnoreCase(String memberName);
}
