package com.bytedance.sdk.a.b;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.widget.ImageView;
import com.bytedance.sdk.a.d.o;
import com.bytedance.sdk.a.d.p;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public class d {
    private final o aEO;
    private final b aEP;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f1249a = Executors.newCachedThreadPool();
    private int c = 50;
    private final Map<String, a> e = Collections.synchronizedMap(new HashMap());
    private final Map<String, a> f = Collections.synchronizedMap(new HashMap());
    private final Handler g = new Handler(Looper.getMainLooper());

    public interface b {
        Bitmap a(String str);

        String a(String str, int i, int i2, ImageView.ScaleType scaleType);

        void a(String str, Bitmap bitmap);
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.a.b.d$d, reason: collision with other inner class name */
    public interface InterfaceC0051d extends p.a<Bitmap> {
        void a();

        void a(c cVar, boolean z);

        void b();
    }

    public d(o oVar, b bVar) {
        this.aEO = oVar;
        this.aEP = bVar == null ? new com.bytedance.sdk.a.b.a() : bVar;
    }

    public void a(String str, InterfaceC0051d interfaceC0051d) {
        a(str, interfaceC0051d, 0, 0);
    }

    public void a(String str, InterfaceC0051d interfaceC0051d, int i, int i2) {
        a(str, interfaceC0051d, i, i2, ImageView.ScaleType.CENTER_INSIDE);
    }

    public void a(final String str, final InterfaceC0051d interfaceC0051d, final int i, final int i2, final ImageView.ScaleType scaleType) {
        this.f1249a.execute(new Runnable() { // from class: com.bytedance.sdk.a.b.d.1
            @Override // java.lang.Runnable
            public void run() {
                d.this.b(str, interfaceC0051d, i, i2, scaleType);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str, final InterfaceC0051d interfaceC0051d, int i, int i2, ImageView.ScaleType scaleType) {
        this.g.post(new Runnable() { // from class: com.bytedance.sdk.a.b.d.2
            @Override // java.lang.Runnable
            public void run() {
                interfaceC0051d.a();
            }
        });
        String strA = a(str, i, i2, scaleType);
        Bitmap bitmapA = this.aEP.a(strA);
        if (bitmapA != null) {
            final c cVar = new c(bitmapA, str, null, null);
            this.g.post(new Runnable() { // from class: com.bytedance.sdk.a.b.d.3
                @Override // java.lang.Runnable
                public void run() {
                    interfaceC0051d.a(cVar, true);
                    interfaceC0051d.b();
                }
            });
            return;
        }
        c cVar2 = new c(null, str, strA, interfaceC0051d);
        a aVar = this.e.get(strA);
        if (aVar == null) {
            aVar = this.f.get(strA);
        }
        if (aVar != null) {
            aVar.a(cVar2);
            return;
        }
        com.bytedance.sdk.a.d.c<Bitmap> cVarB = b(str, i, i2, scaleType, strA);
        this.aEO.g(cVarB);
        this.e.put(strA, new a(cVarB, cVar2));
    }

    protected com.bytedance.sdk.a.d.c<Bitmap> b(String str, int i, int i2, ImageView.ScaleType scaleType, final String str2) {
        return new e(str, new p.a<Bitmap>() { // from class: com.bytedance.sdk.a.b.d.4
            @Override // com.bytedance.sdk.a.d.p.a
            public void a(final p<Bitmap> pVar) {
                d.this.f1249a.execute(new Runnable() { // from class: com.bytedance.sdk.a.b.d.4.1
                    @Override // java.lang.Runnable
                    public void run() {
                        d.this.a(str2, pVar);
                    }
                });
            }

            @Override // com.bytedance.sdk.a.d.p.a
            public void b(final p<Bitmap> pVar) {
                d.this.f1249a.execute(new Runnable() { // from class: com.bytedance.sdk.a.b.d.4.2
                    @Override // java.lang.Runnable
                    public void run() {
                        d.this.b(str2, pVar);
                    }
                });
            }
        }, i, i2, scaleType, Bitmap.Config.RGB_565);
    }

    protected void a(String str, p<Bitmap> pVar) {
        this.aEP.a(str, pVar.f1294a);
        a aVarRemove = this.e.remove(str);
        if (aVarRemove != null) {
            aVarRemove.aEZ = pVar.f1294a;
            aVarRemove.a(pVar);
            a(str, aVarRemove);
        }
    }

    protected void b(String str, p<Bitmap> pVar) {
        a aVarRemove = this.e.remove(str);
        if (aVarRemove != null) {
            aVarRemove.b(pVar.aFR);
            aVarRemove.a(pVar);
            a(str, aVarRemove);
        }
    }

    public class c {
        private Bitmap aFa;
        private final InterfaceC0051d aFb;
        private final String d;
        private final String e;

        public c(Bitmap bitmap, String str, String str2, InterfaceC0051d interfaceC0051d) {
            this.aFa = bitmap;
            this.e = str;
            this.d = str2;
            this.aFb = interfaceC0051d;
        }

        public Bitmap a() {
            return this.aFa;
        }
    }

    private static class a {
        private final com.bytedance.sdk.a.d.c<?> aEY;
        private Bitmap aEZ;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private p<Bitmap> f1253b;
        private com.bytedance.sdk.a.f.a d;
        private final List<c> e = Collections.synchronizedList(new ArrayList());

        public a(com.bytedance.sdk.a.d.c<?> cVar, c cVar2) {
            this.aEY = cVar;
            this.e.add(cVar2);
        }

        public void b(com.bytedance.sdk.a.f.a aVar) {
            this.d = aVar;
        }

        public com.bytedance.sdk.a.f.a uS() {
            return this.d;
        }

        public p<Bitmap> uT() {
            return this.f1253b;
        }

        public void a(p<Bitmap> pVar) {
            this.f1253b = pVar;
        }

        public void a(c cVar) {
            this.e.add(cVar);
        }
    }

    private void a(final String str, a aVar) {
        this.f.put(str, aVar);
        this.g.postDelayed(new Runnable() { // from class: com.bytedance.sdk.a.b.d.5
            @Override // java.lang.Runnable
            public void run() {
                a aVar2 = (a) d.this.f.get(str);
                if (aVar2 != null) {
                    for (c cVar : aVar2.e) {
                        if (cVar.aFb != null) {
                            if (aVar2.uS() == null) {
                                cVar.aFa = aVar2.aEZ;
                                cVar.aFb.a(cVar, false);
                            } else {
                                cVar.aFb.b(aVar2.uT());
                            }
                            cVar.aFb.b();
                        }
                    }
                }
                d.this.f.remove(str);
            }
        }, this.c);
    }

    private String a(String str, int i, int i2, ImageView.ScaleType scaleType) {
        String strA = this.aEP.a(str, i, i2, scaleType);
        if (!TextUtils.isEmpty(strA)) {
            return strA;
        }
        StringBuilder sb = new StringBuilder(str.length() + 12);
        sb.append("#W");
        sb.append(i);
        sb.append("#H");
        sb.append(i2);
        sb.append("#S");
        sb.append(scaleType.ordinal());
        sb.append(str);
        return sb.toString();
    }
}
