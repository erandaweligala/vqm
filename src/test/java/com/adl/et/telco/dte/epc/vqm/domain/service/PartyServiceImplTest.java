package com.adl.et.telco.dte.epc.vqm.domain.service;

import com.adl.et.telco.dte.epc.vqm.application.constant.AppConstants;
import com.adl.et.telco.dte.epc.vqm.application.transport.response.RelatedPartyResponseWrapper;
import com.adl.et.telco.dte.epc.vqm.application.transport.response.RelatedPartyWrapper;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.AdapterClientInterface;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ProductSpecCharacteristicDto;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ProductSpecificationDto;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.relatedParty.RelatedParty;
import com.adl.et.telco.dte.epc.vqm.external.impl.MetaDataMGtRepositoryImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyMap;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class PartyServiceImplTest {
    @InjectMocks
    private PartyServiceImpl partyService;

    @Mock
    private RelatedParty relatedParty;
    @Mock
    private AdapterClientInterface adapterClientInterface;

    @Mock(answer = Answers.RETURNS_DEEP_STUBS)
    ProductSpecificationDto productSpecificationDto;

    @Mock(answer = Answers.RETURNS_DEEP_STUBS)
    private ProductSpecCharacteristicDto productSpecCharacteristicDto;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.initMocks(this);
        //List<String> excludingCharTypes = List.of("Provision", "Workflow");
        //ReflectionTestUtils.setField(partyService, "excludingCharTypes", excludingCharTypes);
        //ReflectionTestUtils.setField(partyService, "excludingCharTypes", excludingCharTypes);
    }

    @Test
    void getRelatedPartyMetaData() {
        // Arrange
        String offset = "0";
        String limit = "10";
        String name="name";
        String fields = "name,age";

        Map<String, Object> expectedQueryParams = new HashMap<>();
        expectedQueryParams.put(AppConstants.FIELDS, "getRelatedParty");
        expectedQueryParams.put(AppConstants.OFFSET, offset);
        expectedQueryParams.put(AppConstants.LIMIT, limit);

        List<RelatedParty> expectedRelatedPartyList = new ArrayList<>();
        RelatedParty relatedParty1 = new RelatedParty();
        relatedParty1.setId("1");
        relatedParty1.setType("type");
        relatedParty1.setName("name");
        relatedParty1.setHref("href");
        relatedParty1.setBaseType("base");
        relatedParty1.setGivenName("Test Given Name");
        relatedParty1.setFamilyName("Test Family Name");
        expectedRelatedPartyList.add(relatedParty1);
        //expectedRelatedPartyList.add()
        RelatedPartyWrapper partyWrapper = new RelatedPartyWrapper();
        partyWrapper.setRelatedParty(expectedRelatedPartyList);

        when(adapterClientInterface.getRelatedParty(Mockito.any(), Mockito.any())).thenReturn(partyWrapper);

        // Act
        RelatedPartyResponseWrapper actualRelatedPartyList = partyService.getRelatedPartyMetaData(offset, limit,name);

        // Assert
        verify(adapterClientInterface).getRelatedParty(Mockito.any(), Mockito.any());
        //assertEquals(expectedRelatedPartyList, actualRelatedPartyList);

    }
    @Test
    void testSneakyThrows() throws Exception {
        // Arrange
        String offset = "0";
        String limit = "10";
        String name="name";
        String fields = "name,age";

        Map<String, Object> expectedQueryParams = new HashMap<>();
        expectedQueryParams.put(AppConstants.FIELDS, "getRelatedParty");
        expectedQueryParams.put(AppConstants.OFFSET, offset);
        expectedQueryParams.put(AppConstants.LIMIT, limit);

        List<RelatedParty> expectedRelatedPartyList = new ArrayList<>();
        RelatedParty relatedParty1 = new RelatedParty();
        relatedParty1.setId("1");
        relatedParty1.setType("type");
        relatedParty1.setName("name");
        relatedParty1.setHref("href");
        relatedParty1.setBaseType("base");
        expectedRelatedPartyList.add(relatedParty1);
        //expectedRelatedPartyList.add()
        RelatedPartyWrapper partyWrapper = new RelatedPartyWrapper();
        partyWrapper.setRelatedParty(expectedRelatedPartyList);
        when(adapterClientInterface.getRelatedParty(Mockito.any(), Mockito.any())).thenReturn(partyWrapper);
        partyService.getRelatedPartyMetaData(offset, limit,name);
        Map<String, Object> getQueryParams = new HashMap<>();
        when(getQueryParams.put(AppConstants.FIELDS, "getRelatedParty")).thenThrow(new RuntimeException());
        assertThrows(Exception.class, () -> partyService.getRelatedPartyMetaData(offset, limit,name));
    }
}