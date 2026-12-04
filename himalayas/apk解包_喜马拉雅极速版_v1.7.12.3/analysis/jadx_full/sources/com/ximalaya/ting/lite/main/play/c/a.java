package com.ximalaya.ting.lite.main.play.c;

import android.view.View;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.host.util.a.h;
import com.ximalaya.ting.android.host.xdcs.a.b;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.xmtrace.g;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    public static void a(View view, Track track) {
        Object tag;
        long dataId;
        if (view == null || (tag = view.getTag()) == null || !(tag instanceof Integer)) {
            return;
        }
        long albumId = 0;
        if (track != null) {
            dataId = track.getDataId();
            if (track.getAlbum() != null) {
                albumId = track.getAlbum().getAlbumId();
            }
        } else {
            dataId = 0;
        }
        int iIntValue = ((Integer) tag).intValue();
        new g.j().K(12744, "vipTips").bj("currPage", "playPage").bj("currItem", b.ITEM_BUTTON).bj("vipTipsType", iIntValue + "").bj("currItemId", oa(iIntValue)).bj(b.TRACK_ID, dataId + "").bj(b.ALBUMID, albumId + "").ath();
    }

    public static void b(View view, Track track) {
        Object tag;
        if (view == null || (tag = view.getTag()) == null || !(tag instanceof Integer)) {
            return;
        }
        b(((Integer) tag).intValue(), view, track);
    }

    public static void b(int i, View view, Track track) {
        long dataId;
        if (view == null) {
            return;
        }
        view.setTag(Integer.valueOf(i));
        long albumId = 0;
        if (track != null) {
            dataId = track.getDataId();
            if (track.getAlbum() != null) {
                albumId = track.getAlbum().getAlbumId();
            }
        } else {
            dataId = 0;
        }
        new g.j().nl(12743).mO("exposure").bj(b.MODULE_TYPE, "vipTips").bj("vipTipsType", i + "").bj(b.TRACK_ID, dataId + "").bj(b.ALBUMID, albumId + "").ath();
    }

    private static String oa(int i) {
        switch (i) {
            case 1:
            case 2:
            case 4:
                return "购买";
            case 3:
            case 5:
                return h.eq(BaseApplication.getMyApplicationContext()) ? "打开" : "下载";
            default:
                return "";
        }
    }
}
