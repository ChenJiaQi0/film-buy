package com.ruoyi.fb.dto;

/**
 * 文件类
 */
public class FileInfo {

    private Boolean directoryFlag;

    private String etag;
    private String fileName;

    public String getFileName() {
        return fileName;
    }

    public void setFilename(String fileName) {
        this.fileName = fileName;
    }

    public Boolean getDirectoryFlag() {
        return directoryFlag;
    }

    public void setDirectoryFlag(Boolean directoryFlag) {
        this.directoryFlag = directoryFlag;
    }

    public String getEtag() {
        return etag;
    }

    public void setEtag(String etag) {
        this.etag = etag;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }
}
