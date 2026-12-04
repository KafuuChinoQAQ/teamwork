package com.bytedance.sdk.a.d;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class c<T> implements Comparable<c<T>> {
    public static final int METHOD_DELETE = 3;
    public static final int METHOD_DEPRECATED_GET_OR_POST = -1;
    public static final int METHOD_GET = 0;
    public static final int METHOD_HEAD = 4;
    public static final int METHOD_OPTIONS = 5;
    public static final int METHOD_PATCH = 7;
    public static final int METHOD_POST = 1;
    public static final int METHOD_PUT = 2;
    public static final int METHOD_TRACE = 6;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected p.a<T> f1264a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Handler f1265b;
    private final r.a c;
    private final int d;
    private String e;
    private String f;
    private final int g;
    private final Object h;
    private Integer i;
    private o j;
    private boolean k;
    private boolean l;
    private boolean m;
    private boolean n;
    private com.bytedance.sdk.a.g.e o;
    private com.bytedance.sdk.a.g.b.a p;
    private Object q;
    private long r;
    private long s;
    private boolean t;
    private String u;
    private Map<String, Object> v;
    private a w;

    interface a {
        void a(c<?> cVar);

        void a(c<?> cVar, p<?> pVar);
    }

    public enum b {
        LOW,
        NORMAL,
        HIGH,
        IMMEDIATE
    }

    protected abstract p<T> a(m mVar);

    protected com.bytedance.sdk.a.f.a a(com.bytedance.sdk.a.f.a aVar) {
        return aVar;
    }

    protected void a(long j, long j2) {
    }

    protected abstract void a(p<T> pVar);

    protected Map<String, String> c() throws com.bytedance.sdk.a.f.b {
        return null;
    }

    protected String d() {
        return "UTF-8";
    }

    @Deprecated
    public c(String str, p.a aVar) {
        this(-1, str, aVar);
    }

    public c(int i, String str, p.a aVar) {
        this.c = r.a.f1297a ? new r.a() : null;
        this.f = "VADNetAgent/0";
        this.h = new Object();
        this.k = true;
        this.l = false;
        this.m = false;
        this.n = false;
        this.p = null;
        this.r = 0L;
        this.s = 0L;
        this.t = true;
        this.f1265b = new Handler(Looper.getMainLooper());
        this.d = i;
        this.e = str;
        this.f1264a = aVar;
        setRetryPolicy(new h());
        this.g = b(str);
    }

    public c addExtra(String str, Object obj) {
        if (TextUtils.isEmpty(str) || obj == null) {
            return this;
        }
        if (this.v == null) {
            this.v = new HashMap();
        }
        this.v.put(str, obj);
        return this;
    }

    public Map<String, Object> getExtra() {
        return this.v;
    }

    public long getStartTime() {
        return this.r;
    }

    public void setStartTime() {
        this.r = SystemClock.elapsedRealtime();
    }

    public long getNetDuration() {
        return this.s;
    }

    public void setNetDuration(long j) {
        this.s = j;
    }

    public boolean isResponseOnMain() {
        return this.t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c<?> setResponseOnMain(boolean z) {
        this.t = z;
        return this;
    }

    public int getMethod() {
        return this.d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c<?> setTag(Object obj) {
        this.q = obj;
        return this;
    }

    public Object getTag() {
        return this.q;
    }

    public p.a getBaseListener() {
        p.a<T> aVar;
        synchronized (this.h) {
            aVar = this.f1264a;
        }
        return aVar;
    }

    public int getTrafficStatsTag() {
        return this.g;
    }

    private static int b(String str) {
        Uri uri;
        String host;
        try {
            if (TextUtils.isEmpty(str) || (uri = Uri.parse(str)) == null || (host = uri.getHost()) == null) {
                return 0;
            }
            return host.hashCode();
        } catch (Throwable unused) {
            return 0;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c<?> setRetryPolicy(com.bytedance.sdk.a.g.e eVar) {
        this.o = eVar;
        return this;
    }

    public void addMarker(String str) {
        if (r.a.f1297a) {
            this.c.a(str, Thread.currentThread().getId());
        }
    }

    public String getUserAgent() {
        return this.f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c<?> setUserAgent(String str) {
        this.f = str;
        return this;
    }

    void a(final String str) {
        o oVar = this.j;
        if (oVar != null) {
            oVar.h(this);
        }
        if (r.a.f1297a) {
            final long id = Thread.currentThread().getId();
            if (Looper.myLooper() != Looper.getMainLooper()) {
                this.f1265b.post(new Runnable() { // from class: com.bytedance.sdk.a.d.c.1
                    @Override // java.lang.Runnable
                    public void run() {
                        c.this.c.a(str, id);
                        c.this.c.a(c.this.toString());
                    }
                });
            } else {
                this.c.a(str, id);
                this.c.a(toString());
            }
        }
    }

    void a(int i) {
        o oVar = this.j;
        if (oVar != null) {
            oVar.a(this, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c<?> setRequestQueue(o oVar) {
        this.j = oVar;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final c<?> setSequence(int i) {
        this.i = Integer.valueOf(i);
        return this;
    }

    public final o getRequestQueue() {
        return this.j;
    }

    public final int getSequence() {
        Integer num = this.i;
        if (num == null) {
            throw new IllegalStateException("getSequence called before setSequence");
        }
        return num.intValue();
    }

    public String getUrl() {
        return this.e;
    }

    public void setUrl(String str) {
        this.e = str;
    }

    public String getCacheKey() {
        String url = getUrl();
        int method = getMethod();
        if (method == 0 || method == -1) {
            return url;
        }
        return Integer.toString(method) + '-' + url;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c<?> setCacheEntry(com.bytedance.sdk.a.g.b.a aVar) {
        this.p = aVar;
        return this;
    }

    public com.bytedance.sdk.a.g.b.a getCacheEntry() {
        return this.p;
    }

    public void cancel() {
        synchronized (this.h) {
            this.l = true;
            this.f1264a = null;
        }
    }

    public boolean isCanceled() {
        boolean z;
        synchronized (this.h) {
            z = this.l;
        }
        return z;
    }

    public Map<String, String> getHeaders() throws com.bytedance.sdk.a.f.b {
        return Collections.emptyMap();
    }

    @Deprecated
    protected Map<String, String> a() throws com.bytedance.sdk.a.f.b {
        return c();
    }

    @Deprecated
    protected String b() {
        return d();
    }

    @Deprecated
    public byte[] getPostBody() throws com.bytedance.sdk.a.f.b {
        Map<String, String> mapA = a();
        if (mapA == null || mapA.size() <= 0) {
            return null;
        }
        return a(mapA, b());
    }

    public String getBodyContentType() {
        return "application/x-www-form-urlencoded; charset=" + d();
    }

    public byte[] getBody() throws com.bytedance.sdk.a.f.b {
        Map<String, String> mapC = c();
        if (mapC == null || mapC.size() <= 0) {
            return null;
        }
        return a(mapC, d());
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private byte[] a(Map<String, String> map, String str) {
        StringBuilder sb = new StringBuilder();
        try {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry.getKey() == null || entry.getValue() == null) {
                    throw new IllegalArgumentException(String.format("Request#getParams() or Request#getPostParams() returned a map containing a null key or value: (%s, %s). All keys and values must be non-null.", entry.getKey(), entry.getValue()));
                }
                sb.append(URLEncoder.encode(entry.getKey(), str));
                sb.append('=');
                sb.append(URLEncoder.encode(entry.getValue(), str));
                sb.append('&');
            }
            return sb.toString().getBytes(str);
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("Encoding not supported: " + str, e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final c<?> setShouldCache(boolean z) {
        this.k = z;
        return this;
    }

    public final boolean shouldCache() {
        return this.k;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final c<?> setShouldRetryServerErrors(boolean z) {
        this.n = z;
        return this;
    }

    public final boolean shouldRetryServerErrors() {
        return this.n;
    }

    public b getPriority() {
        return b.NORMAL;
    }

    public final int getTimeoutMs() {
        return getRetryPolicy().a();
    }

    public com.bytedance.sdk.a.g.e getRetryPolicy() {
        return this.o;
    }

    public void markDelivered() {
        synchronized (this.h) {
            this.m = true;
        }
    }

    public boolean hasHadResponseDelivered() {
        boolean z;
        synchronized (this.h) {
            z = this.m;
        }
        return z;
    }

    public void build(o oVar) {
        if (oVar != null) {
            oVar.g(this);
        }
    }

    public void deliverError(p<T> pVar) {
        p.a<T> aVar;
        synchronized (this.h) {
            aVar = this.f1264a;
        }
        if (aVar != null) {
            aVar.b(pVar);
        }
    }

    void a(a aVar) {
        synchronized (this.h) {
            this.w = aVar;
        }
    }

    public String getIpAddrStr() {
        return this.u;
    }

    public void setIpAddrStr(String str) {
        this.u = str;
    }

    void b(p<?> pVar) {
        a aVar;
        synchronized (this.h) {
            aVar = this.w;
        }
        if (aVar != null) {
            aVar.a(this, pVar);
        }
    }

    void e() {
        a aVar;
        synchronized (this.h) {
            aVar = this.w;
        }
        if (aVar != null) {
            aVar.a(this);
        }
    }

    @Override // java.lang.Comparable
    public int compareTo(c<T> cVar) {
        b priority = getPriority();
        b priority2 = cVar.getPriority();
        return priority == priority2 ? this.i.intValue() - cVar.i.intValue() : priority2.ordinal() - priority.ordinal();
    }

    public String toString() {
        String str = "0x" + Integer.toHexString(getTrafficStatsTag());
        StringBuilder sb = new StringBuilder();
        sb.append(isCanceled() ? "[X] " : "[ ] ");
        sb.append(getUrl());
        sb.append(" ");
        sb.append(str);
        sb.append(" ");
        sb.append(getPriority());
        sb.append(" ");
        sb.append(this.i);
        return sb.toString();
    }
}
