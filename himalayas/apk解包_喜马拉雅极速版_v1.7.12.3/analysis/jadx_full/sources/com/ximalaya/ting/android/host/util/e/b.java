package com.ximalaya.ting.android.host.util.e;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.host.MainApplication;
import com.ximalaya.ting.android.host.activity.MainActivity;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.host.fragment.web.nativeweb.NativeHybridFragment;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;

/* JADX INFO: loaded from: classes2.dex */
public class b {

    public interface a {
        void jN(int i);
    }

    public static Drawable k(Context context, int i) throws Exception {
        Drawable drawableK = null;
        if (context == null) {
            return null;
        }
        try {
            drawableK = android.support.v4.content.a.k(context, i);
            drawableK.setBounds(0, 0, drawableK.getMinimumWidth(), drawableK.getMinimumHeight());
            return drawableK;
        } catch (Exception e) {
            if (com.ximalaya.ting.android.opensdk.a.b.isDebug) {
                throw e;
            }
            e.printStackTrace();
            return drawableK;
        }
    }

    public static Drawable a(Context context, int i, float f, float f2, float f3, float f4) {
        float f5 = (f / 128.0f) / 2.0f;
        float f6 = (f2 / 128.0f) / 2.0f;
        float f7 = (f3 / 128.0f) / 2.0f;
        float f8 = (f4 / 128.0f) / 2.0f;
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(context.getResources(), i);
        if (bitmapDecodeResource == null) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeResource.getWidth(), bitmapDecodeResource.getHeight(), bitmapDecodeResource.getConfig());
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        float[] fArr = {f5, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f6, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f7, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f8, 0.0f};
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.set(fArr);
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        canvas.drawBitmap(bitmapDecodeResource, new Matrix(), paint);
        if (!bitmapDecodeResource.isRecycled()) {
            bitmapDecodeResource.recycle();
        }
        BitmapDrawable bitmapDrawable = new BitmapDrawable(context.getResources(), bitmapCreateBitmap);
        bitmapDrawable.setBounds(0, 0, bitmapDrawable.getMinimumWidth(), bitmapDrawable.getMinimumHeight());
        return bitmapDrawable;
    }

    public static Drawable d(Context context, int i, String str) {
        if (str.charAt(0) == '#') {
            String strSubstring = str.substring(1);
            if (strSubstring.length() != 8 && strSubstring.length() != 6) {
                throw new IllegalArgumentException("请按规范传入颜色值#ffffffff或者#ffffff");
            }
            int i2 = 255;
            if (strSubstring.length() == 8) {
                i2 = Integer.parseInt(strSubstring.substring(0, 2), 16);
                strSubstring = strSubstring.substring(2);
            }
            return a(context, i, Integer.parseInt(strSubstring.substring(0, 2), 16), Integer.parseInt(strSubstring.substring(2, 4), 16), Integer.parseInt(strSubstring.substring(4, 6), 16), i2);
        }
        throw new IllegalArgumentException("请按规范传入颜色值#ffffffff或者#ffffff");
    }

    public static Drawable c(Context context, int i, int i2) {
        int color = context.getResources().getColor(i2);
        return a(context, i, Color.red(color), Color.green(color), Color.blue(color), Color.alpha(color));
    }

    @SuppressLint({"NewApi"})
    public static void setBackgroundDrawable(View view, Drawable drawable) {
        if (Build.VERSION.SDK_INT < 16) {
            view.setBackgroundDrawable(drawable);
        } else {
            view.setBackground(drawable);
        }
    }

    public static void a(final View view, Bitmap bitmap, final a aVar) {
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        android.support.v7.d.b.a aVar2 = new android.support.v7.d.b.a(bitmap);
        aVar2.da(16);
        aVar2.a(new android.support.v7.d.b.c() { // from class: com.ximalaya.ting.android.host.util.e.b.1
            @Override // android.support.v7.d.b.c
            public void b(android.support.v7.d.b bVar) {
                if (view != null) {
                    try {
                        android.support.v7.d.b.d dVarKf = bVar.kf();
                        int iKj = dVarKf != null ? dVarKf.kj() : -11908534;
                        if (aVar != null) {
                            aVar.jN(iKj);
                        } else {
                            view.setBackgroundColor(iKj);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        });
    }

    public static void a(Bitmap bitmap, final a aVar) {
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        android.support.v7.d.b.a aVar2 = new android.support.v7.d.b.a(bitmap);
        aVar2.da(16);
        aVar2.a(new android.support.v7.d.b.c() { // from class: com.ximalaya.ting.android.host.util.e.b.2
            @Override // android.support.v7.d.b.c
            public void b(android.support.v7.d.b bVar) {
                int iKj = -11908534;
                if (bVar == null) {
                    a aVar3 = aVar;
                    if (aVar3 != null) {
                        aVar3.jN(-11908534);
                        return;
                    }
                    return;
                }
                try {
                    android.support.v7.d.b.d dVarKf = bVar.kf();
                    iKj = dVarKf != null ? dVarKf.kj() : -11908534;
                    if (aVar != null) {
                        aVar.jN(iKj);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    a aVar4 = aVar;
                    if (aVar4 != null) {
                        aVar4.jN(iKj);
                    }
                }
            }
        });
    }

    public static void a(ImageView imageView, long j, boolean z, int i, int i2, BaseFragment2 baseFragment2) {
        Context myApplicationContext;
        StringBuilder sb;
        String str;
        if (imageView == null) {
            return;
        }
        if ((i < 0 && (com.ximalaya.ting.android.host.manager.a.c.getUid() != j || j <= 0)) || (!z && i < 0)) {
            imageView.setVisibility(8);
            return;
        }
        boolean z2 = i2 == 2;
        int iN = -1;
        if (i > 0 || (com.ximalaya.ting.android.host.manager.a.c.getUid() == j && i == 0)) {
            if (z2) {
                myApplicationContext = MainApplication.getMyApplicationContext();
                sb = new StringBuilder();
                str = "host_organization_level_";
            } else {
                myApplicationContext = MainApplication.getMyApplicationContext();
                sb = new StringBuilder();
                str = "host_anchor_level_";
            }
            sb.append(str);
            sb.append(i);
            iN = n(myApplicationContext, sb.toString(), "drawable");
        }
        if (iN <= 0) {
            imageView.setVisibility(8);
        } else {
            imageView.setImageResource(iN);
            imageView.setVisibility(0);
        }
        imageView.setOnClickListener(new AnonymousClass3(baseFragment2));
        AutoTraceHelper.d(imageView, "");
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.util.e.b$3, reason: invalid class name */
    static class AnonymousClass3 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
        final /* synthetic */ BaseFragment2 cpJ;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("LocalImageUtil.java", AnonymousClass3.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.util.view.LocalImageUtil$5", "android.view.View", "view", "", "void"), 570);
        }

        AnonymousClass3(BaseFragment2 baseFragment2) {
            this.cpJ = baseFragment2;
        }

        static final void a(AnonymousClass3 anonymousClass3, View view, org.a.a.a aVar) {
            if (anonymousClass3.cpJ == null) {
                return;
            }
            Bundle bundle = new Bundle();
            if (com.ximalaya.ting.android.host.manager.a.c.SH().SL() != null) {
                bundle.putString("extra_url", com.ximalaya.ting.android.host.util.b.e.aad().aeE());
                anonymousClass3.cpJ.a(NativeHybridFragment.class, bundle, (View) null);
            } else if (BaseApplication.getTopActivity() instanceof MainActivity) {
                com.ximalaya.ting.android.host.manager.a.c.j((MainActivity) BaseApplication.getTopActivity());
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new c(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    public static int n(Context context, String str, String str2) {
        if (context == null) {
            return -1;
        }
        return context.getResources().getIdentifier(str, str2, context.getPackageName());
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.util.e.b$b, reason: collision with other inner class name */
    public static class C0259b {
        private Context cpO;
        private int padding;
        private int mWidth = 0;
        private int mHeight = 0;
        private int mFontSize = 0;
        private int Mx = -1;
        private String cpK = "";
        private int cpL = 0;
        private int cpM = 0;
        private int uw = 0;
        private int cpN = 0;
        private Paint ng = new Paint();

        public C0259b(Context context) {
            this.padding = 0;
            this.cpO = context;
            this.padding = com.ximalaya.ting.android.framework.g.b.d(context, 5.0f);
        }

        public C0259b bR(int i, int i2) {
            this.mWidth = i;
            this.mHeight = i2;
            return this;
        }

        public C0259b i(String str, int i, int i2) {
            this.cpK = str;
            this.mFontSize = i;
            this.Mx = i2;
            return this;
        }

        public C0259b bS(int i, int i2) {
            this.cpM = i;
            this.cpL = i2;
            return this;
        }

        public Drawable afZ() {
            int iD = com.ximalaya.ting.android.framework.g.b.d(this.cpO, this.mWidth);
            int iD2 = com.ximalaya.ting.android.framework.g.b.d(this.cpO, this.mHeight);
            int iE = com.ximalaya.ting.android.framework.g.b.e(this.cpO, this.mFontSize);
            int iD3 = com.ximalaya.ting.android.framework.g.b.d(this.cpO, this.cpL);
            if (!TextUtils.isEmpty(this.cpK)) {
                this.ng.setAntiAlias(true);
                this.ng.setTextSize(iE);
                int iMeasureText = (int) this.ng.measureText(this.cpK);
                this.ng.reset();
                int i = this.padding;
                if (iMeasureText + i >= iD) {
                    iD = iMeasureText + i;
                }
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iD, iD2, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            RectF rectF = new RectF();
            rectF.set(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
            int i2 = this.cpN;
            if (i2 != 0) {
                int iD4 = com.ximalaya.ting.android.framework.g.b.d(this.cpO, i2);
                this.ng.setAntiAlias(true);
                this.ng.setColor(android.support.v4.content.a.m(this.cpO, this.cpM));
                this.ng.setStyle(Paint.Style.FILL);
                float f = iD3;
                canvas.drawRoundRect(rectF, f, f, this.ng);
                this.ng.reset();
                this.ng.setStyle(Paint.Style.STROKE);
                this.ng.setColor(android.support.v4.content.a.m(this.cpO, this.uw));
                this.ng.setStrokeWidth(iD4);
                this.ng.setStrokeCap(Paint.Cap.ROUND);
                canvas.drawRoundRect(rectF, f, f, this.ng);
            } else {
                this.ng.setAntiAlias(true);
                this.ng.setColor(android.support.v4.content.a.m(this.cpO, this.cpM));
                this.ng.setStyle(Paint.Style.FILL);
                float f2 = iD3;
                canvas.drawRoundRect(rectF, f2, f2, this.ng);
            }
            if (!TextUtils.isEmpty(this.cpK)) {
                this.ng.reset();
                this.ng.setColor(android.support.v4.content.a.m(this.cpO, this.Mx));
                this.ng.setAntiAlias(true);
                this.ng.setTextAlign(Paint.Align.CENTER);
                this.ng.setTextSize(iE);
                Paint.FontMetricsInt fontMetricsInt = this.ng.getFontMetricsInt();
                canvas.drawText(this.cpK, canvas.getWidth() / 2, ((canvas.getHeight() - fontMetricsInt.bottom) - fontMetricsInt.top) / 2, this.ng);
            }
            return new BitmapDrawable(this.cpO.getResources(), bitmapCreateBitmap);
        }
    }
}
