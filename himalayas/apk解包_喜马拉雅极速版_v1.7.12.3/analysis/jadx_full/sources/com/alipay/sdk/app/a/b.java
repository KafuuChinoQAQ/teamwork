package com.alipay.sdk.app.a;

import android.content.Context;
import android.text.TextUtils;
import com.alipay.sdk.i.k;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Context f1134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f1135b;

    b(Context context, String str) {
        this.f1134a = context;
        this.f1135b = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.alipay.sdk.e.a.c cVar = new com.alipay.sdk.e.a.c();
        try {
            String strB = k.b(this.f1134a, "alipay_cashier_statistic_record", null);
            if (!TextUtils.isEmpty(strB) && cVar.w(this.f1134a, strB) != null) {
                k.b(this.f1134a, "alipay_cashier_statistic_record");
            }
        } catch (Throwable unused) {
        }
        try {
            if (TextUtils.isEmpty(this.f1135b)) {
                return;
            }
            cVar.w(this.f1134a, this.f1135b);
        } catch (IOException unused2) {
            k.a(this.f1134a, "alipay_cashier_statistic_record", this.f1135b);
        } catch (Throwable unused3) {
        }
    }
}
