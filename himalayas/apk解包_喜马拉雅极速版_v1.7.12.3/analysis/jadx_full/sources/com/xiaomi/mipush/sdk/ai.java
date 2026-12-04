package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.xiaomi.push.eu;
import com.xiaomi.push.hk;

/* JADX INFO: loaded from: classes.dex */
final class ai implements eu.a {
    ai() {
    }

    @Override // com.xiaomi.push.eu.a
    public void a(Context context, hk hkVar) {
        MiTinyDataClient.upload(context, hkVar);
    }
}
