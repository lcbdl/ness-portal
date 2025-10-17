package ca.gc.hc.sdp.services;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

import javax.annotation.PostConstruct;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import ca.gc.hc.sdp.common.util.CheckSumUtil;
import ca.gc.hc.sdp.models.webflow.FileDescriptor;

@Service
public class FileService {
	private static final Logger logger = LoggerFactory.getLogger(FileService.class);

	@Value("${operation.fileUploadPath:#{null}}")
	protected String fileUploadPath;

	private Map<String, String> uuidToFileNameMap = new HashMap<>();
	private Map<String, Long> uuidToCreationDateMap = new HashMap<>();

	private Map<String, String> uuidToSha256Map = new HashMap<>();
	private Set<String> sha256Set = new HashSet<>();
	private long maxAgeInMillis = 3600000; // 1-hour in milliseconds

	public static List<FileDescriptor> getFileDescriptorListFromArray(String[] attachmentUUIDs,
			String[] attachmentFilenames) {
		if (attachmentUUIDs == null || attachmentFilenames == null)
			return new ArrayList<FileDescriptor>();
		List<FileDescriptor> result = new ArrayList<>(attachmentUUIDs.length);
		for (int i = 0; i < attachmentUUIDs.length; i++) {
			result.add(new FileDescriptor(attachmentUUIDs[i], attachmentFilenames[i]));
		}
		return result;
	}

	public Long getMaxAgeInMillis() {
		return maxAgeInMillis;
	}

	public String getFilenameByUUID(String uuid) {
		return uuidToFileNameMap.get(uuid);
	}

	public Map<String, String> getFileNameMap() {
		return uuidToFileNameMap;
	}

	public String getFileSHA256ByUUID(String uuid) {
		return uuidToSha256Map.get(uuid);
	}

	@PostConstruct
	public void init() throws IOException {
		if (fileUploadPath == null) {
			fileUploadPath = System.getProperty("java.io.tmpdir");
			logger.info("No value set for operation.fileUploadPath. Using " + fileUploadPath);
		}

		fileUploadPath = Files.createTempDirectory("sdp_external").toFile().getAbsolutePath();
		logger.info("Creating sdp_external directory in operation.fileUploadPath: " + fileUploadPath);
	}

	public List<FileDescriptor> writeFilesToDisk(MultipartFile[] files) throws IOException {
		System.currentTimeMillis();
		List<FileDescriptor> fileDescriptors = new ArrayList<>(files.length);
		for (MultipartFile file : files) {
			String checksum = CheckSumUtil.getSHA256FromBytes(file.getBytes());
			if (sha256Set.contains(checksum)) {
				String fileUUID = null;
				for (String uuid : uuidToSha256Map.keySet()) {
					if (uuidToSha256Map.get(uuid).equalsIgnoreCase(checksum)) {
						fileUUID = uuid;
					}
				}
				if (fileUUID == null)
					throw new IllegalStateException("Unable to file uuid for file previously uploaded!");
				fileDescriptors.add(new FileDescriptor(fileUUID, file.getOriginalFilename()));
				continue;
			}
			String uuid = UUID.randomUUID().toString();
			sha256Set.add(checksum);
			uuidToSha256Map.put(uuid, checksum);
			file.transferTo(new File(String.valueOf(Paths.get(fileUploadPath, uuid))));
			uuidToFileNameMap.put(uuid, file.getOriginalFilename());
			uuidToCreationDateMap.put(uuid, System.currentTimeMillis());
			fileDescriptors.add(new FileDescriptor(uuid, file.getOriginalFilename()));
		}

		return fileDescriptors;
	}

	public MultipartFile[] readFilesFromDisk(String paramName, String[] uuids) {

		MultipartFile[] multipartFiles = new MultipartFile[uuids.length];
		int i = 0;

		for (String uuid : uuids) {
			if (Files.exists(Paths.get(fileUploadPath, uuid))) {
				File file = new File(String.valueOf(Paths.get(fileUploadPath, uuid)));
				if (file == null || !file.exists() || !file.isFile()) {
					logger.warn("Skipping invalid file: {}", file != null ? file.getPath() : "null");
					continue;
				}
				String fileName = getFilenameByUUID(uuid);
				multipartFiles[i] = new FileBasedMultipartFile(paramName, file, fileName, file.length());
			}
			i++;
		}
		return multipartFiles;
	}

	public void deleteFilesFromDisk(String... uuids) {
		for (String uuid : uuids) {
			try {
				Files.deleteIfExists(Paths.get(fileUploadPath, uuid));
				logger.info("Deleted stored temp file: " + Paths.get(fileUploadPath, uuid));
				uuidToCreationDateMap.remove(uuid);
				uuidToFileNameMap.remove(uuid);
				sha256Set.remove(uuidToSha256Map.get(uuid));
				uuidToSha256Map.remove(uuid);
			} catch (IOException ex) {
				logger.error("Unable to delete file: " + uuid + ", from: " + fileUploadPath);
				logger.error("Exception details: " + ex);
			}
		}
	}

	public String getFilePathByUUID(String uuid) {
		return Paths.get(fileUploadPath, uuid).toString();
	}

	public static String getExtensionByFilename(String filename) {
		if (filename.contains(".")) {
			return filename.substring(filename.lastIndexOf(".") + 1);
		} else {
			return "NO EXTENSION";
		}
	}

	public static String[] getFileNamesFromFileDescriptorList(List<FileDescriptor> fileDescriptorList,
			String[] existingArray) {
		String[] result = new String[fileDescriptorList.size() + existingArray.length];
		int i = 0, j = 0;
		for (FileDescriptor fileDescriptor : fileDescriptorList) {
			result[i++] = fileDescriptor.getFilename();
		}
		for (String arrayItem : existingArray) {
			result[i++] = existingArray[j++];
		}
		return result;
	}

	public static String[] getUUIDsFromFileDescriptorList(List<FileDescriptor> fileDescriptorList,
			String[] existingArray) {
		String[] result = new String[fileDescriptorList.size() + existingArray.length];
		int i = 0, j = 0;
		for (FileDescriptor fileDescriptor : fileDescriptorList) {
			result[i++] = fileDescriptor.getUuid();
		}
		for (String arrayItem : existingArray) {
			result[i++] = existingArray[j++];
		}
		return result;
	}

	@Scheduled(fixedDelay = 3600000)
	public void purgeFiles() {
		logger.info("Starting temp file purge process: deleting all files older than "
				+ (this.getMaxAgeInMillis() / 1000) + " seconds");
		List<String> uuids = new ArrayList<>(10);
		for (String uuid : uuidToCreationDateMap.keySet()) {
			if ((System.currentTimeMillis() - uuidToCreationDateMap.get(uuid)) > this.getMaxAgeInMillis()) {
				uuids.add(uuid);
			}
		}
		if (uuids.isEmpty())
			logger.info("No temp files older than " + (this.getMaxAgeInMillis() / 1000) + " seconds detected");
		else
			this.deleteFilesFromDisk(uuids.toArray(new String[0]));

		logger.info("Temp file purge process complete");
	}

}
