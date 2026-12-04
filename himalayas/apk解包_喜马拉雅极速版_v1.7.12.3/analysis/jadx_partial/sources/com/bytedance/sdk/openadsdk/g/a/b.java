package com.bytedance.sdk.openadsdk.g.a;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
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
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o f2075a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ExecutorService f2076b = Executors.newCachedThreadPool();
    private final Handler c = new Handler(Looper.getMainLooper());
    private final Map<String, d> d = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.g.a.b$b, reason: collision with other inner class name */
    public interface InterfaceC0070b {
        void a();

        void a(c cVar);

        void a(String str, byte[] bArr);

        void b(c cVar);
    }

    public b(o oVar) {
        this.f2075a = oVar;
    }

    public void a(String str, InterfaceC0070b interfaceC0070b, int i, int i2) {
        a(str, interfaceC0070b, i, i2, ImageView.ScaleType.CENTER_INSIDE);
    }

    public void a(final String str, final InterfaceC0070b interfaceC0070b, final int i, final int i2, final ImageView.ScaleType scaleType) {
        if (interfaceC0070b != null) {
            this.c.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.g.a.b.1
                @Override // java.lang.Runnable
                public void run() {
                    InterfaceC0070b interfaceC0070b2 = interfaceC0070b;
                    if (interfaceC0070b2 != null) {
                        interfaceC0070b2.a();
                    }
                }
            });
        }
        this.f2076b.execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.g.a.b.2
            @Override // java.lang.Runnable
            public void run() {
                b.this.b(str, interfaceC0070b, i, i2, scaleType);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(final String str, final InterfaceC0070b interfaceC0070b, int i, int i2, ImageView.ScaleType scaleType) {
        String strA = com.bytedance.sdk.openadsdk.g.a.a.a().a(str, i, i2, scaleType);
        final com.bytedance.sdk.openadsdk.g.a.a.C0069a c0069aB = com.bytedance.sdk.openadsdk.g.a.a.a().b(strA);
        if (c0069aB != null && c0069aB.f2074a != null) {
            final c cVar = new c(c0069aB.f2074a, interfaceC0070b, strA, str);
            this.c.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.g.a.b.3
                @Override // java.lang.Runnable
                public void run() {
                    InterfaceC0070b interfaceC0070b2 = interfaceC0070b;
                    if (interfaceC0070b2 != null) {
                        interfaceC0070b2.a(str, c0069aB.f2074a);
                    }
                    InterfaceC0070b interfaceC0070b3 = interfaceC0070b;
                    if (interfaceC0070b3 != null) {
                        interfaceC0070b3.a(cVar);
                    }
                }
            });
            return;
        }
        d dVar = this.d.get(strA);
        if (dVar != null) {
            dVar.a(interfaceC0070b);
            return;
        }
        com.bytedance.sdk.openadsdk.g.a.c cVarA = a(str, i, i2, scaleType, strA);
        d dVar2 = new d(cVarA, interfaceC0070b);
        this.f2075a.g(cVarA);
        this.d.put(strA, dVar2);
    }

    private com.bytedance.sdk.openadsdk.g.a.c a(final String str, int i, int i2, ImageView.ScaleType scaleType, final String str2) {
        return new com.bytedance.sdk.openadsdk.g.a.c(str, new com.bytedance.sdk.openadsdk.g.a.c.a() { // from class: com.bytedance.sdk.openadsdk.g.a.b.4
            @Override // com.bytedance.sdk.openadsdk.g.a.c.a
            public void a(String str3, byte[] bArr) {
                d dVar = (d) b.this.d.get(str2);
                if (dVar != null) {
                    for (InterfaceC0070b interfaceC0070b : dVar.c) {
                        if (interfaceC0070b != null) {
                            interfaceC0070b.a(str3, bArr);
                        }
                    }
                }
            }

            @Override // com.bytedance.sdk.a.d.p.a
            public void a(p<byte[]> pVar) {
                d dVar = (d) b.this.d.remove(str2);
                if (dVar != null) {
                    dVar.f2088b = pVar;
                    dVar.e = pVar.f1294a;
                    b.this.a(str2, str, dVar);
                }
            }

            @Override // com.bytedance.sdk.a.d.p.a
            public void b(p<byte[]> pVar) {
                d dVar = (d) b.this.d.remove(str2);
                if (dVar != null) {
                    dVar.f2088b = pVar;
                    dVar.d = pVar.aFR;
                    b.this.a(str2, str, dVar);
                }
            }
        }, i, i2, scaleType, Bitmap.Config.RGB_565);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String str2, d dVar) {
        if (dVar == null) {
            return;
        }
        boolean zA = dVar.a();
        if (dVar.c != null) {
            for (InterfaceC0070b interfaceC0070b : dVar.c) {
                if (interfaceC0070b != null) {
                    if (zA) {
                        interfaceC0070b.a(new c(dVar.e, interfaceC0070b, str, str2));
                    } else {
                        interfaceC0070b.b(new c(dVar.d, interfaceC0070b, str, str2));
                    }
                }
            }
            dVar.c.clear();
        }
    }

    static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        com.bytedance.sdk.openadsdk.g.a.c f2087a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        p f2088b;
        List<InterfaceC0070b> c = Collections.synchronizedList(new ArrayList());
        com.bytedance.sdk.a.f.a d;
        byte[] e;

        public d(com.bytedance.sdk.openadsdk.g.a.c cVar, InterfaceC0070b interfaceC0070b) {
            this.f2087a = cVar;
            a(interfaceC0070b);
        }

        void a(InterfaceC0070b interfaceC0070b) {
            if (interfaceC0070b != null) {
                this.c.add(interfaceC0070b);
            }
        }

        boolean a() {
            return this.d == null && this.e != null;
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final byte[] f2085a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final InterfaceC0070b f2086b;
        private final String c;
        private final String d;
        private final com.bytedance.sdk.a.f.a e;

        public c(byte[] bArr, InterfaceC0070b interfaceC0070b, String str, String str2) {
            this.f2085a = bArr;
            this.f2086b = interfaceC0070b;
            this.c = str;
            this.d = str2;
            this.e = null;
        }

        public c(com.bytedance.sdk.a.f.a aVar, InterfaceC0070b interfaceC0070b, String str, String str2) {
            this.e = aVar;
            this.f2086b = interfaceC0070b;
            this.c = str;
            this.d = str2;
            this.f2085a = null;
        }
    }

    public static a a() {
        return new a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static class a implements InterfaceC0070b {
        @Override // com.bytedance.sdk.openadsdk.g.a.b.InterfaceC0070b
        public void a() {
        }

        @Override // com.bytedance.sdk.openadsdk.g.a.b.InterfaceC0070b
        public void a(c cVar) {
        }

        @Override // com.bytedance.sdk.openadsdk.g.a.b.InterfaceC0070b
        public void a(String str, byte[] bArr) {
        }

        @Override // com.bytedance.sdk.openadsdk.g.a.b.InterfaceC0070b
        public void b(c cVar) {
        }

        a() {
        }
    }
}
