package com.ximalaya.ting.android.host.model.search;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class SearchHotList implements Parcelable {
    public static final Parcelable.Creator<SearchHotList> CREATOR = new Parcelable.Creator<SearchHotList>() { // from class: com.ximalaya.ting.android.host.model.search.SearchHotList.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SearchHotList createFromParcel(Parcel parcel) {
            return new SearchHotList(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SearchHotList[] newArray(int i) {
            return new SearchHotList[i];
        }
    };
    private List<e> categorys;
    private List<SearchHotWord> hotWordResultList;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    protected SearchHotList(Parcel parcel) {
        this.hotWordResultList = parcel.createTypedArrayList(SearchHotWord.CREATOR);
    }

    public List<SearchHotWord> getHotWordResultList() {
        return this.hotWordResultList;
    }

    public void setHotWordResultList(List<SearchHotWord> list) {
        this.hotWordResultList = list;
    }

    public List<e> getCategorys() {
        return this.categorys;
    }

    public void setCategorys(List<e> list) {
        this.categorys = list;
    }

    public SearchHotList() {
    }

    public SearchHotList(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.hotWordResultList = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("hotWordResultList");
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    this.hotWordResultList.add((SearchHotWord) new Gson().fromJson(jSONArrayOptJSONArray.getString(i), SearchHotWord.class));
                }
            }
            this.categorys = new ArrayList();
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray(com.ximalaya.ting.android.host.xdcs.a.b.CATEGORY);
            if (jSONArrayOptJSONArray2 != null) {
                for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                    this.categorys.add(new e(jSONArrayOptJSONArray2.getString(i2)));
                }
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.hotWordResultList);
    }
}
