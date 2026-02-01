package com.kushagraBhaskar.Library.Management.System.Services;


import com.kushagraBhaskar.Library.Management.System.Dtos.StaffDto.StaffInputDto;
import com.kushagraBhaskar.Library.Management.System.Dtos.StaffDto.StaffOutputDto;
import com.kushagraBhaskar.Library.Management.System.Entitiy.Staff;
import com.kushagraBhaskar.Library.Management.System.Repository.StaffRepository;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class StaffServices {
    private final StaffRepository staffRepository;
    private final ModelMapper modelMapper;

    public List<StaffOutputDto> getAllStaffs(){
        List<Staff> staffs = staffRepository.findAll();
        return staffs
                .stream()
                .map(emp -> modelMapper.map(emp,StaffOutputDto.class))
                .toList();
    }

    public StaffOutputDto getStaffById(Long id){
        Staff staff = staffRepository.
                findById(id).orElseThrow(()->new RuntimeException("No Staff with such id exists"));
        return modelMapper.map(staff,StaffOutputDto.class);
    }

    public StaffOutputDto createNewStaff(StaffInputDto st) {
        Staff staff = modelMapper.map(st, Staff.class);
        Staff newStaff = staffRepository.save(staff);
        return modelMapper.map(newStaff, StaffOutputDto.class);
    }

    public void deleteStaffData(Long id) {
        staffRepository
                .delete(staffRepository
                        .findById(id)
                        .orElseThrow(()->new IllegalArgumentException("no Staff with such data present")));
        return;
    }

    public StaffOutputDto putStaff(Long id, StaffInputDto st) {
        Staff staff = staffRepository
                .findById(id)
                .orElseThrow(()-> new RuntimeException("No Staff with the entered id!"));
        staff.setStaffFirstName(st.getStaffFirstName());
        staff.setStaffLastName(st.getStaffLastName());
        staff.setStaffEmail(st.getStaffEmail());
        Staff saved = staffRepository.save(staff);
        return modelMapper.map(saved, StaffOutputDto.class);
    }

    public StaffOutputDto patchStaff(Long id, StaffInputDto st) {
        Staff staff = staffRepository
                .findById(id)
                .orElseThrow(()->new RuntimeException("No Staff with such id!"));

        if(st.getStaffFirstName()!=null){
            staff.setStaffFirstName(st.getStaffFirstName());
        }
        if(st.getStaffLastName()!=null){
            staff.setStaffLastName(st.getStaffLastName());
        }
        if(st.getStaffEmail()!=null){
            staff.setStaffEmail(st.getStaffEmail());
        }
        Staff saved = staffRepository.save(staff);
        return modelMapper.map(staff, StaffOutputDto.class);
    }
}
