package com.adl.et.telco.dte.epc.vqm.domain.service;

import com.adl.et.telco.dte.epc.vqm.application.transport.response.RelatedPartyWrapper;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.AdapterClientInterface;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.AsyncAdaptorInterface;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.ExportProductOfferingService;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ResourceCandidate;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.ServiceCandidate;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.*;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productoffering.ProductOfferingPrice;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productoffering.ProductSpecification;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.productoffering.*;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.relatedParty.RelatedParty;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.servicespecification.ServiceSpecification;
import com.adl.et.telco.dte.epc.vqm.domain.service.utils.AsyncResults;
import com.adl.et.telco.dte.epc.vqm.external.impl.ResourceCandidateRepositoryImpl;
import com.adl.et.telco.dte.plugin.logging.services.LoggingUtils;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.logging.log4j.util.Strings;
import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

import static com.adl.et.telco.dte.epc.vqm.application.constant.AppConstants.*;

@Service
public class ExportProductOfferingServiceImpl implements ExportProductOfferingService {

    private Logger logger = LoggingUtils.getLogger(ExportProductOfferingServiceImpl.class);

    private final AdapterClientInterface adapterClientInterface;

    private final ObjectMapper objectMapper;

    private final AsyncAdaptorInterface asyncAdaptorInterface;

    private final ResourceCandidateRepositoryImpl resourceCandidateRepositoryInterface;

    @Value("${file.upload.directory}")
    private String uploadDirectory;

    @Value("${file.upload.timeout}")
    private Long exportTimeout;

    public ExportProductOfferingServiceImpl(AdapterClientInterface adapterClientInterface, ObjectMapper objectMapper, AsyncAdaptorInterface asyncAdaptorInterface, ResourceCandidateRepositoryImpl resourceCandidateRepositoryInterface) {
        this.adapterClientInterface = adapterClientInterface;
        this.objectMapper = objectMapper;
        this.asyncAdaptorInterface = asyncAdaptorInterface;
        this.resourceCandidateRepositoryInterface = resourceCandidateRepositoryInterface;
    }

    @Override
    public byte[] exportProductOffering(String offeringId, String name) {
        logger.info("Method execution started in exportProductOffering | offeringId={}", offeringId);
        // call get product offering API
        HashMap<String, Object> pathParam = new HashMap<>();
        pathParam.put(ID, offeringId);
        ProductOfferingInfo productOfferingById = adapterClientInterface.getProductOfferingById(pathParam);
        // attachment filtering
        filterAttachmentByName(name, productOfferingById);
        // call asynchronously
        logger.info("AsyncExecution started | exportTimeout={}", exportTimeout);
        CompletableFuture<Object>[] completableFutures = asyncAdaptorInterface.supplyAll(
                exportTimeout,
                () -> callCategory(productOfferingById),
                () -> callValueType(productOfferingById),
                () -> callResourceCandidate(productOfferingById),
                () -> callServiceCandidate(productOfferingById),
                () -> callProductOfferingPrice(productOfferingById),
                () -> getProductSpecification(productOfferingById.getProductSpecification())
        );
        logger.info("AsyncExecution completed");
        // convert completableFutures to productOfferingPriceInfo
        List<ProductOfferingPriceInfo> productOfferingPrice = AsyncResults.resultOf(completableFutures[4]);

        // call algorithm
        List<String> algorithmIds = getAlgorithmIds(productOfferingPrice);
        List<ProductOfferingPrice> algorithms = getAlgorithms(algorithmIds);

        // convert completableFutures to ProductSpecificationDto
        ProductSpecificationDto specification = AsyncResults.resultOf(completableFutures[5]);

        // call service specification
        List<String> serviceSpecificationIds = getServiceSpecificationId(Objects.nonNull(specification) ? specification.getServiceSpecification() : null);
        List<ServiceSpecification> serviceSpecification = getServiceSpecification(serviceSpecificationIds);

        // call relatedParty
        List<String> relatedPartyIds = getRelatedPartyIds(Objects.nonNull(specification) ? specification.getRelatedParty() : null);
        List<RelatedParty> relatedParty = getRelatedParty(relatedPartyIds);

        // create export data model object
        ProductOfferingExportDataModel exportDataModel = new ProductOfferingExportDataModel();
        exportDataModel.setProductOffering(productOfferingById);
        exportDataModel.setCategory(AsyncResults.resultOf(completableFutures[0]));
        exportDataModel.setValueType(AsyncResults.resultOf(completableFutures[1]));
        exportDataModel.setResourceCandidate(AsyncResults.resultOf(completableFutures[2]));
        exportDataModel.setServiceCandidate(AsyncResults.resultOf(completableFutures[3]));

        exportDataModel.setProductOfferingPrice(productOfferingPrice);
        exportDataModel.setPLATemplate(algorithms);
        exportDataModel.setProductTemplate(specification);
        exportDataModel.setServiceSpecification(serviceSpecification);
        exportDataModel.setRelatedParty(relatedParty);

        logger.info("Method execution completed in exportProductOffering | offeringId={}", offeringId);
        try {
            return objectMapper.writeValueAsBytes(exportDataModel);
        } catch (JsonProcessingException ex) {
            // the serialized model is the response itself, so this cannot be recovered from — fail loudly
            // with the offering that could not be written rather than letting an unlabelled checked
            // exception escape an undeclaring signature
            throw new IllegalStateException("Unable to serialize product offering export | offeringId=" + offeringId, ex);
        }
    }

