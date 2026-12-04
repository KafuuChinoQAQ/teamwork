package com.ximalaya.ting.android.host.model.ad;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes2.dex */
public class l {
    private List<h> itemAds;

    public List<h> getItemAds() {
        return this.itemAds;
    }

    public void setItemAds(List<h> list) {
        this.itemAds = list;
    }

    public l initItemAds(JSONArray jSONArray) {
        if (jSONArray != null && jSONArray.length() > 0) {
            this.itemAds = new ArrayList(jSONArray.length());
            for (int i = 0; i < jSONArray.length(); i++) {
                this.itemAds.add(new h().initBubbleAd(jSONArray.optJSONObject(i)));
            }
        }
        return this;
    }
}
