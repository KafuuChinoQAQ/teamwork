package com.alipay.sdk.app;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.alipay.sdk.i.m;
import com.alipay.sdk.i.o;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class AuthTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Object f1125a = com.alipay.sdk.i.f.class;
    private com.alipay.sdk.widget.a aBe;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Activity f1126b;

    public AuthTask(Activity activity) {
        this.f1126b = activity;
        com.alipay.sdk.g.b.uh().a(this.f1126b, com.alipay.sdk.b.c.ue());
        com.alipay.sdk.app.a.a.a(activity);
        this.aBe = new com.alipay.sdk.widget.a(activity, "去支付宝授权");
    }

    private com.alipay.sdk.i.f.a ub() {
        return new b(this);
    }

    private void b() {
        com.alipay.sdk.widget.a aVar = this.aBe;
        if (aVar != null) {
            aVar.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        com.alipay.sdk.widget.a aVar = this.aBe;
        if (aVar != null) {
            aVar.c();
        }
    }

    public synchronized Map<String, String> authV2(String str, boolean z) {
        return m.aJ(auth(str, z));
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized String auth(String str, boolean z) {
        String strC;
        Activity activity;
        if (z) {
            b();
            com.alipay.sdk.g.b.uh().a(this.f1126b, com.alipay.sdk.b.c.ue());
            strC = k.c();
            j.a("");
            try {
                try {
                    strC = b(this.f1126b, str);
                    com.alipay.sdk.b.a.ud().a(this.f1126b);
                    c();
                    activity = this.f1126b;
                } catch (Exception e) {
                    com.alipay.sdk.i.d.a(e);
                    com.alipay.sdk.b.a.ud().a(this.f1126b);
                    c();
                    activity = this.f1126b;
                }
                com.alipay.sdk.app.a.a.b(activity, str);
            } catch (Throwable th) {
                com.alipay.sdk.b.a.ud().a(this.f1126b);
                c();
                com.alipay.sdk.app.a.a.b(this.f1126b, str);
                throw th;
            }
        } else {
            com.alipay.sdk.g.b.uh().a(this.f1126b, com.alipay.sdk.b.c.ue());
            strC = k.c();
            j.a("");
            strC = b(this.f1126b, str);
            com.alipay.sdk.b.a.ud().a(this.f1126b);
            c();
            activity = this.f1126b;
            com.alipay.sdk.app.a.a.b(activity, str);
        }
        throw th;
        return strC;
    }

    private String b(Activity activity, String str) {
        String strA = new com.alipay.sdk.g.a(this.f1126b).a(str);
        List<com.alipay.sdk.b.a.C0043a> listF = com.alipay.sdk.b.a.ud().f();
        if (!com.alipay.sdk.b.a.ud().q || listF == null) {
            listF = j.f1143a;
        }
        if (o.d(this.f1126b, listF)) {
            String strA2 = new com.alipay.sdk.i.f(activity, ub()).a(strA);
            if (!TextUtils.equals(strA2, "failed") && !TextUtils.equals(strA2, "scheme_failed")) {
                return TextUtils.isEmpty(strA2) ? k.c() : strA2;
            }
            com.alipay.sdk.app.a.a.a("biz", "LogBindCalledH5", "");
            return c(activity, strA);
        }
        com.alipay.sdk.app.a.a.a("biz", "LogCalledH5", "");
        return c(activity, strA);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private String c(Activity activity, String str) {
        l lVarFe;
        b();
        try {
            try {
                List<com.alipay.sdk.f.b> listO = com.alipay.sdk.f.b.o(new com.alipay.sdk.e.a.a().w(activity, str).c().optJSONObject("form").optJSONObject("onload"));
                c();
                for (int i = 0; i < listO.size(); i++) {
                    if (listO.get(i).uf() == com.alipay.sdk.f.a.WapPay) {
                        String strA = a(listO.get(i));
                        c();
                        return strA;
                    }
                }
            } catch (IOException e) {
                l lVarFe2 = l.fe(l.NETWORK_ERROR.a());
                com.alipay.sdk.app.a.a.a("net", e);
                c();
                lVarFe = lVarFe2;
            } catch (Throwable th) {
                com.alipay.sdk.app.a.a.a("biz", "H5AuthDataAnalysisError", th);
            }
            c();
            lVarFe = null;
            if (lVarFe == null) {
                lVarFe = l.fe(l.FAILED.a());
            }
            return k.a(lVarFe.a(), lVarFe.b(), "");
        } catch (Throwable th2) {
            c();
            throw th2;
        }
    }

    private String a(com.alipay.sdk.f.b bVar) {
        String[] strArrUg = bVar.ug();
        Bundle bundle = new Bundle();
        bundle.putString(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL, strArrUg[0]);
        Intent intent = new Intent(this.f1126b, (Class<?>) H5AuthActivity.class);
        intent.putExtras(bundle);
        this.f1126b.startActivity(intent);
        synchronized (f1125a) {
            try {
                f1125a.wait();
            } catch (InterruptedException unused) {
                return k.c();
            }
        }
        String strA = k.a();
        return TextUtils.isEmpty(strA) ? k.c() : strA;
    }
}
