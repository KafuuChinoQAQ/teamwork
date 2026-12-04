package com.ximalaya.ting.lite.main.album.a;

import com.ximalaya.ting.lite.main.base.adapter.mulitviewtype.c;
import com.ximalaya.ting.lite.main.model.album.i;

/* JADX INFO: loaded from: classes2.dex */
public interface b {

    public enum a {
        CLICK,
        UNINTERESTED
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.album.a.b$b, reason: collision with other inner class name */
    public enum EnumC0301b {
        ALBUM,
        TRACK
    }

    void a(EnumC0301b enumC0301b, long j, a aVar, long j2, i iVar, c cVar);
}
