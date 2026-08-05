package org.river.oem.service;

import org.river.oem.assembly.LeadDetailAssembly;
import org.river.oem.dto.LeadDTO;
import org.river.oem.entity.Lead;
import org.river.oem.entity.Store;
import org.river.oem.entity.User;
import org.river.oem.repository.LeadDetailRepository;
import org.river.oem.repository.StoreRepository;
import org.river.oem.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class OEMServiceImpl {

    private final LeadDetailRepository leadDetailRepository;

    private final LeadDetailAssembly leadDetailAssembly;

    private final StoreRepository storeRepository;

    private final UserRepository userRepository;

    @Autowired
    public OEMServiceImpl(LeadDetailRepository leadDetailRepository,
                          LeadDetailAssembly leadDetailAssembly,
                          StoreRepository storeRepository,
                          UserRepository userRepository){
        this.leadDetailRepository=leadDetailRepository;
        this.leadDetailAssembly=leadDetailAssembly;
        this.storeRepository=storeRepository;
        this.userRepository=userRepository;
    }

    @Transactional
    public String addLead(LeadDTO leadDTO) {
        try {
            Lead lead = leadDetailAssembly.toEntity(leadDTO);
            User executive = userRepository.findByPhoneNumber(leadDTO.getExecutiveName())
                    .orElseGet(() ->
                            userRepository.findByName(leadDTO.getExecutiveName())
                                    .orElseThrow(() ->
                                            new RuntimeException("Executive not found"))
                    );
            lead.setExecutive(executive);
            leadDetailRepository.save(lead);
            return "Successfully saved";
        }catch (Exception e){
            System.out.println("Failed to save into database with e:: "+ e.getStackTrace());
            return "Failed to save";
        }

    }

    @Transactional
    public String updateLead(Long leadId, LeadDTO leadDTO) {
        try {
//            leadDetailRepository.get
            Lead lead = leadDetailAssembly.toEntity(leadDTO);
            leadDetailRepository.save(lead);
            return "Successfully saved";
        }catch (Exception e){
            System.out.println("Failed to save into database with e:: "+ e.getStackTrace().toString());
            return "Failed to save";
        }
    }

    public List<Store> getStores() {
        return storeRepository.findAll();
    }
}
