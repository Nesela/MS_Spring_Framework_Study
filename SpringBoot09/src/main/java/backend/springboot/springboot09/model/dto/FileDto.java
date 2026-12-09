package backend.springboot.springboot09.model.dto;

public record FileDto(String fileName, String fileDownloadUri, String fileType, long size) {
}
