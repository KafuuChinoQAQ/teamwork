package com.ximalaya.ting.android.host.manager.request;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    public static void a(int i, com.ximalaya.ting.android.host.data.model.e.b bVar) {
        if (i == 0 || bVar == null || i != 998) {
            return;
        }
        bVar.setUrl("http://m.ximalaya.com/business-vip-presale-web/speed/product/page/ts-" + System.currentTimeMillis() + "?orderSource=speed_UnlimitedDownload_EpisodesAlbumPage_LimitedDownloadAlert");
    }
}
