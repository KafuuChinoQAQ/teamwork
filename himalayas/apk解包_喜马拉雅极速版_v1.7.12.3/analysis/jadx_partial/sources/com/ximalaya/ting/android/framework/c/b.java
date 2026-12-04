package com.ximalaya.ting.android.framework.c;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import com.d.a.af;
import com.ximalaya.ting.android.framework.BaseApplication;

/* JADX INFO: loaded from: classes2.dex */
public class b implements af {
    private boolean bsN;
    private int bsO;
    private boolean bsP = true;
    private h.j bsQ;
    private int radius;
    private String url;

    public b(boolean z, int i, int i2, String str) {
        this.bsN = z;
        this.bsO = i;
        this.radius = i2;
        this.url = str;
    }

    public void a(h.j jVar) {
        this.bsQ = jVar;
    }

    @Override // com.d.a.af
    public Bitmap j(Bitmap bitmap) {
        Bitmap bitmapA;
        Bitmap bitmapL;
        h.j jVar = this.bsQ;
        Bitmap bitmapM = jVar != null ? jVar.m(bitmap) : bitmap;
        if (bitmapM != null) {
            Context myApplicationContext = BaseApplication.getMyApplicationContext();
            int i = this.radius;
            int i2 = this.bsO;
            if (i2 == 0) {
                i2 = com.ximalaya.ting.android.framework.g.d.bwi;
            }
            bitmapA = com.ximalaya.ting.android.framework.g.d.a(myApplicationContext, bitmapM, i, i2, this.url);
            if (this.bsN && (bitmapL = l(bitmapA)) != null) {
                bitmapA = bitmapL;
            }
        } else {
            bitmapA = null;
        }
        if (bitmapA == null || bitmapA == bitmap) {
            return null;
        }
        if (!bitmap.isRecycled() && this.bsP) {
            bitmap.recycle();
        }
        return bitmapA;
    }

    @Override // com.d.a.af
    public String Cb() {
        return this.url;
    }

    private Bitmap l(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.eraseColor(Color.parseColor("#d8ffffff"));
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap2);
        Paint paint = new Paint(1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        canvas.drawBitmap(bitmapCreateBitmap, 0.0f, 0.0f, paint);
        paint.setXfermode(null);
        return bitmapCreateBitmap2;
    }
}
