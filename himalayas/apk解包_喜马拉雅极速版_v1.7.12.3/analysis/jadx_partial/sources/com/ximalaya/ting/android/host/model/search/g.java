package com.ximalaya.ting.android.host.model.search;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class g {
    private static final String DEFAULT_ALL_SEARCH_NAME = "全部";
    private static final int DEFAULT_LOCAL_ALL_SEARCH_ID = Integer.MIN_VALUE;
    private int categoryId;
    private String categoryName;
    private int count;
    private boolean isSelected;

    public static boolean isLocalConfigDefaultAllSearchItem(int i) {
        return i == DEFAULT_LOCAL_ALL_SEARCH_ID;
    }

    public int getCount() {
        return this.count;
    }

    public void setCount(int i) {
        this.count = i;
    }

    public String getCategoryName() {
        return this.categoryName;
    }

    public void setCategoryName(String str) {
        this.categoryName = str;
    }

    public int getCategoryId() {
        return this.categoryId;
    }

    public void setCategoryId(int i) {
        this.categoryId = i;
    }

    public g(int i, String str) {
        this.categoryId = i;
        this.categoryName = str;
    }

    public g(int i, String str, boolean z) {
        this.categoryId = i;
        this.categoryName = str;
        this.isSelected = z;
    }

    public g() {
    }

    public g(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("count")) {
                setCount(jSONObject.optInt("count"));
            }
            if (jSONObject.has(com.ximalaya.ting.android.host.xdcs.a.b.CATEGORYNAME)) {
                setCategoryName(jSONObject.optString(com.ximalaya.ting.android.host.xdcs.a.b.CATEGORYNAME));
            } else if (jSONObject.has("ebookCategoryName")) {
                setCategoryName(jSONObject.optString("ebookCategoryName"));
            } else if (jSONObject.has("liveRoomCategoryName")) {
                setCategoryName(jSONObject.optString("liveRoomCategoryName"));
            } else if (jSONObject.has("dubCategoryName")) {
                setCategoryName(jSONObject.optString("dubCategoryName"));
            }
            if (jSONObject.has("categoryId")) {
                setCategoryId(jSONObject.optInt("categoryId"));
                return;
            }
            if (jSONObject.has("ebookCategoryId")) {
                setCategoryId(jSONObject.optInt("ebookCategoryId"));
            } else if (jSONObject.has("liveRoomCategoryId")) {
                setCategoryId(jSONObject.optInt("liveRoomCategoryId"));
            } else if (jSONObject.has("dubCategoryId")) {
                setCategoryId(jSONObject.optInt("dubCategoryId"));
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public void setSelected(boolean z) {
        this.isSelected = z;
    }

    public boolean isSelected() {
        return this.isSelected;
    }

    public static g parse(String str) {
        JSONObject jSONObject;
        g gVar = null;
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException e) {
            e.printStackTrace();
            jSONObject = null;
        }
        if (jSONObject != null) {
            gVar = new g();
            if (jSONObject.has("count")) {
                gVar.setCount(jSONObject.optInt("count"));
            }
            if (jSONObject.has(com.ximalaya.ting.android.host.xdcs.a.b.CATEGORYNAME)) {
                gVar.setCategoryName(jSONObject.optString(com.ximalaya.ting.android.host.xdcs.a.b.CATEGORYNAME));
            } else if (jSONObject.has("ebookCategoryName")) {
                gVar.setCategoryName(jSONObject.optString("ebookCategoryName"));
            } else if (jSONObject.has("liveRoomCategoryName")) {
                gVar.setCategoryName(jSONObject.optString("liveRoomCategoryName"));
            }
            if (jSONObject.has("categoryId")) {
                gVar.setCategoryId(jSONObject.optInt("categoryId"));
            } else if (jSONObject.has("ebookCategoryId")) {
                gVar.setCategoryId(jSONObject.optInt("ebookCategoryId"));
            } else if (jSONObject.has("liveRoomCategoryId")) {
                gVar.setCategoryId(jSONObject.optInt("liveRoomCategoryId"));
            }
        }
        return gVar;
    }

    public static g createDefaultAllSearchFilterItem(boolean z) {
        g gVar = new g(DEFAULT_LOCAL_ALL_SEARCH_ID, DEFAULT_ALL_SEARCH_NAME);
        gVar.setSelected(z);
        return gVar;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof g)) {
            g gVar = (g) obj;
            return gVar.getCategoryId() == this.categoryId && TextUtils.equals(gVar.getCategoryName(), this.categoryName);
        }
        return super.equals(obj);
    }
}
