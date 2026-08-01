package com.adl.et.telco.dte.epc.vqm.application.controller;

import com.adl.et.telco.dte.epc.vqm.application.constant.AppConstants;
import com.adl.et.telco.dte.epc.vqm.application.transport.response.SuccessMessage;
import com.adl.et.telco.dte.epc.vqm.application.utils.ResponseUtils;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.ProductSpecificationService;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ProductSpecification;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.Spy;
import org.mockito.junit.MockitoJUnitRunner;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.mock.web.MockHttpServletRequest;

import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.*;

@RunWith(MockitoJUnitRunner.class)
class ProductSpecificationControllerTest {
    @InjectMocks
    @Spy
    private ProductSpecificationController productController;

    @Mock
    private ProductSpecificationService productService;

    @Mock
    private ResponseUtils responseUtils;

    @Mock
    private MockHttpServletRequest request;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.initMocks(this);
    }

    @Test
    void getProductSpecificationByIdTest() {
        String id = "123";
        String tenantId = "456";
        ProductSpecification productSpecification = new ProductSpecification();
        SuccessMessage<ProductSpecification> successMessage = SuccessMessage.<ProductSpecification>builder()
                .code(HttpStatus.OK.toString())
                .message("Success")
                .data(productSpecification)
                .build();
        when(request.getHeader(AppConstants.TENANT_ID)).thenReturn(tenantId);
        when(productService.getProductSpecificationById(id, tenantId)).thenReturn(productSpecification);
        when(responseUtils.wrapSuccess(productSpecification, HttpStatus.OK)).thenReturn(new ResponseEntity<>(successMessage, HttpStatus.OK));

        ResponseEntity<SuccessMessage<ProductSpecification>> response = productController.getProductSpecificationById(id, request);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(successMessage, response.getBody());
        verify(request, times(1)).getHeader(AppConstants.TENANT_ID);
        verify(productService, times(1)).getProductSpecificationById(id, tenantId);
        verify(responseUtils, times(1)).wrapSuccess(productSpecification, HttpStatus.OK);
    }
}