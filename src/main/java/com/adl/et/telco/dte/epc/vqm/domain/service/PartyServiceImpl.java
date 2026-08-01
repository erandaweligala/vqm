package com.adl.et.telco.dte.epc.vqm.domain.service;

import com.adl.et.telco.dte.epc.vqm.application.constant.AppConstants;
import com.adl.et.telco.dte.epc.vqm.application.transport.response.RelatedPartyResponseWrapper;
import com.adl.et.telco.dte.epc.vqm.application.transport.response.RelatedPartyWrapper;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.AdapterClientInterface;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.PartyService;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.relatedParty.RelatedParty;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.relatedParty.RelatedPartyResponse;
import lombok.SneakyThrows;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.*;

@Service
public class PartyServiceImpl implements PartyService {
    @Value("${fields.getRelatedParty}")
    private String getRelatedParty;
    private final AdapterClientInterface adapterClientInterface;

    public static final Logger LOGGER = LogManager.getLogger(PartyServiceImpl.class);

    public PartyServiceImpl(AdapterClientInterface adapterClientInterface) {
        this.adapterClientInterface = adapterClientInterface;
    }

    /**
     * Retrieves the related party metadata.
     *
     * @param offset for pagination
     * @param limit  for pagination
     * @return the RelatedParty object
     */

    @Override
    public RelatedPartyResponseWrapper getRelatedPartyMetaData(String offset, String limit,String name) {
        LOGGER.info("offset = {} | limit = {} getRelatedPartyMetaData Request Started Processing", offset, limit);
        RelatedPartyWrapper relatedPartyWrapper = adapterClientInterface.getRelatedParty(new HashMap<>(), getRelatedPartyQueryParams(offset, limit,name));
        List<RelatedPartyResponse> relatedPartyResponseList = new ArrayList<>();
        List<RelatedParty> relatedParty = relatedPartyWrapper.getRelatedParty();
        relatedParty.stream().map(rs -> {
            RelatedPartyResponse relatedPartyResponse = new RelatedPartyResponse();
            relatedPartyResponse.setType(rs.getType());
            relatedPartyResponse.setHref(rs.getHref());
            relatedPartyResponse.setName(generateName(rs.getGivenName(), rs.getFamilyName()));
            relatedPartyResponse.setId(rs.getId());
            relatedPartyResponse.setBaseType(rs.getBaseType());


            return relatedPartyResponse;
        }).forEach(relatedPartyResponseList::add);

        RelatedPartyResponseWrapper relatedPartyResponseWrapper = new RelatedPartyResponseWrapper();
        relatedPartyResponseWrapper.setRelatedParty(relatedPartyResponseList);
        relatedPartyResponseWrapper.setCount(relatedPartyWrapper.getTotalCount());
        return relatedPartyResponseWrapper;
    }

    private String generateName(String givenName, String familyName) {
        String name = null;
        if (Objects.nonNull(givenName) && Objects.nonNull(familyName)){

            name=givenName+" "+familyName;
        }
        return name;


    }


    @SneakyThrows
    private Map<String, Object> getRelatedPartyQueryParams(String offset, String limit, String name) {
        String decodedRelatedPartyName = "";
        Map<String, Object> getQueryParams = new HashMap<>();
        if (Objects.nonNull(name)) {
            decodedRelatedPartyName = URLDecoder.decode(name, StandardCharsets.UTF_8);
        }
        getQueryParams.put(AppConstants.NAME,  decodedRelatedPartyName);
        getQueryParams.put(AppConstants.FIELDS, getRelatedParty);
        getQueryParams.put(AppConstants.OFFSET, offset);
        getQueryParams.put(AppConstants.LIMIT, limit);
        return getQueryParams;
    }
}