    private void filterAttachmentByName(String name, ProductOfferingInfo productOfferingById) {
        logger.info("filterAttachmentByName method started | filterByName={}", name);
        if (Objects.nonNull(name) &&
                Objects.nonNull(productOfferingById) &&
                Objects.nonNull(productOfferingById.getAttachment())) {
            List<String> extractedNameForFilter = Arrays.asList(name.split(DELIMITER));
            List<Attachment> attachments = productOfferingById.getAttachment();
            List<Attachment> filteredAttachment = new ArrayList<>();
            for (Attachment attachment : attachments) {
                if (Objects.nonNull(attachment) && extractedNameForFilter.contains(attachment.getName())) {
                    filteredAttachment.add(attachment);
                }
            }
            productOfferingById.setAttachment(filteredAttachment);
        }
        logger.info("filterAttachmentByName method completed | filterByName={}", name);
    }

    private List<ProductOfferingPriceInfo> callProductOfferingPrice(ProductOfferingInfo productOfferingById) {
        List<String> offeringPriceIds = getProductOfferingPrices(productOfferingById.getProductOfferingPrice());
        return getProductOfferingPrice(offeringPriceIds);
    }

    private List<ServiceCandidate> callServiceCandidate(ProductOfferingInfo productOfferingById) {
        ServiceCandidate serviceCandidate = productOfferingById.getServiceCandidate();
        return getServiceCandidate(Objects.nonNull(serviceCandidate) ? serviceCandidate.getId() : null);
    }

    private List<ResourceCandidate> callResourceCandidate(ProductOfferingInfo productOfferingById) {
        ResourceCandidate resourceCandidate = productOfferingById.getResourceCandidate();
        if (Objects.nonNull(resourceCandidate)) {
            return resourceCandidateRepositoryInterface.getResourceCandidate(resourceCandidate.getId());
        }
        return Collections.emptyList();
    }

    private Object callValueType(ProductOfferingInfo productOfferingById) {
        List<String> valueTypes = getValueTypes(productOfferingById.getProdSpecCharValueUse());
        return getValueType(valueTypes);
    }

    private List<Category> callCategory(ProductOfferingInfo productOfferingById) {
        List<String> categoryIds = getCategoryIds(productOfferingById.getCategory());
        return getCategory(categoryIds);
    }

    private List<ServiceCandidate> getServiceCandidate(String id) {
        if (Objects.nonNull(id)) {
            return adapterClientInterface.getServiceCandidate(
                    new HashMap<>(),
                    Collections.singletonMap(ID, id),
                    null
            );
        }
        return Collections.emptyList();
    }

    private List<RelatedParty> getRelatedParty(List<String> relatedPartyIds) {
        if (!relatedPartyIds.isEmpty()) {
            String ids = String.join(DELIMITER, relatedPartyIds);
            RelatedPartyWrapper relatedPartyWrapper = adapterClientInterface.getRelatedParty(
                    Collections.emptyMap(),
                    Collections.singletonMap(ID, ids)
            );
            return Objects.nonNull(relatedPartyWrapper) && Objects.nonNull(relatedPartyWrapper.getRelatedParty())
                    ? relatedPartyWrapper.getRelatedParty()
                    : Collections.emptyList();
        }
        return Collections.emptyList();
    }

    private List<String> getRelatedPartyIds(List<RelatedParty> relatedParties) {
        if (Objects.nonNull(relatedParties)) {
            return relatedParties.stream()
                    .map(RelatedParty::getId)
                    .filter(Objects::nonNull)
                    .collect(Collectors.toList());
        }
        return Collections.emptyList();
    }

    private List<ServiceSpecification> getServiceSpecification(List<String> serviceSpecification) {
        String ids = String.join(DELIMITER, serviceSpecification);
        return adapterClientInterface.getServiceSpecification(
                Collections.emptyMap(),
                Collections.singletonMap(ID, ids)
        );
    }

    private List<String> getServiceSpecificationId(List<ServiceSpecification> serviceSpecifications) {
        if (Objects.nonNull(serviceSpecifications)) {
            return serviceSpecifications.stream()
                    .map(ServiceSpecification::getId)
                    .filter(Objects::nonNull)
                    .collect(Collectors.toList());
        }
        return Collections.emptyList();
    }

