package com.ximalaya.ting.android.opensdk.model.c;

/* JADX INFO: loaded from: classes2.dex */
public class b {

    @com.google.gson.a.c("highlight_keyword")
    private String highlightKeyword;
    private String keyword;

    @com.google.gson.a.c("id")
    private long queryId;

    public long getQueryId() {
        return this.queryId;
    }

    public void setQueryId(long j) {
        this.queryId = j;
    }

    public String getKeyword() {
        return this.keyword;
    }

    public void setKeyword(String str) {
        this.keyword = str;
    }

    public String getHighlightKeyword() {
        return this.highlightKeyword;
    }

    public void setHighlightKeyword(String str) {
        this.highlightKeyword = str;
    }

    public String toString() {
        return "QueryResult [queryId=" + this.queryId + ", keyword=" + this.keyword + ", highlightKeyword=" + this.highlightKeyword + "]";
    }
}
