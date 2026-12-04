package com.bytedance.sdk.openadsdk.component.banner;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.sdk.openadsdk.core.e.k;

/* JADX INFO: loaded from: classes.dex */
class c extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ImageView f1481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f1482b;
    private k c;

    public c(Context context) {
        super(context);
        this.f1482b = context;
        c();
    }

    private void c() {
        this.f1481a = new ImageView(this.f1482b);
        this.f1481a.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.f1481a.setScaleType(ImageView.ScaleType.FIT_XY);
        addView(this.f1481a);
    }

    k a() {
        return this.c;
    }

    void a(k kVar) {
        this.c = kVar;
    }

    void a(Bitmap bitmap) {
        this.f1481a.setImageBitmap(bitmap);
    }

    void b() {
        this.f1481a.setImageBitmap(null);
        setOnClickListener(null);
        this.c = null;
    }
}
