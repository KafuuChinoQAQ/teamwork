package com.ximalaya.ting.android.host.model.v;

import android.text.TextUtils;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    public static final String DOWNLOAD_TYPE_BROWSER = "1";
    public static final String DOWNLOAD_TYPE_DEFAULT = "0";
    public static final String DOWNLOAD_TYPE_OTHER = "2";
    public static final int STATUS_DOWNLOADING = 2;
    public static final int STATUS_INSTALLED = 4;
    public static final int STATUS_NOT_DOWNLOAD = 1;
    public static final int STATUS_NOT_INSTALL = 3;
    public static final int STATUS_PAUSE = 5;
    private int downloadPrecent;
    private String downloadType;
    private String downloadUrl;
    private long gameUid;
    private long id;
    private String packageName;
    private int status;
    private String title;

    public long getId() {
        return this.id;
    }

    public void setId(long j) {
        this.id = j;
    }

    public long getGameUid() {
        return this.gameUid;
    }

    public void setGameUid(long j) {
        this.gameUid = j;
    }

    public int getStatus() {
        return this.status;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public void setPackageName(String str) {
        this.packageName = str;
    }

    public String getDownloadUrl() {
        return this.downloadUrl;
    }

    public void setDownloadUrl(String str) {
        this.downloadUrl = str;
    }

    public String getDownloadType() {
        return this.downloadType;
    }

    public void setDownloadType(String str) {
        this.downloadType = str;
    }

    public static a fromJsonObj(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return (a) new Gson().fromJson(str, a.class);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static List<a> fromJsonArray(String str) {
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(str)) {
            return arrayList;
        }
        try {
            return (List) new Gson().fromJson(str, new com.google.gson.c.a<List<a>>() { // from class: com.ximalaya.ting.android.host.model.v.a.1
            }.getType());
        } catch (Exception unused) {
            return arrayList;
        }
    }

    public int getDownloadPrecent() {
        return this.downloadPrecent;
    }

    public void setDownloadPrecent(int i) {
        this.downloadPrecent = i;
    }
}
