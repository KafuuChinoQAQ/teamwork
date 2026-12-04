package com.ximalaya.ting.android.player.a;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private String audioUrl;
    private String cWA;
    private String cWB;
    private String cWC;
    private String cWD;
    private String cWE;
    private long cWq;
    private String cWr;
    private boolean cWs;
    private String cWt;
    private String cWu;
    private String cWv;
    private String cWw;
    private String cWx;
    private float cWy;
    private String cWz;
    private String cdnDomain;
    private long timestamp;
    private String type;

    public String aqU() {
        return this.cWB;
    }

    public void mi(String str) {
        this.cWB = str;
    }

    public String aqV() {
        return this.cWC;
    }

    public void mj(String str) {
        this.cWC = str;
    }

    public String aqW() {
        return this.cWD;
    }

    public void mk(String str) {
        this.cWD = str;
    }

    public String getRange() {
        return this.cWz;
    }

    public void ml(String str) {
        this.cWz = str;
    }

    public String aqX() {
        return this.cWA;
    }

    public void mm(String str) {
        this.cWA = str;
    }

    public String getType() {
        return this.type;
    }

    public void setType(String str) {
        this.type = str;
    }

    public String aqY() {
        return this.audioUrl;
    }

    public void mn(String str) {
        this.audioUrl = str;
    }

    public long getAudioBytes() {
        return this.cWq;
    }

    public void bo(long j) {
        this.cWq = j;
    }

    public String aqZ() {
        return this.cWr;
    }

    public void mo(String str) {
        this.cWr = str;
    }

    public boolean ara() {
        return this.cWs;
    }

    public void fB(boolean z) {
        this.cWs = z;
    }

    public String arb() {
        return this.cWt;
    }

    public void mp(String str) {
        this.cWt = str;
    }

    public String arc() {
        return this.cWu;
    }

    public void mq(String str) {
        this.cWu = str;
    }

    public String ard() {
        return this.cWv;
    }

    public void mr(String str) {
        this.cWv = str;
    }

    public String are() {
        return this.cWw;
    }

    public void ms(String str) {
        this.cWw = str;
    }

    public String arf() {
        return this.cWx;
    }

    public void mt(String str) {
        this.cWx = str;
    }

    public float arg() {
        return this.cWy;
    }

    public void al(float f) {
        this.cWy = f;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public void setTimestamp(long j) {
        this.timestamp = j;
    }

    public String getCdnDomain() {
        return this.cdnDomain;
    }

    public void setCdnDomain(String str) {
        this.cdnDomain = str;
    }

    public void mu(String str) {
        this.cWE = str;
    }

    public String toString() {
        return "CdnCollectDataForPlay{audioUrl='" + this.audioUrl + "', audioBytes=" + this.cWq + ", cdnIP='" + this.cWr + "', isTimeout=" + this.cWs + ", downloadSpeed='" + this.cWt + "', exceptionReason='" + this.cWu + "', errorType='" + this.cWv + "', statusCode='" + this.cWw + "', viaInfo='" + this.cWx + "', connectedTime=" + this.cWy + ", timestamp=" + this.timestamp + ", type='" + this.type + "', range='" + this.cWz + "', fileSize='" + this.cWA + "', downloaded='" + this.cWB + "', downloadTime='" + this.cWC + "', downloadResult='" + this.cWD + "', cdnDomain=" + this.cdnDomain + "', requestUUID=" + this.cWE + "'}";
    }
}
