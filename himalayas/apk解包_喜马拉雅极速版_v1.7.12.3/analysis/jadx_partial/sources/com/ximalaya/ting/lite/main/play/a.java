package com.ximalaya.ting.lite.main.play;

import com.ximalaya.ting.android.opensdk.model.PlayableModel;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.opensdk.player.service.XmPlayerException;
import com.ximalaya.ting.android.opensdk.player.service.c;
import com.ximalaya.ting.lite.main.play.fragment.PlayFragment;

/* JADX INFO: loaded from: classes2.dex */
public class a implements c {
    private PlayFragment dwR;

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

    public a(PlayFragment playFragment) {
        this.dwR = playFragment;
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void a(PlayableModel playableModel, PlayableModel playableModel2) {
        PlayFragment playFragment = this.dwR;
        if (playFragment == null || playableModel2 == null || !(playableModel2 instanceof Track)) {
            return;
        }
        playFragment.ah((Track) playableModel2);
        this.dwR.loadData();
        this.dwR.go(false);
    }
}
