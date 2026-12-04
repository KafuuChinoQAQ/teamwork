package com.ximalaya.ting.android.host.model.share;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    private String content;
    private a params;
    private String picUrl;
    private String placeHolder;
    private String title;
    private String url;

    public c() {
        this.url = "";
        this.picUrl = "";
        this.title = "";
        this.content = "";
        this.placeHolder = "";
    }

    public c(String str, String str2, String str3, String str4) {
        this.url = "";
        this.picUrl = "";
        this.title = "";
        this.content = "";
        this.placeHolder = "";
        this.url = str;
        this.picUrl = str2;
        this.title = str3;
        this.content = str4;
    }

    public c(String str, String str2, String str3, String str4, String str5) {
        this.url = "";
        this.picUrl = "";
        this.title = "";
        this.content = "";
        this.placeHolder = "";
        this.url = str;
        this.picUrl = str2;
        this.title = str3;
        this.content = str4;
        this.placeHolder = str5;
    }

    public c(String str, String str2, String str3, String str4, a aVar) {
        this.url = "";
        this.picUrl = "";
        this.title = "";
        this.content = "";
        this.placeHolder = "";
        this.url = str;
        this.picUrl = str2;
        this.title = str3;
        this.content = str4;
        this.params = aVar;
    }

    public String getUrl() {
        return this.url;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public String getPicUrl() {
        return this.picUrl;
    }

    public void setPicUrl(String str) {
        this.picUrl = str;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String getContent() {
        return this.content;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public String getPlaceHolder() {
        return this.placeHolder;
    }

    public void setPlaceHolder(String str) {
        this.placeHolder = str;
    }

    public a getParams() {
        return this.params;
    }

    public void setParams(a aVar) {
        this.params = aVar;
    }

    public static class a {
        private String srcId;
        private String srcType;
        private String subType;

        public a(String str, String str2, String str3) {
            this.srcId = str;
            this.srcType = str2;
            this.subType = str3;
        }

        public String getSrcId() {
            return this.srcId;
        }

        public void setSrcId(String str) {
            this.srcId = str;
        }

        public String getSrcType() {
            return this.srcType;
        }

        public void setSrcType(String str) {
            this.srcType = str;
        }

        public String getSubType() {
            return this.subType;
        }

        public void setSubType(String str) {
            this.subType = str;
        }
    }
}
