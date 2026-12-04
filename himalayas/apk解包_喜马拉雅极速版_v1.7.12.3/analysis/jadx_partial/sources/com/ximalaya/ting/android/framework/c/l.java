package com.ximalaya.ting.android.framework.c;

import android.graphics.Bitmap;
import com.d.a.af;

/* JADX INFO: loaded from: classes2.dex */
public class l implements af {
    h.j bsQ;
    String bus;

    public l(String str, h.j jVar) {
        this.bsQ = jVar;
        this.bus = str;
    }

    @Override // com.d.a.af
    public Bitmap j(Bitmap bitmap) {
        h.j jVar = this.bsQ;
        Bitmap bitmapM = jVar != null ? jVar.m(bitmap) : null;
        if (bitmapM == null || bitmapM == bitmap) {
            return bitmap;
        }
        if (!bitmap.isRecycled()) {
            bitmap.recycle();
        }
        return bitmapM;
    }

    @Override // com.d.a.af
    public String Cb() {
        String str = this.bus;
        h.j jVar = this.bsQ;
        return (jVar == null || jVar.Cb() == null) ? str : this.bsQ.Cb();
    }
}
