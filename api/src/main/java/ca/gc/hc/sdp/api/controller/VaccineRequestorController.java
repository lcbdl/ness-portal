// package ca.gc.hc.sdp.api.controller;
//
// import ca.gc.hc.sdp.api.entity.CvProducts;
// import ca.gc.hc.sdp.api.entity.CvProvinces;
// import ca.gc.hc.sdp.api.entity.CvRequestors;
// import ca.gc.hc.sdp.api.entity.VacPointOfDeliveries;
// import ca.gc.hc.sdp.api.entity.VacRequestorProfiles;
// import ca.gc.hc.sdp.api.exception.RestException;
// import ca.gc.hc.sdp.api.service.BaseService;
// import ca.gc.hc.sdp.api.service.CvProductsService;
// import ca.gc.hc.sdp.api.service.CvProvincesService;
// import ca.gc.hc.sdp.api.service.CvRequestorsService;
// import ca.gc.hc.sdp.api.service.VacPointOfDeliveriesService;
// import ca.gc.hc.sdp.api.service.VacRequestorProfilesService;
// import ca.gc.hc.sdp.common.dtos.PortalUserDTO;
// import ca.gc.hc.sdp.common.dtos.VaccineDeliverySiteDTO;
// import java.util.ArrayList;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.http.HttpStatus;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.GetMapping;
// import org.springframework.web.bind.annotation.PathVariable;
// import org.springframework.web.bind.annotation.RequestHeader;
// import org.springframework.web.bind.annotation.RequestParam;
// import org.springframework.web.bind.annotation.RestController;
//
// @RestController
// public class VaccineRequestorController extends BaseController {
//
// @Autowired
// private CvProvincesService cvProvincesService;
//
// @Autowired
// private CvRequestorsService cvRequestorsService;
//
// @Autowired
// private CvProductsService cvProductsService;
//
// @Autowired
// private VacRequestorProfilesService vacRequestorProfilesService;
//
// @Autowired
// private VacPointOfDeliveriesService vacPodService;
//
// @GetMapping("/provinces")
// public ResponseEntity<?> getAllProvinces(
// @RequestHeader(value = "accept-language", required = false) final String
// language) {
// try {
// final ArrayList<CvProvinces> cvProvincesList =
// cvProvincesService.findAllProvinces();
// if (!cvProvincesList.isEmpty()) {
// return BaseService.getCodeDescriptionDTOListResponse(
// cvProvincesService.convertToDTOList(cvProvincesList, language));
//
// } else {
// BaseController.log.error(getClass().getName() + "::getAllProvinces: No return
// from the DB");
// throw new RestException("400", "No province found in the DB");
// }
// } catch (final Exception ex) {
// return handleException(ex);
// }
// }
//
// @GetMapping(value = "/vaccineUsers", params = "sgAccountId")
// public ResponseEntity<?> getRequestor(@RequestParam final String sgAccountId,
// @RequestHeader(value = "accept-language", required = false) final String
// language) {
// try {
// final VacRequestorProfiles vacRequestorProfiles = vacRequestorProfilesService
// .findVacRequestorProfilesByUserId(sgAccountId);
// if (vacRequestorProfiles != null) {
// final CvRequestors cvRequestors = vacRequestorProfiles.getCvRequestors();
// if (cvRequestors != null) {
// final PortalUserDTO userDTO = new PortalUserDTO();
// userDTO.setUserProfileId(vacRequestorProfiles.getUserId());
// userDTO.setFpt(cvRequestorsService.convertToCodeDescriptionDTO(cvRequestors,
// language));
// return new ResponseEntity<PortalUserDTO>(userDTO, HttpStatus.OK);
// } else {
// BaseController.log
// .error(getClass().getName() + ":No CvRequestor found for vacRequestorProfiles
// (id="
// + vacRequestorProfiles.getRequestorProfileId() + ")the DB");
// throw new RestException("400", "No CvRequestor found in the DB");
// }
// } else {
// BaseController.log.error(
// getClass().getName() + "::findCvRequestorProfilesByUserId::No return from the
// DB");
// throw new RestException("400", "No CvRequestorProfiles found in the DB");
//
// }
// } catch (final Exception ex) {
// return handleException(ex);
// }
// }
//
// @GetMapping("/products")
// public ResponseEntity<?> getAllProducts(
// @RequestHeader(value = "accept-language", required = false) final String
// language) {
// // TODO remove language?
// try {
// final ArrayList<CvProducts> cvProducts =
// cvProductsService.findAllVaccineProdects();
// if (cvProducts != null) {
// return BaseService.getCodeDescriptionDTOListResponse(
// cvProductsService.convertToDTOList(cvProducts, language));
// } else {
// BaseController.log.error(getClass().getName() + ":: No CvProducts return from
// the DB");
// throw new RestException("400", "No CvProducts found in the DB");
//
// }
// } catch (final Exception ex) {
// return handleException(ex);
// }
// }
//
// @GetMapping("/vaccineDeliverySites/{id}")
// public ResponseEntity<?> getVaccineDeliverySiteById(@PathVariable final Long
// id,
// @RequestHeader(value = "accept-language", required = false) final String
// language) {
// try {
// final VacPointOfDeliveries vacPointOfDelivery = vacPodService.findById(id);
// if (vacPointOfDelivery != null) {
// final VaccineDeliverySiteDTO deliverySiteDTO = vacPodService
// .convertToDTO(vacPointOfDelivery, language);
// return new ResponseEntity<VaccineDeliverySiteDTO>(deliverySiteDTO,
// HttpStatus.OK);
// } else {
// BaseController.log
// .error(getClass().getName() + "::getVaccineDeliverySiteById: No return from
// the DB");
// throw new RestException("400",
// "No PointOfDelivery found in the DB for id " + String.valueOf(id));
// }
// } catch (final Exception ex) {
// return handleException(ex);
// }
// }
//
// @GetMapping(value = "/vaccineDeliverySites", params = "userId")
// public static ResponseEntity<?> getVaccineDeliverySiteByUserId(
// @RequestParam final String userId) {
// // TODO, return CodeDescriptionDTO
// return null;
// }
// }
//
//
//
