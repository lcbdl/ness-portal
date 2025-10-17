package ca.gc.hc.sdp.api.service;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.apache.tika.mime.MimeType;
import org.apache.tika.mime.MimeTypes;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import ca.gc.hc.sdp.api.entity.CvRequestAttachments;
import ca.gc.hc.sdp.api.entity.CvRequestHeaders;
import ca.gc.hc.sdp.api.entity.CvRequestors;
import ca.gc.hc.sdp.api.entity.CvRequests;
import ca.gc.hc.sdp.api.repository.ICvRequestAttachmentsRepository;
import ca.gc.hc.sdp.api.repository.ICvRequestHeadersRepository;
import ca.gc.hc.sdp.api.repository.ICvRequestorsRepository;
import ca.gc.hc.sdp.api.repository.ICvRequestsRepository;
import ca.gc.hc.sdp.common.constants.CommonConstants;
import ca.gc.hc.sdp.common.dtos.RequestAttachmentsDTO;

@Service
public class CvRequestAttachmentsService implements ICvRequestAttachmentsService {

	@Autowired
	private ICvRequestAttachmentsRepository iCvRequestAttachmentsRepository;

	@Autowired
	private ICvRequestHeadersRepository iCvRequestHeadersRepository;

	@Autowired
	private ICvRequestsRepository iCvRequestsRepository;

	@Autowired
	private ICvRequestorsRepository iCvRequestorsRepository;

	MimeTypes allTypes = MimeTypes.getDefaultMimeTypes();

	@Transactional
	@Override
	public void saveAllAttachmentsByRequestorIdAndEventId(Long requestorId, Long eventId,
			List<RequestAttachmentsDTO> files) throws IOException {

		CvRequestHeaders cvRequestHeaders = new CvRequestHeaders();
		CvRequestors cvRequestors = iCvRequestorsRepository.findById(requestorId).get();
		cvRequestHeaders.setCvRequestors(cvRequestors);
		iCvRequestHeadersRepository.save(cvRequestHeaders);

		CvRequests cvRequests = new CvRequests();
		cvRequests.setCvRequestHeaders(cvRequestHeaders);
		cvRequests = iCvRequestsRepository.save(cvRequests);

		for (RequestAttachmentsDTO file : files) {
			CvRequestAttachments cvRequestAttachments = new CvRequestAttachments();
			cvRequestAttachments.setCvRequests(cvRequests);
			cvRequestAttachments.setFileName(file.getFileName());
			cvRequestAttachments.setMimeType(file.getMimeType());
			cvRequestAttachments.setFileSize(file.getFileSize());
			cvRequestAttachments.setRequestAttachment(file.getRequestAttachment().getBytes(StandardCharsets.UTF_8));
			iCvRequestAttachmentsRepository.save(cvRequestAttachments);
		}

	}

	@Transactional
	@Override
	public void saveAllAttachmentsByRequestorId(Long requestorId, MultipartFile[] files) throws IOException {

		CvRequestHeaders cvRequestHeaders = new CvRequestHeaders();
		CvRequestors cvRequestors = iCvRequestorsRepository.findById(requestorId).get();
		cvRequestHeaders.setCvRequestors(cvRequestors);
		iCvRequestHeadersRepository.save(cvRequestHeaders);
		CvRequests cvRequests = new CvRequests();
		cvRequests.setCvRequestHeaders(cvRequestHeaders);
		cvRequests = iCvRequestsRepository.save(cvRequests);
		for (MultipartFile file : files) {
			String fileName = StringUtils.cleanPath(file.getOriginalFilename());
			CvRequestAttachments cvRequestAttachments = new CvRequestAttachments();
			cvRequestAttachments.setCvRequests(cvRequests);
			cvRequestAttachments.setFileName(fileName);
			cvRequestAttachments.setMimeType(file.getContentType());
			cvRequestAttachments.setRequestAttachment(file.getBytes());
			iCvRequestAttachmentsRepository.save(cvRequestAttachments);
		}

	}

	@Transactional
	@Override
	public void saveAllAttachmentsByRequestHeaderId(Long requestorHeaderId, MultipartFile[] files) throws IOException {

		CvRequestHeaders cvRequestHeaders = iCvRequestHeadersRepository.findById(requestorHeaderId).get();
		CvRequests cvRequests = new CvRequests();
		cvRequests.setCvRequestHeaders(cvRequestHeaders);
		cvRequests = iCvRequestsRepository.save(cvRequests);
		for (MultipartFile file : files) {
			String fileName = StringUtils.cleanPath(file.getOriginalFilename());
			CvRequestAttachments cvRequestAttachments = new CvRequestAttachments();
			cvRequestAttachments.setCvRequests(cvRequests);
			cvRequestAttachments.setFileName(fileName);
			cvRequestAttachments.setMimeType(file.getContentType());
			cvRequestAttachments.setRequestAttachment(file.getBytes());
			iCvRequestAttachmentsRepository.save(cvRequestAttachments);
		}

	}

