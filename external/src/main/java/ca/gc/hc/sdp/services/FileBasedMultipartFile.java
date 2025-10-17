package ca.gc.hc.sdp.services;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;

import org.apache.tika.Tika;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.multipart.MultipartFile;

/**
 * Custom MultipartFile implementation for production use. This class wraps a
 * File object and implements the MultipartFile interface without loading the
 * entire file content into memory upfront.
 */
public class FileBasedMultipartFile implements MultipartFile {

	private final File file;
	private final String parameterName;
	private final String contentType;
	private final String fileName;
	private final Long fileSize;

	private final Logger logger = LoggerFactory.getLogger(FileBasedMultipartFile.class);

	/**
	 * Constructor
	 * 
	 * @param file
	 *            The file to wrap
	 * @param parameterName
	 *            The parameter name for the multipart request (should
	 *            match @RequestPart name)
	 */
	public FileBasedMultipartFile(String parameterName, File file, String fileName, Long fileSize) {
		this.file = file;
		this.parameterName = parameterName;
		this.fileSize = fileSize;
		this.fileName = fileName;
		this.contentType = determineContentType(file);
	}

	/**
	 * Returns the parameter name for the multipart request This should match
	 * the @RequestPart annotation value in your controller
	 */
	@Override
	public String getName() {
		return parameterName;
	}

	/**
	 * Returns the original filename of the file
	 */
	@Override
	public String getOriginalFilename() {
		return fileName;
	}

	/**
	 * Returns the content type/MIME type of the file
	 */
	@Override
	public String getContentType() {
		return contentType;
	}

	/**
	 * Checks if the file is empty
	 */
	@Override
	public boolean isEmpty() {
		return fileSize == 0;
	}

	/**
	 * Returns the size of the file in bytes
	 */
	@Override
	public long getSize() {
		return fileSize;
	}

	/**
	 * Reads the entire file content into a byte array Note: This loads the entire
	 * file into memory - use with caution for large files
	 */
	@Override
	public byte[] getBytes() throws IOException {
		return Files.readAllBytes(file.toPath());
	}

	/**
	 * Returns an InputStream to read the file content This is more memory-efficient
	 * than getBytes() for large files
	 */
	@Override
	public InputStream getInputStream() throws IOException {
		return new FileInputStream(file);
	}

	/**
	 * Transfers the file content to the specified destination
	 * 
	 * @param dest
	 *            The destination file
	 * @throws IOException
	 *             if the transfer fails
	 * @throws IllegalStateException
	 *             if the file has already been moved
	 */
	@Override
	public void transferTo(File dest) throws IOException, IllegalStateException {
		Files.copy(file.toPath(), dest.toPath());
	}

	/**
	 * Determines the content type of a file based on system detection and file
	 * extension
	 * 
	 * @param file
	 *            The file to analyze
	 * @return The content type string
	 */
	private String determineContentType(File file) {
		Tika tika = new Tika();
		String mimeType = "application/octet-stream";
		try {
			mimeType = tika.detect(file);
		} catch (Exception e) {
			logger.info("======== fail to detect MIME type========");
		}
		return mimeType;
	}
}
