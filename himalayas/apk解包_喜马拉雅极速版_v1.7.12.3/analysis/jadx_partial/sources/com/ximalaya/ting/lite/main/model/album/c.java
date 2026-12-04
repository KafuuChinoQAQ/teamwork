package com.ximalaya.ting.lite.main.model.album;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    public g albumMList;
    public com.ximalaya.ting.lite.main.album.b.a dataPool;
    public boolean isRefreshing;
    private Context mContext;

    public c(Context context, g gVar) {
        this.mContext = context;
        this.albumMList = gVar;
        this.dataPool = new com.ximalaya.ting.lite.main.album.b.a(context, gVar);
    }
}
