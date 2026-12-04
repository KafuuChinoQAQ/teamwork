package com.ss.android.downloadlib.a;

import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Pair;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class e implements com.ss.android.downloadlib.d.i.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f3176a = "e";
    private static volatile e bcK;
    private com.ss.android.downloadlib.d.i bcA = new com.ss.android.downloadlib.d.i(Looper.getMainLooper(), this);
    private ConcurrentHashMap<Long, Runnable> bcL;
    private Map<Long, Pair<com.ss.android.a.a.b.c, com.ss.android.a.a.b.b>> c;

    public e() {
        this.c = null;
        this.bcL = null;
        this.c = new ConcurrentHashMap();
        this.bcL = new ConcurrentHashMap<>();
    }

    public static e CA() {
        if (bcK == null) {
            synchronized (e.class) {
                if (bcK == null) {
                    bcK = new e();
                }
            }
        }
        return bcK;
    }

    @Override // com.ss.android.downloadlib.d.i.a
    public void a(Message message) {
        Map<Long, Pair<com.ss.android.a.a.b.c, com.ss.android.a.a.b.b>> map;
        boolean zA = k.CM() != null ? k.CM().a() : false;
        com.ss.android.downloadlib.d.g.a(f3176a, "handleMsg isAppInBackground:" + zA, null);
        if (message == null || (map = this.c) == null || map.isEmpty()) {
            return;
        }
        com.ss.android.downloadlib.d.g.a(f3176a, "handleMsg msg.what:" + message.what, null);
        long jLongValue = 0;
        if (message.obj != null && (message.obj instanceof Long)) {
            jLongValue = ((Long) message.obj).longValue();
        }
        Pair<com.ss.android.a.a.b.c, com.ss.android.a.a.b.b> pair = this.c.get(Long.valueOf(jLongValue));
        if (pair == null) {
            return;
        }
        com.ss.android.a.a.b.c cVar = (com.ss.android.a.a.b.c) pair.first;
        com.ss.android.a.a.b.b bVar = (com.ss.android.a.a.b.b) pair.second;
        String strA = bVar == null ? "" : bVar.A();
        if (cVar == null) {
            return;
        }
        this.c.remove(Long.valueOf(jLongValue));
        int i = message.what;
        if (i != 7) {
            switch (i) {
                case 4:
                    if (zA) {
                        a(true, cVar, strA, 2L);
                        break;
                    }
                    break;
                case 5:
                    if (zA) {
                        a(true, cVar, strA, 1L);
                        break;
                    }
                    break;
            }
            return;
        }
        Runnable runnable = this.bcL.get(Long.valueOf(jLongValue));
        this.bcL.remove(Long.valueOf(jLongValue));
        if (zA) {
            a(true, cVar, strA, 1L);
            a(cVar, bVar, 1L);
        } else {
            if (runnable != null) {
                com.ss.android.downloadlib.d.g.a(f3176a, "handleMsg post currentRunnable", null);
                this.bcA.post(runnable);
            }
            a(false, cVar, strA, 1L);
        }
    }

    public void a(int i, com.ss.android.a.a.b.c cVar, com.ss.android.a.a.b.b bVar) {
        com.ss.android.downloadlib.d.g.a(f3176a, "sendQuickAppMsg msgWhat:" + i, null);
        if (this.bcA == null) {
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = i;
        messageObtain.obj = Long.valueOf(cVar.b());
        this.c.put(Long.valueOf(cVar.b()), new Pair<>(cVar, bVar));
        this.bcA.sendMessageDelayed(messageObtain, b());
    }

    public long b() {
        return k.h().optLong(g.f3179a, 1200L);
    }

    public void a(boolean z, com.ss.android.a.a.b.c cVar, String str, long j) {
        JSONObject jSONObject;
        if (cVar == null || cVar.Ci() == null) {
            return;
        }
        JSONObject jSONObject2 = null;
        try {
            if (cVar.s() == null) {
                jSONObject2 = new JSONObject();
            } else {
                jSONObject2 = new JSONObject(cVar.s().toString());
            }
            jSONObject2.putOpt("click_type", Long.valueOf(j));
            jSONObject = jSONObject2;
        } catch (JSONException e) {
            e.printStackTrace();
            jSONObject = jSONObject2;
        }
        j.a(TextUtils.isEmpty(str) ? "embeded_ad" : str, z ? "quickapp_success" : "quickapp_fail", cVar.n(), cVar.b(), cVar.o(), cVar.c(), jSONObject, 2, false);
    }

    private void a(com.ss.android.a.a.b.c cVar, com.ss.android.a.a.b.b bVar, long j) {
        if (bVar == null || !bVar.w()) {
            return;
        }
        String strL = bVar.l();
        if (TextUtils.isEmpty(strL)) {
            strL = com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_CLICK;
        }
        j.a(strL, j, cVar, bVar);
    }

    public static boolean a(com.ss.android.a.a.b.c cVar) {
        return (cVar == null || cVar.Ci() == null || TextUtils.isEmpty(cVar.Ci().a())) ? false : true;
    }

    public static boolean c(com.ss.android.socialbase.downloader.f.c cVar) {
        return cVar == null || cVar.q() == 0 || cVar.q() == -4;
    }
}
