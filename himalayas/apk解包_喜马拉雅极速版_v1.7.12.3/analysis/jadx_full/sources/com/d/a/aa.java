package com.d.a;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
class aa extends z {
    private final Context context;

    aa(Context context) {
        this.context = context;
    }

    @Override // com.d.a.z
    public boolean a(x xVar) {
        if (xVar.resourceId != 0) {
            return true;
        }
        return "android.resource".equals(xVar.uri.getScheme());
    }

    @Override // com.d.a.z
    public z.a a(x xVar, int i) throws IOException {
        Resources resourcesA = ah.a(this.context, xVar);
        return new z.a(a(resourcesA, ah.a(resourcesA, xVar), xVar), u.d.DISK);
    }

    private static Bitmap a(Resources resources, int i, x xVar) {
        BitmapFactory.Options optionsF = f(xVar);
        if (a(optionsF)) {
            BitmapFactory.decodeResource(resources, i, optionsF);
            a(xVar.bbn, xVar.bbo, optionsF, xVar);
        }
        return BitmapFactory.decodeResource(resources, i, optionsF);
    }
}
