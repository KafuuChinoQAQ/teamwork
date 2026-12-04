package com.ximalaya.ting.android.patch.model;

/* JADX INFO: loaded from: classes2.dex */
public class PluginInfoModel {
    public static final int STATUS_DISCARD = 6;
    public static final int STATUS_INIT = 1;
    public static final int STATUS_ON = 2;
    private String bundleName;
    private String degradeUrl;
    private String fileMd5;
    private String fileName;
    private int fileType;
    private String fileUrl;
    private String fileVersion;
    private boolean forceUpdate;
    private boolean hasMerge;
    private long id;
    private long mergeFileLength;
    private String mergeFilePath;
    private boolean mobileTraffic;
    private long patchPropId;
    private String patchPropName;
    private long refPatchId;
    private long refPatchPropId;
    private long size;
    private int status;
    private long threshold;
    private boolean wifi;

    public String getBundleName() {
        return this.bundleName;
    }

    public void setBundleName(String str) {
        this.bundleName = str;
    }

    public boolean isWifi() {
        return this.wifi;
    }

    public void setWifi(boolean z) {
        this.wifi = z;
    }

    public boolean isMobileTraffic() {
        return this.mobileTraffic;
    }

    public void setMobileTraffic(boolean z) {
        this.mobileTraffic = z;
    }

    public long getSize() {
        return this.size;
    }

    public void setSize(long j) {
        this.size = j;
    }

    public long getThreshold() {
        return this.threshold;
    }

    public void setThreshold(long j) {
        this.threshold = j;
    }

    public int getStatus() {
        return this.status;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public String getMergeFilePath() {
        return this.mergeFilePath;
    }

    public void setMergeFilePath(String str) {
        this.mergeFilePath = str;
    }

    public long getMergeFileLength() {
        return this.mergeFileLength;
    }

    public void setMergeFileLength(long j) {
        this.mergeFileLength = j;
    }

    public boolean isHasMerge() {
        return this.hasMerge;
    }

    public void setHasMerge(boolean z) {
        this.hasMerge = z;
    }

    public String getFileMd5() {
        return this.fileMd5;
    }

    public void setFileMd5(String str) {
        this.fileMd5 = str;
    }

    public String getFileName() {
        return this.fileName;
    }

    public void setFileName(String str) {
        this.fileName = str;
    }

    public String getFileUrl() {
        return this.fileUrl;
    }

    public void setFileUrl(String str) {
        this.fileUrl = str;
    }

    public String getFileVersion() {
        return this.fileVersion;
    }

    public void setFileVersion(String str) {
        this.fileVersion = str;
    }

    public long getId() {
        return this.id;
    }

    public void setId(long j) {
        this.id = j;
    }

    public long getPatchPropId() {
        return this.patchPropId;
    }

    public void setPatchPropId(long j) {
        this.patchPropId = j;
    }

    public boolean isForceUpdate() {
        return this.forceUpdate;
    }

    public void setForceUpdate(boolean z) {
        this.forceUpdate = z;
    }

    public String getPatchPropName() {
        return this.patchPropName;
    }

    public void setPatchPropName(String str) {
        this.patchPropName = str;
    }

    public String getDegradeUrl() {
        return this.degradeUrl;
    }

    public void setDegradeUrl(String str) {
        this.degradeUrl = str;
    }

    public int getFileType() {
        return this.fileType;
    }

    public void setFileType(int i) {
        this.fileType = i;
    }

    public long getRefPatchPropId() {
        return this.refPatchPropId;
    }

    public void setRefPatchPropId(long j) {
        this.refPatchPropId = j;
    }

    public long getRefPatchId() {
        return this.refPatchId;
    }

    public void setRefPatchId(long j) {
        this.refPatchId = j;
    }

    public String toString() {
        return "PluginInfoModel{fileMd5='" + this.fileMd5 + "', fileName='" + this.fileName + "', bundleName='" + this.bundleName + "', fileUrl='" + this.fileUrl + "', fileVersion='" + this.fileVersion + "', id=" + this.id + ", patchPropId=" + this.patchPropId + ", forceUpdate=" + this.forceUpdate + ", patchPropName='" + this.patchPropName + "', degradeUrl='" + this.degradeUrl + "', fileType=" + this.fileType + ", refPatchPropId=" + this.refPatchPropId + ", refPatchId=" + this.refPatchId + '}';
    }
}
