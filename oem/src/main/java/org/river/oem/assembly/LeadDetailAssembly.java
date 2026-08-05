package org.river.oem.assembly;

import org.river.oem.dto.LeadDTO;
import org.river.oem.entity.Lead;
import org.springframework.stereotype.Component;

@Component
public class LeadDetailAssembly {

    public Lead toEntity(LeadDTO leadDTO){
        Lead leadEntity=new Lead();

        leadEntity.setBookingStatus(leadDTO.getBookingStatus());
        leadEntity.setCustomerName(leadDTO.getCustomerName());
        leadEntity.setCurDate(leadDTO.getCurDate());
        leadEntity.setCustomerEmailId(leadDTO.getCustomerEmailId());
        leadEntity.setInvoice(leadDTO.getInvoice());
        leadEntity.setSource(leadDTO.getSource());
        leadEntity.setCustomerStatus(leadDTO.getCustomerStatus());
        leadEntity.setCustomerPhoneNumber(leadDTO.getCustomerPhoneNumber());
        leadEntity.setTestDriveStatus(leadDTO.getTestDriveStatus());

        return leadEntity;
    }

    public LeadDTO toDTO(Lead leadDTO){
        LeadDTO leadEntity=new LeadDTO();

        leadEntity.setBookingStatus(leadDTO.getBookingStatus());
        leadEntity.setCustomerName(leadDTO.getCustomerName());
        leadEntity.setCurDate(leadDTO.getCurDate());
        leadEntity.setCustomerEmailId(leadDTO.getCustomerEmailId());
        leadEntity.setInvoice(leadDTO.getInvoice());
        leadEntity.setSource(leadDTO.getSource());
        leadEntity.setCustomerStatus(leadDTO.getCustomerStatus());
        leadEntity.setCustomerPhoneNumber(leadDTO.getCustomerPhoneNumber());
        leadEntity.setTestDriveStatus(leadDTO.getTestDriveStatus());

        return leadEntity;
    }

}
