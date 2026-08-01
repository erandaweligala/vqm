package com.adl.et.telco.dte.epc.vqm.domain.service;

import com.adl.et.telco.dte.epc.vqm.domain.boundary.AdapterClientInterface;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.ProductSpecificationTemplatesService;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.getproducttemplates.GetProductSpecificationTemplatesResponse;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.getproducttemplates.ProductSpecification;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.getproducttemplates.ProductSpecificationTemplatesWrapper;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.getproducttemplates.ProductSpecificationTmf;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Service
public class ProductSpecificationTemplatesServiceImpl implements ProductSpecificationTemplatesService {
    @Value("${fields.getProductSpecFields}")
    String getProductSpecFields;
    private final AdapterClientInterface adapterClientInterface;

    public static final Logger LOGGER = LogManager.getLogger(ProductSpecificationTemplatesServiceImpl.class);

    public ProductSpecificationTemplatesServiceImpl(AdapterClientInterface adapterClientInterface) {
        this.adapterClientInterface = adapterClientInterface;
    }

    @Override
    public GetProductSpecificationTemplatesResponse getProductTemplates(String fields, String isBundle, String templateName, String id,String offset,String limit) {
        if (Objects.nonNull(templateName)){
            templateName = URLDecoder.decode(templateName, StandardCharsets.UTF_8);
        }
        ProductSpecificationTemplatesWrapper productSpecificationTemplatesWrapper   = adapterClientInterface.getProductTemplatesSpec(fields,  isBundle,  templateName,id,offset,limit);

        GetProductSpecificationTemplatesResponse response = new GetProductSpecificationTemplatesResponse();
        if (Objects.isNull(productSpecificationTemplatesWrapper)) {
            LOGGER.warn("No product specification templates returned by the adapter | id={} | templateName={}", id, templateName);
            response.setProductSpecification(new ArrayList<>());
            return response;
        }
        response.setProductSpecification(getProductSpecs(productSpecificationTemplatesWrapper.getProductSpecification(), response));
        response.setCount(productSpecificationTemplatesWrapper.getCount());
        return response;
    }

    List<ProductSpecification> getProductSpecs(List<ProductSpecificationTmf> productTemplatesResponse, GetProductSpecificationTemplatesResponse response) {
        List<ProductSpecification> productTemplates = new ArrayList<>();
        if (Objects.nonNull(productTemplatesResponse)) {
            productTemplatesResponse.forEach(specification -> {
                ProductSpecification specification1 = new ProductSpecification();
                specification1.setType(specification.getType());
                specification1.setBaseType(specification.getBaseType());
                specification1.setSchemaLocation(specification.getSchemaLocation());
                specification1.setId(specification.getId());
                specification1.setName(specification.getName());
                specification1.setHref(specification.getHref());
                specification1.setDescription(specification.getDescription());
                specification1.setLifecycleStatus(specification.getLifecycleStatus());
                productTemplates.add(specification1);
            });
        }
        response.setProductSpecification(productTemplates);
        return productTemplates;
    }
}
