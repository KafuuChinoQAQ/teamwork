package com.ximalaya.ting.android.host.hybrid.providerSdk.e;

import android.content.Context;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import com.ximalaya.ting.android.opensdk.model.PlayableModel;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.opensdk.player.service.XmPlayerException;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class b implements com.ximalaya.ting.android.opensdk.player.service.c {
    com.ximalaya.ting.android.opensdk.player.a bQw;
    private WeakHashMap<p, k> bQx = new WeakHashMap<>();
    private Context mContext = BaseApplication.getMyApplicationContext();

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Km() {
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Kn() {
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void jp(int i) {
    }

    private static class a {
        private static b bQy = new b();
    }

    b() {
    }

    public static b Qs() {
        return a.bQy;
    }

    public com.ximalaya.ting.android.opensdk.player.a LM() {
        if (this.bQw == null) {
            this.bQw = com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext);
            this.bQw.b(this);
        }
        return this.bQw;
    }

    public void a(p pVar, k kVar) {
        this.bQx.put(pVar, kVar);
        a(kVar);
    }

    private void a(k kVar) {
        PlayableModel playableModelAlh = LM().alh();
        if (playableModelAlh != null) {
            String str = "";
            String str2 = "";
            switch (LM().alg()) {
                case 3:
                    str = "playing";
                    str2 = "onPlayStart";
                    break;
                case 4:
                case 6:
                case 7:
                case 8:
                    str = "stopped";
                    str2 = ((Track) playableModelAlh).getSampleDuration() <= 0 ? "onPlayEnd" : "onPlayEndForTry";
                    break;
                case 5:
                    str = "paused";
                    str2 = "onPlayPause";
                    break;
            }
            kVar.Qw().b(z.bp(ah(str, str2)));
        }
    }

    public void p(p pVar) {
        this.bQx.remove(pVar);
    }

    private String Qt() {
        PlayableModel playableModelAlh = LM().alh();
        return playableModelAlh != null ? String.valueOf(playableModelAlh.getDataId()) : "";
    }

    private z ah(String str, String str2) {
        return z.bp(com.ximalaya.ting.android.host.hybrid.providerSdk.e.a.b(Qt(), LM().getDuration(), LM().alj(), str, str2));
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Kh() {
        com.ximalaya.ting.android.xmutil.d.d("JsSdkGPlayerManager", "onPlayStart");
        for (Map.Entry<p, k> entry : this.bQx.entrySet()) {
            if (entry.getValue().gX("onPlayStart")) {
                entry.getValue().Qw().b(ah("playing", "onPlayStart"));
            }
            if (entry.getValue().gX("onPlayStateChange")) {
                entry.getValue().Qw().b(ah("playing", "onPlayStateChange"));
            }
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Ki() {
        com.ximalaya.ting.android.xmutil.d.d("JsSdkGPlayerManager", "onPlayPause");
        for (Map.Entry<p, k> entry : this.bQx.entrySet()) {
            if (entry.getValue().gX("onPlayPause")) {
                entry.getValue().Qw().b(ah("paused", "onPlayPause"));
            }
            if (entry.getValue().gX("onPlayStateChange")) {
                entry.getValue().Qw().b(ah("paused", "onPlayStateChange"));
            }
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Kj() {
        com.ximalaya.ting.android.xmutil.d.d("JsSdkGPlayerManager", "onPlayStop");
        for (Map.Entry<p, k> entry : this.bQx.entrySet()) {
            if (entry.getValue().gX("onPlayStop")) {
                entry.getValue().Qw().b(ah("stopped", "onPlayStop"));
            }
            if (entry.getValue().gX("onPlayStateChange")) {
                entry.getValue().Qw().b(ah("stopped", "onPlayStateChange"));
            }
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Kk() {
        com.ximalaya.ting.android.xmutil.d.d("JsSdkGPlayerManager", "onSoundPlayComplete");
        for (Map.Entry<p, k> entry : this.bQx.entrySet()) {
            PlayableModel playableModelAlh = LM().alh();
            if (playableModelAlh instanceof Track) {
                if (((Track) playableModelAlh).getSampleDuration() > 0) {
                    com.ximalaya.ting.android.xmutil.d.d("JsSdkGPlayerManager", "onSoundPlayComplete free done");
                    if (entry.getValue().gX("onPlayEndForTry")) {
                        entry.getValue().Qw().b(ah("stopped", "onPlayEndForTry"));
                    }
                    if (entry.getValue().gX("onPlayStateChange")) {
                        entry.getValue().Qw().b(ah("stopped", "onPlayStateChange"));
                    }
                }
            } else {
                if (entry.getValue().gX("onPlayEnd")) {
                    entry.getValue().Qw().b(ah("stopped", "onPlayEnd"));
                }
                if (entry.getValue().gX("onPlayStateChange")) {
                    entry.getValue().Qw().b(ah("stopped", "onPlayStateChange"));
                }
            }
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Kl() {
        com.ximalaya.ting.android.xmutil.d.d("JsSdkGPlayerManager", "onSoundPrepared");
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void a(PlayableModel playableModel, PlayableModel playableModel2) {
        com.ximalaya.ting.android.xmutil.d.d("JsSdkGPlayerManager", "onSoundSwitch ");
    }

    public void Qu() {
        com.ximalaya.ting.android.xmutil.d.d("JsSdkGPlayerManager", "onPlayResume");
        for (Map.Entry<p, k> entry : this.bQx.entrySet()) {
            if (entry.getValue().gX("onPlayResume")) {
                entry.getValue().Qw().b(ah("playing", "onPlayResume"));
            }
            if (entry.getValue().gX("onPlayStateChange")) {
                entry.getValue().Qw().b(ah("playing", "onPlayStateChange"));
            }
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void bK(int i, int i2) {
        com.ximalaya.ting.android.xmutil.d.d("JsSdkGPlayerManager", "onPlayProgress " + i + " / " + i2);
        for (Map.Entry<p, k> entry : this.bQx.entrySet()) {
            if (entry.getValue().gX("onPlayStateChange")) {
                entry.getValue().Qw().b(ah("playing", "onPlayStateChange"));
            }
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public boolean a(XmPlayerException xmPlayerException) {
        com.ximalaya.ting.android.xmutil.d.d("JsSdkGPlayerManager", "onError " + xmPlayerException.getMessage());
        for (Map.Entry<p, k> entry : this.bQx.entrySet()) {
            if (entry.getValue().gX("onPlayEnd")) {
                entry.getValue().Qw().b(ah("stopped", "onPlayEnd"));
            }
            if (entry.getValue().gX("onPlayStateChange")) {
                entry.getValue().Qw().b(ah("stopped", "onPlayStateChange"));
            }
        }
        return false;
    }
}
