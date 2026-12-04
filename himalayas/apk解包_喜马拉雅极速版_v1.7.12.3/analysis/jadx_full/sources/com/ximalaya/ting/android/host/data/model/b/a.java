package com.ximalaya.ting.android.host.data.model.b;

import com.coloros.mcssdk.mode.Message;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a {

    @com.google.gson.a.c("contentType")
    private String contentType;

    @com.google.gson.a.c("coverPath")
    private String coverPath;
    private boolean filterSupported;

    @com.google.gson.a.c("id")
    private int id;

    @com.google.gson.a.c("isChecked")
    private boolean isChecked;

    @com.google.gson.a.c("isFinished")
    private boolean isFinished;

    @com.google.gson.a.c("name")
    private String name;

    @com.google.gson.a.c("orderNum")
    private int orderNum;

    @com.google.gson.a.c("selectedSwitch")
    private boolean selectedSwitch;

    @com.google.gson.a.c(Message.TITLE)
    private String title;
    private final String ID = "id";
    private final String NAME = "name";
    private final String TITLE = Message.TITLE;
    private final String IS_CHECKED = "isChecked";
    private final String ORDER_NUM = "orderNum";
    private final String COVER_PATH = "coverPath";
    private final String SELECTED_SWITCH = "selectedSwitch";
    private final String IS_FINISHED = "isFinished";
    private final String CONTENT_TYPE = "contentType";

    public a() {
    }

    public a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            setId(jSONObject.optInt("id", 0));
            setName(jSONObject.optString("name", ""));
            setTitle(jSONObject.optString(Message.TITLE, ""));
            setChecked(jSONObject.optBoolean("isChecked", false));
            setOrderNum(jSONObject.optInt("orderNum", 0));
            setSelectedSwitch(jSONObject.optBoolean("selectedSwitch", false));
            setFinished(jSONObject.optBoolean("isFinished", false));
            setContentType(jSONObject.optString("contentType", ""));
            setCoverPath(jSONObject.optString("coverPath", ""));
            setFilterSupported(jSONObject.optBoolean("filterSupported"));
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public String getContentType() {
        return this.contentType;
    }

    public void setContentType(String str) {
        this.contentType = str;
    }

    public int getId() {
        return this.id;
    }

    public void setId(int i) {
        this.id = i;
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

    public boolean isChecked() {
        return this.isChecked;
    }

    public void setChecked(boolean z) {
        this.isChecked = z;
    }

    public int getOrderNum() {
        return this.orderNum;
    }

    public void setOrderNum(int i) {
        this.orderNum = i;
    }

    public String getCoverPath() {
        return this.coverPath;
    }

    public void setCoverPath(String str) {
        this.coverPath = str;
    }

    public boolean isSelectedSwitch() {
        return this.selectedSwitch;
    }

    public void setSelectedSwitch(boolean z) {
        this.selectedSwitch = z;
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
}
