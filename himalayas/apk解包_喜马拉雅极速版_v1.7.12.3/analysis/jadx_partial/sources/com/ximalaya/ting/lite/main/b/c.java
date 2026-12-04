package com.ximalaya.ting.lite.main.b;

import android.support.v4.app.j;
import com.ximalaya.ting.android.opensdk.model.history.HistoryModel;
import com.ximalaya.ting.android.opensdk.model.live.radio.Radio;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.lite.main.history.dialog.LiteNoSupportDialogFragment;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    private static final org.a.a.a.InterfaceC0333a aJs = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;
    private static final org.a.a.a.InterfaceC0333a bsq = null;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("LiteNoSupportManager.java", c.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.lite.main.history.dialog.LiteNoSupportDialogFragment", "android.support.v4.app.FragmentManager:java.lang.String", "manager:tag", "", "void"), 38);
        ajc$tjp_1 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.lite.main.history.dialog.LiteNoSupportDialogFragment", "android.support.v4.app.FragmentManager:java.lang.String", "manager:tag", "", "void"), 64);
        aJs = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.lite.main.history.dialog.LiteNoSupportDialogFragment", "android.support.v4.app.FragmentManager:java.lang.String", "manager:tag", "", "void"), 90);
        bsq = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.lite.main.history.dialog.LiteNoSupportDialogFragment", "android.support.v4.app.FragmentManager:java.lang.String", "manager:tag", "", "void"), 109);
    }

    public static boolean a(j jVar, HistoryModel historyModel) {
        if (historyModel == null || jVar == null) {
            return false;
        }
        LiteNoSupportDialogFragment liteNoSupportDialogFragment = new LiteNoSupportDialogFragment();
        if (!historyModel.isRadio) {
            return false;
        }
        Radio radio = historyModel.getRadio();
        if (radio != null) {
            liteNoSupportDialogFragment.setRadioId(radio.getDataId());
        }
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, null, liteNoSupportDialogFragment, jVar, "LiteNoSupportDialogFragment");
        try {
            liteNoSupportDialogFragment.a(jVar, "LiteNoSupportDialogFragment");
            return true;
        } finally {
            PluginAgent.aspectOf().afterDFShow(aVarA);
        }
    }

    public static boolean a(j jVar, int i, Track track, long j) {
        if (track == null || jVar == null) {
            return false;
        }
        LiteNoSupportDialogFragment liteNoSupportDialogFragment = new LiteNoSupportDialogFragment();
        if (track.isVipFree() || track.getVipFreeType() == 1 || !track.isPayTrack()) {
            return false;
        }
        liteNoSupportDialogFragment.setTrackId(track.getDataId());
        liteNoSupportDialogFragment.setAlbumId(j);
        liteNoSupportDialogFragment.nK(i);
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_1, null, liteNoSupportDialogFragment, jVar, "LiteNoSupportDialogFragment");
        try {
            liteNoSupportDialogFragment.a(jVar, "LiteNoSupportDialogFragment");
            return true;
        } finally {
            PluginAgent.aspectOf().afterDFShow(aVarA);
        }
    }
}
