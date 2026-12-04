package com.sdk.base.framework.b;

import android.os.SystemClock;
import android.util.Log;
import com.sdk.base.module.manager.SDKManager;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.net.HttpURLConnection;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class f<T> extends com.sdk.base.framework.b.c.c<Object, Object, Void> implements com.sdk.base.framework.b.b.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static d f3007b = new d();
    private com.sdk.base.framework.c.b<T> d;
    private String e;
    private String f;
    private int h;
    private long j;
    private l<T> p;
    private long q;
    private long c = d.a();
    private g g = g.f3008a;
    private boolean i = true;
    private String k = null;
    private boolean l = false;
    private Boolean m = false;
    private Boolean n = false;
    private Boolean o = false;

    public f(h<T> hVar) {
        this.p = hVar.b();
        l<T> lVar = this.p;
        if (lVar != null) {
            this.e = lVar.a();
            this.f = this.p.e();
            this.h = this.p.g();
            this.d = this.p.h();
        }
    }

    private m<T> a(h<T> hVar, HttpURLConnection httpURLConnection) {
        String strA;
        m<T> mVarA = null;
        try {
            if (d.b(this.e) && (strA = f3007b.a(this.f)) != null) {
                return new m<>(0, strA, true);
            }
            if (this.m.booleanValue() && this.l) {
                File file = new File(this.k);
                long length = (file.isFile() && file.exists()) ? file.length() : 0L;
                if (length > 0) {
                    httpURLConnection.setRequestProperty("RANGE", "bytes=" + length + Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                }
            }
            if (!b()) {
                this.q = System.currentTimeMillis();
                mVarA = b(hVar, hVar.a(httpURLConnection));
            }
            return mVarA == null ? new m<>(1, "网络访问异常", false) : mVarA;
        } catch (Throwable th) {
            com.sdk.base.framework.g.g.b.b(th.toString());
            com.sdk.base.framework.b.a.c.b("PriorityAsyncTask", "网络访问异常：" + th.toString(), this.f2990a);
            int i = this.h;
            if (i > 0) {
                this.h = i - 1;
                mVarA = a(hVar, httpURLConnection);
            }
        }
    }

    private m<T> b(h<T> hVar, HttpURLConnection httpURLConnection) throws Throwable {
        String str;
        if (b()) {
            return new m<>(1, "网络访问已取消", false);
        }
        int responseCode = -1;
        try {
            com.sdk.base.framework.g.g.b.a(httpURLConnection.getURL().toString(), System.currentTimeMillis() - this.q);
            if (httpURLConnection != null) {
                responseCode = httpURLConnection.getResponseCode();
                String str2 = "net请求host：" + httpURLConnection.getURL().getHost() + "\n net请求path：" + httpURLConnection.getURL().getPath() + "\n  net请求码：" + responseCode;
                Boolean bool = this.f2990a;
                if (str2 == null) {
                    str2 = "";
                }
                if (bool.booleanValue()) {
                    Log.d("PriorityAsyncTask", str2);
                }
            }
            if (this.f2990a.booleanValue()) {
                com.sdk.base.framework.b.a.c.a("PriorityAsyncTask", "响应返回：code=" + responseCode + ";耗时=" + (System.currentTimeMillis() - this.q), this.f2990a);
            }
            if (responseCode < 300) {
                Object objA = null;
                if (httpURLConnection != null) {
                    this.i = false;
                    if (this.l) {
                        this.m = Boolean.valueOf(this.m.booleanValue() && com.sdk.base.framework.g.e.a.a(httpURLConnection));
                        String strB = this.n.booleanValue() ? com.sdk.base.framework.g.e.a.b(httpURLConnection) : null;
                        new com.sdk.base.framework.b.b.b();
                        com.sdk.base.framework.b.b.b.a(httpURLConnection, this, this.k, this.m.booleanValue(), strB);
                    }
                    if (this.o.booleanValue()) {
                        new com.sdk.base.framework.b.b.a();
                        objA = com.sdk.base.framework.b.b.a.a(httpURLConnection);
                    } else {
                        new com.sdk.base.framework.b.b.d();
                        objA = com.sdk.base.framework.b.b.d.a(httpURLConnection, this, "UTF-8");
                        if (d.b(this.e)) {
                            f3007b.a(this.f, (String) objA, this.c);
                        }
                    }
                }
                return new m<>(0, objA, false);
            }
            if (responseCode == 301 || responseCode == 302) {
                String headerField = httpURLConnection.getHeaderField("Location");
                String headerField2 = httpURLConnection.getHeaderField("Set-Cookie");
                String path = httpURLConnection.getURL().getPath();
                if (com.sdk.base.framework.b.a.c.b(headerField).booleanValue() && hVar != null) {
                    hVar.b().b(headerField);
                    HttpURLConnection httpURLConnectionA = hVar.a(headerField);
                    if (com.sdk.base.framework.b.a.c.b(headerField2).booleanValue()) {
                        if ("/ctcnet/gctcmc.do".equals(path)) {
                            com.sdk.base.framework.g.b.a.b(SDKManager.getContext(), "ctc", headerField2);
                            com.sdk.base.framework.b.a.c.a("PriorityAsyncTask", "mdb Cookie cache", this.f2990a);
                        }
                        str = "Cookie";
                    } else {
                        str = "Cookie";
                        headerField2 = com.sdk.base.framework.g.b.a.b(SDKManager.getContext(), "ctc");
                    }
                    httpURLConnectionA.setRequestProperty(str, headerField2);
                    if (httpURLConnectionA == null) {
                        return new m<>(0, c(), false);
                    }
                    if (httpURLConnectionA != null) {
                        hVar.c();
                        return a(hVar, httpURLConnectionA);
                    }
                }
            }
            com.sdk.base.framework.g.g.b.b("服务异常 ResponseCode = " + responseCode);
            com.sdk.base.framework.b.a.c.b("PriorityAsyncTask", "服务异常 ResponseCode = " + responseCode, this.f2990a);
            return new m<>(0, "服务端数据格式出错", false);
        } catch (Exception e) {
            com.sdk.base.framework.g.g.b.b(e.toString());
            com.sdk.base.framework.b.a.c.b("PriorityAsyncTask", e.toString(), this.f2990a);
            return new m<>(1, "网络访问异常", false);
        }
    }

    private static String c() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", 1);
            jSONObject.put("status", 102001);
            jSONObject.put("msg", "选择流量通道失败");
            return jSONObject.toString();
        } catch (JSONException unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.sdk.base.framework.b.c.c
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Void b(Object... objArr) {
        if (this.g != g.e && objArr != null && objArr.length != 0) {
            if (objArr.length == 4) {
                this.k = String.valueOf(objArr[1]);
                this.l = this.k != null;
                this.m = (Boolean) objArr[2];
                this.n = (Boolean) objArr[3];
            }
            if (objArr.length == 2) {
                this.o = (Boolean) objArr[1];
            }
            try {
                this.j = SystemClock.uptimeMillis();
                d(1);
                h<T> hVar = (h) objArr[0];
                this.f = hVar.a();
                HttpURLConnection httpURLConnectionA = hVar.a(this.f);
                if (httpURLConnectionA == null) {
                    d(4, new m(0, c(), false));
                    return null;
                }
                m<T> mVarA = a(hVar, httpURLConnectionA);
                if (mVarA != null) {
                    d(mVarA.a() == 0 ? new Object[]{4, mVarA} : new Object[]{3, Integer.valueOf(mVarA.a()), mVarA.b()});
                    return null;
                }
            } catch (Exception e) {
                com.sdk.base.framework.g.g.b.b(e.toString());
                com.sdk.base.framework.b.a.c.b("PriorityAsyncTask", "网络访问异常：\n" + e.toString(), this.f2990a);
                d(3, 302002, "网络访问异常");
            }
        }
        return null;
    }

    @Override // com.sdk.base.framework.b.c.c
    public final void a() {
        this.g = g.e;
        if (b()) {
            return;
        }
        try {
            a(true);
        } catch (Throwable th) {
            com.sdk.base.framework.b.a.c.b("PriorityAsyncTask", th.getMessage(), this.f2990a);
        }
    }

    @Override // com.sdk.base.framework.b.c.c
    protected final void a(Object... objArr) {
        if (this.g == g.e || objArr == null || objArr.length == 0 || this.d == null) {
            return;
        }
        switch (((Integer) objArr[0]).intValue()) {
            case 1:
                this.g = g.f3009b;
                break;
            case 2:
                if (objArr.length == 3) {
                    this.g = g.c;
                    Long.parseLong(String.valueOf(objArr[1]));
                    Long.parseLong(String.valueOf(objArr[2]));
                    break;
                }
                break;
            case 3:
                if (objArr.length == 3) {
                    this.g = g.d;
                    this.d.a(((Integer) objArr[1]).intValue(), (String) objArr[2]);
                    break;
                }
                break;
            case 4:
                if (objArr.length == 2) {
                    this.g = g.f;
                    com.sdk.base.framework.c.b<T> bVar = this.d;
                    m<T> mVar = (m) objArr[1];
                    this.p.e();
                    bVar.a(mVar);
                    break;
                }
                break;
        }
    }

    @Override // com.sdk.base.framework.b.b.c
    public final boolean a(long j, long j2, boolean z) {
        Object[] objArr;
        if (this.d != null && this.g != g.e) {
            if (z) {
                objArr = new Object[]{2, Long.valueOf(j), Long.valueOf(j2)};
            } else {
                long jUptimeMillis = SystemClock.uptimeMillis();
                if (jUptimeMillis - this.j >= this.d.a()) {
                    this.j = jUptimeMillis;
                    objArr = new Object[]{2, Long.valueOf(j), Long.valueOf(j2)};
                }
            }
            d(objArr);
        }
        return this.g != g.e;
    }
}
