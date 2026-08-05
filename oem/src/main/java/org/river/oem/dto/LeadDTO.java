package org.river.oem.dto;

import lombok.Data;

import java.util.Date;

@Data
public class LeadDTO {

    private String executiveName;

    private String source;

    private Date curDate;

    private String customerName;

    private String customerPhoneNumber;

    private String customerEmailId;

    private String testDriveStatus;

    private String customerStatus;

    private String bookingStatus;

    private String invoice;
}
