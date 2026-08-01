package com.adl.et.telco.dte.epc.vqm.domain.entities.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.springframework.data.mongodb.core.mapping.Document;

import javax.persistence.Id;
import java.util.List;

@Getter
@Setter
@ToString
@Document(collection = "plaLocation")
public class PricePlanTemplateLocation {
    @Id
    private Long locationId;
    private String templateId;
    private List<Locations> location;
}
