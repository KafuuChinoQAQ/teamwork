package cn.com.chinatelecom.account.api;

import android.content.Context;
import android.net.Network;
import android.os.Build;
import cn.com.chinatelecom.account.api.b.d;
import cn.com.chinatelecom.account.api.b.f;
import cn.com.chinatelecom.account.api.b.g;
import cn.com.chinatelecom.account.api.c.h;
import cn.com.chinatelecom.account.api.c.j;
import com.umeng.commonsdk.proguard.e;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f981a = "a";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f982b = false;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:23:0x008d  */
    public String a(Context context, String str, String str2, String str3, CtSetting ctSetting, Network network, String str4, String str5) {
        f fVar;
        boolean z;
        try {
            long jA = cn.com.chinatelecom.account.api.c.a.a(context);
            String strA = h.a(context);
            JSONObject jSONObject = new JSONObject(h.a(context, str, str2, str3, jA, ""));
            String strOptString = jSONObject.optString(e.ao);
            String strOptString2 = jSONObject.optString("k");
            f fVarA = d.a(context, strA, strOptString, ctSetting, network, true, 0, str5, str4, network != null, false);
            if (fVarA.c) {
                return a(context, str4, str, str2, str3, ctSetting, network);
            }
            if (fVarA.e) {
                synchronized (this) {
                    z = this.f982b;
                }
                if (z) {
                    fVar = fVarA;
                } else {
                    f fVarA2 = d.a(context, strA, strOptString, ctSetting, network, true, 0, str5, str4, false, true);
                    cn.com.chinatelecom.account.api.c.f.a(str4).b(1);
                    fVar = fVarA2;
                }
            } else {
                fVar = fVarA;
            }
            String strA2 = cn.com.chinatelecom.account.api.c.a.a(context, fVar, strOptString2, network, true, str4);
            try {
                cn.com.chinatelecom.account.api.c.f.b(str4, strA2, strOptString);
                return strA2;
            } catch (Throwable th) {
                th = th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        String strG = j.g();
        CtAuth.warn(f981a, "AuthManager getPreMobile() exception", th);
        cn.com.chinatelecom.account.api.c.f.a(str4).g("AuthManager getPreMobile() exception ：" + th.getMessage()).a(80102).e("预登录异常");
        return strG;
    }

    private String a(Context context, String str, String str2, String str3, String str4, CtSetting ctSetting, Network network) {
        try {
            long jA = cn.com.chinatelecom.account.api.c.a.a(context);
            String strA = h.a(context);
            JSONObject jSONObject = new JSONObject(h.a(context, str2, str3, str4, jA, ""));
            String strOptString = jSONObject.optString(e.ao);
            String strA2 = cn.com.chinatelecom.account.api.c.a.a(context, d.a(context, strA, strOptString, ctSetting, network, true, 0, "preAuth", str, false, false), jSONObject.optString("k"), network, true, str);
            try {
                cn.com.chinatelecom.account.api.c.f.b(str, strA2, strOptString);
                return strA2;
            } catch (Throwable th) {
                th = th;
                String strG = j.g();
                CtAuth.warn(f981a, "AuthManager switchProtocalRequest() exception", th);
                cn.com.chinatelecom.account.api.c.f.a(str).g("AuthManager switchProtocalRequest() exception ：" + th.getMessage()).a(80102).e("预登录异常");
                return strG;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private void a(final Context context, final String str, final g.a aVar, final int i, final ResultListener resultListener) {
        final Future futureB = g.b(aVar);
        g.a(new Runnable() { // from class: cn.com.chinatelecom.account.api.a.4
            /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
            @Override // java.lang.Runnable
            public void run() {
                Context context2;
                String str2;
                String strG;
                ResultListener resultListener2;
                try {
                    try {
                        futureB.get(i, TimeUnit.MILLISECONDS);
                        Future future = futureB;
                        if (future == null || future.isDone()) {
                            return;
                        }
                    } catch (Throwable th) {
                        aVar.a(true);
                        synchronized (a.this) {
                            a.this.f982b = true;
                            if (th instanceof TimeoutException) {
                                cn.com.chinatelecom.account.api.c.f.a(str).a(80000).e("请求超时");
                                context2 = context;
                                str2 = str;
                                strG = j.c();
                                resultListener2 = resultListener;
                            } else {
                                CtAuth.warn(a.f981a, "submitOnTimeoutInterrupted other exception", th);
                                cn.com.chinatelecom.account.api.c.f.a(str).a(80102).e("预登录异常").g("submitOnTimeoutInterrupted other exception " + th.getMessage());
                                context2 = context;
                                str2 = str;
                                strG = j.g();
                                resultListener2 = resultListener;
                            }
                            CtAuth.postResultOnMainThread(context2, str2, strG, resultListener2);
                            Future future2 = futureB;
                            if (future2 == null || future2.isDone()) {
                                return;
                            }
                        }
                    }
                    futureB.cancel(true);
                } catch (Throwable th2) {
                    Future future3 = futureB;
                    if (future3 != null && !future3.isDone()) {
                        futureB.cancel(true);
                    }
                    throw th2;
                }
            }
        });
    }

    public void a(final Context context, final String str, final String str2, final String str3, final CtSetting ctSetting, final ResultListener resultListener) {
        int totalTimeout = CtSetting.getTotalTimeout(ctSetting);
        final String strA = cn.com.chinatelecom.account.api.c.d.a();
        String strA2 = cn.com.chinatelecom.account.api.c.d.a(context);
        final String strC = cn.com.chinatelecom.account.api.c.a.c(context);
        cn.com.chinatelecom.account.api.c.f.a(strA).a(strA2).c(strC).b(cn.com.chinatelecom.account.api.c.g.e(context));
        a(context, strA, new g.a() { // from class: cn.com.chinatelecom.account.api.a.1
            @Override // java.lang.Runnable
            public void run() {
                String strA3 = a.this.a(context, str, str2, str3, ctSetting, null, strA, strC);
                if (a()) {
                    return;
                }
                CtAuth.postResultOnMainThread(context, strA, strA3, resultListener);
            }
        }, totalTimeout, resultListener);
    }

    public void b(final Context context, final String str, final String str2, final String str3, final CtSetting ctSetting, final ResultListener resultListener) {
        int totalTimeout = CtSetting.getTotalTimeout(ctSetting);
        final String strA = cn.com.chinatelecom.account.api.c.d.a();
        String strA2 = cn.com.chinatelecom.account.api.c.d.a(context);
        final String strC = cn.com.chinatelecom.account.api.c.a.c(context);
        cn.com.chinatelecom.account.api.c.f.a(strA).a(strA2).c(strC).b("BOTH");
        if (Build.VERSION.SDK_INT < 21) {
            a(context, strA, new g.a() { // from class: cn.com.chinatelecom.account.api.a.3
                @Override // java.lang.Runnable
                public void run() {
                    cn.com.chinatelecom.account.api.b.e eVar = new cn.com.chinatelecom.account.api.b.e();
                    Context context2 = context;
                    if (!eVar.a(context2, h.a(context2))) {
                        if (a()) {
                            return;
                        }
                        cn.com.chinatelecom.account.api.c.f.a(strA).g("Switching network failed (4.x)").a(80800).e("WIFI切换超时(4.x)");
                        CtAuth.info(a.f981a, "切换网络超时(4.x)");
                        CtAuth.postResultOnMainThread(context, strA, j.f(), resultListener);
                        return;
                    }
                    if (a()) {
                        return;
                    }
                    String strA3 = a.this.a(context, str, str2, str3, ctSetting, null, strA, strC);
                    if (a()) {
                        return;
                    }
                    CtAuth.postResultOnMainThread(context, strA, strA3, resultListener);
                }
            }, totalTimeout, resultListener);
            return;
        }
        cn.com.chinatelecom.account.api.b.e eVar = new cn.com.chinatelecom.account.api.b.e();
        eVar.a(context, new cn.com.chinatelecom.account.api.b.e.a() { // from class: cn.com.chinatelecom.account.api.a.2
            private boolean j = false;
            private boolean k = false;

            @Override // cn.com.chinatelecom.account.api.b.e.a
            public synchronized void a() {
                this.j = true;
                synchronized (a.this) {
                    a.this.f982b = true;
                }
                if (!this.k) {
                    cn.com.chinatelecom.account.api.c.f.a(strA).a(80000).e("请求超时");
                    CtAuth.postResultOnMainThread(context, strA, j.c(), resultListener);
                }
            }

            @Override // cn.com.chinatelecom.account.api.b.e.a
            public synchronized void a(int i, String str4, long j) {
                if (!this.j && !this.k) {
                    this.k = true;
                    cn.com.chinatelecom.account.api.c.f.a(strA).g("Switching network failed (L)").a(i).e(str4).b(j);
                    CtAuth.postResultOnMainThread(context, strA, j.a(i, str4), resultListener);
                    CtAuth.info(a.f981a, "Switching network failed (L), errorMsg :" + str4 + " , expendTime ：" + j);
                }
            }

            @Override // cn.com.chinatelecom.account.api.b.e.a
            public void a(Network network, long j) {
                CtAuth.info(a.f981a, "Switching network successfully (L) , expendTime ：" + j);
                if (this.j || this.k) {
                    return;
                }
                String strA3 = a.this.a(context, str, str2, str3, ctSetting, network, strA, strC);
                synchronized (this) {
                    if (!this.j && !this.k) {
                        this.k = true;
                        cn.com.chinatelecom.account.api.c.f.a(strA).b(j);
                        CtAuth.postResultOnMainThread(context, strA, strA3, resultListener);
                    }
                }
            }
        });
        eVar.a(totalTimeout);
    }
}
