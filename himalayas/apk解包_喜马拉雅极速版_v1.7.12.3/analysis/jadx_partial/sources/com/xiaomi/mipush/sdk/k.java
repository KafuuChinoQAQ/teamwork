package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
final class k implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Context f4456a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ f f94a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ String f95a;

    k(String str, Context context, f fVar) {
        this.f95a = str;
        this.f4456a = context;
        this.f94a = fVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (TextUtils.isEmpty(this.f95a)) {
            return;
        }
        String strSubstring = "";
        for (String str : this.f95a.split(Constants.WAVE_SEPARATOR)) {
            if (!TextUtils.isEmpty(str) && str.startsWith("token:")) {
                strSubstring = str.substring(str.indexOf(Constants.COLON_SEPARATOR) + 1);
                break;
            }
        }
        if (TextUtils.isEmpty(strSubstring)) {
            com.xiaomi.channel.commonutils.logger.b.m17a("ASSEMBLE_PUSH : receive incorrect token");
            return;
        }
        com.xiaomi.channel.commonutils.logger.b.m17a("ASSEMBLE_PUSH : receive correct token");
        j.d(this.f4456a, this.f94a, strSubstring);
        j.m73a(this.f4456a);
    }
}
