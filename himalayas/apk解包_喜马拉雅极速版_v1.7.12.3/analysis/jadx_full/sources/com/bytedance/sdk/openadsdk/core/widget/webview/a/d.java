package com.bytedance.sdk.openadsdk.core.widget.webview.a;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.sdk.a.b.i;
import com.bytedance.sdk.a.b.j;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.e.p;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.i.m;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.utils.ah;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class d implements Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile d f1953a;
    private final Handler c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ExecutorService f1954b = Executors.newSingleThreadExecutor();
    private final AtomicLong d = new AtomicLong(n.h().l() * 1000);

    public static d a() {
        if (f1953a == null) {
            synchronized (d.class) {
                if (f1953a == null) {
                    f1953a = new d();
                }
            }
        }
        return f1953a;
    }

    private d() {
        HandlerThread handlerThread = new HandlerThread("TmplDiffManager-Thread");
        handlerThread.start();
        this.c = new Handler(handlerThread.getLooper(), this);
        this.c.sendEmptyMessage(1);
    }

    public p a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return c.a().a(str);
    }

    public void b() {
        long jL = n.h().l() * 1000;
        if (this.d.get() != jL) {
            this.c.removeMessages(1);
            this.d.set(jL);
            this.c.sendEmptyMessage(1);
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message != null && message.what == 1) {
            c();
            this.c.sendEmptyMessageDelayed(1, this.d.get());
        }
        return true;
    }

    private void c() {
        JSONObject jSONObjectB;
        List<p> listB = c.a().b();
        if (listB.isEmpty()) {
            return;
        }
        for (p pVar : listB) {
            if (!TextUtils.isEmpty(pVar.d()) && (jSONObjectB = b(pVar.d())) != null) {
                String strOptString = jSONObjectB.optString("md5");
                String strOptString2 = jSONObjectB.optString(com.ximalaya.ting.android.hybridview.e.a.cHK);
                String strOptString3 = jSONObjectB.optString("data");
                if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2) && !TextUtils.isEmpty(strOptString3) && !strOptString.equals(pVar.c())) {
                    pVar.c(strOptString).e(strOptString3);
                    if (f.b(strOptString2)) {
                        pVar.f(strOptString2);
                        b.a().a(true);
                    }
                    c.a().a(pVar);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public JSONObject b(String str) {
        i iVarUU = i.uU();
        new j(0, str, iVarUU).setShouldCache(false).build(com.bytedance.sdk.openadsdk.g.e.a(n.a()).d());
        try {
            com.bytedance.sdk.a.d.p pVar = iVarUU.get();
            if (pVar == null || !pVar.a() || pVar.f1294a == 0) {
                return null;
            }
            return new JSONObject((String) pVar.f1294a);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void a(k kVar) {
        if (kVar == null || kVar.u() == null) {
            return;
        }
        String strB = kVar.u().b();
        String strD = kVar.u().d();
        String strC = kVar.u().c();
        int iD = ah.d(kVar.M());
        a(m.a().a(strB).b(strC).c(strD), iD + "");
    }

    public synchronized void a(m mVar, String str) {
        if (mVar == null) {
            return;
        }
        final String str2 = mVar.f1762a;
        final String str3 = mVar.c;
        final String str4 = mVar.f1763b;
        if (TextUtils.isEmpty(str)) {
            str = h.b().d();
        }
        final String str5 = str;
        if (!TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4) && !TextUtils.isEmpty(str2)) {
            this.f1954b.execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.widget.webview.a.d.1
                @Override // java.lang.Runnable
                public void run() {
                    JSONObject jSONObjectB;
                    p pVarA = d.this.a(str2);
                    if ((pVarA == null || !str4.equals(pVarA.c())) && (jSONObjectB = d.this.b(str3)) != null) {
                        String strOptString = jSONObjectB.optString("md5");
                        String strOptString2 = jSONObjectB.optString(com.ximalaya.ting.android.hybridview.e.a.cHK);
                        String strOptString3 = jSONObjectB.optString("data");
                        if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2) || TextUtils.isEmpty(strOptString3)) {
                            return;
                        }
                        p pVarF = new p().a(str5).b(str2).c(strOptString).d(str3).e(strOptString3).f(strOptString2);
                        if (f.b(strOptString2)) {
                            pVarF.f(strOptString2);
                            b.a().a(true);
                        }
                        c.a().a(pVarF);
                    }
                }
            });
        }
    }

    public void a(Set<String> set) {
        try {
            c.a().a(set);
        } catch (Throwable unused) {
        }
    }
}
