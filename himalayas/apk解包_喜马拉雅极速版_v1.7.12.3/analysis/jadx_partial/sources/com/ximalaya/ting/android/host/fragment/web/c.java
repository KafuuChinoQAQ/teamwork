package com.ximalaya.ting.android.host.fragment.web;

import android.app.Activity;
import android.content.Context;
import com.google.gson.n;
import com.ximalaya.ting.android.host.util.c.d;
import com.ximalaya.ting.android.opensdk.model.PlayableModel;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.opensdk.player.service.XmPlayerException;

/* JADX INFO: loaded from: classes2.dex */
public class c implements com.ximalaya.ting.android.opensdk.player.service.c {
    final a.e bKa;
    private final Activity mActivity;
    private final Context mContext;

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Kj() {
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Kl() {
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Km() {
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Kn() {
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void a(PlayableModel playableModel, PlayableModel playableModel2) {
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public boolean a(XmPlayerException xmPlayerException) {
        return false;
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void bK(int i, int i2) {
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void jp(int i) {
    }

    public c(a.e eVar) {
        this.bKa = eVar;
        this.mActivity = this.bKa.getActivity();
        this.mContext = this.bKa.getActivity().getApplicationContext();
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Kh() {
        Track trackEI = d.eI(this.mContext);
        if (trackEI == null) {
            return;
        }
        long dataId = trackEI.getDataId();
        boolean zIsPlaying = com.ximalaya.ting.android.opensdk.player.a.eS(this.mActivity).isPlaying();
        final n nVar = new n();
        nVar.a("soundId", Long.valueOf(dataId));
        nVar.a("isPlaying", Boolean.valueOf(zIsPlaying));
        if (this.bKa.getWebView() != null) {
            this.bKa.getWebView().post(new Runnable() { // from class: com.ximalaya.ting.android.host.fragment.web.c.1
                @Override // java.lang.Runnable
                public void run() {
                    if (c.this.bKa == null || c.this.bKa.getWebView() == null) {
                        return;
                    }
                    try {
                        c.this.bKa.getWebView().loadUrl("javascript:typeof nativeCall !== 'undefined'&&nativeCall.onAudioStatusChange('" + nVar.toString() + "')");
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Ki() {
        Track trackEI = d.eI(this.mContext);
        if (trackEI == null) {
            return;
        }
        long dataId = trackEI.getDataId();
        boolean zIsPlaying = com.ximalaya.ting.android.opensdk.player.a.eS(this.mActivity).isPlaying();
        final n nVar = new n();
        nVar.a("soundId", Long.valueOf(dataId));
        nVar.a("isPlaying", Boolean.valueOf(zIsPlaying));
        if (this.bKa.getWebView() != null) {
            this.bKa.getWebView().post(new Runnable() { // from class: com.ximalaya.ting.android.host.fragment.web.c.2
                @Override // java.lang.Runnable
                public void run() {
                    if (c.this.bKa == null || !c.this.bKa.IX() || c.this.bKa.getWebView() == null) {
                        return;
                    }
                    try {
                        c.this.bKa.getWebView().loadUrl("javascript:typeof nativeCall !== 'undefined'&&nativeCall.onAudioStatusChange('" + nVar.toString() + "')");
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Kk() {
        Track trackEI = d.eI(this.mContext);
        if (trackEI == null) {
            return;
        }
        long dataId = trackEI.getDataId();
        boolean zIsPlaying = com.ximalaya.ting.android.opensdk.player.a.eS(this.mActivity).isPlaying();
        final n nVar = new n();
        nVar.a("soundId", Long.valueOf(dataId));
        nVar.a("isPlaying", Boolean.valueOf(zIsPlaying));
        if (this.bKa.getWebView() != null) {
            this.bKa.getWebView().post(new Runnable() { // from class: com.ximalaya.ting.android.host.fragment.web.c.3
                @Override // java.lang.Runnable
                public void run() {
                    if (c.this.bKa == null || c.this.bKa.getWebView() == null) {
                        return;
                    }
                    try {
                        c.this.bKa.getWebView().loadUrl("javascript:typeof nativeCall !== 'undefined'&&nativeCall.onAudioStatusChange('" + nVar.toString() + "')");
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
        }
    }
}
