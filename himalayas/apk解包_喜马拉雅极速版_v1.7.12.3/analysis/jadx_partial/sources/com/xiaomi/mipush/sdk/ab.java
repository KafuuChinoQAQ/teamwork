package com.xiaomi.mipush.sdk;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
class ab {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f4417a = 0;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    String f54a = "";

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof ab)) {
            return false;
        }
        ab abVar = (ab) obj;
        return !TextUtils.isEmpty(abVar.f54a) && abVar.f54a.equals(this.f54a);
    }
}
