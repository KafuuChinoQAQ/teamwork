package com.ximalaya.ting.lite.main.download;

import android.content.Context;
import android.view.View;
import com.ximalaya.ting.android.host.adapter.track.base.AbstractTrackAdapter;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractTrackAdapterInMain extends AbstractTrackAdapter {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("AbstractTrackAdapterInMain.java", AbstractTrackAdapterInMain.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.lite.main.play.fragment.ChooseTrackQualityDialog", "", "", "", "void"), 41);
    }

    public AbstractTrackAdapterInMain(Context context, List<Track> list) {
        super(context, list);
    }

    @Override // com.ximalaya.ting.android.host.adapter.track.base.AbstractTrackAdapter
    public void a(final Track track, final View view) {
        if (com.ximalaya.ting.android.host.util.p.getDownloadService().isTrackQualitySettingActive()) {
            super.a(track, view);
            return;
        }
        try {
            com.ximalaya.ting.lite.main.play.fragment.a aVarA = com.ximalaya.ting.lite.main.play.fragment.a.a(this.context, new com.ximalaya.ting.lite.main.play.fragment.a.InterfaceC0321a() { // from class: com.ximalaya.ting.lite.main.download.AbstractTrackAdapterInMain.1
                @Override // com.ximalaya.ting.lite.main.play.fragment.a.InterfaceC0321a
                public void avR() {
                    AbstractTrackAdapterInMain.super.a(track, view);
                }
            });
            org.a.a.a aVarA2 = org.a.b.b.b.a(ajc$tjp_0, this, aVarA);
            try {
                aVarA.show();
            } finally {
                PluginAgent.aspectOf().afterDialogShow(aVarA2);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
