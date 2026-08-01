package com.adl.et.telco.dte.epc.vqm.domain.boundary;

import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.CategoryData;

public interface CategoryService {

    CategoryData getCategoryInfo(String offset, String limit, String id,String status);



}
