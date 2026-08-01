# Change Log

## [1.0.0] - 2023-07-05
### Bug fix
- Get product specification by id response handling

## [1.0.1] - 2023-07-06
### Bug fix
- Get product offering price by id url added to yml dev

## [1.0.2] - 2023-07-07
### Develop Service Specification API

## [1.0.3] - 2023-07-10
### Develop Resource Specification API

## [1.0.4] - 2023-07-11
### Bug fix
- productOfferingList API - offeringId, offeringName queryParameters added

## [1.0.5] - 2023-07-11
### Bug fix
- searchPricePlan API - count of pricePlans implemented

## [1.0.6] - 2023-07-12
### Develop Attach Offering List API

## [1.0.7] - 2023-07-12
### Bug fix
- productOfferingList API - added checking Bundled or Simple product

## [1.0.8] - 2023-07-12
### Bug fix
- attachOfferingList API - major changes in service layer and controller layer

## [1.0.9] - 2023-07-13
### Bug fix
- added get ProductOffering mapping change

## [1.0.10] - 2023-07-14
### Develop Get Related Party MetaData API

## [1.0.11] - 2023-07-14
### Bug fix
- remove if condition in attributeList method in offeringMappingUtils for getProductOffering by Id

## [1.0.12] - 2023-07-14
### Bug fix
- add objects.nonNull condition for productSpecCharacteristicValue method in offeringMappingUtils for getProductOffering by Id

## [1.1.0] - 2023-07-14
### Bug fix
- change logic in get price plan by id

## [1.0.13] - 2023-07-18
### Bug fix
- Add fields (href,description,type,baseType) to response entity in rateType API

## [1.0.14] - 2023-07-20
### Develop Get Price Plan Template By Id

## [1.0.15] - 2023-07-24
### Bug fix
- get product offering by ID API

## [1.0.16] - 2023-07-25
### Develop Get Price Plan Template List

## [1.0.17] - 2023-07-26
### Bug fix for Get Price Plan Template By Id

## [1.0.18] - 2023-07-27
### Get Value Types API completed

## [1.0.19] - 2023-07-28
### Complete API development
-Get Value Types by name 

## [1.0.20] - 2023-07-31
### Bug fix for 
-get productOfferingList (add query parameter)

## [1.0.21] - 2023-08-09
### Bug fix
-get pla list API

## [1.0.22] - 2023-08-10
### Bug fix
- improve unit test failures get pla list

## [1.0.23] - 2023-08-15
### Bug fix
- get catalog API relatedPartyInfo and category does not come in the response

## [1.0.24] - 2023-08-17
### Bug fix
- fix issue, get catalog API returns incorrect total count 

## [1.0.25] - 2023-08-18
### Bug fix
- fix issue, get catalog API does not returns description and role 

## [1.0.26] - 2023-08-21
### Bug fix
- added url decoder for checkUniqueName API

## [1.0.27] - 2023-08-24
### Get Price Plan Template By ID API refactoring
- added "code" field to response

## [1.0.28] - 2023-08-24
### Get Product Offering by id API refactoring
- API refactoring

## [1.0.29] - 2023-08-28
### Bug fix (Get Product Offering by id)
- added lifecycleStatus attributes to the basic info
- changed unique attribute in type of isUnique attribute of displayInfo, eligibilityInfo, characteristics
### Bug fix (Get Product Specification by id)
- changed unique & default attribute in type of isUnique, isDefault

## [1.0.29] - 2023-08-28
### Bug fix (Get Service and resource candidate)
- change resource id and service id validation

## [1.0.30] - 2023-08-28
### Refactoring (Get Price Plan)
- location save code change

## [1.0.31] - 2023-08-29
### Bug fix (get pla template)
- resolve null point exception issue

## [1.0.32] - 2023-09-11
### Get APIs refactoring
- passed catalogId to adapter service

