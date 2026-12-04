package com.ximalaya.ting.lite.model;

import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class b {

    @com.google.gson.a.c("rq")
    private String centerWord;

    @com.google.gson.a.c("rqType")
    private String centerWordType;
    private String extraInfo;
    private String[] extraWords;

    @com.google.gson.a.c("q")
    private String searchWord;

    public b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("q")) {
                setSearchWord(jSONObject.optString("q"));
            }
            if (jSONObject.has("rq")) {
                setCenterWord(jSONObject.optString("rq"));
            }
            if (jSONObject.has("rqType")) {
                setCenterWordType(jSONObject.optString("rqType"));
            }
            if (jSONObject.has("extraInfo")) {
                setExtraInfo(jSONObject.optString("extraInfo"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static b parse(JSONObject jSONObject) {
        try {
            if (!jSONObject.has("response")) {
                return null;
            }
            JSONObject jSONObject2 = new JSONObject(jSONObject.getString("response"));
            if (jSONObject2.has("rq")) {
                return new b(jSONObject2.getString("rq"));
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public String getSearchWord() {
        return this.searchWord;
    }

    public void setSearchWord(String str) {
        this.searchWord = str;
    }

    public String getCenterWord() {
        return this.centerWord;
    }

    public void setCenterWord(String str) {
        this.centerWord = str;
    }

    public String getCenterWordType() {
        return this.centerWordType;
    }

    public void setCenterWordType(String str) {
        this.centerWordType = str;
    }

    public String getExtraInfo() {
        return this.extraInfo;
    }

    public void setExtraInfo(String str) {
        this.extraInfo = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        setExtraWords(str.split(Constants.ACCEPT_TIME_SEPARATOR_SP));
    }

    public String[] getExtraWords() {
        return this.extraWords;
    }

    public void setExtraWords(String[] strArr) {
        this.extraWords = strArr;
    }
}
