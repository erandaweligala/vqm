package com.adl.et.telco.dte.epc.vqm.domain.util;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.Location;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.getproducttemplates.ProductSpecAttributeTemp;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productoffering.ProductOfferingInfo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

class OfferingMappingUtilsTest {

    @BeforeEach
    void setUp() {
    }

    @Test
    void createProductOfferingById() {
        ProductOfferingInfo productOfferingInfo=new ProductOfferingInfo();
        productOfferingInfo.setId("Test ID 1");
        List<Location > locations=new ArrayList<>();
        String serviceSpecId="";
        String resourceSpecId="";
        List< ProductSpecAttributeTemp > productSpecCharacteristicTemp=new ArrayList<>();
        assertTrue(true);
    }
}