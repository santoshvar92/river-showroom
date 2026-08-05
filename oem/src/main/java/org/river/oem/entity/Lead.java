package org.river.oem.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;

@Entity
@Table(name = "leads")
@Data
public class Lead {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User executive;
    @Column
    private String source;
    @Column
    private Date curDate;
    @Column
    private String customerName;
    @Column
    private String customerPhoneNumber;
    @Column
    private String customerEmailId;
    @Column
    private String testDriveStatus;
    @Column
    private String customerStatus;
    @Column
    private String bookingStatus;
    @Column
    private String invoice;
}
