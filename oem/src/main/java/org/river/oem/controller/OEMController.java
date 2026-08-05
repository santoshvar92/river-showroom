package org.river.oem.controller;

import org.river.oem.dto.LeadDTO;
import org.river.oem.service.OEMServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/service/v1/oem")
public class OEMController {

    private final OEMServiceImpl oemService;

    @Autowired
    public OEMController(OEMServiceImpl oemService){
        this.oemService=oemService;
    }

    @PostMapping("/leads")
    public ResponseEntity<?> createLead(@RequestBody LeadDTO leadDTO){
        String response = oemService.addLead(leadDTO);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/leads/{id}")
    public ResponseEntity<?> updateLead(@PathVariable Long leadID, @RequestBody LeadDTO leadDTO){
        String response = oemService.updateLead(leadID, leadDTO);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/stores")
    public ResponseEntity<?> getStores(){

        return ResponseEntity.ok( oemService.getStores() );
    }
}
