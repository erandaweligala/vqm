package com.adl.et.telco.dte.epc.vqm.application.controller;
import com.adl.et.telco.dte.epc.vqm.application.transport.response.SuccessMessage;
import com.adl.et.telco.dte.epc.vqm.application.utils.ResponseUtils;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.CategoryService;
import com.adl.et.telco.dte.epc.vqm.domain.entities.dto.CategoryData;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;




@RequestMapping("${base-url.context}/")
@RestController

public class CategoryController extends BaseController{

    private final CategoryService categoryService;
    private final ResponseUtils responseUtils;




    public CategoryController(CategoryService categoryService, ResponseUtils responseUtils) {
        this.categoryService = categoryService;
        this.responseUtils = responseUtils;

    }

    /**
     * Retrieves the Category Data with pagination and query parameters
     *
     * @param offset  The offset for pagination
     * @param limit   The limit for pagination
     * @id   id is the Category id that user is requesting
     * @param request The HttpServletRequest containing the request information
     * @return A ResponseEntity containing the main canvas metadata wrapped in a SuccessMessage
     */



    @GetMapping(value = "/categoryData", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<SuccessMessage<CategoryData>> getCategoryData(@RequestParam(required = false) String offset,
                                                                                     @RequestParam(required = false) String limit,
                                                                                     @RequestParam (required = false)String id,
                                                                                     @RequestParam (required = false)String status ) {

        CategoryData categoryData = categoryService.getCategoryInfo(offset, limit,id,status);
        return responseUtils.wrapSuccess(categoryData, HttpStatus.OK);
    }




}
