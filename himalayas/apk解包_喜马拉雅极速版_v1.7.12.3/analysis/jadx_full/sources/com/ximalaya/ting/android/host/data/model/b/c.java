package com.ximalaya.ting.android.host.data.model.b;

import com.coloros.mcssdk.mode.Message;
import com.google.gson.Gson;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    private int categoryType;
    private String contentType;
    private boolean filterSupported;
    private String gender;
    private boolean hasRecommendedZones;
    private boolean isFinished;
    private int moduleType;
    private String name;
    private List<d> tags;
    private String title;

    public String getGender() {
        return this.gender;
    }

    public void setGender(String str) {
        this.gender = str;
    }

    public c() {
    }

    public c(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            setHasRecommendedZones(jSONObject.optBoolean("hasRecommendedZones"));
            setFinished(jSONObject.optBoolean("isFinished"));
            if (jSONObject.has("categoryInfo")) {
                setFilterSupported(jSONObject.getJSONObject("categoryInfo").optBoolean("filterSupported"));
                setCategoryType(jSONObject.getJSONObject("categoryInfo").optInt("categoryType"));
                setContentType(jSONObject.getJSONObject("categoryInfo").optString("contentType"));
                setTitle(jSONObject.getJSONObject("categoryInfo").optString(Message.TITLE));
                setName(jSONObject.getJSONObject("categoryInfo").optString("name"));
                setModuleType(jSONObject.getJSONObject("categoryInfo").optInt(com.ximalaya.ting.android.host.xdcs.a.b.MODULE_TYPE));
            }
            if (jSONObject.has("gender")) {
                setGender(jSONObject.optString("gender"));
            }
            this.tags = (List) new Gson().fromJson(jSONObject.optString("keywords"), new com.google.gson.c.a<List<d>>() { // from class: com.ximalaya.ting.android.host.data.model.b.c.1
            }.getType());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public c(String str, int i) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            setHasRecommendedZones(jSONObject.optBoolean("hasRecommendedZones"));
            setFinished(jSONObject.optBoolean("isFinished"));
            if (jSONObject.has("categoryInfo")) {
                setFilterSupported(jSONObject.getJSONObject("categoryInfo").optBoolean("filterSupported"));
                setCategoryType(jSONObject.getJSONObject("categoryInfo").optInt("categoryType"));
                setContentType(jSONObject.getJSONObject("categoryInfo").optString("contentType"));
                setTitle(jSONObject.getJSONObject("categoryInfo").optString(Message.TITLE));
                setName(jSONObject.getJSONObject("categoryInfo").optString("name"));
                setModuleType(jSONObject.getJSONObject("categoryInfo").optInt(com.ximalaya.ting.android.host.xdcs.a.b.MODULE_TYPE));
            }
            this.tags = (List) new Gson().fromJson(jSONObject.getJSONObject("keywords").optString("list"), new com.google.gson.c.a<List<d>>() { // from class: com.ximalaya.ting.android.host.data.model.b.c.2
            }.getType());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<d> getTags() {
        return this.tags;
    }

    public void setTags(List<d> list) {
        this.tags = list;
    }

    public boolean isHasRecommendedZones() {
        return this.hasRecommendedZones;
    }

    public void setHasRecommendedZones(boolean z) {
        this.hasRecommendedZones = z;
    }

    public boolean isFinished() {
        return this.isFinished;
    }

    public void setFinished(boolean z) {
        this.isFinished = z;
    }

    public boolean isFilterSupported() {
        return this.filterSupported;
    }

    public void setFilterSupported(boolean z) {
        this.filterSupported = z;
    }

    public String getContentType() {
        return this.contentType;
    }

    public void setContentType(String str) {
        this.contentType = str;
    }

    public int getCategoryType() {
        return this.categoryType;
    }

    public void setCategoryType(int i) {
        this.categoryType = i;
    }

    public int getModuleType() {
        return this.moduleType;
    }

    public void setModuleType(int i) {
        this.moduleType = i;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }
}
