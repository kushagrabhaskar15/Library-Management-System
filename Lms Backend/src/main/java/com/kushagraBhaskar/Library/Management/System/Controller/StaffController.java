package com.kushagraBhaskar.Library.Management.System.Controller;

import com.kushagraBhaskar.Library.Management.System.Dtos.StaffDto.StaffInputDto;
import com.kushagraBhaskar.Library.Management.System.Dtos.StaffDto.StaffOutputDto;
import com.kushagraBhaskar.Library.Management.System.Services.StaffServices;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin("*")
@Controller
@RequiredArgsConstructor
@RequestMapping("/staff")
public class StaffController {

    final StaffServices staffServices;

    @GetMapping
    public ResponseEntity<List<StaffOutputDto>> getAllStaffs(){
        return ResponseEntity
                .ok(staffServices.getAllStaffs());
    }

    @GetMapping("/{id}")
    public ResponseEntity<StaffOutputDto> getStaffById(@PathVariable Long id){
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(staffServices.getStaffById(id));
    }

    @PostMapping
    public ResponseEntity<StaffOutputDto> createNewStaff(@RequestBody StaffInputDto st){
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(staffServices.createNewStaff(st));
    }

    @PutMapping("/{id}")
    public ResponseEntity<StaffOutputDto> putStaff(@PathVariable Long id,
                                                         @RequestBody StaffInputDto st){
        return ResponseEntity.status(HttpStatus.OK).body(staffServices.putStaff(id, st));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<StaffOutputDto> patchStaff(@PathVariable Long id,
                                                         @RequestBody StaffInputDto st){
        return ResponseEntity.status(HttpStatus.OK).body(staffServices.patchStaff(id, st));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStaffData(@PathVariable Long id){
        staffServices.deleteStaffData(id);
        return ResponseEntity
                .status(HttpStatus.NO_CONTENT)
                .build();
    }

}
