package com.nt.document;

import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection="TOURIST1")
public class Tourist {  
    @Id
    private Integer touristid;  
    private String touristName;
    private String nativePlace;
    private Float packageCost;
    private String passportNo;
    private Long contactNo;
    private Boolean isVaccinated;
    private Integer visaDuration;
    private LocalDateTime visaExpiryTime;
}      
  
