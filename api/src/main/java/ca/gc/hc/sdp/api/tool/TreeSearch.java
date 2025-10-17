package ca.gc.hc.sdp.api.tool;

import java.util.HashSet;
import java.util.Set;

import ca.gc.hc.sdp.common.dtos.FileFolderDTO;

public class TreeSearch {
	private final Set<FileFolderDTO> marked = new HashSet<>();
	private boolean found;
	private FileFolderDTO folder;

	public TreeSearch(FileFolderDTO fileFolderDTO, Long folderId) {
		depthFirstSearch(fileFolderDTO, folderId);
	}

	private void depthFirstSearch(FileFolderDTO fileFolderDTO, Long folderId) {

		if (fileFolderDTO.getFolderId().equals(folderId)) {
			found = true;
			folder = fileFolderDTO;
		}
		marked.add(fileFolderDTO);
		if (fileFolderDTO.getChildFolders().size() > 0) {
			for (FileFolderDTO f : fileFolderDTO.getChildFolders()) {
				if (!marked.contains(f)) {
					depthFirstSearch(f, folderId);
				}
			}
		}
	}

	public boolean isFound() {
		return found;
	}

	public FileFolderDTO getFolder() {
		return folder;
	}
}