package ca.gc.hc.sdp.models.webflow;

import ca.gc.hc.sdp.services.FileService;
import lombok.Data;

@Data
public class FileDescriptor {
	private String filename;
	private String uuid;
	private String ext;

	public FileDescriptor(String uuid, String filename) {
		this.uuid = uuid;
		this.filename = filename;
		this.ext = FileService.getExtensionByFilename(filename).toUpperCase();
	}
}
