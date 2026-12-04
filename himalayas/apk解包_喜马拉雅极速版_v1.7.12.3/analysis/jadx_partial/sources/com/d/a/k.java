package com.d.a;

import android.content.Context;
import android.media.ExifInterface;
import android.net.Uri;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
class k extends g {
    k(Context context) {
        super(context);
    }

    @Override // com.d.a.g, com.d.a.z
    public boolean a(x xVar) {
        return "file".equals(xVar.uri.getScheme());
    }

    @Override // com.d.a.g, com.d.a.z
    public z.a a(x xVar, int i) throws IOException {
        return new z.a(null, d(xVar), u.d.DISK, j(xVar.uri));
    }

    static int j(Uri uri) throws IOException {
        return new ExifInterface(uri.getPath()).getAttributeInt("Orientation", 1);
    }
}
