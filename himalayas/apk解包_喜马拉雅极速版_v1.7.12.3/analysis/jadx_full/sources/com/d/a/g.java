package com.d.a;

import android.content.Context;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
class g extends z {
    final Context context;

    g(Context context) {
        this.context = context;
    }

    @Override // com.d.a.z
    public boolean a(x xVar) {
        return "content".equals(xVar.uri.getScheme());
    }

    @Override // com.d.a.z
    public z.a a(x xVar, int i) throws IOException {
        return new z.a(d(xVar), u.d.DISK);
    }

    InputStream d(x xVar) throws FileNotFoundException {
        return this.context.getContentResolver().openInputStream(xVar.uri);
    }
}
