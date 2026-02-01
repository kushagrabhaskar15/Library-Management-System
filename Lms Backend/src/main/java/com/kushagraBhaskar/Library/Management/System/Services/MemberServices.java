package com.kushagraBhaskar.Library.Management.System.Services;

import com.kushagraBhaskar.Library.Management.System.Dtos.MembersDto.MembersInputDto;
import com.kushagraBhaskar.Library.Management.System.Dtos.MembersDto.MembersOutputDto;
import com.kushagraBhaskar.Library.Management.System.Entitiy.Member;
import com.kushagraBhaskar.Library.Management.System.Repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor

public class MemberServices {

    final MemberRepository memberRepository;
    final ModelMapper modelMapper;

    public List<MembersOutputDto> getAllMembers() {
        return memberRepository
                .findAll()
                .stream()
                .map((member)->modelMapper.map(member,MembersOutputDto.class))
                .toList();
    }

    public MembersOutputDto getMemberById(Long id) {
        Member member = memberRepository
                .findById(id)
                .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND, "Member not found"));
        return modelMapper.map(member,MembersOutputDto.class);
    }

    public List<MembersOutputDto> getMembersByName(String name) {
        List<Member> members = memberRepository.findByMemberNameContainingIgnoreCase(name);
        return members
                .stream()
                .map((member)->modelMapper.map(member,MembersOutputDto.class))
                .toList();
    }

    public MembersOutputDto addMember(MembersInputDto member) {
        Member newMember = modelMapper.map(member, Member.class);
        Member saveMember = memberRepository.save(newMember);
        return modelMapper.map(saveMember, MembersOutputDto.class);
    }

    public void deleteMember(Long id) {
        memberRepository.deleteById(id);
    }

    public MembersOutputDto putMember(Long id, MembersInputDto member) {
        Member oldMember = memberRepository.findById(id).orElseThrow(()->new RuntimeException("No member with such id!"));
        oldMember.setMemberName(member.getMemberName());
        oldMember.setMemberAge(member.getMemberAge());
        oldMember.setMemberGender(member.getMemberGender());
        Member saveMember = memberRepository.save(oldMember);
        return modelMapper.map(saveMember, MembersOutputDto.class);
    }

    public MembersOutputDto patchMember(Long id, MembersInputDto member) {
        Member oldMember = memberRepository.findById(id).orElseThrow(()->new RuntimeException("No member with such id!"));
        if(member.getMemberName()!=null) {
            oldMember.setMemberName(member.getMemberName());
        }
        if(member.getMemberAge()!=null) {
            oldMember.setMemberAge(member.getMemberAge());
        }
        if(member.getMemberGender()!=null) {
            oldMember.setMemberGender(member.getMemberGender());
        }
        Member saveMember = memberRepository.save(oldMember);
        return modelMapper.map(saveMember, MembersOutputDto.class);
    }
}
