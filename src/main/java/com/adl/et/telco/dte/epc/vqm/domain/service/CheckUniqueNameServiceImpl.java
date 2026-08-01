package com.adl.et.telco.dte.epc.vqm.domain.service;

import com.adl.et.telco.dte.epc.vqm.application.transport.response.CheckUniqueNameResponse;
import com.adl.et.telco.dte.epc.vqm.application.transport.response.CheckUniqueNameWrapper;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.AdapterClientInterface;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.CheckUniqueNameService;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.*;
import com.adl.et.telco.dte.plugin.logging.services.LoggingUtils;
import org.slf4j.Logger;
import org.springframework.stereotype.Service;

import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import static com.adl.et.telco.dte.epc.vqm.application.constant.AppConstants.*;

@Service
public class CheckUniqueNameServiceImpl implements CheckUniqueNameService {

    private final Logger logger = LoggingUtils.getLogger(CheckUniqueNameServiceImpl.class);

    private final AdapterClientInterface adapterClientInterface;


    public CheckUniqueNameServiceImpl(AdapterClientInterface adapterClientInterface) {
        this.adapterClientInterface = adapterClientInterface;

    }

    @Override
    public CheckUniqueNameWrapper checkUniqueName(String name, String type) {
        logger.info("Method execution started in checkUniqueName | name={} | type={}", name, type);
        // encode name
        String encodedName = URLDecoder.decode(name, StandardCharsets.UTF_8);
        // create wrapper object
        CheckUniqueNameWrapper checkUniqueNameWrapper = new CheckUniqueNameWrapper();
        CheckUniqueNameResponse checkUniqueNameResponse = new CheckUniqueNameResponse();
        HashMap<String, Object> queryParams = new HashMap<>();
        queryParams.put(NAME, encodedName);
        queryParams.put(FIELDS, NAME_ID);
        // switch over the type rather than a chain of equals: one dispatch instead of up to six comparisons
        switch (Objects.nonNull(type) ? type : "") {
            case PRICE_PLAN_TEMPLATE: {
                ProductOfferingPriceWrapper productOfferingPrice = adapterClientInterface.getProductOfferingPrice(new HashMap<>(), queryParams);
                String count = Objects.nonNull(productOfferingPrice) ? productOfferingPrice.getCount() : null;
                checkUniqueNameResponse.setValue(Objects.nonNull(count) && Integer.parseInt(count) > 0);
                break;
            }
            case PRODUCT_TEMPLATE: {
                List<ProductTemplatesDto> productTemplates = adapterClientInterface.getProductTemplates(new HashMap<>(), queryParams, null);
                checkUniqueNameResponse.setValue(Objects.nonNull(productTemplates) && !productTemplates.isEmpty());
                break;
            }
            case PRODUCT_OFFERING: {
                List<ProductOfferingList> productOfferingList = adapterClientInterface.getProductOfferingList(new HashMap<>(), queryParams);
                checkUniqueNameResponse.setValue(Objects.nonNull(productOfferingList) && !productOfferingList.isEmpty());
                break;
            }
            case CATEGORY: {
                List<Category> categoryList = adapterClientInterface.getCategory(new HashMap<>(), queryParams, null);
                checkUniqueNameResponse.setValue(Objects.nonNull(categoryList) && !categoryList.isEmpty());
                break;
            }
            case CATALOG: {
                CatalogInfoDtoWrapper catalogInfoDtoWrapper = adapterClientInterface.getCatalogInfoDto(new HashMap<>(), queryParams);
                List<CatalogInfoDto> catalogInfoDtoList = Objects.nonNull(catalogInfoDtoWrapper) ? catalogInfoDtoWrapper.getCatalogInfoList() : null;
                checkUniqueNameResponse.setValue(Objects.nonNull(catalogInfoDtoList) && !catalogInfoDtoList.isEmpty());
                break;
            }
            case VALUE_TYPE: {
                Object adapterServiceResponse = adapterClientInterface.getValueTypes(new HashMap<>(), queryParams);
                checkUniqueNameResponse.setValue(Objects.nonNull(adapterServiceResponse) && !isEmptyList(adapterServiceResponse));
                break;
            }
            default:
                logger.warn("Unsupported type in checkUniqueName | type={}", type);
                break;
        }
        checkUniqueNameWrapper.setExistValue(checkUniqueNameResponse);
        logger.info("Method execution completed in checkUniqueName | name={} | type={}", name, type);
        return checkUniqueNameWrapper;
    }

    private boolean isEmptyList(Object response) {
        if (response instanceof List) {
            return ((List<?>) response).isEmpty();
        }
        return false;
    }


    @Override
    public CheckUniqueNameWrapper checkUniqueNameUpdate(String id, String name, String type) {
        String encodedName = URLDecoder.decode(name, StandardCharsets.UTF_8);
        CheckUniqueNameWrapper checkUniqueNameWrapper = new CheckUniqueNameWrapper();
        CheckUniqueNameResponse checkUniqueNameResponse = new CheckUniqueNameResponse();
        HashMap<String, Object> queryParams = new HashMap<>();
        queryParams.put(ID, id);
        queryParams.put(FIELDS, NAME_ID);

        if (CATEGORY.equals(type)) {
            String beforeName = getCategoryNameById(queryParams);
            queryParams.put(NAME, encodedName);
            queryParams.remove(ID, id);
            String afterName = getCategoryNameById(queryParams);
            handleNameComparison(beforeName, afterName, checkUniqueNameResponse);

        } else if (CATALOG.equals(type)) {
            String beforeName = getCatalogNameById(queryParams);
            queryParams.put(NAME, encodedName);
            queryParams.remove(ID, id);
            String afterName = getCatalogNameById(queryParams);
            handleNameComparison(beforeName, afterName, checkUniqueNameResponse);
        }

        checkUniqueNameWrapper.setExistValue(checkUniqueNameResponse);
        logger.info("Method execution completed in checkUniqueNameWhenUpdate | name={} | type={}", name, type);
        return checkUniqueNameWrapper;
    }

    private String getCategoryNameById(Map<String, Object> queryParams) {
        List<Category> categoryList = adapterClientInterface.getCategory(new HashMap<>(), queryParams, null);
        return getFirstElementNameSafely(categoryList);
    }

    private String getCatalogNameById( Map<String, Object> queryParams) {
        CatalogInfoDtoWrapper catalogInfoDtoWrapper = adapterClientInterface.getCatalogInfoDto(new HashMap<>(), queryParams);
        List<CatalogInfoDto> catalogInfoDtoList = catalogInfoDtoWrapper.getCatalogInfoList();
        return getFirstElementNameSafely(catalogInfoDtoList);
    }

    private String getFirstElementNameSafely(List<?> list) {
        return list != null && !list.isEmpty() ? String.valueOf(list.get(0)) : null;
    }

    private void handleNameComparison(String beforeName, String afterName, CheckUniqueNameResponse response) {
        if (Objects.equals(beforeName, afterName)) {
            response.setValue(Boolean.FALSE);
        } else if (afterName == null) {
            response.setValue(Boolean.FALSE);
        } else {
            response.setValue(Boolean.TRUE);
        }
    }




}
