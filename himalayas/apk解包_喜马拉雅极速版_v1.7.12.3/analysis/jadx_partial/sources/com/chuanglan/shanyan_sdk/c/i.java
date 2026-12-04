package com.chuanglan.shanyan_sdk.c;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Movie;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.os.Handler;
import android.view.View;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f2437a = Color.parseColor("#FFFFFF");
    private static volatile i aIa;
    private InputStream aFn;
    private Movie aIb;
    private Bitmap aIc;
    private Canvas aId;
    private Paint aIe;
    private View e;
    private Handler i = new Handler();
    private final long j = 16;
    private Runnable k = new Runnable() { // from class: com.chuanglan.shanyan_sdk.c.i.1
        @Override // java.lang.Runnable
        public void run() {
            try {
                i.this.d();
                if (i.this.e != null) {
                    i.this.i.postDelayed(i.this.k, 16L);
                }
            } catch (Exception e) {
                e.printStackTrace();
                j.b("GifDecoder", "e=" + e.toString());
            }
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        this.aId.save();
        this.aIe = new Paint(1);
        this.aIe.setColor(f2437a);
        this.aIe.setStyle(Paint.Style.FILL);
        this.aIe.setAntiAlias(true);
        this.aIe.setDither(true);
        this.aId.drawPaint(this.aIe);
        this.aIb.setTime((int) (System.currentTimeMillis() % ((long) this.aIb.duration())));
        this.aIb.draw(this.aId, 0.0f, 0.0f);
        BitmapDrawable bitmapDrawable = new BitmapDrawable(this.aIc);
        View view = this.e;
        if (view != null) {
            view.setBackground(bitmapDrawable);
        }
        this.aId.restore();
    }

    public static i vG() {
        if (aIa == null) {
            synchronized (i.class) {
                if (aIa == null) {
                    aIa = new i();
                }
            }
        }
        return aIa;
    }

    public void a(View view) {
        this.e = view;
        InputStream inputStream = this.aFn;
        if (inputStream == null) {
            return;
        }
        if (view == null) {
            j.b("GifDecoder", "imagetView can not be null");
            return;
        }
        this.aIb = Movie.decodeStream(inputStream);
        Movie movie = this.aIb;
        if (movie == null) {
            j.b("GifDecoder", "Illegal gif file");
        } else {
            if (movie.width() <= 0 || this.aIb.height() <= 0) {
                return;
            }
            this.aIc = Bitmap.createBitmap(this.aIb.width(), this.aIb.height(), Bitmap.Config.RGB_565);
            this.aId = new Canvas(this.aIc);
            this.i.post(this.k);
        }
    }

    public void b() {
        if (this.e != null) {
            this.e = null;
        }
    }

    public i g(InputStream inputStream) {
        h(inputStream);
        return this;
    }

    public void h(InputStream inputStream) {
        InputStream inputStream2 = this.aFn;
        if (inputStream2 != null) {
            try {
                inputStream2.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        this.aFn = inputStream;
    }
}
