package com.bytedance.sdk.a.b;

import com.bytedance.sdk.a.d.m;
import com.bytedance.sdk.a.d.p;
import com.bytedance.sdk.a.d.r;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes.dex */
public abstract class g<T> extends com.bytedance.sdk.a.d.c<T> {
    private static final String c = String.format("application/json; charset=%s", "utf-8");
    private final Object d;
    private p.a<T> e;
    private final String f;

    @Override // com.bytedance.sdk.a.d.c
    protected abstract p<T> a(m mVar);

    public g(int i, String str, String str2, p.a<T> aVar) {
        super(i, str, aVar);
        this.d = new Object();
        this.e = aVar;
        this.f = str2;
    }

    @Override // com.bytedance.sdk.a.d.c
    public void cancel() {
        super.cancel();
        synchronized (this.d) {
            this.e = null;
        }
    }

    @Override // com.bytedance.sdk.a.d.c
    protected void a(p<T> pVar) {
        p.a<T> aVar;
        synchronized (this.d) {
            aVar = this.e;
        }
        if (aVar != null) {
            aVar.a(pVar);
        }
    }

    @Override // com.bytedance.sdk.a.d.c
    @Deprecated
    public byte[] getPostBody() {
        return getBody();
    }

    @Override // com.bytedance.sdk.a.d.c
    public String getBodyContentType() {
        return c;
    }

    @Override // com.bytedance.sdk.a.d.c
    public byte[] getBody() {
        try {
            if (this.f == null) {
                return null;
            }
            return this.f.getBytes("utf-8");
        } catch (UnsupportedEncodingException unused) {
            r.d("Unsupported Encoding while trying to get the bytes of %s using %s", this.f, "utf-8");
            return null;
        }
    }
}
