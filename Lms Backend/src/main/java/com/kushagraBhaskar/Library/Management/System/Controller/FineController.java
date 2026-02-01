package com.kushagraBhaskar.Library.Management.System.Controller;

import com.kushagraBhaskar.Library.Management.System.Dtos.FineDto.FineInputDto;
import com.kushagraBhaskar.Library.Management.System.Dtos.FineDto.FineOutputDto;
import com.kushagraBhaskar.Library.Management.System.Services.FineServices;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/fine")
@AllArgsConstructor
public class FineController {
    final FineServices fineServices;

    @GetMapping
    public ResponseEntity<List<FineOutputDto>> getAllFines(){
        return ResponseEntity
                .ok(fineServices.getAllFines());
    }

    @GetMapping("/{id}")
    public ResponseEntity<FineOutputDto> getFineById(@PathVariable Long id){
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(fineServices.getFineById(id));
    }

    @PostMapping
    public ResponseEntity<FineOutputDto> createNewFine(@RequestBody FineInputDto fn){
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(fineServices.createNewFine(fn));
    }

    @PatchMapping("/update-fine/{id}")
    public ResponseEntity<FineOutputDto> patchFine(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(fineServices.patchFine(id));
    }

    @PatchMapping("/pay-fine/{id}")
    public ResponseEntity<FineOutputDto> payFine(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(fineServices.payFine(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFineData(@PathVariable Long id){
        fineServices.deleteFineData(id);
        return ResponseEntity
                .status(HttpStatus.NO_CONTENT)
                .build();
    }
}
