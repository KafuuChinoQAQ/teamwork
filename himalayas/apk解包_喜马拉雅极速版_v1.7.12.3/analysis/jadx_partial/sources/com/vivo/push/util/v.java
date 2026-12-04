package com.vivo.push.util;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class v extends a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static v f4379b;

    public static synchronized v b() {
        if (f4379b == null) {
            f4379b = new v();
        }
        return f4379b;
    }

    public final void a(Context context) {
        if (this.f4359a == null) {
            this.f4359a = context;
            a(context, "com.vivo.push_preferences");
        }
    }
}