	@Override
	public List<RequestAttachmentsDTO> findAllRequestAttachments() {
		List<CvRequestAttachments> cvRequestAttachmentsList = iCvRequestAttachmentsRepository
				.findAllRequestAttachments();
		List<RequestAttachmentsDTO> requestAttachmentsDTOList = cvRequestAttachmentsList.stream()
				.map(cvRequestAttachments -> {
					RequestAttachmentsDTO requestAttachmentsDTO = new RequestAttachmentsDTO();
					requestAttachmentsDTO.setAttachmentId(cvRequestAttachments.getRequestAttachmentId());
					String fileName = cvRequestAttachments.getFileName();
					if (fileName != null && fileName.indexOf(".") > 0) {
						requestAttachmentsDTO.setFileName(fileName.substring(0, fileName.lastIndexOf(".")));
					} else {
						requestAttachmentsDTO.setFileName(fileName);
					}
					requestAttachmentsDTO.setMimeType(cvRequestAttachments.getMimeType());
					requestAttachmentsDTO.setLastUpdateDate(cvRequestAttachments.getLastUpdateDate().getTime());
					try {
						MimeType mimeType = allTypes.forName(cvRequestAttachments.getMimeType());
						requestAttachmentsDTO.setFileType(mimeType.getExtension().substring(1));
					} catch (Exception e) {
						requestAttachmentsDTO.setFileType(cvRequestAttachments.getMimeType());
					}

					return requestAttachmentsDTO;
				}).collect(Collectors.toList());

		return requestAttachmentsDTOList;
	}

	@Override
	public List<RequestAttachmentsDTO> findAllByRequestorId(Long requestorId) {
		List<CvRequestAttachments> cvRequestAttachmentsList = iCvRequestAttachmentsRepository
				.findAllByRequestorId(requestorId);
		// cvRequestAttachmentsList.forEach(cvRequestAttachments -> );
		List<RequestAttachmentsDTO> requestAttachmentsDTOList = cvRequestAttachmentsList.stream()
				.map(cvRequestAttachments -> {
					RequestAttachmentsDTO requestAttachmentsDTO = new RequestAttachmentsDTO();
					requestAttachmentsDTO.setAttachmentId(cvRequestAttachments.getRequestAttachmentId());
					String fileName = cvRequestAttachments.getFileName();
					if (fileName != null && fileName.indexOf(".") > 0) {
						requestAttachmentsDTO.setFileName(fileName.substring(0, fileName.lastIndexOf(".")));
					} else {
						requestAttachmentsDTO.setFileName(fileName);
					}
					requestAttachmentsDTO.setMimeType(cvRequestAttachments.getMimeType());
					requestAttachmentsDTO.setLastUpdateDate(cvRequestAttachments.getLastUpdateDate().getTime());
					try {
						MimeType mimeType = allTypes.forName(cvRequestAttachments.getMimeType());
						requestAttachmentsDTO.setFileType(mimeType.getExtension().substring(1));
					} catch (Exception e) {
						requestAttachmentsDTO.setFileType(cvRequestAttachments.getMimeType());
					}

					return requestAttachmentsDTO;
				}).collect(Collectors.toList());

		return requestAttachmentsDTOList;

	}

	@Override
	public void deleteAttachmentById(Long requestorId, Long attachmentId) {
		iCvRequestAttachmentsRepository.deleteById(attachmentId);
	}

	@Override
	public Optional<CvRequestAttachments> findAttachmentById(Long requestorId, Long attachmentId) {
		return iCvRequestAttachmentsRepository.findById(attachmentId);
	}

	@Override
	public Page<CvRequestAttachments> findAllAttachmentsByFolderId(int pageNo, int pageSize, Optional<String[]> sortBy,
			Map<String, String> requestParams, String language) {
		List<Sort.Order> orders = new ArrayList<Sort.Order>();

		if (sortBy.isPresent()) {
			String[] sortArray = sortBy.get();
			if (sortArray[0].contains(",")) {

				for (String sortOrder : sortArray) {
					String[] _sort = sortOrder.split(",");
					orders.add(getOrderForRequestAttachment(_sort[0], _sort[1]));
				}
			} else {
				orders.add(getOrderForRequestAttachment(sortArray[0], sortArray[1]));
			}

		} else {
			orders.add(new Sort.Order(Sort.Direction.DESC, CommonConstants.FIELD_MODIFIED));
		}

		Sort sortP = Sort.by(orders);

		Pageable pageable = PageRequest.of(pageNo, pageSize, sortP);
		CvRequestAttachments cvRequestAttachments = new CvRequestAttachments();
		Example<CvRequestAttachments> exCvRequestAttachments = Example.of(cvRequestAttachments);

		return iCvRequestAttachmentsRepository.findAll(exCvRequestAttachments, pageable);
	}

	private Sort.Order getOrderForRequestAttachment(String field, String direction) {
		return new Sort.Order(BaseService.getSortDirection(direction), field);
	}

	@Override
	public List<RequestAttachmentsDTO> convertEntityToRequestAttachmentDTOs(
			List<CvRequestAttachments> cvRequestAttachmentsList) {
		List<RequestAttachmentsDTO> requestAttachmentsDTOS = new ArrayList<>();
		cvRequestAttachmentsList.stream().forEach(cv -> {
			RequestAttachmentsDTO requestAttachmentsDTO = new RequestAttachmentsDTO();
			requestAttachmentsDTO.setAttachmentId(cv.getRequestAttachmentId());
			requestAttachmentsDTO.setFileName(cv.getFileName());
			requestAttachmentsDTO.setMimeType(cv.getMimeType());
			requestAttachmentsDTO.setLastUpdateDate(cv.getLastUpdateDate().getTime());
			requestAttachmentsDTOS.add(requestAttachmentsDTO);
		});
		return requestAttachmentsDTOS;
	}
	@Override
	public long countAll() {
		return iCvRequestAttachmentsRepository.count();
	}
}
