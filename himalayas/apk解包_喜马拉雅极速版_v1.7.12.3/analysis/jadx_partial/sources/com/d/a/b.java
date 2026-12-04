package com.d.a;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
class b extends z {
    private static final int aZm = 22;
    private AssetManager axa;
    private final Context context;
    private final Object lock = new Object();

    public b(Context context) {
        this.context = context;
    }

    @Override // com.d.a.z
    public boolean a(x xVar) {
        Uri uri = xVar.uri;
        return "file".equals(uri.getScheme()) && !uri.getPathSegments().isEmpty() && "android_asset".equals(uri.getPathSegments().get(0));
    }

    @Override // com.d.a.z
    public z.a a(x xVar, int i) throws IOException {
        if (this.axa == null) {
            synchronized (this.lock) {
                if (this.axa == null) {
                    this.axa = this.context.getAssets();
                }
            }
        }
        return new z.a(this.axa.open(b(xVar)), u.d.DISK);
    }

    static String b(x xVar) {
        return xVar.uri.toString().substring(aZm);
    }
}
