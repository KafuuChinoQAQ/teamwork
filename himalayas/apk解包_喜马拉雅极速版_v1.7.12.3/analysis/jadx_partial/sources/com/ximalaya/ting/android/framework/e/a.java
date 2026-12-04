package com.ximalaya.ting.android.framework.e;

import android.content.Context;
import com.ximalaya.ting.android.downloadservice.base.IDownloadService;
import com.ximalaya.ting.android.host.model.album.r;
import com.ximalaya.ting.android.opensdk.model.PlayableModel;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.opensdk.player.service.XmPlayerException;
import com.ximalaya.ting.android.opensdk.player.service.b;
import com.ximalaya.ting.android.opensdk.player.service.c;
import com.ximalaya.ting.android.xmutil.d;

/* JADX INFO: loaded from: classes2.dex */
public class a implements b, c {
    public static String TAG = "LocalMediaService";
    protected com.ximalaya.ting.android.opensdk.player.a bvi;
    protected PlayableModel bvj;
    protected Context mContext;

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Kh() {
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Ki() {
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Kj() {
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Kk() {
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

    @Override // com.ximalaya.ting.android.opensdk.player.service.b
    public void Ko() {
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public boolean a(XmPlayerException xmPlayerException) {
        return true;
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void bK(int i, int i2) {
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void jp(int i) {
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.b
    public void l(Track track) {
    }

    public void a(Context context, com.ximalaya.ting.android.opensdk.player.a aVar) {
        this.mContext = context.getApplicationContext();
        this.bvi = aVar;
        this.bvi.b(this);
        this.bvi.a(this);
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.b
    public String k(Track track) {
        return ((IDownloadService) com.ximalaya.ting.android.routeservice.a.arl().x(IDownloadService.class)).getDownloadSavePath(track);
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void a(PlayableModel playableModel, PlayableModel playableModel2) {
        if (this.mContext == null) {
            d.d(r.REC_REASON_TYPE_TAG, "LocalMediaService shall init first");
        } else {
            a(playableModel2);
            this.bvj = playableModel2;
        }
    }

    private void a(PlayableModel playableModel) {
        if (this.mContext == null) {
            d.d(r.REC_REASON_TYPE_TAG, "LocalMediaService shall init first");
        } else if (playableModel != null && "track".equalsIgnoreCase(playableModel.getKind()) && ((Track) playableModel).getAlbum() == null) {
        }
    }
}
