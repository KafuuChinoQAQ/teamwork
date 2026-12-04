package com.ximalaya.ting.android.host.hybrid.provider.h.a;

import android.text.TextUtils;
import com.ximalaya.ting.android.framework.c.o;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import com.ximalaya.ting.android.player.s;
import com.ximalaya.ting.android.player.u;
import com.ximalaya.ting.android.player.x;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.Timer;
import java.util.TimerTask;
import java.util.WeakHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a extends com.ximalaya.ting.android.host.hybrid.provider.h.a {
    private static Timer bKt;
    private static TimerTask bKu;
    private static WeakHashMap<p, C0215a> bOa = new WeakHashMap<>();
    private static s bOb = null;
    private com.ximalaya.ting.android.host.hybrid.a.a.b bOc = new com.ximalaya.ting.android.host.hybrid.a.a.b() { // from class: com.ximalaya.ting.android.host.hybrid.provider.h.a.a.1
        @Override // com.ximalaya.ting.android.host.hybrid.a.a.b
        public void PC() {
            a.this.PX();
        }
    };

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.hybrid.provider.h.a.a$a, reason: collision with other inner class name */
    private static class C0215a extends com.ximalaya.ting.android.host.hybrid.provider.h.a.C0214a {
        private int bOj;
        private String bOk;
        private int bOl;
        private String bOm;

        private C0215a() {
            this.bOj = 0;
        }
    }

    private C0215a d(p pVar) {
        com.ximalaya.ting.android.host.hybrid.a.a.Pw().a(this.bOc);
        C0215a c0215a = bOa.get(pVar);
        Iterator<C0215a> it = bOa.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C0215a next = it.next();
            if (next != c0215a && next.bOj == 2001) {
                a(next, (com.ximalaya.ting.android.hybridview.e.d.a) null);
            }
        }
        if (c0215a != null) {
            return c0215a;
        }
        C0215a c0215a2 = new C0215a();
        bOa.put(pVar, c0215a2);
        return c0215a2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void PX() {
        for (C0215a c0215a : bOa.values()) {
            if (c0215a.bOj == 2001) {
                a(c0215a, (com.ximalaya.ting.android.hybridview.e.d.a) null);
                s sVar = bOb;
                if (sVar != null) {
                    sVar.pause();
                }
            }
        }
    }

    protected void a(p pVar, com.ximalaya.ting.android.hybridview.e.d.a aVar, Set<String> set) {
        C0215a c0215aD = d(pVar);
        c0215aD.bNY = set;
        c0215aD.bNX = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final C0215a c0215a) {
        com.ximalaya.ting.android.xmutil.d.d(TAG, "startCallPlayingListener IN");
        OD();
        bKt = new Timer();
        bKu = new TimerTask() { // from class: com.ximalaya.ting.android.host.hybrid.provider.h.a.a.2
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                com.ximalaya.ting.android.xmutil.d.d(a.TAG, "PlayCurrentTime: " + a.this.PY() + "  PlayDurationTime: " + a.this.OI());
                if (c0215a.bNX == null || !c0215a.bNY.contains("onPlayAudioStateChange")) {
                    return;
                }
                c0215a.bNX.b(z.bp(a.this.b(c0215a.bOm, a.this.OI(), a.this.PY(), "playing", "onPlayAudioStateChange")));
            }
        };
        bKt.schedule(bKu, 100L, 1000L);
        com.ximalaya.ting.android.xmutil.d.d(TAG, "startCallPlayingListener OUT");
    }

    private void OD() {
        com.ximalaya.ting.android.xmutil.d.d(TAG, "stopCallPlayingListener IN");
        TimerTask timerTask = bKu;
        if (timerTask != null) {
            timerTask.cancel();
            bKu = null;
        }
        Timer timer = bKt;
        if (timer != null) {
            timer.cancel();
            bKt = null;
        }
        com.ximalaya.ting.android.xmutil.d.d(TAG, "stopCallPlayingListener OUT");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long PY() {
        int currentPosition;
        s sVar = bOb;
        if (sVar == null || (currentPosition = sVar.getCurrentPosition()) < 0) {
            return 0L;
        }
        return currentPosition;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long OI() {
        s sVar = bOb;
        if (sVar == null) {
            return 0L;
        }
        long duration = sVar.getDuration();
        if (duration >= 0) {
            return duration;
        }
        return 0L;
    }

    void b(p pVar, JSONObject jSONObject, com.ximalaya.ting.android.hybridview.e.d.a aVar) throws Throwable {
        C0215a c0215aD = d(pVar);
        if (c0215aD.bOj == 2001 || c0215aD.bOj == 2002) {
            c(c0215aD, null);
        }
        com.ximalaya.ting.android.host.hybrid.a.a.Pw().Pz();
        c0215aD.bOm = jSONObject.optString("resId");
        c0215aD.bOk = jSONObject.optString("resUrl");
        if (!TextUtils.isEmpty(c0215aD.bOk)) {
            try {
                a(pVar, aVar, c0215aD, c0215aD.bOk);
                return;
            } catch (Exception e) {
                aVar.b(z.ajr());
                e.printStackTrace();
                return;
            }
        }
        a(pVar, jSONObject.optString("protectUrl"), aVar, c0215aD);
    }

    private void a(p pVar, String str, final com.ximalaya.ting.android.hybridview.e.d.a aVar, final C0215a c0215a) {
        final WeakReference weakReference = new WeakReference(pVar);
        CommonRequestM.updateAnswerTrackForPlay(str, new HashMap(), new com.ximalaya.ting.android.opensdk.b.c<String>() { // from class: com.ximalaya.ting.android.host.hybrid.provider.h.a.a.3
            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onSuccess(String str2) {
                if (TextUtils.isEmpty(str2)) {
                    aVar.b(z.g(-1L, "获取播放链接失败"));
                    return;
                }
                try {
                    p pVar2 = (p) weakReference.get();
                    if (pVar2 == null || !pVar2.aiU()) {
                        return;
                    }
                    a.this.a(pVar2, aVar, c0215a, str2);
                } catch (Exception e) {
                    aVar.b(z.ajr());
                    e.printStackTrace();
                }
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str2) {
                aVar.b(z.g(-1L, "获取播放链接失败"));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final p pVar, final com.ximalaya.ting.android.hybridview.e.d.a aVar, final C0215a c0215a, final String str) throws Exception {
        a(str, new u.h() { // from class: com.ximalaya.ting.android.host.hybrid.provider.h.a.a.4
            @Override // com.ximalaya.ting.android.player.u.h
            public void a(x xVar) throws Throwable {
                a.bOb.a(new u.c() { // from class: com.ximalaya.ting.android.host.hybrid.provider.h.a.a.4.1
                    @Override // com.ximalaya.ting.android.player.u.c
                    public void b(x xVar2) throws Throwable {
                        a.this.b(pVar, (com.ximalaya.ting.android.hybridview.e.d.a) null);
                    }
                });
                a.bOb.a(new u.d() { // from class: com.ximalaya.ting.android.host.hybrid.provider.h.a.a.4.2
                    @Override // com.ximalaya.ting.android.player.u.d
                    public boolean a(x xVar2, int i, int i2, String str2) throws Throwable {
                        com.ximalaya.ting.android.xmutil.d.e(a.TAG, "what " + i + "extra " + i2);
                        if (a.this.PY() <= 1000) {
                            o.O("H5PlayAudion", "play error ");
                        }
                        a.this.b(pVar, (com.ximalaya.ting.android.hybridview.e.d.a) null);
                        return false;
                    }
                });
                a.bOb.start();
                c0215a.bOk = str;
                c0215a.bOj = 2001;
                aVar.b(z.bp(a.this.a(c0215a.bOm, a.this.OI(), a.this.PY(), "playing")));
                if (c0215a.bNX != null && c0215a.bNY.contains("onPlayAudioStart")) {
                    c0215a.bNX.b(z.bp(a.this.b(c0215a.bOm, a.this.OI(), a.this.PY(), "playing", "onPlayAudioStart")));
                }
                a.this.a(c0215a);
                com.ximalaya.ting.android.xmutil.d.d(a.TAG, "playAudio OUT");
            }
        });
    }

    private void a(String str, u.h hVar) throws Exception {
        s sVar = bOb;
        if (sVar == null) {
            bOb = new s();
        } else {
            sVar.stop();
            bOb.reset();
        }
        if (hVar == null) {
            return;
        }
        bOb.setDataSource(str);
        bOb.a(hVar);
        bOb.prepareAsync();
    }

    private void a(C0215a c0215a, com.ximalaya.ting.android.hybridview.e.d.a aVar) {
        if (c0215a.bOj == 2001) {
            c0215a.bOj = 2002;
            com.ximalaya.ting.android.xmutil.d.d(TAG, "pauseAudio IN");
            bOb.pause();
            OD();
            c0215a.bOl = bOb.getCurrentPosition();
            if (aVar != null) {
                aVar.b(z.bp(a(c0215a.bOm, OI(), PY(), "paused")));
            }
            if (c0215a.bNX != null && c0215a.bNY.contains("onPlayAudioStateChange")) {
                c0215a.bNX.b(z.bp(b(c0215a.bOm, OI(), PY(), "paused", "onPlayAudioStateChange")));
            }
            if (c0215a.bNX != null && c0215a.bNY.contains("onPlayAudioPause")) {
                c0215a.bNX.b(z.bp(b(c0215a.bOm, OI(), PY(), "paused", "onPlayAudioPause")));
            }
            com.ximalaya.ting.android.xmutil.d.d(TAG, "pauseAudio OUT");
            return;
        }
        aVar.b(z.g(-1L, "请先播放声音"));
    }

    void a(p pVar, com.ximalaya.ting.android.hybridview.e.d.a aVar) {
        a(d(pVar), aVar);
    }

    public void c(final p pVar, JSONObject jSONObject, final com.ximalaya.ting.android.hybridview.e.d.a aVar) throws Throwable {
        final C0215a c0215aD = d(pVar);
        if (c0215aD.bOj != 2002) {
            aVar.b(z.g(-1L, "请先暂停声音"));
            return;
        }
        com.ximalaya.ting.android.host.hybrid.a.a.Pw().Pz();
        if (!c0215aD.bOk.equals(bOb.getPlayUrl())) {
            try {
                a(c0215aD.bOk, new u.h() { // from class: com.ximalaya.ting.android.host.hybrid.provider.h.a.a.5
                    @Override // com.ximalaya.ting.android.player.u.h
                    public void a(x xVar) throws Throwable {
                        a.bOb.a(new u.c() { // from class: com.ximalaya.ting.android.host.hybrid.provider.h.a.a.5.1
                            @Override // com.ximalaya.ting.android.player.u.c
                            public void b(x xVar2) throws Throwable {
                                a.this.b(pVar, (com.ximalaya.ting.android.hybridview.e.d.a) null);
                            }
                        });
                        try {
                            a.bOb.seekTo(c0215aD.bOl);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        a.this.b(c0215aD, aVar);
                        com.ximalaya.ting.android.xmutil.d.d(a.TAG, "resumeAudio OUT");
                    }
                });
                return;
            } catch (Exception e) {
                aVar.b(z.ajr());
                e.printStackTrace();
                return;
            }
        }
        b(c0215aD, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(C0215a c0215a, com.ximalaya.ting.android.hybridview.e.d.a aVar) throws Throwable {
        bOb.start();
        c0215a.bOj = 2001;
        aVar.b(z.bp(a(c0215a.bOm, OI(), PY(), "playing")));
        if (c0215a.bNX != null && c0215a.bNY.contains("onPlayAudioResume")) {
            c0215a.bNX.b(z.bp(b(c0215a.bOm, OI(), PY(), "playing", "onPlayAudioResume")));
        }
        a(c0215a);
    }

    private void PZ() throws Throwable {
        s sVar = bOb;
        if (sVar != null) {
            sVar.stop();
            bOb.a((u.h) null);
            bOb.a((u.c) null);
            bOb.reset();
            com.ximalaya.ting.android.host.hybrid.a.a.Pw().PA();
        }
    }

    void b(p pVar, com.ximalaya.ting.android.hybridview.e.d.a aVar) throws Throwable {
        c(d(pVar), aVar);
    }

    private void c(C0215a c0215a, com.ximalaya.ting.android.hybridview.e.d.a aVar) throws Throwable {
        if (c0215a.bOj != 2001 && c0215a.bOj != 2002) {
            if (aVar != null) {
                aVar.b(z.g(-1L, "请先开始播放"));
                return;
            }
            return;
        }
        c0215a.bOj = 2003;
        OD();
        if (aVar != null) {
            aVar.b(z.bp(a(c0215a.bOm, OI(), PY(), "stopped")));
        }
        if (c0215a.bNX != null && c0215a.bNY.contains("onPlayAudioEnd")) {
            c0215a.bNX.b(z.bp(b(c0215a.bOm, OI(), PY(), "stopped", "onPlayAudioEnd")));
        }
        if (c0215a.bNX != null && c0215a.bNY.contains("onPlayAudioStateChange")) {
            c0215a.bNX.b(z.bp(b(c0215a.bOm, OI(), PY(), "stopped", "onPlayAudioStateChange")));
        }
        PZ();
        com.ximalaya.ting.android.xmutil.d.d(TAG, "stopAudio OUT");
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar) throws Throwable {
        super.a(pVar);
        e(pVar);
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void b(p pVar) throws Throwable {
        super.b(pVar);
        e(pVar);
    }

    private void e(p pVar) throws Throwable {
        C0215a c0215aRemove = bOa.remove(pVar);
        if (c0215aRemove != null) {
            if (c0215aRemove.bOj == 2001 || c0215aRemove.bOj == 2002) {
                c(c0215aRemove, null);
            }
            s sVar = bOb;
            if (sVar != null) {
                sVar.release();
                bOb = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject b(String str, long j, long j2, String str2, String str3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("resId", str);
            jSONObject.put("duration", j);
            jSONObject.put("currentTime", j2);
            jSONObject.put("status", str2);
            jSONObject.put("eventType", str3);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject a(String str, long j, long j2, String str2) {
        return b(str, j, j2, str2, null);
    }
}
