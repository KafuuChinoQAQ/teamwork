package com.ximalaya.ting.lite.main.model.album;

import android.text.TextUtils;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class j extends com.ximalaya.ting.android.host.model.e.a {
    public static final int DISPLAY_TYPE_HORIZONTAL = 2;
    public static final int DISPLAY_TYPE_VERTICAL = 1;
    public static final String INSERT_POSITION_TYPE_BEHIND = "behind";
    public static final String INSERT_POSITION_TYPE_NEXT_BATCH_FIRST = "nextBatchFirst";
    private long contentId;
    private List<i> data;
    private String dataPositionType;
    private int displayType;

    public j(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        parseJson(str);
    }

    public void parseJson(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            setRet(jSONObject.optInt("ret"));
            setMsg(jSONObject.optString("msg"));
            setContentId(jSONObject.optLong("contentId"));
            setDataPositionType(jSONObject.optString("dataPositionType"));
            setData(i.parseRecommendItemList(jSONObject.optJSONArray("data")));
            setDisplayType(jSONObject.optInt(com.ximalaya.ting.android.host.xdcs.a.b.DISPLAY_TYPE));
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public long getContentId() {
        return this.contentId;
    }

    public void setContentId(long j) {
        this.contentId = j;
    }

    public String getDataPositionType() {
        return this.dataPositionType;
    }

    public void setDataPositionType(String str) {
        this.dataPositionType = str;
    }

    public List<i> getData() {
        return this.data;
    }

    public void setData(List<i> list) {
        this.data = list;
    }

    public int getDisplayType() {
        return this.displayType;
    }

    public void setDisplayType(int i) {
        this.displayType = i;
    }

    public i covertToRecommendItemNew() {
        i iVar = new i();
        iVar.setItemType(i.RECOMMEND_TYPE_LOCAL_REAL_TIME_RECOMMEND);
        iVar.setItem(getData());
        return iVar;
    }
}