## [1.0.33] - 2023-09-12
### Get Service Specifications
- added specCharacteristics for response

## [1.0.34] - 2023-09-13
### Product Template 
- get product specification improvements
- get service candidate improvements

## [1.0.35] - 2023-09-13
### Get Product Offering
- log improvements

## [1.0.36] - 2023-09-17
### Get Service Specification Refactoring
- refactored response

## [1.0.37] - 2023-09-19
### Bug fix Export Product Offering
- Get category url change dev.yml and qa.yml

## [1.0.38] - 2023-09-20
### Get Product Offering API improvements
- added lifecycle status filtering part

## [1.0.39] - 2023-09-25
### Bug fix (get work flow)
- total count did not come correctly bug fix

## [1.0.40] - 2023 -10-03
### Refactored controller class(pricePlanTemplateController)
- get all pricingLogicAlgorithm Dependencies into pricePlanTemplateController class

## [1.0.41]- 2023-10-06
### add modifications to getCandidateMetaData and getSimpleProductOfferingsMetaData methods in MetaDataServiceImpl class
- filter out bundle product offerings when returning simpleProductOfferings
- only return "Active"(lifecycleStatus) templates in getCandidateMetaData

## [1.0.42] -2023 -10- 09
### removed the changes made to getCandidateMetaData and Bug fixed (simpleProductOffering)
-modified mainCanvas MetaDataServiceImpl to return only active ProductTemplates 

## [1.0.43] -2023-10 -09
### getMetaDataTypes api (MetaDataController)
-Development completed in getMetaDataTypes API

## [1.0.44] -2023-10-12
### getAlgoType Api (metaDataController)
-development completed in getAlgoTypes Api

## [1.0.45] -2023-10-13
### modified getCatalogApi
-modified getAlgoTypes to filter according to the planName and status

## [1.0.46] -2023-10-13
## made changes to PlanType entity
- refactor PlanType name into planName

## [1.0.47] -2023-10-13
## refactored getMetaData Api
-can filter out metaData using metadataType and status parameters

## [1.0.48] -2023-10-16
## added modification to all yml files
- add fields {familyName,givenName} to getRelatedParty fields for all yml files

## [1.0.49] -2023-10 -16
## issue fixed in get simpleProductOffering
-add filtering to return only active SimpleProducts 


## [1.0.50] -2023-10-19
## refactored GetResourceCandidate method
- modified to get resourceCandidateList from the DB

## [1.0.51] -2023-10-19
## refactored get MetaDataTypes and getAlgoTypes methods
- add filters to return only Active entities


## [1.0.52] -2023-10-23
## refactored getMetaDataTypes and getAlgoType APIs 
## refactored CatalogInfoEntity class
- add status field to filter out active and inactive methods in metadataType and Algo types
- created RelatedParty Entity that is specified for catalogInfo class

## [1.0.53] -2023-10-23
## refactored getExistByName API
-modified to check If the catalog name is unique 

## [1.0.54] -2023 -10 24
## refactored getProductOfferingList API
- modified to set count of results accordingly

## [1.0.55] -2023 -10 25
## Bug fix
- export product offering issue fix

## [1.0.56] - 2023-10-25 
## refactored getExistByName API
- modified api to check the name for ValueTypes

## [1.0.57] -2023 -10 -26
## refactored getOfferAvailability API
-modified api to retrieve data from DB

## [1.0.58] -2023-10-26
## implemented checkUniqueNameUpdate API
- implemented API to check unique name when Updating

## [1.0.59] -2023-10-27
## Bug Fix
- Add filtration to Category to return Results based on status

## [1.0.60] -2023-10-30
## Bug Fix
-get Category Count issue fixed

## [1.0.61] -2023-12-04
-Get Service Specification Method added

## [1.0.6] - 2023-12-11
-refactored getServiceSpecificationMethod to add totalCount

#[1.0.7] 2023-12-11
-GetServiceSpecificationsById Method created