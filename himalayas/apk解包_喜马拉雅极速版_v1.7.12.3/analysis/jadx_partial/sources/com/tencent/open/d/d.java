package com.tencent.open.d;

import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Context f3563a;

    public static final Context a() {
        Context context = f3563a;
        if (context == null) {
            return null;
        }
        return context;
    }

    public static final void a(Context context) {
        f3563a = context;
    }

    public static final String b() {
        return a() == null ? "" : a().getPackageName();
    }

    public static final File FT() {
        if (a() == null) {
            return null;
        }
        return a().getFilesDir();
    }
}
