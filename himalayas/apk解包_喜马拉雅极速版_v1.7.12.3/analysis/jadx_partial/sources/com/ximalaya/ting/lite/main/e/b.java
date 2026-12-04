package com.ximalaya.ting.lite.main.e;

import android.app.Activity;
import com.ximalaya.ting.android.framework.g.g;
import com.ximalaya.ting.android.host.manager.share.i;
import com.ximalaya.ting.android.host.manager.share.k;
import com.ximalaya.ting.android.host.model.album.AlbumM;
import com.ximalaya.ting.android.opensdk.model.track.Track;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    public static com.ximalaya.ting.android.host.manager.share.d a(Activity activity, AlbumM albumM, int i) {
        if (albumM != null && albumM.getStatus() == 2) {
            g.jt(com.ximalaya.ting.android.a.a.i.main_album_offsale_tip);
            return null;
        }
        k kVar = new k(i);
        kVar.c(albumM);
        return new i(activity, kVar).Yg();
    }

    public static com.ximalaya.ting.android.host.manager.share.d a(Activity activity, Track track, int i, int i2) {
        return a(activity, track, i, i2, null);
    }

    public static com.ximalaya.ting.android.host.manager.share.d a(Activity activity, Track track, int i, int i2, i.a aVar) {
        if (track != null && track.getTrackStatus() == 2) {
            g.jt(com.ximalaya.ting.android.a.a.i.main_track_offsale_tip);
            return null;
        }
        k kVar = new k(i);
        kVar.ciz = track;
        return new i(activity, kVar, aVar).kD(i2);
    }

    public static com.ximalaya.ting.android.host.manager.share.d a(Activity activity, Track track, int i) {
        return a(activity, track, i, 4);
    }

    public static void a(Activity activity, Track track, String str, int i) {
        if (track != null && track.getTrackStatus() == 2) {
            g.jt(com.ximalaya.ting.android.a.a.i.main_track_offsale_tip);
            return;
        }
        k kVar = new k(i, str);
        kVar.ciz = track;
        new i(activity, kVar, false).OT();
    }
}
