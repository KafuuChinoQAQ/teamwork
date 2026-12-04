package com.ximalaya.ting.android.host.data.model.a;

import com.coloros.mcssdk.mode.Message;
import com.ximalaya.ting.android.host.model.album.AlbumM;
import com.ximalaya.ting.android.host.xdcs.a.b;
import com.ximalaya.ting.android.xmutil.d;
import com.ximalaya.ting.lite.main.model.album.h;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    public static final int MODULE_CALCDIMENSION = 3;
    public static final int MODULE_FILTER = 11;
    public static final int MODULE_GROUP_RANK = 10;
    public static final int MODULE_GUESSLIKE = 1;
    public static final int MODULE_KEYWORD = 6;
    public static final int MODULE_LISTEN_CALENDAR = 13;
    public static final int MODULE_METADATA = 7;
    public static final int MODULE_RADIO = 8;
    public static final int MODULE_RANKLIST = 2;
    public static final int MODULE_TAG = 5;
    public static final int MODULE_TANHULU_ONE = 14;
    public static final int MODULE_TANHULU_TWO = 15;
    public static final int MODULE_TINGLIST = 4;
    public static final int MOUDLE_MEMBERLIST = 9;
    private int categoryId;
    private String contentType;
    public String coverPath;
    private boolean hasMore;
    private int keywordId;
    private String keywordName;
    private List<AlbumM> list;
    private int maxPageId;
    private int moduleType;
    private int pageSize;
    private int ret;
    public String subtitle;
    private String tagName;
    private String title;
    private int totalCount;

    public a() {
    }

    public a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.hasMore = jSONObject.optBoolean("hasMore", false);
            this.maxPageId = jSONObject.optInt("maxPageId");
            this.ret = jSONObject.optInt("ret", -1);
            this.title = jSONObject.optString(Message.TITLE, "");
            setPageSize(jSONObject.optInt("pageSize", 0));
            setCategoryId(jSONObject.optInt("categoryId", 0));
            setTagName(jSONObject.optString("tagName", ""));
            setModuleType(jSONObject.optInt(b.MODULE_TYPE, 5));
            setKeywordId(jSONObject.optInt(h.RECOMMEND_KEYWORD_ID));
            setKeywordName(jSONObject.optString("keywordName"));
            this.subtitle = jSONObject.optString("subtitle");
            this.coverPath = jSONObject.optString("coverPath");
            this.list = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("list");
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    if (this.moduleType != 8 && this.moduleType != 9 && this.moduleType != 2 && this.moduleType != 11 && this.moduleType != 10 && this.moduleType != 13 && this.moduleType != 14 && this.moduleType != 15) {
                        AlbumM albumM = new AlbumM(jSONArrayOptJSONArray.getString(i));
                        albumM.setCategoryId(getCategoryId());
                        this.list.add(albumM);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            d.e("mark", com.ximalaya.ting.android.player.a.d.r(e));
        }
    }

    public String getKeywordName() {
        return this.keywordName;
    }

    public void setKeywordName(String str) {
        this.keywordName = str;
    }

    public int getKeywordId() {
        return this.keywordId;
    }

    public void setKeywordId(int i) {
        this.keywordId = i;
    }

    public boolean isHasMore() {
        return this.hasMore;
    }

    public void setHasMore(boolean z) {
        this.hasMore = z;
    }

    public List<AlbumM> getList() {
        return this.list;
    }

    public void setList(List<AlbumM> list) {
        this.list = list;
    }

    public int getRet() {
        return this.ret;
    }

    public void setRet(int i) {
        this.ret = i;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public int getPageSize() {
        return this.pageSize;
    }

    public void setPageSize(int i) {
        this.pageSize = i;
    }

    public int getCategoryId() {
        return this.categoryId;
    }

    public void setCategoryId(int i) {
        this.categoryId = i;
    }

    public String getTagName() {
        return this.tagName;
    }

    public void setTagName(String str) {
        this.tagName = str;
    }

    public int getModuleType() {
        return this.moduleType;
    }

    public void setModuleType(int i) {
        this.moduleType = i;
    }

    public int getMaxPageId() {
        return this.maxPageId;
    }

    public void setMaxPageId(int i) {
        this.maxPageId = i;
    }

    public String getContentType() {
        return this.contentType;
    }

    public void setContentType(String str) {
        this.contentType = str;
    }

    public int getTotalCount() {
        return this.totalCount;
    }

    public void setTotalCount(int i) {
        this.totalCount = i;
    }
}
