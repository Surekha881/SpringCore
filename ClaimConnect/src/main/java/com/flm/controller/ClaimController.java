package com.flm.controller;

import com.flm.dto.ClaimDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/claim")
public class ClaimController {

    @GetMapping("/get/{id}")
    public ResponseEntity<ClaimDTO> getDetails(@RequestBody CLaim claim){
        System.out.println("data is edited on time");
        System.out.println("it is edited in the main method only");
    }

    @PutMapping("/get/{id}")
    public ResponseEntity<ClaimDTO> getDetials(@RequestBody Claim claim){
        System.out.println(" The data I have given is working fine now");
        System.out.println("all the data is merged and I am getting success and there is no merge conflicts as well");
    }
    


}
