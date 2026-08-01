package com.adl.et.telco.dte.epc.vqm.domain.entities.dto.life_cycle_managment;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.mongodb.core.mapping.Document;

import javax.persistence.Id;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@Document(collection = "StatusHistoryProductOffering")
public class StatusHistoryProductOffering {

     @Id
     private String id;
     private String offeringId;
     private LocalDateTime createDate;
     private List<ChangeHistoryDto> changeHistoryList;
}
