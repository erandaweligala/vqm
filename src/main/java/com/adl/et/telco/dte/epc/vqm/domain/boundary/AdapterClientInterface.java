package com.adl.et.telco.dte.epc.vqm.domain.boundary;

import com.adl.et.telco.dte.epc.vqm.application.transport.response.RelatedPartyWrapper;
import com.adl.et.telco.dte.epc.vqm.application.transport.response.ServiceSpecificationWrapper;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.*;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.getproducttemplates.ProductSpecificationTemplatesWrapper;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productoffering.ProductOfferingInfo;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productofferingprice.PricePlanInfoPlanNameWrapper;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.resourcecandidate.ResourceCandidateByIdWrapper;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.resourcecandidate.ResourceCandidateDTOWrapper;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.resourcecategory.ResourceCategoryByIdWrapper;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.resourcecategory.ResourceCategoryInfoWrapper;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.service_candidate.ServiceCandidateByIdDTO;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.service_candidate.ServiceCandidateDTOWrapper;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.servicecategory.ServiceCategoryByIdWrapper;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.servicecategory.ServiceCategoryInfoWrapper;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.servicespecification.ServiceSpecification;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.work_flow_management.Process;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.work_flow_management.ProcessListWrapper;
import com.adl.et.telco.dte.epc.vqm.domain.meta_data.WorkFlowEntityWrapper;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public interface AdapterClientInterface {
    List<Category> getCategory(final Map<String, Object> pathParams, final Map<String, Object> queryParams, String tenantId);

    CategoryInfoWrapper getCategoryInfo(final Map<String, Object> pathParams, final Map<String, Object> queryParams);

    List<ProductTemplatesDto> getProductTemplates(final Map<String, Object> pathParams, final Map<String, Object> queryParams, String tenantId);

    ProductOfferingPriceWrapper getProductOfferingPrice(final Map<String, Object> pathParams, final Map<String, Object> queryParams);

    List<ServiceCandidate> getServiceCandidate(final HashMap<String, Object> pathParams, Map<String, Object> queryParams, String tenantId);

    List<ResourceCandidate> getResourceCandidate(final HashMap<String, Object> pathParams, Map<String, Object> queryParams, String tenantId);

    ProductSpecificationDto getProductSpecification(final Map<String, Object> pathParams, final Map<String, Object> queryParams, String tenantId);

    List<ProductOfferingList> getProductOfferingList(final Map<String, Object> pathParams, final Map<String, Object> queryParams);

    List<AttachOfferingList> getAttachOfferingListDto(final Map<String, Object> pathParams, final Map<String, Object> queryParams);

    CatalogInfoDtoWrapper getCatalogInfoDto(final Map<String, Object> pathParams, final Map<String, Object> queryParams);

    List<Place> getPlace(final Map<String, Object> pathParams, final Map<String, Object> queryParams, String tenantId);

    List<Channel> getChannel(final Map<String, Object> pathParams, final Map<String, Object> queryParams, String tenantId);

    List<MarketSegment> getMarketSegment(final Map<String, Object> pathParams, final Map<String, Object> queryParams, String tenantId);

    ProductOfferingDtoWrapper getProductOfferingsDto(Map<String, Object> pathParams, Map<String, Object> queryParams);

    PriceLogicAlgorithm getPLAById(final Map<String, Object> pathParams, final Map<String, Object> queryParams);

    ProductOfferingInfo getProductOfferingById(Map<String, Object> pathParams);

    PricePlanInfoPlanNameWrapper searchPricePlan(final Map<String, Object> pathParams, final Map<String, Object> queryParams);

    ProductOfferingPriceInfo getProductOfferingPriceById(Map<String, Object> pathParams, Map<String, Object> queryParams);

    List<ServiceSpecification> getServiceSpecification(final Map<String, Object> pathParams, final Map<String, Object> queryParams);

    ServiceSpecificationWrapper getServiceSpecifications(final Map<String, Object> pathParams, final Map<String, Object> queryParams);

    RelatedPartyWrapper getRelatedParty(final Map<String, Object> pathParams, final Map<String, Object> queryParams);

    com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productspec.ProductSpecification getProductSpecificationTemplateById(Map<String, Object> pathParams);

    ProductSpecificationTemplatesWrapper getProductTemplatesSpec(String fields, String isBundle, String templateName, String id,String offset,String limit);

    Object getValueTypes(final Map<String, Object> pathParams, final Map<String, Object> queryParams);

    Process getProcessById(final Map<String, Object> pathParams, final Map<String, Object> queryParams);

    ProcessListWrapper getAllProcess(final Map<String, Object> pathParams, final Map<String, Object> queryParams);

    ServiceCandidateDTOWrapper getServiceCandidatesList(final Map<String, Object> pathParams, final Map<String, Object> queryParams);

    WorkFlowEntityWrapper getFedWorkFlows(String id, String name, String offset, String limit);

    ServiceCandidateByIdDTO getServiceCandidateById(final Map<String, Object> pathParams, final Map<String, Object> queryParams);

    ResourceSpecificationWrapper getResourceSpecification(Map<String, Object> pathParams, Map<String, Object> queryParams);

    ResourceSpecificationByIdWrapper getResourceSpecificationById(Map<String, Object> pathParams, Map<String, Object> queryParams);

    ResourceCandidateInfoWrapper getResourceCandidateInfo(Map<String, Object> pathParams, Map<String, Object> queryParams);

    ResourceCandidateByIdWrapper getResourceCandidateById(Map<String, Object> pathParams, Map<String, Object> queryParams);

    ResourceCandidateDTOWrapper getResourceCandidatesList(final Map<String, Object> pathParams, final Map<String, Object> queryParams);

    ResourceCategoryInfoWrapper getResourceCategoryInfo(Map<String, Object> pathParams, Map<String, Object> queryParams);

    ResourceCategoryByIdWrapper getResourceCategoryById(Map<String, Object> pathParams, Map<String, Object> queryParams);

    ServiceCategoryByIdWrapper getServiceCategoryById(Map<String, Object> pathParams, Map<String, Object> queryParams);

    ServiceCategoryInfoWrapper getServiceCategoryInfo(Map<String, Object> pathParams, Map<String, Object> queryParams);
}