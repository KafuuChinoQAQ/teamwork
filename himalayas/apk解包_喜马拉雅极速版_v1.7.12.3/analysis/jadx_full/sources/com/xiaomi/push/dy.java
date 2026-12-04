package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;

/* JADX INFO: loaded from: classes.dex */
public class dy extends dx {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f4601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f4602b;
    private boolean c;
    private boolean d;

    public dy(Context context, int i, boolean z, boolean z2, boolean z3, boolean z4) {
        super(context, i);
        this.f4601a = z;
        this.f4602b = z2;
        if (l.d()) {
            this.f4602b = false;
        }
        this.c = z3;
        this.d = z4;
    }

    private String a(Context context) {
        return !this.d ? "off" : "";
    }

    private String b() {
        if (!this.f4601a) {
            return "off";
        }
        try {
            String strC = c();
            if (TextUtils.isEmpty(strC)) {
                return "";
            }
            return ay.a(strC) + Constants.ACCEPT_TIME_SEPARATOR_SP + ay.b(strC);
        } catch (Throwable unused) {
            return "";
        }
    }

    private String c() {
        return "";
    }

    private String d() {
        return !this.f4602b ? "off" : "";
    }

    private String e() {
        return !this.c ? "off" : "";
    }

    @Override // com.xiaomi.push.ai.a
    /* JADX INFO: renamed from: a */
    public int mo127a() {
        return 13;
    }

    @Override // com.xiaomi.push.dx
    public hi a() {
        return hi.DeviceBaseInfo;
    }

    @Override // com.xiaomi.push.dx
    /* JADX INFO: renamed from: a */
    public String mo198a() {
        return b() + "|" + d() + "|" + e() + "|" + a(this.f267a);
    }
}
