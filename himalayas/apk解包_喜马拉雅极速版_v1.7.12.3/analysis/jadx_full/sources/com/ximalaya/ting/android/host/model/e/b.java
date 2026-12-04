package com.ximalaya.ting.android.host.model.e;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.xmutil.d;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class b<T> {
    private int categoryId;
    private int dubTrackUploadCount;
    private Object extraData;
    private boolean hasMore;
    private int hotCount;
    private boolean isDown;
    private boolean isShowDubTrack;
    private List<T> list;
    private int maxPageId;
    private String msg;
    private int pageId;
    private int pageSize;
    private Map<String, String> params;
    private int ret;
    private String title;
    private int totalCount;

    public Map<String, String> getParams() {
        return this.params;
    }

    public void setParams(Map<String, String> map) {
        this.params = map;
    }

    public static com.ximalaya.ting.android.opensdk.model.track.a toCommonTrackList(b bVar) {
        com.ximalaya.ting.android.opensdk.model.track.a<Track> aVarNewInstance = com.ximalaya.ting.android.opensdk.model.track.a.newInstance();
        aVarNewInstance.setParams(bVar.params);
        aVarNewInstance.setTracks(bVar.list);
        aVarNewInstance.setTotalPage(bVar.maxPageId);
        aVarNewInstance.setTotalCount(bVar.totalCount);
        return aVarNewInstance;
    }

    public void updateListModeBase(b bVar) {
        this.maxPageId = bVar.maxPageId;
        this.totalCount = bVar.totalCount;
        this.params = bVar.params;
        this.msg = bVar.msg;
        List<T> list = this.list;
        if (list != null) {
            list.addAll(bVar.list);
        } else {
            this.list = bVar.list;
        }
    }

    public void updateListModeBaseParams(b bVar) {
        this.maxPageId = bVar.maxPageId;
        this.totalCount = bVar.totalCount;
        this.pageId = bVar.pageId;
        this.params = bVar.params;
    }

    public b() {
        this.pageId = 1;
        this.list = new ArrayList();
    }

    public b(String str, Class<T> cls, String str2) throws JSONException {
        this(str, cls, str2, true);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public b(String str, Class<T> cls, String str2, boolean z) throws Exception {
        this.pageId = 1;
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.ret = jSONObject.optInt("ret");
            this.maxPageId = jSONObject.optInt("maxPageId", -1);
            if (jSONObject.has("totalCount")) {
                this.totalCount = jSONObject.optInt("totalCount", -1);
            } else if (jSONObject.has("total")) {
                this.totalCount = jSONObject.optInt("total", -1);
            } else if (jSONObject.has("totalSize")) {
                this.totalCount = jSONObject.optInt("totalSize", -1);
            } else if (jSONObject.has("count")) {
                this.totalCount = jSONObject.optInt("count", -1);
            }
            if (jSONObject.has("dubTrackUploadCount")) {
                this.dubTrackUploadCount = jSONObject.optInt("dubTrackUploadCount", 0);
            }
            if (jSONObject.has("isShowDubTrack")) {
                this.isShowDubTrack = jSONObject.optBoolean("isShowDubTrack", false);
            }
            if (jSONObject.has("page")) {
                this.pageId = jSONObject.optInt("page", -1);
            } else {
                this.pageId = jSONObject.optInt("pageId", -1);
            }
            if (jSONObject.has("rows")) {
                this.pageSize = jSONObject.optInt("rows", 20);
            } else {
                this.pageSize = jSONObject.optInt("pageSize", 20);
            }
            this.msg = jSONObject.optString("msg");
            this.isDown = jSONObject.optBoolean("isDown", true);
            this.title = jSONObject.optString("categoryTitle", "付费");
            if (jSONObject.has("recAlbumsPanelTitle")) {
                this.title = jSONObject.optString("recAlbumsPanelTitle");
            } else if (jSONObject.has("albumTitle")) {
                this.title = jSONObject.optString("albumTitle");
            }
            this.categoryId = jSONObject.optInt("categoryId", 33);
            String strOptString = jSONObject.optString(str2);
            if (!TextUtils.isEmpty(strOptString) && !"null".equals(strOptString)) {
                if (jSONObject.has("hasMore")) {
                    this.hasMore = jSONObject.optBoolean("hasMore");
                }
                JSONArray jSONArray = new JSONArray(strOptString);
                this.list = new ArrayList();
                for (int i = 0; i < jSONArray.length(); i++) {
                    Object objCreateInstance = createInstance(cls, jSONArray.optString(i), z);
                    if (objCreateInstance != null) {
                        this.list.add((T) objCreateInstance);
                    }
                }
                if (jSONObject.has("trackTotalCount")) {
                    this.extraData = Integer.valueOf(jSONObject.optInt("trackTotalCount", 0));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            d.i("getStringByUrlForOpenSDK", "getStringByUrlForOpen ListModeBase e = " + e.toString());
            throw e;
        }
    }

    public boolean isDown() {
        return this.isDown;
    }

    public void setDown(boolean z) {
        this.isDown = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> T createInstance(Class<T> cls, String str, boolean z) {
        T t = null;
        try {
            try {
                if (z) {
                    cls = (Class<T>) cls.getDeclaredConstructor(String.class).newInstance(str);
                    t = (T) cls;
                } else {
                    try {
                        cls = (Class<T>) new Gson().fromJson(str, (Class) cls);
                        t = (T) cls;
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                return t;
            } catch (Exception unused) {
                return (T) new Gson().fromJson(str, (Class) cls);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public int getRet() {
        return this.ret;
    }

    public void setRet(int i) {
        this.ret = i;
    }

    public int getMaxPageId() {
        return this.maxPageId;
    }

    public void setMaxPageId(int i) {
        this.maxPageId = i;
    }

    public int getTotalCount() {
        return this.totalCount;
    }

    public void setTotalCount(int i) {
        this.totalCount = i;
    }

    public int getPageId() {
        return this.pageId;
    }

    public void setPageId(int i) {
        this.pageId = i;
    }

    public int getPageSize() {
        return this.pageSize;
    }

    public void setPageSize(int i) {
        this.pageSize = i;
    }

    public List<T> getList() {
        return this.list;
    }

    public void setList(List<T> list) {
        this.list = list;
    }

    public String getMsg() {
        return this.msg;
    }

    public void setMsg(String str) {
        this.msg = str;
    }

    public int getCategoryId() {
        return this.categoryId;
    }

    public void setCategoryId(int i) {
        this.categoryId = i;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public Object getExtraData() {
        return this.extraData;
    }

    public void setExtraData(Object obj) {
        this.extraData = obj;
    }

    public boolean isHasMore() {
        return this.hasMore;
    }

    public void setHasMore(boolean z) {
        this.hasMore = z;
    }

    public int getDubTrackUploadCount() {
        return this.dubTrackUploadCount;
    }

    public void setDubTrackUploadCount(int i) {
        this.dubTrackUploadCount = i;
    }

    public boolean isShowDubTrack() {
        return this.isShowDubTrack;
    }

    public void setShowDubTrack(boolean z) {
        this.isShowDubTrack = z;
    }

    public int getHotCount() {
        return this.hotCount;
    }

    public void setHotCount(int i) {
        this.hotCount = i;
    }
}
