package com.ss.android.downloadlib.a;

import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.tencent.smtt.sdk.TbsListener;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b implements com.ss.android.downloadlib.d.i.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f3160a = "b";
    private static b bcy;
    private C0127b bcC;
    private Map<String, a> f;
    private Map<String, String> h;
    private long i;
    private com.ss.android.downloadlib.d.i bcA = new com.ss.android.downloadlib.d.i(Looper.getMainLooper(), this);
    private boolean g = false;
    private c bcz = new c();
    private i bcB = new i();

    public static b Cv() {
        if (bcy == null) {
            synchronized (b.class) {
                if (bcy == null) {
                    bcy = new b();
                }
            }
        }
        return bcy;
    }

    private b() {
        this.f = new HashMap();
        this.f = this.bcz.B("sp_delay_operation_info", "key_waiting_wifi_download_list");
    }

    static class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f3161b;
        com.ss.android.b.a.a.c bcD;
        boolean c;
        boolean d;
        int e;
        boolean f;
        boolean g;

        public static a B(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            a aVar = new a();
            try {
                aVar.f3161b = jSONObject.optInt("isContinueDownload") == 1;
                aVar.c = jSONObject.optInt("isAddToDownloadManage") == 1;
                aVar.d = jSONObject.optInt("isEnableMultipleDownload") == 1;
                aVar.e = jSONObject.optInt("mDownloadChunkCount", 1);
                aVar.f = jSONObject.optInt("isEnableBackDialog") == 1;
                aVar.g = jSONObject.optInt("isAllowDeepLink") == 1;
                aVar.bcD = com.ss.android.b.a.a.c.x(jSONObject.optJSONObject("downloadModel"));
                return aVar;
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }
    }

    private Map<String, String> c() {
        if (this.h == null) {
            this.h = new ConcurrentHashMap();
        }
        return this.h;
    }

    public void a(String str, long j) {
        com.ss.android.downloadlib.d.g.a(f3160a, "addPackageName packageName:" + str + ",adId:" + j, null);
        if (!TextUtils.isEmpty(str)) {
            c().put(str, String.valueOf(j));
        } else {
            c().remove(str);
        }
    }

    public void a(String str) {
        com.ss.android.downloadlib.d.g.a(f3160a, "trySendRecommendAdEvent packageName:" + str, null);
        if (c().containsKey(str)) {
            com.ss.android.downloadlib.a.Cs().a(c().remove(str), str);
        }
    }

    public void a(long j, long j2, long j3, String str, String str2, String str3, String str4) {
        com.ss.android.downloadlib.d.g.a(f3160a, "trySendDelayInstallMsg start packageName:" + str + ",adId:" + j2, null);
        if (k.n()) {
            com.ss.android.downloadlib.d.g.a(f3160a, "trySendDelayInstallMsg next packageName:" + str + ",adId:" + j2, null);
            com.ss.android.downloadlib.a.c.a aVar = new com.ss.android.downloadlib.a.c.a(j, j2, j3, str, str2, str3, str4);
            long jCurrentTimeMillis = System.currentTimeMillis() - this.i;
            long jP = k.p();
            if (jCurrentTimeMillis < k.q()) {
                long jQ = k.q() - jCurrentTimeMillis;
                jP += jQ;
                this.i = System.currentTimeMillis() + jQ;
            } else {
                this.i = System.currentTimeMillis();
            }
            com.ss.android.downloadlib.d.i iVar = this.bcA;
            iVar.sendMessageDelayed(iVar.obtainMessage(200, aVar), jP);
        }
    }

    private void a(com.ss.android.downloadlib.a.c.a aVar) {
        String str = f3160a;
        StringBuilder sb = new StringBuilder();
        sb.append("handleStartInstallMsg start appName:");
        sb.append(aVar == null ? "" : aVar.e);
        com.ss.android.downloadlib.d.g.a(str, sb.toString(), null);
        if (k.CM() == null) {
            com.ss.android.downloadlib.d.g.a(f3160a, "handleStartInstallMsg getAppStatusChangeListener null return", null);
            return;
        }
        if (k.CM().a() && !k.o()) {
            com.ss.android.downloadlib.d.g.a(f3160a, "handleStartInstallMsg isAppInBackground !isHandleDelayInstallWhenBg return", null);
            return;
        }
        if (aVar == null) {
            com.ss.android.downloadlib.d.g.a(f3160a, "handleStartInstallMsg appInfo == null return", null);
            return;
        }
        if (com.ss.android.downloadlib.d.h.b(k.a(), aVar.d)) {
            a(aVar, "installed", aVar.c);
            com.ss.android.downloadlib.d.g.a(f3160a, "handleStartInstallMsg isInstalledApp mPackageName:" + aVar.d, null);
            return;
        }
        if (!com.ss.android.downloadlib.d.h.a(aVar.g)) {
            a(aVar, "file_lost", aVar.c);
            com.ss.android.downloadlib.d.g.a(f3160a, "handleStartInstallMsg file_lost mPackageName:" + aVar.d, null);
            return;
        }
        if (com.ss.android.downloadlib.a.a.a.Cu().a(aVar.d)) {
            a(aVar, "conflict_with_back_dialog", aVar.c);
            com.ss.android.downloadlib.d.g.a(f3160a, "handleStartInstallMsg conflict_with_back_dialog mPackageName:" + aVar.d, null);
            return;
        }
        com.ss.android.downloadlib.d.g.a(f3160a, "handleStartInstallMsg start_install  mPackageName:" + aVar.d, null);
        a(aVar, "start_install", k.p());
        com.ss.android.socialbase.appdownloader.c.a(k.a(), (int) aVar.f3165a);
    }

    private void a(com.ss.android.downloadlib.a.c.a aVar, String str, long j) {
        com.ss.android.b.a.b.a aVarU = com.ss.android.downloadlib.d.d.U(aVar.f3166b);
        j.a("delay_install", str, true, aVar.f3166b, aVar.f, j, aVarU != null ? aVarU.h() : null, 2, false);
    }

    public C0127b Cw() {
        if (this.bcC == null) {
            this.bcC = new C0127b();
        }
        return this.bcC;
    }

    /* JADX INFO: renamed from: com.ss.android.downloadlib.a.b$b, reason: collision with other inner class name */
    public static class C0127b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f3162a;
        public com.ss.android.a.a.b.b bcE;
        public com.ss.android.a.a.b.a bcF;

        public void a(String str, com.ss.android.a.a.b.b bVar, com.ss.android.a.a.b.a aVar) {
            this.f3162a = str;
            this.bcE = bVar;
            this.bcF = aVar;
        }

        public void a() {
            this.f3162a = null;
            this.bcE = null;
            this.bcF = null;
        }
    }

    @Override // com.ss.android.downloadlib.d.i.a
    public void a(Message message) {
        switch (message.what) {
            case 200:
                a((com.ss.android.downloadlib.a.c.a) message.obj);
                break;
            case TbsListener.ErrorCode.EXCEED_UNZIP_RETRY_NUM /* 201 */:
                com.ss.android.downloadlib.f.CT().b((String) message.obj);
                break;
        }
    }
}
