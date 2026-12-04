package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.xiaomi.push.Cif;
import com.xiaomi.push.dk;
import com.xiaomi.push.hg;
import com.xiaomi.push.ht;

/* JADX INFO: loaded from: classes.dex */
public class s implements dk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f4465a;

    public s(Context context) {
        this.f4465a = context;
    }

    @Override // com.xiaomi.push.dk
    public String a() {
        return d.m55a(this.f4465a).d();
    }

    @Override // com.xiaomi.push.dk
    public void a(Cif cif, hg hgVar, ht htVar) {
        ay.a(this.f4465a).a(cif, hgVar, htVar);
    }
}
