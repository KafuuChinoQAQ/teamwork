package com.ximalaya.ting.lite.main.model.album;

import com.google.gson.Gson;
import com.ximalaya.ting.android.opensdk.model.advertis.Advertis;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class i {
    public static final String RECOMMEND_HOT_COMMENT = "HOT_COMMENT";
    public static final String RECOMMEND_INTEREST_CARD = "INTEREST_CARD";
    public static final String RECOMMEND_ITEM_ALBUM = "ALBUM";
    public static final String RECOMMEND_ITEM_COLLECTION = "COLLECTION";
    public static final String RECOMMEND_ITEM_CUSTOMIZE_SELF_RENDERING_AD_BIG = "customize_self_rendering_ad_big";
    public static final String RECOMMEND_ITEM_CUSTOMIZE_SELF_RENDERING_AD_SMALL = "customize_self_rendering_ad_small";
    public static final String RECOMMEND_ITEM_LIVE = "LIVE";
    public static final String RECOMMEND_ITEM_MODULE = "MODULE";
    public static final String RECOMMEND_ITEM_TRACK = "TRACK";
    public static final String RECOMMEND_LAST_SEEN_HERE = "LAST_SEEN_HERE";
    public static final String RECOMMEND_NEW_SPECIAL = "NEW_SPECIAL";
    public static final String RECOMMEND_ONE_KEY_LISTEN = "ONE_KEY_LISTEN_SCENE";
    public static final String RECOMMEND_SPECIAL = "SPECIAL";
    public static final String RECOMMEND_TYPE_LOCAL_AD_CUSTOM = "localAdCustom";
    public static final String RECOMMEND_TYPE_LOCAL_AD_CUSTOM_STYLE3 = "localAdCustomStyle3";
    public static final String RECOMMEND_TYPE_LOCAL_REAL_TIME_RECOMMEND = "localRealTimeRecommend";
    public static final String RECOMMEND_VIDEO = "VIDEO";
    private Object item;
    private String itemType;
    private int pageId;
    private String srcTitle;
    private long tabId;

    public static i parseJson(JSONObject jSONObject, Gson gson) {
        try {
            i iVar = new i();
            if (jSONObject != null) {
                iVar.setItemType(jSONObject.optString(com.ximalaya.ting.android.host.xdcs.a.b.ITEM_TYPE));
                switch (iVar.getItemType()) {
                    case "TRACK":
                        iVar.setItem(new RecommendTrackItem(jSONObject.optString(com.ximalaya.ting.android.host.xdcs.a.b.ITEM)));
                        return iVar;
                    case "ALBUM":
                        iVar.setItem(new RecommendAlbumItem(jSONObject.optString(com.ximalaya.ting.android.host.xdcs.a.b.ITEM)));
                        return iVar;
                    default:
                        return null;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public static List<i> parseRecommendItemList(JSONArray jSONArray) {
        return parseRecommendItemList(jSONArray, null);
    }

    public static List<i> parseRecommendItemList(JSONArray jSONArray, String str) {
        Gson gson = new Gson();
        ArrayList arrayList = new ArrayList();
        h.HAS_NEW_FOCUS_AB.equals(str);
        if (jSONArray != null && jSONArray.length() > 0) {
            for (int i = 0; i < jSONArray.length(); i++) {
                i json = parseJson(jSONArray.optJSONObject(i), gson);
                if (json != null) {
                    arrayList.add(json);
                }
            }
        }
        return arrayList;
    }

    public static i newLastSeenHereItem(int i) {
        i iVar = new i();
        iVar.setItemType(RECOMMEND_LAST_SEEN_HERE);
        iVar.setPageId(i);
        return iVar;
    }

    public String getItemType() {
        return this.itemType;
    }

    public void setItemType(String str) {
        this.itemType = str;
    }

    public Object getItem() {
        return this.item;
    }

    public void setItem(Object obj) {
        this.item = obj;
    }

    public String getSrcTitle() {
        return this.srcTitle;
    }

    public void setSrcTitle(String str) {
        this.srcTitle = str;
    }

    public int getPageId() {
        return this.pageId;
    }

    public void setPageId(int i) {
        this.pageId = i;
    }

    public long getTabId() {
        return this.tabId;
    }

    public void setTabId(long j) {
        this.tabId = j;
    }

    public i() {
    }

    public i(com.ximalaya.ting.android.host.model.ad.o oVar) {
        this.item = oVar;
        if (oVar == null || oVar.getAdvertis() == null) {
            return;
        }
        Advertis advertis = oVar.getAdvertis();
        if (advertis.getShowstyle() == 7) {
            this.itemType = com.ximalaya.ting.lite.main.home.manager.d.axz();
        } else if (advertis.getShowstyle() == 37) {
            this.itemType = com.ximalaya.ting.lite.main.home.manager.d.axA();
        }
    }

    public i(com.ximalaya.ting.android.host.model.l.b.a aVar) {
        this.item = aVar;
        this.itemType = RECOMMEND_TYPE_LOCAL_AD_CUSTOM;
    }
}
