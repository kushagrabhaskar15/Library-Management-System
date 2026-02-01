package com.kushagraBhaskar.Library.Management.System.Controller;

import com.kushagraBhaskar.Library.Management.System.Dtos.MembersDto.MembersInputDto;
import com.kushagraBhaskar.Library.Management.System.Dtos.MembersDto.MembersOutputDto;
import com.kushagraBhaskar.Library.Management.System.Services.MemberServices;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/member")
@RequiredArgsConstructor
public class MemberController {
    final MemberServices memberServices;

    @GetMapping
    ResponseEntity<List<MembersOutputDto>> getAllMembers(){
        return ResponseEntity.ok(memberServices.getAllMembers());
    }

    @GetMapping("/id/{id}")
    ResponseEntity<MembersOutputDto> getMemberById(@PathVariable Long id){
        return ResponseEntity.ok(memberServices.getMemberById(id));
    }

    @GetMapping("/name/{name}")
    ResponseEntity<List<MembersOutputDto>> getMembersByName(@PathVariable String name){
        return ResponseEntity.ok(memberServices.getMembersByName(name));
    }

    @PostMapping
    ResponseEntity<MembersOutputDto> addMember(@RequestBody MembersInputDto member){
        return ResponseEntity.status(HttpStatus.CREATED).body(memberServices.addMember(member));
    }

    @DeleteMapping("/id/{id}")
    ResponseEntity<Void> deleteMember(@PathVariable Long id){
        memberServices.deleteMember(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/id/{id}")
    ResponseEntity<MembersOutputDto> putMember(@PathVariable Long id,
                                          @RequestBody MembersInputDto member){
        return ResponseEntity.status(HttpStatus.CREATED).body(memberServices.putMember(id,member));
    }

    @PatchMapping("/id/{id}")
    ResponseEntity<MembersOutputDto> patchMember(@PathVariable Long id,
                                            @RequestBody MembersInputDto member){
        return ResponseEntity.status(HttpStatus.CREATED).body(memberServices.patchMember(id,member));
    }
}
