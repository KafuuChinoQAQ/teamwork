package com.ximalaya.ting.android.host.util.a;

import com.ximalaya.ting.android.host.model.album.AlbumM;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    public static int f(AlbumM albumM) {
        if (albumM == null) {
            return 0;
        }
        if (albumM.isVipFree() || albumM.getVipFreeType() == 1) {
            return 1;
        }
        return albumM.isPaid() ? 2 : 0;
    }
}
