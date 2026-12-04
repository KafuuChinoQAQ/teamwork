package com.airbnb.lottie;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes.dex */
public class h {
    private final String auI;
    private Bitmap auJ;
    private final String fileName;
    private final int height;
    private final String id;
    private final int width;

    public h(int i, int i2, String str, String str2, String str3) {
        this.width = i;
        this.height = i2;
        this.id = str;
        this.fileName = str2;
        this.auI = str3;
    }

    public String getId() {
        return this.id;
    }

    public String getFileName() {
        return this.fileName;
    }

    public Bitmap getBitmap() {
        return this.auJ;
    }

    public void setBitmap(Bitmap bitmap) {
        this.auJ = bitmap;
    }
}
