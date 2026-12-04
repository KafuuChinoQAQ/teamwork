package com.ximalaya.ting.android.host.hybrid.provider.h.b;

import android.text.TextUtils;
import android.view.View;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import com.ximalaya.ting.android.opensdk.model.PlayableModel;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.opensdk.player.service.XmPlayerException;
import java.util.Set;
import java.util.WeakHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a extends com.ximalaya.ting.android.host.hybrid.provider.h.a {
    private static WeakHashMap<p, C0216a> bOa = new WeakHashMap<>();
    protected static final String TAG = a.class.getSimpleName();
    private static com.ximalaya.ting.android.opensdk.player.a bOn = com.ximalaya.ting.android.opensdk.player.a.eS(mContext);

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.hybrid.provider.h.b.a$a, reason: collision with other inner class name */
    private static class C0216a extends com.ximalaya.ting.android.host.hybrid.provider.h.a.C0214a {
        private String bOo;
        private com.ximalaya.ting.android.opensdk.player.service.c bOp;
        private String trackId;

        private C0216a() {
            this.trackId = "";
            this.bOo = "";
            this.bOp = new com.ximalaya.ting.android.opensdk.player.service.c() { // from class: com.ximalaya.ting.android.host.hybrid.provider.h.b.a.a.1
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
                public void jp(int i) {
                }

                @Override // com.ximalaya.ting.android.opensdk.player.service.c
                public void Kh() {
                    C0216a.this.bOo = "playing";
                    if (C0216a.this.bNX != null && C0216a.this.bNY.contains("onPlayBackgroundAudioStart")) {
                        C0216a.this.bNX.b(z.bp(a.b(C0216a.this.trackId, a.bOn.getDuration(), a.bOn.alj(), "playing", "onPlayBackgroundAudioStart")));
                    }
                    if (C0216a.this.bNX == null || !C0216a.this.bNY.contains("onPlayBackgroundAudioStateChange")) {
                        return;
                    }
                    C0216a.this.bNX.b(z.bp(a.b(C0216a.this.trackId, a.bOn.getDuration(), a.bOn.alj(), "playing", "onPlayBackgroundAudioStateChange")));
                }

                @Override // com.ximalaya.ting.android.opensdk.player.service.c
                public void Ki() {
                    C0216a.this.bOo = "paused";
                    if (C0216a.this.bNX != null && C0216a.this.bNY.contains("onPlayBackgroundAudioPause")) {
                        C0216a.this.bNX.b(z.bp(a.b(C0216a.this.trackId, a.bOn.getDuration(), a.bOn.alj(), "paused", "onPlayBackgroundAudioPause")));
                    }
                    if (C0216a.this.bNX == null || !C0216a.this.bNY.contains("onPlayBackgroundAudioStateChange")) {
                        return;
                    }
                    C0216a.this.bNX.b(z.bp(a.b(C0216a.this.trackId, a.bOn.getDuration(), a.bOn.alj(), "paused", "onPlayBackgroundAudioStateChange")));
                }

                @Override // com.ximalaya.ting.android.opensdk.player.service.c
                public void Kj() {
                    C0216a.this.bOo = "stopped";
                    if (C0216a.this.bNX != null && C0216a.this.bNY.contains("onPlayBackgroundAudioEnd")) {
                        C0216a.this.bNX.b(z.bp(a.b(C0216a.this.trackId, a.bOn.getDuration(), a.bOn.alj(), "stopped", "onPlayBackgroundAudioEnd")));
                    }
                    if (C0216a.this.bNX == null || !C0216a.this.bNY.contains("onPlayBackgroundAudioStateChange")) {
                        return;
                    }
                    C0216a.this.bNX.b(z.bp(a.b(C0216a.this.trackId, a.bOn.getDuration(), a.bOn.alj(), "stopped", "onPlayBackgroundAudioStateChange")));
                }

                @Override // com.ximalaya.ting.android.opensdk.player.service.c
                public void Kk() {
                    a.bOn.stop();
                }

                @Override // com.ximalaya.ting.android.opensdk.player.service.c
                public void bK(int i, int i2) {
                    com.ximalaya.ting.android.xmutil.d.d(a.TAG, "currentPosition: " + i + ", duration: " + i2);
                    if (C0216a.this.bNX == null || !C0216a.this.bNY.contains("onPlayBackgroundAudioStateChange")) {
                        return;
                    }
                    C0216a.this.bNX.b(z.bp(a.b(C0216a.this.trackId, a.bOn.getDuration(), a.bOn.alj(), "playing", "onPlayBackgroundAudioStateChange")));
                }

                @Override // com.ximalaya.ting.android.opensdk.player.service.c
                public boolean a(XmPlayerException xmPlayerException) {
                    if (C0216a.this.bNX == null || !C0216a.this.bNY.contains("onPlayBackgroundAudioEnd")) {
                        return false;
                    }
                    C0216a.this.bNX.b(z.bp(a.b(C0216a.this.trackId, a.bOn.getDuration(), a.bOn.alj(), "stopped", "onPlayBackgroundAudioEnd")));
                    return false;
                }
            };
        }
    }

    private C0216a f(p pVar) {
        C0216a c0216a = bOa.get(pVar);
        for (C0216a c0216a2 : bOa.values()) {
            if (c0216a2 != c0216a) {
                if ("playing".equals(c0216a2.bOo) || "paused".equals(c0216a2.bOo)) {
                    if (c0216a2.bNX != null && c0216a2.bNY.contains("onPlayBackgroundAudioEnd")) {
                        c0216a2.bNX.b(z.bp(b(c0216a2.trackId, bOn.getDuration(), bOn.alj(), "stopped", "onPlayBackgroundAudioEnd")));
                    }
                    if (c0216a2.bNX != null && c0216a2.bNY.contains("onPlayBackgroundAudioStateChange")) {
                        c0216a2.bNX.b(z.bp(b(c0216a2.trackId, bOn.getDuration(), bOn.alj(), "stopped", "onPlayBackgroundAudioStateChange")));
                    }
                    c0216a2.bOo = "stopped";
                    bOn.stop();
                }
                bOn.c(c0216a2.bOp);
            }
        }
        if (c0216a == null) {
            c0216a = new C0216a();
            bOa.put(pVar, c0216a);
        }
        bOn.b(c0216a.bOp);
        return c0216a;
    }

    protected void a(p pVar, com.ximalaya.ting.android.hybridview.e.d.a aVar, Set<String> set) {
        String str;
        C0216a c0216aF = f(pVar);
        c0216aF.bNY = set;
        c0216aF.bNX = aVar;
        PlayableModel playableModelAlh = bOn.alh();
        if (playableModelAlh != null) {
            switch (bOn.alg()) {
                case 3:
                    str = "playing";
                    break;
                case 4:
                case 6:
                case 7:
                case 8:
                    str = "stopped";
                    break;
                case 5:
                    str = "paused";
                    break;
                default:
                    str = "";
                    break;
            }
            c0216aF.bNX.b(z.bp(a(playableModelAlh.getDataId() + "", bOn.getDuration(), bOn.alj(), str)));
        }
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar) {
        super.a(pVar);
        e(pVar);
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void b(p pVar) {
        super.b(pVar);
        e(pVar);
    }

    private void e(p pVar) {
        C0216a c0216aRemove = bOa.remove(pVar);
        if (c0216aRemove != null) {
            bOn.c(c0216aRemove.bOp);
        }
    }

    void b(p pVar, JSONObject jSONObject, com.ximalaya.ting.android.hybridview.e.d.a aVar) {
        String strOptString = jSONObject.optString(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_ID);
        if (TextUtils.isEmpty(strOptString)) {
            aVar.b(z.g(-1L, "参数错误"));
            return;
        }
        try {
            Long.parseLong(strOptString);
            C0216a c0216aF = f(pVar);
            c0216aF.trackId = strOptString;
            c0216aF.bOo = "playing";
            Track track = new Track();
            track.setDataId(Long.parseLong(c0216aF.trackId));
            track.setPlaySource(19);
            com.ximalaya.ting.android.host.util.c.d.a(track, mContext, false, (View) null);
            aVar.b(z.bp(a(c0216aF.trackId, bOn.getDuration(), bOn.alj(), "playing")));
        } catch (NumberFormatException e) {
            e.printStackTrace();
            aVar.b(z.g(-1L, "参数格式错误"));
        }
    }

    void a(p pVar, com.ximalaya.ting.android.hybridview.e.d.a aVar) {
        C0216a c0216aF = f(pVar);
        c0216aF.bOo = "paused";
        com.ximalaya.ting.android.opensdk.player.a.eS(mContext).pause();
        aVar.b(z.bp(a(c0216aF.trackId, bOn.getDuration(), bOn.alj(), "paused")));
    }

    /* JADX WARN: Code duplicated, block: B:12:0x004a  */
    void c(p pVar, JSONObject jSONObject, com.ximalaya.ting.android.hybridview.e.d.a aVar) {
        C0216a c0216aF = f(pVar);
        if (c0216aF.bOo == "paused" && !TextUtils.isEmpty(c0216aF.trackId)) {
            c0216aF.bOo = "playing";
            PlayableModel playableModelAlh = bOn.alh();
            if (playableModelAlh != null) {
                if (c0216aF.trackId.equals(playableModelAlh.getDataId() + "")) {
                    bOn.play();
                } else {
                    Track track = new Track();
                    track.setDataId(Long.parseLong(c0216aF.trackId));
                    track.setPlaySource(19);
                    com.ximalaya.ting.android.host.util.c.d.a(track, mContext, false, (View) null);
                }
            } else {
                Track track2 = new Track();
                track2.setDataId(Long.parseLong(c0216aF.trackId));
                track2.setPlaySource(19);
                com.ximalaya.ting.android.host.util.c.d.a(track2, mContext, false, (View) null);
            }
            if (c0216aF.bNX != null && c0216aF.bNY.contains("onPlayBackgroundAudioResume")) {
                c0216aF.bNX.b(z.bp(b(c0216aF.trackId, bOn.getDuration(), bOn.alj(), "playing", "onPlayBackgroundAudioResume")));
            }
            aVar.b(z.bp(a(c0216aF.trackId, bOn.getDuration(), bOn.alj(), "playing")));
            return;
        }
        aVar.b(z.g(-1L, "请先暂停播放"));
    }

    void b(p pVar, com.ximalaya.ting.android.hybridview.e.d.a aVar) {
        C0216a c0216aF = f(pVar);
        c0216aF.bOo = "stopped";
        com.ximalaya.ting.android.opensdk.player.a.eS(mContext).stop();
        aVar.b(z.bp(a(c0216aF.trackId, bOn.getDuration(), bOn.alj(), "stopped")));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static JSONObject b(String str, long j, long j2, String str2, String str3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("localId", str);
            jSONObject.put("duration", j);
            jSONObject.put("currentTime", j2);
            jSONObject.put("status", str2);
            jSONObject.put("eventType", str3);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    private JSONObject a(String str, long j, long j2, String str2) {
        return b(str, j, j2, str2, null);
    }
}
