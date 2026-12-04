package com.ximalaya.ting.lite.main.model.album;

import android.text.TextUtils;
import com.coloros.mcssdk.mode.Message;
import com.google.gson.Gson;
import com.ximalaya.ting.android.host.model.ad.BannerModel;
import com.ximalaya.ting.android.host.model.ad.p;
import com.ximalaya.ting.android.host.model.live.PersonalLiveM;
import com.ximalaya.ting.android.host.model.track.TrackM;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class h {
    public static final String ALBUM_INFO_TYPE_PLAY_OR_SCORE = "play_or_score";
    public static final String ALBUM_INFO_TYPE_UPDATE = "update";
    public static final String HAS_NEW_FOCUS_AB = "c";
    public static final String RECOMMEND_CATEGORY_ID = "categoryId";
    public static final String RECOMMEND_DIRECTION_COLUMN = "column";
    public static final String RECOMMEND_DIRECTION_ROW = "row";
    public static final String RECOMMEND_KEYWORD_ID = "keywordId";
    public static final String RECOMMEND_SUB_CATEGORY_ID = "subcategoryId";
    public static final String RECOMMEND_TARGET_GROUP_ID = "groupId";
    public static final String RECOMMEND_TYPE_AD = "ad";
    public static final String RECOMMEND_TYPE_BOUTIQUE_HOT = "recommendBoutiqueHot";
    public static final String RECOMMEND_TYPE_CATEGORIESFOREXPLORE = "categoriesForExplore";
    public static final String RECOMMEND_TYPE_CATEGORIESFORLONG = "categoriesForLong";
    public static final String RECOMMEND_TYPE_CATEGORIESFORSHORT = "categoriesForShort";
    public static final String RECOMMEND_TYPE_CITYCATEGORY = "cityCategory";
    public static final String RECOMMEND_TYPE_FOCUS = "focus";
    public static final String RECOMMEND_TYPE_GUSSYOULIKE = "guessYouLike";
    public static final String RECOMMEND_TYPE_HEADLINE = "topBuzz";
    public static final String RECOMMEND_TYPE_KEYWORD = "keyword";
    public static final String RECOMMEND_TYPE_LIVE = "live";
    public static final String RECOMMEND_TYPE_NEW_USER_FOCUS = "newUserFocus";
    public static final String RECOMMEND_TYPE_ONE_KEY_LISTEN = "oneKeyListen";
    public static final String RECOMMEND_TYPE_PAIDCATEGORY = "paidCategory";
    public static final String RECOMMEND_TYPE_PLAYLIST = "playlist";
    public static final String RECOMMEND_TYPE_RECOMMENDALBUM = "recommendAlbum";
    public static final String RECOMMEND_TYPE_SQUARE = "square";
    public static final String RECOMMEND_TYPE_SUBCATEGORIESFORLONG = "subCategoriesForLong";
    public static final String RECOMMEND_TYPE_SUBCATEGORIESFORSHORT = "subCategoriesForShort";
    public static final String RECOMMEND_TYPE_WEIKE = "microLesson";
    private boolean bottomHasMore;
    private int categoryId;
    private int currentLoopCount = -1;
    private String direction;
    private boolean hasMore;
    private int indexOfList;
    private List<Object> keywords;
    private List list;
    private int loopCount;
    private k mRefreshDataPool;
    private String moduleType;
    private String recEntranceName;
    private String recIting;
    private Set<Long> requestDataIds;
    private boolean showInterestCard;
    private Map<String, Integer> target;
    private String title;

    public h() {
    }

    public h(h hVar) {
        this.moduleType = hVar.moduleType;
        this.direction = hVar.direction;
        this.loopCount = hVar.loopCount;
        this.title = hVar.title;
        this.hasMore = hVar.hasMore;
        this.bottomHasMore = hVar.bottomHasMore;
        this.target = hVar.target;
        this.indexOfList = hVar.indexOfList;
        this.showInterestCard = hVar.showInterestCard;
        this.categoryId = hVar.categoryId;
    }

    public static h parseData(JSONObject jSONObject, Gson gson) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        if (jSONObject == null || gson == null) {
            return null;
        }
        h hVar = new h();
        hVar.setModuleType(jSONObject.optString(com.ximalaya.ting.android.host.xdcs.a.b.MODULE_TYPE));
        hVar.setDirection(jSONObject.optString("direction"));
        hVar.setLoopCount(jSONObject.optInt("loopCount"));
        hVar.setTitle(jSONObject.optString(Message.TITLE));
        hVar.setBottomHasMore(jSONObject.optBoolean("bottomHasMore"));
        hVar.setHasMore(jSONObject.optBoolean("hasMore"));
        hVar.setShowInterestCard(jSONObject.optBoolean("showInterestCard"));
        hVar.setCategoryId(jSONObject.optInt("categoryId"));
        hVar.setRecIting(jSONObject.optString("recIting"));
        hVar.setRecEntranceName(jSONObject.optString("recEntranceName"));
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("target");
        if (jSONObjectOptJSONObject3 != null) {
            HashMap map = new HashMap();
            if (jSONObjectOptJSONObject3.has("categoryId")) {
                map.put("categoryId", Integer.valueOf(jSONObjectOptJSONObject3.optInt("categoryId")));
            } else if (jSONObjectOptJSONObject3.has(RECOMMEND_SUB_CATEGORY_ID)) {
                map.put(RECOMMEND_SUB_CATEGORY_ID, Integer.valueOf(jSONObjectOptJSONObject3.optInt(RECOMMEND_SUB_CATEGORY_ID)));
            }
            if (jSONObjectOptJSONObject3.has(RECOMMEND_KEYWORD_ID)) {
                map.put(RECOMMEND_KEYWORD_ID, Integer.valueOf(jSONObjectOptJSONObject3.optInt(RECOMMEND_KEYWORD_ID)));
            }
            if (jSONObjectOptJSONObject3.has(RECOMMEND_TARGET_GROUP_ID)) {
                try {
                    map.put(RECOMMEND_TARGET_GROUP_ID, Integer.valueOf(jSONObjectOptJSONObject3.optInt(RECOMMEND_TARGET_GROUP_ID)));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            hVar.setTarget(map);
        }
        if (jSONObject.has("list")) {
            List arrayList = new ArrayList();
            String moduleType = hVar.getModuleType();
            int i = 0;
            if (RECOMMEND_TYPE_FOCUS.equals(moduleType)) {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("list");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0 && (jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(0)) != null) {
                    long jOptLong = jSONObjectOptJSONObject2.optLong("responseId");
                    List list = (List) new Gson().fromJson(jSONObjectOptJSONObject2.optString("data"), new com.google.gson.c.a<List<BannerModel>>() { // from class: com.ximalaya.ting.lite.main.model.album.h.1
                    }.getType());
                    if (!com.ximalaya.ting.android.host.util.a.l.c(list)) {
                        for (Object obj : list) {
                            if (obj instanceof BannerModel) {
                                ((BannerModel) obj).setResponseId(jOptLong);
                            }
                        }
                    }
                    arrayList = list;
                }
            } else if (RECOMMEND_TYPE_SQUARE.equals(moduleType)) {
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("list");
                if (jSONArrayOptJSONArray2 != null) {
                    while (i < jSONArrayOptJSONArray2.length()) {
                        arrayList.add(new RecommendDiscoveryM(jSONArrayOptJSONArray2.optJSONObject(i)));
                        i++;
                    }
                }
            } else if ("guessYouLike".equals(moduleType) || RECOMMEND_TYPE_PAIDCATEGORY.equals(moduleType) || RECOMMEND_TYPE_CITYCATEGORY.equals(moduleType) || RECOMMEND_TYPE_CATEGORIESFORLONG.equals(moduleType) || RECOMMEND_TYPE_CATEGORIESFORSHORT.equals(moduleType) || RECOMMEND_TYPE_CATEGORIESFOREXPLORE.equals(moduleType) || RECOMMEND_TYPE_SUBCATEGORIESFORLONG.equals(moduleType) || RECOMMEND_TYPE_SUBCATEGORIESFORSHORT.equals(moduleType) || RECOMMEND_TYPE_RECOMMENDALBUM.equals(moduleType) || RECOMMEND_TYPE_PLAYLIST.equals(moduleType) || RECOMMEND_TYPE_KEYWORD.equals(moduleType)) {
                JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("list");
                if (jSONArrayOptJSONArray3 != null) {
                    while (i < jSONArrayOptJSONArray3.length()) {
                        AlbumMInMain albumMInMain = new AlbumMInMain();
                        int i2 = i + 1;
                        albumMInMain.setIndexOfList(i2);
                        try {
                            albumMInMain.parseAlbum(jSONArrayOptJSONArray3.optJSONObject(i));
                        } catch (JSONException e2) {
                            e2.printStackTrace();
                        }
                        arrayList.add(albumMInMain);
                        i = i2;
                    }
                }
            } else if ("live".equals(moduleType)) {
                JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray("list");
                if (jSONArrayOptJSONArray4 != null) {
                    while (i < jSONArrayOptJSONArray4.length()) {
                        PersonalLiveM personalLiveM = new PersonalLiveM(jSONArrayOptJSONArray4.optString(i));
                        i++;
                        personalLiveM.setIndexOfList(i);
                        arrayList.add(personalLiveM);
                    }
                }
            } else if (RECOMMEND_TYPE_HEADLINE.equals(moduleType)) {
                JSONArray jSONArrayOptJSONArray5 = jSONObject.optJSONArray("list");
                if (jSONArrayOptJSONArray5 != null) {
                    while (i < jSONArrayOptJSONArray5.length()) {
                        try {
                            arrayList.add(new TrackM(jSONArrayOptJSONArray5.optString(i)));
                        } catch (Exception e3) {
                            e3.printStackTrace();
                        }
                        i++;
                    }
                }
            } else if (RECOMMEND_TYPE_WEIKE.equals(moduleType)) {
                JSONArray jSONArrayOptJSONArray6 = jSONObject.optJSONArray("list");
                if (jSONArrayOptJSONArray6 != null) {
                    while (i < jSONArrayOptJSONArray6.length()) {
                        arrayList.add(new com.ximalaya.ting.android.host.model.w.a(jSONArrayOptJSONArray6.optString(i)));
                        i++;
                    }
                }
            } else if (RECOMMEND_TYPE_NEW_USER_FOCUS.equals(moduleType)) {
                JSONArray jSONArrayOptJSONArray7 = jSONObject.optJSONArray("list");
                if (jSONArrayOptJSONArray7 != null && jSONArrayOptJSONArray7.length() > 0 && (jSONObjectOptJSONObject = jSONArrayOptJSONArray7.optJSONObject(0)) != null) {
                    List list2 = (List) new Gson().fromJson(jSONObjectOptJSONObject.optString("data"), new com.google.gson.c.a<List<p>>() { // from class: com.ximalaya.ting.lite.main.model.album.h.2
                    }.getType());
                    if (!com.ximalaya.ting.android.host.util.a.l.c(list2)) {
                        for (Object obj2 : list2) {
                            if (obj2 instanceof p) {
                                BannerModel bannerModel = new BannerModel();
                                bannerModel.setNewUserBannerModel((p) obj2);
                                arrayList.add(bannerModel);
                            }
                        }
                    }
                }
            } else {
                JSONArray jSONArrayOptJSONArray8 = jSONObject.optJSONArray("list");
                if (jSONArrayOptJSONArray8 != null) {
                    while (i < jSONArrayOptJSONArray8.length()) {
                        AlbumMInMain albumMInMain2 = new AlbumMInMain();
                        int i3 = i + 1;
                        albumMInMain2.setIndexOfList(i3);
                        try {
                            albumMInMain2.parseAlbum(jSONArrayOptJSONArray8.optJSONObject(i));
                        } catch (JSONException e4) {
                            e4.printStackTrace();
                        }
                        arrayList.add(albumMInMain2);
                        i = i3;
                    }
                }
            }
            hVar.setList(arrayList);
        }
        return hVar;
    }

    public String getModuleType() {
        return this.moduleType;
    }

    public void setModuleType(String str) {
        this.moduleType = str;
    }

    public String getDirection() {
        if (RECOMMEND_TYPE_RECOMMENDALBUM.equals(this.moduleType) || RECOMMEND_TYPE_PLAYLIST.equals(this.moduleType)) {
            return RECOMMEND_DIRECTION_COLUMN;
        }
        if ("live".equals(this.moduleType) || RECOMMEND_TYPE_ONE_KEY_LISTEN.equals(this.moduleType) || RECOMMEND_TYPE_WEIKE.equals(this.moduleType)) {
            return RECOMMEND_DIRECTION_ROW;
        }
        return (TextUtils.isEmpty(this.direction) && ("guessYouLike".equals(this.moduleType) || RECOMMEND_TYPE_PAIDCATEGORY.equals(this.moduleType) || RECOMMEND_TYPE_CITYCATEGORY.equals(this.moduleType) || RECOMMEND_TYPE_CATEGORIESFORLONG.equals(this.moduleType) || RECOMMEND_TYPE_CATEGORIESFORSHORT.equals(this.moduleType) || RECOMMEND_TYPE_CATEGORIESFOREXPLORE.equals(this.moduleType) || RECOMMEND_TYPE_SUBCATEGORIESFORLONG.equals(this.moduleType) || RECOMMEND_TYPE_SUBCATEGORIESFORSHORT.equals(this.moduleType) || RECOMMEND_TYPE_KEYWORD.equals(this.moduleType))) ? RECOMMEND_DIRECTION_ROW : this.direction;
    }

    private void setDirection(String str) {
        this.direction = str;
    }

    public int getLoopCount() {
        return this.loopCount;
    }

    private void setLoopCount(int i) {
        this.loopCount = i;
        this.currentLoopCount = i;
    }

    public String getTitle() {
        return this.title;
    }

    private void setTitle(String str) {
        this.title = str;
    }

    public boolean isHasMore() {
        return this.hasMore;
    }

    private void setHasMore(boolean z) {
        this.hasMore = z;
    }

    public boolean isBottomHasMore() {
        return this.bottomHasMore;
    }

    private void setBottomHasMore(boolean z) {
        this.bottomHasMore = z;
    }

    public List getList() {
        return this.list;
    }

    public void setList(List list) {
        this.list = list;
    }

    public Map<String, Integer> getTarget() {
        return this.target;
    }

    private void setTarget(Map<String, Integer> map) {
        this.target = map;
    }

    public int getIndexOfList() {
        return this.indexOfList;
    }

    public void setIndexOfList(int i) {
        this.indexOfList = i;
    }

    public boolean isShowInterestCard() {
        return this.showInterestCard;
    }

    private void setShowInterestCard(boolean z) {
        this.showInterestCard = z;
    }

    public void setKeywords(List<Object> list) {
        this.keywords = list;
    }

    public List<Object> getKeywords() {
        return this.keywords;
    }

    public int getCategoryId() {
        return this.categoryId;
    }

    public void setCategoryId(int i) {
        this.categoryId = i;
    }

    public int getCurrentLoopCount() {
        return this.currentLoopCount;
    }

    public void setCurrentLoopCount(int i) {
        this.currentLoopCount = i;
    }

    public Set<Long> getRequestDataIds() {
        return this.requestDataIds;
    }

    public void setRequestDataIds(Set<Long> set) {
        this.requestDataIds = set;
    }

    public k getRefreshDataPool() {
        return this.mRefreshDataPool;
    }

    public void setRefreshDataPool(k kVar) {
        this.mRefreshDataPool = kVar;
    }

    public String getRecIting() {
        return this.recIting;
    }

    public void setRecIting(String str) {
        this.recIting = str;
    }

    public String getRecEntranceName() {
        return this.recEntranceName;
    }

    public void setRecEntranceName(String str) {
        this.recEntranceName = str;
    }
}
