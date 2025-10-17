package ca.gc.hc.sdp.api.service;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import ca.gc.hc.sdp.api.entity.CvRequestHeaderAttachments;
import ca.gc.hc.sdp.api.entity.CvRequestHeaders;
import ca.gc.hc.sdp.api.entity.CvRequestors;
import ca.gc.hc.sdp.api.repository.ICvRequestHeaderAttachmentsRepository;
import ca.gc.hc.sdp.api.repository.ICvRequestHeadersRepository;
import ca.gc.hc.sdp.api.repository.ICvRequestorsRepository;

import ca.gc.hc.sdp.common.dtos.AttachmentsDTO;

@Service
public class CvRequestHeaderAttachmentsService implements ICvRequestHeaderAttachmentsService {

	@Autowired
	private ICvRequestHeaderAttachmentsRepository iCvRequestHeaderAttachmentsRepository;

	@Autowired
	private ICvRequestHeadersRepository iCvRequestHeadersRepository;

	@Autowired
	private ICvRequestorsRepository iCvRequestorsRepository;

	@Transactional
	@Override
	public void saveAllAttachmentsByRequestorId(Long requestorId, MultipartFile[] files) throws IOException {

		CvRequestHeaders cvRequestHeaders = createCvRequestHeaders();
		CvRequestors cvRequestors = iCvRequestorsRepository.findById(requestorId).get();
		cvRequestHeaders.setCvRequestors(cvRequestors);
		iCvRequestHeadersRepository.save(cvRequestHeaders);
		for (MultipartFile file : files) {
			String fileName = StringUtils.cleanPath(file.getOriginalFilename());
			CvRequestHeaderAttachments cvRequestHeaderAttachments = new CvRequestHeaderAttachments();
			cvRequestHeaderAttachments.setFileName(fileName);
			cvRequestHeaderAttachments.setMimeType(file.getContentType());
			cvRequestHeaderAttachments.setRequestHeaderAttachment(file.getBytes());
			cvRequestHeaderAttachments.setCvRequestHeaders(cvRequestHeaders);
			iCvRequestHeaderAttachmentsRepository.save(cvRequestHeaderAttachments);
		}

	}

	@Transactional
	@Override
	public void saveAllAttachmentsByRequestHeaderId(Long requestorHeaderId, MultipartFile[] files) throws IOException {

		CvRequestHeaders cvRequestHeaders = iCvRequestHeadersRepository.findById(requestorHeaderId).get();
		for (MultipartFile file : files) {
			String fileName = StringUtils.cleanPath(file.getOriginalFilename());
			CvRequestHeaderAttachments cvRequestHeaderAttachments = new CvRequestHeaderAttachments();
			cvRequestHeaderAttachments.setCvRequestHeaders(cvRequestHeaders);
			cvRequestHeaderAttachments.setFileName(fileName);
			cvRequestHeaderAttachments.setMimeType(file.getContentType());
			cvRequestHeaderAttachments.setRequestHeaderAttachment(file.getBytes());
			iCvRequestHeaderAttachmentsRepository.save(cvRequestHeaderAttachments);
		}

	}

	@Override
	public List<AttachmentsDTO> findAllByRequestorId(Long requestorId) {
		List<CvRequestHeaderAttachments> cvRequestHeaderAttachmentsList = iCvRequestHeaderAttachmentsRepository
				.findAllByRequestorId(requestorId);
		List<AttachmentsDTO> attachmentsDTOList = cvRequestHeaderAttachmentsList.stream()
				.map(cvRequestHeaderAttachments -> {
					AttachmentsDTO attachmentsDTO = new AttachmentsDTO();
					attachmentsDTO.setAttachmentId(cvRequestHeaderAttachments.getRequestHeaderAttachmentId());
					attachmentsDTO.setFileName(cvRequestHeaderAttachments.getFileName());
					attachmentsDTO.setMimeType(cvRequestHeaderAttachments.getMimeType());
					return attachmentsDTO;
				}).collect(Collectors.toList());

		return attachmentsDTOList;

	}

	private CvRequestHeaders createCvRequestHeaders() {
		CvRequestHeaders cvRequestHeaders = new CvRequestHeaders();
		cvRequestHeaders.setContactEmail("a@b.com");
		cvRequestHeaders.setReceiverPhoneNumber("999-999-9999");
		cvRequestHeaders.setStreetName("");
		cvRequestHeaders.setStreetNumber("");
		cvRequestHeaders.setContactPhoneNumber("999-999-9999");
		cvRequestHeaders.setPostalCode("A1A 1A1");
		cvRequestHeaders.setCity("");
		cvRequestHeaders.setProvinceId(4L);
		cvRequestHeaders.setContactName("");
		cvRequestHeaders.setReceiverName("");
		return cvRequestHeaders;
	}

}
