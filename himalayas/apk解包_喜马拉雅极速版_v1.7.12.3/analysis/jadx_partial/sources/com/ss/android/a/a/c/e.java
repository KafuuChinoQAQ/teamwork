package com.ss.android.a.a.c;

import android.text.TextUtils;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f3130a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3131b = -1;
    public long c = -1;
    public long d = -1;
    public String e;

    public boolean equals(Object obj) {
        if ((obj instanceof e) && obj != null) {
            e eVar = (e) obj;
            return ((this.f3130a > eVar.f3130a ? 1 : (this.f3130a == eVar.f3130a ? 0 : -1)) == 0) && (this.f3131b == eVar.f3131b) && ((this.c > eVar.c ? 1 : (this.c == eVar.c ? 0 : -1)) == 0) && ((TextUtils.isEmpty(this.e) && TextUtils.isEmpty(eVar.e)) || (!TextUtils.isEmpty(this.e) && !TextUtils.isEmpty(eVar.e) && this.e.equals(eVar.e)));
        }
        return super.equals(obj);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f3130a), Integer.valueOf(this.f3131b), Long.valueOf(this.c), this.e});
    }

    public void a(com.ss.android.socialbase.downloader.f.c cVar) {
        if (cVar == null) {
            return;
        }
        this.f3130a = cVar.g();
        this.f3131b = cVar.q();
        this.d = cVar.Q();
        this.c = cVar.ED();
        this.e = cVar.n();
    }
}