    private ProductSpecificationDto getProductSpecification(ProductSpecification productSpecification) {
        if (Objects.nonNull(productSpecification)) {
            String id = productSpecification.getId();
            return adapterClientInterface.getProductSpecification(
                    Collections.singletonMap(ID, id),
                    Collections.emptyMap(),
                    null
            );
        }
        return new ProductSpecificationDto();
    }

    private List<ProductOfferingPrice> getAlgorithms(List<String> algorithmIds) {
        String ids = String.join(DELIMITER, algorithmIds);
        if (!Strings.isEmpty(ids)) {
            HashMap<String, Object> queryParam = new HashMap<>();
            queryParam.put(ID, ids);
            ProductOfferingPriceWrapper productOfferingPrice = adapterClientInterface.getProductOfferingPrice(new HashMap<>(), queryParam);
            return Objects.nonNull(productOfferingPrice) && Objects.nonNull(productOfferingPrice.getProductOfferingPrices())
                    ? productOfferingPrice.getProductOfferingPrices()
                    : Collections.emptyList();
        }
        return Collections.emptyList();
    }

    private List<String> getAlgorithmIds(List<ProductOfferingPriceInfo> productOfferingPrice) {
        logger.info("getAlgorithmIds method started");
        List<String> ids = new ArrayList<>();
        if (Objects.isNull(productOfferingPrice)) {
            return ids;
        }
        for (ProductOfferingPriceInfo priceInfo : productOfferingPrice) {
            List<PricingLogicAlgorithm> pricingLogicAlgorithm = priceInfo.getPricingLogicAlgorithm();
            if (Objects.nonNull(pricingLogicAlgorithm) && !pricingLogicAlgorithm.isEmpty()) {
                ids.add(pricingLogicAlgorithm.get(0).getId());
            }
        }
        logger.info("getAlgorithmIds method completed");
        if (logger.isDebugEnabled() && !ids.isEmpty()) {
            logger.debug("getAlgorithmIds method completed | ids={}", toJson(ids));
        }
        return ids;
    }

    /**
     * Serialize a value for diagnostic logging. A logging concern must never fail the export it is
     * describing, so a serialization failure is reported and the value's own representation is used instead.
     *
     * @param value value to serialize
     * @return the JSON form of the value, or its {@code toString} form when it cannot be serialized
     */
    private String toJson(Object value) {
        try {
            return objectMapper.writeValueAsString(value);
        } catch (JsonProcessingException ex) {
            logger.warn("Unable to serialize value for logging", ex);
            return String.valueOf(value);
        }
    }

    private List<ProductOfferingPriceInfo> getProductOfferingPrice(List<String> offeringPriceIds) {
        List<ProductOfferingPriceInfo> productOfferingPrices = new ArrayList<>();
        for (String id : offeringPriceIds) {
            productOfferingPrices.add(
                    adapterClientInterface.getProductOfferingPriceById(
                            Collections.singletonMap(ID, id),
                            Collections.emptyMap())
            );
        }
        return productOfferingPrices;
    }

    private List<String> getProductOfferingPrices(List<ProductOfferingPrice> productOfferingPrice) {
        if (Objects.nonNull(productOfferingPrice)) {
            return productOfferingPrice.stream()
                    .map(ProductOfferingPrice::getId)
                    .filter(Objects::nonNull)
                    .collect(Collectors.toList());
        }
        return Collections.emptyList();
    }

    private Object getValueType(List<String> valueTypes) {
        String types = String.join(DELIMITER, valueTypes);
        if (!Strings.isEmpty(types)) {
            HashMap<String, Object> queryParam = new HashMap<>();
            queryParam.put(NAME, types);
            return adapterClientInterface.getValueTypes(new HashMap<>(), queryParam);
        }
        return new Object();
    }

    private List<String> getValueTypes(List<ProdSpecCharValueUse> prodSpecCharValueUse) {
        if (Objects.nonNull(prodSpecCharValueUse)) {
            return prodSpecCharValueUse.stream()
                    .map(ProdSpecCharValueUse::getValueType)
                    .filter(Objects::nonNull)
                    .collect(Collectors.toList());
        }
        return Collections.emptyList();
    }

    private List<Category> getCategory(List<String> categoryIds) {
        String id = String.join(DELIMITER, categoryIds);
        if (!Strings.isEmpty(id)) {
            HashMap<String, Object> queryParam = new HashMap<>();
            queryParam.put(ID, id);
            return adapterClientInterface.getCategory(new HashMap<>(), queryParam, null);
        }
        return Collections.emptyList();
    }

    private List<String> getCategoryIds(List<Category> category) {
        if (Objects.nonNull(category)) {
            return category.stream()
                    .map(Category::getId)
                    .filter(Objects::nonNull)
                    .collect(Collectors.toList());
        }
        return Collections.emptyList();
    }
}
