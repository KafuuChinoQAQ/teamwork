package com.ximalaya.ting.lite.model;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class e {

    @com.google.gson.a.c("albumCount")
    private int albumCount;

    @com.google.gson.a.c("albumGlobalOffSet")
    private int albumGlobalOffSet;

    @com.google.gson.a.c("albumLocalOffSet")
    private int albumLocalOffSet;

    public int getAlbumGlobalOffSet() {
        return this.albumGlobalOffSet;
    }

    public void setAlbumGlobalOffSet(int i) {
        this.albumGlobalOffSet = i;
    }

    public int getAlbumCount() {
        return this.albumCount;
    }

    public void setAlbumCount(int i) {
        this.albumCount = i;
    }

    public int getAlbumLocalOffSet() {
        return this.albumLocalOffSet;
    }

    public void setAlbumLocalOffSet(int i) {
        this.albumLocalOffSet = i;
    }

    public static e parse(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            e eVar = new e();
            eVar.setAlbumCount(jSONObject.optInt("albumCount"));
            eVar.setAlbumGlobalOffSet(jSONObject.optInt("albumGlobalOffSet"));
            eVar.setAlbumLocalOffSet(jSONObject.optInt("albumLocalOffSet"));
            return eVar;
        } catch (Exception e) {
            com.ximalaya.ting.android.xmutil.d.e(e);
            return null;
        }
    }
}
