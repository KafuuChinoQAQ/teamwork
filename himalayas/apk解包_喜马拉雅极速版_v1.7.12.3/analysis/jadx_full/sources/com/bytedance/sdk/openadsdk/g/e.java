package com.bytedance.sdk.openadsdk.g;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import com.bytedance.sdk.a.d.h;
import com.bytedance.sdk.a.d.o;
import com.bytedance.sdk.a.d.p;
import com.bytedance.sdk.a.d.q;
import com.bytedance.sdk.openadsdk.core.n;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SuppressLint({"StaticFieldLeak"})
    private static volatile e f2100a;
    private static com.bytedance.sdk.a.g.a c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f2101b;
    private o d;
    private com.bytedance.sdk.a.b.b e;
    private o f;
    private o g;
    private com.bytedance.sdk.a.b.d h;
    private com.bytedance.sdk.openadsdk.g.a.b i;

    public static com.bytedance.sdk.a.g.a a() {
        return c;
    }

    public static void a(com.bytedance.sdk.a.g.a aVar) {
        c = aVar;
    }

    public static h b() {
        return new h();
    }

    public static e a(Context context) {
        if (f2100a == null) {
            synchronized (e.class) {
                if (f2100a == null) {
                    f2100a = new e(context);
                }
            }
        }
        return f2100a;
    }

    private e(Context context) {
        this.f2101b = context == null ? n.a() : context.getApplicationContext();
    }

    public void a(String str, com.bytedance.sdk.a.b.b.a aVar) {
        j();
        if (this.e == null) {
            this.e = new com.bytedance.sdk.a.b.b(this.f2101b, this.d);
        }
        this.e.a(str, aVar);
    }

    public o c() {
        j();
        return this.d;
    }

    public o d() {
        k();
        return this.g;
    }

    public o e() {
        if (this.f == null) {
            this.f = com.bytedance.sdk.a.a.a(this.f2101b, l());
        }
        return this.f;
    }

    public com.bytedance.sdk.openadsdk.g.a.b f() {
        h();
        return this.i;
    }

    public com.bytedance.sdk.a.b.d g() {
        i();
        return this.h;
    }

    public void a(String str, ImageView imageView) {
        a(str, imageView, a(str, imageView, 0, 0));
    }

    public void a(String str, ImageView imageView, com.bytedance.sdk.a.b.d.InterfaceC0051d interfaceC0051d) {
        i();
        this.h.a(str, interfaceC0051d);
    }

    public static a a(String str, ImageView imageView, int i, int i2) {
        return new a(imageView, str, i, i2);
    }

    static class a implements com.bytedance.sdk.a.b.d.InterfaceC0051d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ImageView f2102a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f2103b;
        private final int c;
        private final int d;

        @Override // com.bytedance.sdk.a.d.p.a
        public void a(p<Bitmap> pVar) {
        }

        a(ImageView imageView, String str, int i, int i2) {
            this.f2102a = imageView;
            this.f2103b = str;
            this.c = i;
            this.d = i2;
            ImageView imageView2 = this.f2102a;
            if (imageView2 != null) {
                imageView2.setTag(1094453505, str);
            }
        }

        @Override // com.bytedance.sdk.a.b.d.InterfaceC0051d
        public void a() {
            int i;
            ImageView imageView = this.f2102a;
            if ((imageView != null && (imageView.getContext() instanceof Activity) && ((Activity) this.f2102a.getContext()).isFinishing()) || this.f2102a == null || !c() || (i = this.c) == 0) {
                return;
            }
            this.f2102a.setImageResource(i);
        }

        @Override // com.bytedance.sdk.a.b.d.InterfaceC0051d
        public void a(com.bytedance.sdk.a.b.d.c cVar, boolean z) {
            ImageView imageView = this.f2102a;
            if ((imageView != null && (imageView.getContext() instanceof Activity) && ((Activity) this.f2102a.getContext()).isFinishing()) || this.f2102a == null || !c() || cVar.a() == null) {
                return;
            }
            this.f2102a.setImageBitmap(cVar.a());
        }

        @Override // com.bytedance.sdk.a.b.d.InterfaceC0051d
        public void b() {
            this.f2102a = null;
        }

        @Override // com.bytedance.sdk.a.d.p.a
        public void b(p<Bitmap> pVar) {
            ImageView imageView = this.f2102a;
            if ((imageView != null && (imageView.getContext() instanceof Activity) && ((Activity) this.f2102a.getContext()).isFinishing()) || this.f2102a == null || this.d == 0 || !c()) {
                return;
            }
            this.f2102a.setImageResource(this.d);
        }

        private boolean c() {
            Object tag;
            ImageView imageView = this.f2102a;
            return (imageView == null || (tag = imageView.getTag(1094453505)) == null || !tag.equals(this.f2103b)) ? false : true;
        }
    }

    private void h() {
        if (this.i == null) {
            k();
            this.i = new com.bytedance.sdk.openadsdk.g.a.b(this.g);
        }
    }

    private void i() {
        if (this.h == null) {
            k();
            this.h = new com.bytedance.sdk.a.b.d(this.g, com.bytedance.sdk.openadsdk.g.a.a());
        }
    }

    private void j() {
        if (this.d == null) {
            this.d = com.bytedance.sdk.a.a.a(this.f2101b, a());
        }
    }

    private void k() {
        if (this.g == null) {
            this.g = com.bytedance.sdk.a.a.a(this.f2101b, l());
        }
    }

    private com.bytedance.sdk.a.g.a l() {
        if (a() != null) {
            return a();
        }
        return new c(null, new com.bytedance.sdk.openadsdk.downloadnew.a.a.h());
    }

    public void a(q qVar) {
        com.bytedance.sdk.a.a.a(qVar);
    }
}
