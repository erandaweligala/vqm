package com.adl.et.telco.dte.epc.vqm.domain.service;

import com.adl.et.telco.dte.epc.vqm.domain.boundary.AdapterClientInterface;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.getproducttemplates.GetProductSpecificationTemplatesResponse;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.getproducttemplates.ProductSpecification;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.getproducttemplates.ProductSpecificationTemplatesWrapper;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.getproducttemplates.ProductSpecificationTmf;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

class ProductSpecificationTemplatesServiceImplTest {

    @Mock
    private AdapterClientInterface adapterClientInterface;

    @InjectMocks
    private ProductSpecificationTemplatesServiceImpl productSpecificationTemplatesService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.initMocks(this);
    }

    @Test
    void testGetProductTemplates() {
        // Mocking
        when(adapterClientInterface.getProductTemplatesSpec(any(), any(), any(), any(), any(), any()))
                .thenReturn(createMockProductSpecificationTemplatesWrapper());

        // Test
        GetProductSpecificationTemplatesResponse result = productSpecificationTemplatesService.getProductTemplates(
                "fields", "isBundle", "templateName", "id", "offset", "limit");

        // Assertions
        assertEquals("2", result.getCount());
        assertEquals(2, result.getProductSpecification().size());
        // Add more assertions as needed
    }

    private ProductSpecificationTemplatesWrapper createMockProductSpecificationTemplatesWrapper() {
        List<ProductSpecificationTmf> specifications = Arrays.asList(
                createMockProductSpecificationTmf("1", "Template1"),
                createMockProductSpecificationTmf("2", "Template2")
        );

        ProductSpecificationTemplatesWrapper wrapper = new ProductSpecificationTemplatesWrapper();
        wrapper.setProductSpecification(specifications);
        wrapper.setCount(String.valueOf(2));
        return wrapper;
    }

    private ProductSpecificationTmf createMockProductSpecificationTmf(String id, String name) {
        ProductSpecificationTmf specification = new ProductSpecificationTmf();
        specification.setId(id);
        specification.setName(name);
        // Add more properties as needed
        return specification;
    }

    @Test
    void testGetProductSpecs() {
        // Test data
        List<ProductSpecificationTmf> specifications = Arrays.asList(
                createMockProductSpecificationTmf("1", "Template1"),
                createMockProductSpecificationTmf("2", "Template2")
        );

        // Test
        GetProductSpecificationTemplatesResponse response = new GetProductSpecificationTemplatesResponse();
        List<ProductSpecification> result = productSpecificationTemplatesService.getProductSpecs(specifications, response);

        // Assertions
        assertEquals(2, result.size());
        assertEquals("Template1", result.get(0).getName());
        assertEquals("Template2", result.get(1).getName());
        // Add more assertions as needed
    }


    // Add more test cases for other methods and edge cases
}
