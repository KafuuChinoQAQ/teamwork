package com.bytedance.sdk.a.b;

import com.bytedance.sdk.a.d.m;
import com.bytedance.sdk.a.d.p;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes.dex */
public class j extends com.bytedance.sdk.a.d.c<String> {
    private final Object c;
    private p.a<String> d;

    public j(int i, String str, p.a<String> aVar) {
        super(i, str, aVar);
        this.c = new Object();
        this.d = aVar;
    }

    @Override // com.bytedance.sdk.a.d.c
    public void cancel() {
        super.cancel();
        synchronized (this.c) {
            this.d = null;
        }
    }

    @Override // com.bytedance.sdk.a.d.c
    protected void a(p<String> pVar) {
        p.a<String> aVar;
        synchronized (this.c) {
            aVar = this.d;
        }
        if (aVar != null) {
            aVar.a(pVar);
        }
    }

    @Override // com.bytedance.sdk.a.d.c
    protected p<String> a(m mVar) {
        String str;
        try {
            str = new String(mVar.f1291b, com.bytedance.sdk.a.e.c.a(mVar.c));
        } catch (UnsupportedEncodingException unused) {
            str = new String(mVar.f1291b);
        }
        return p.a(str, com.bytedance.sdk.a.e.c.c(mVar));
    }
}
