package com.adl.et.telco.dte.epc.vqm.application.controller;

import com.adl.et.telco.dte.epc.vqm.application.constant.AppConstants;
import com.adl.et.telco.dte.epc.vqm.application.transport.response.CandidateMetaDataWrapper;
import com.adl.et.telco.dte.epc.vqm.application.transport.response.MainCanvasMetaDataWrapper;
import com.adl.et.telco.dte.epc.vqm.application.transport.response.OfferAvailabilityWrapper;
import com.adl.et.telco.dte.epc.vqm.application.transport.response.SuccessMessage;
import com.adl.et.telco.dte.epc.vqm.application.utils.ResponseUtils;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.MetaDataService;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.CandidateMetaData;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.MainCanvasMetaData;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.OfferAvailability;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import javax.servlet.http.HttpServletRequest;
import java.util.Collections;

import static junit.framework.TestCase.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class MetaDataControllerTest {
    @InjectMocks
    private MetaDataController controller;

    @Mock
    private MetaDataService service;

    @Mock
    private ResponseUtils responseUtils;

    @Mock
    private HttpServletRequest request;

    @Mock
    private ObjectMapper objectMapper;


    @Test
    void getMainCanvasMetaDataTest() {
        String offset = "0";
        String limit = "10";
        String tenantId = "testTenantId";

        MainCanvasMetaData mainCanvasMetaData = new MainCanvasMetaData();
        MainCanvasMetaDataWrapper mainCanvasMetaDataWrapper = new MainCanvasMetaDataWrapper();
        mainCanvasMetaDataWrapper.setMainCanvasMetaData(mainCanvasMetaData);

        when(request.getHeader(AppConstants.TENANT_ID)).thenReturn(tenantId);
        when(service.getMainCanvasMetaData(offset, limit, tenantId)).thenReturn(mainCanvasMetaData);
        when(responseUtils.wrapSuccess(any(), any())).thenReturn(new ResponseEntity<>(HttpStatus.OK));

        controller.getMainCanvasMetaData(offset, limit, request);

        verify(responseUtils).wrapSuccess(mainCanvasMetaDataWrapper, HttpStatus.OK);
    }

    @Test
    void getCandidateMetaDataTest(){
        String offset = "0";
        String limit = "10";
        String serviceSpecificationId = "testServiceSpecificationId";
        String resourceSpecificationId = "testResourceSpecificationId";
        String tenantId = "testTenantId";

        CandidateMetaDataWrapper candidateMetaDataWrapper = new CandidateMetaDataWrapper();
        CandidateMetaData candidateMetaData = new CandidateMetaData();
        candidateMetaData.setServiceCandidateList(Collections.emptyList());
        candidateMetaData.setResourceCandidateList(Collections.emptyList());
        candidateMetaDataWrapper.setCandidateMetaData(candidateMetaData);

        when(request.getHeader(AppConstants.TENANT_ID)).thenReturn(tenantId);
        when(service.getCandidateMetaData(offset, limit, serviceSpecificationId, resourceSpecificationId, tenantId)).thenReturn(candidateMetaData);
        when(responseUtils.wrapSuccess(any(), any())).thenReturn(new ResponseEntity<>(HttpStatus.OK));

        controller.getCandidateMetaData(offset, limit, serviceSpecificationId, resourceSpecificationId, request);

        verify(responseUtils).wrapSuccess(candidateMetaDataWrapper, HttpStatus.OK);
    }



    @Test
    void getOfferAvailabilityTest() {
        String offset = "0";
        String limit = "10";
        String tenantId = "testTenantId";

        OfferAvailabilityWrapper offerAvailabilityWrapper = new OfferAvailabilityWrapper();
        OfferAvailability offerAvailability = new OfferAvailability();
        offerAvailabilityWrapper.setOfferAvailability(offerAvailability);

        when(request.getHeader(AppConstants.TENANT_ID)).thenReturn(tenantId);
        when(service.getOfferAvailability(tenantId, offset, limit)).thenReturn(offerAvailability);
        when(responseUtils.wrapSuccess(any(), any()))
                .thenReturn(new ResponseEntity<>(HttpStatus.OK));


        ResponseEntity<SuccessMessage<OfferAvailabilityWrapper>> response =
                controller.getOfferAvailability(offset, limit, request);

        verify(responseUtils).wrapSuccess(offerAvailabilityWrapper, HttpStatus.OK);
        assertEquals(HttpStatus.OK, response.getStatusCode());
    }




//        @Test
//        void getSimpleProductOfferingsMetaDataWithGivenOffsetAndLimit() {
//
//            String offset = "0";
//            String limit = "10";
//            String tenantId = "testTenantId";
//
//
//            SimpleProductOfferings simpleProductOfferings = new SimpleProductOfferings();
//            SimpleProductOfferingsMetaDataWrapper simpleProductOfferingsMetaDataWrapper = new SimpleProductOfferingsMetaDataWrapper();
//            simpleProductOfferingsMetaDataWrapper.setSimpleProductOfferings(simpleProductOfferings);
//
//            when(request.getHeader(AppConstants.TENANT_ID)).thenReturn(tenantId);
//            when(service.getSimpleProductOfferingsMetaData(offset, limit)).thenReturn(simpleProductOfferings);
//            when(responseUtils.wrapSuccess(any(), any())).thenReturn(new ResponseEntity<>(HttpStatus.OK));
//
//            controller.getSimpleProductOfferingsMetaData(offset, limit, request);
//
//            verify(responseUtils).wrapSuccess(simpleProductOfferingsMetaDataWrapper, HttpStatus.OK);
//        }



}