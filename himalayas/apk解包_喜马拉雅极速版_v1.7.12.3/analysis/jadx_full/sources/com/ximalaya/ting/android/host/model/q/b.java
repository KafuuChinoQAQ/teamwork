package com.ximalaya.ting.android.host.model.q;

import com.coloros.mcssdk.mode.Message;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class b<T> extends com.ximalaya.ting.android.host.model.e.b<T> {
    private List<d> categories;
    private String coverPath;
    private com.ximalaya.ting.android.host.model.r.a focusImageList;
    private com.ximalaya.ting.android.host.model.share.c shareData;
    private String shareUrl;
    private String subtitle;

    public b(String str, Class<T> cls, String str2) throws JSONException {
        super(str, cls, str2, true);
        JSONObject jSONObject = new JSONObject(str);
        setTitle(jSONObject.optString(Message.TITLE));
        this.subtitle = jSONObject.optString("subtitle");
        this.coverPath = jSONObject.optString("coverPath");
        if (jSONObject.has("shareContent")) {
            try {
                this.shareData = (com.ximalaya.ting.android.host.model.share.c) new Gson().fromJson(jSONObject.optString("shareContent"), (Class) com.ximalaya.ting.android.host.model.share.c.class);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        if (jSONObject.has("images")) {
            this.focusImageList = new com.ximalaya.ting.android.host.model.r.a(jSONObject.optString("images"));
        }
        if (jSONObject.has("categories")) {
            try {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("categories");
                if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                    return;
                }
                this.categories = new ArrayList();
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    this.categories.add(new d(jSONArrayOptJSONArray.optString(i)));
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public String getSubtitle() {
        return this.subtitle;
    }

    public void setSubtitle(String str) {
        this.subtitle = str;
    }

    public String getCoverPath() {
        return this.coverPath;
    }

    public void setCoverPath(String str) {
        this.coverPath = str;
    }

    public com.ximalaya.ting.android.host.model.r.a getFocusImageList() {
        return this.focusImageList;
    }

    public void setFocusImageList(com.ximalaya.ting.android.host.model.r.a aVar) {
        this.focusImageList = aVar;
    }

    public List<d> getCategories() {
        return this.categories;
    }

    public void setCategories(List<d> list) {
        this.categories = list;
    }

    public String getShareUrl() {
        return this.shareUrl;
    }

    public void setShareUrl(String str) {
        this.shareUrl = str;
    }

    public com.ximalaya.ting.android.host.model.share.c getShareData() {
        return this.shareData;
    }

    public void setShareData(com.ximalaya.ting.android.host.model.share.c cVar) {
        this.shareData = cVar;
    }
}
