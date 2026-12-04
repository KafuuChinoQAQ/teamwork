package com.bytedance.sdk.openadsdk.core.video.b;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.os.Build;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.c;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.d;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.e;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.h;
import com.bytedance.sdk.openadsdk.utils.ab;
import com.bytedance.sdk.openadsdk.utils.ah;
import com.bytedance.sdk.openadsdk.utils.ai;
import com.bytedance.sdk.openadsdk.utils.ak;
import com.bytedance.sdk.openadsdk.utils.t;
import com.bytedance.sdk.openadsdk.utils.w;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.xmtrace.model.Event;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements c, d, ak.a {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private WeakReference<e> C;
    private int D;
    private long K;
    private int M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference<Context> f1832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f1833b;
    public long c;
    public long h;
    private h i;
    private final ViewGroup j;
    private com.bytedance.sdk.openadsdk.core.video.c.d n;
    private c.a o;
    private ArrayList<Runnable> r;
    private boolean s;
    private final boolean t;
    private final ak k = new ak(this);
    private long l = 0;
    private long m = 0;
    private long p = 0;
    private long q = 0;
    private boolean u = false;
    private boolean v = false;
    private boolean w = true;
    private boolean x = false;
    private long y = 0;
    private boolean z = false;
    private boolean A = false;
    private boolean B = false;
    protected Map<String, Object> d = null;
    protected long e = 0;
    protected long f = 0;
    protected boolean g = false;
    private boolean E = false;
    private boolean F = true;
    private final Runnable G = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.b.a.2
        @Override // java.lang.Runnable
        public void run() {
            if (a.this.n != null) {
                a.this.n.e();
            }
        }
    };
    private final Runnable H = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.b.a.3
        @Override // java.lang.Runnable
        public void run() {
            if (a.this.o != null) {
                a.this.o.a();
            }
        }
    };
    private final Runnable I = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.b.a.4
        @Override // java.lang.Runnable
        public void run() {
            if (a.this.n != null) {
                if (a.this.c <= 0) {
                    a.this.n.e();
                }
                a.this.n.f();
            }
            a.this.k.postDelayed(this, 200L);
        }
    };
    private boolean J = false;
    private final BroadcastReceiver L = new BroadcastReceiver() { // from class: com.bytedance.sdk.openadsdk.core.video.b.a.5
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if ("android.intent.action.SCREEN_OFF".equals(action)) {
                a.this.h();
            } else if ("android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
                a.this.b(context);
            }
        }
    };
    private boolean N = false;

    public class AjcClosure1 extends org.a.b.a.a {
        public AjcClosure1(Object[] objArr) {
            super(objArr);
        }

        @Override // org.a.b.a.a
        public Object run(Object[] objArr) {
            Object[] objArr2 = this.state;
            return a.inflate_aroundBody0((a) objArr2[0], (LayoutInflater) objArr2[1], org.a.b.a.b.bM(objArr2[2]), (ViewGroup) objArr2[3], org.a.b.a.b.bO(objArr2[4]), (org.a.a.a) objArr2[5]);
        }
    }

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("BaseVideoController.java", a.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), TbsListener.ErrorCode.THREAD_INIT_ERROR);
    }

    protected abstract int a();

    protected abstract void a(int i, int i2);

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void a(com.bytedance.sdk.openadsdk.core.video.nativevideo.b bVar, SurfaceHolder surfaceHolder, int i, int i2, int i3) {
    }

    public void a(com.bytedance.sdk.openadsdk.core.video.nativevideo.b bVar, View view, boolean z) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void a(c.InterfaceC0066c interfaceC0066c) {
    }

    protected abstract void b();

    protected abstract void c();

    protected abstract void d();

    protected abstract void e();

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void e(boolean z) {
    }

    protected abstract void f();

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void f(com.bytedance.sdk.openadsdk.core.video.nativevideo.b bVar, View view) {
    }

    @SuppressLint({"InflateParams"})
    private void a(Context context) {
        EnumSet enumSetNoneOf = EnumSet.noneOf(com.bytedance.sdk.openadsdk.core.video.nativevideo.b.a.class);
        enumSetNoneOf.add(com.bytedance.sdk.openadsdk.core.video.nativevideo.b.a.hideCloseBtn);
        enumSetNoneOf.add(com.bytedance.sdk.openadsdk.core.video.nativevideo.b.a.hideBackBtn);
        Context applicationContext = context.getApplicationContext();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context.getApplicationContext());
        int iF = ab.f(context, "tt_video_play_layout_for_live");
        this.i = new h(applicationContext, (View) com.ximalaya.a.c.Hm().a(new AjcClosure1(new Object[]{this, layoutInflaterFrom, org.a.b.a.b.pc(iF), null, org.a.b.a.b.gJ(false), org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) layoutInflaterFrom, new Object[]{org.a.b.a.b.pc(iF), null, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING)), true, enumSetNoneOf, this.f1833b, this);
        this.i.a(this);
    }

    static final View inflate_aroundBody0(a aVar, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar2) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    protected a(Context context, ViewGroup viewGroup, k kVar) {
        this.M = 1;
        this.M = w.c(context);
        this.j = viewGroup;
        this.f1832a = new WeakReference<>(context);
        this.f1833b = kVar;
        a(context);
        this.D = ah.d(this.f1833b.M());
        this.t = Build.VERSION.SDK_INT >= 17;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public boolean a(String str, String str2, int i, int i2, List<String> list, String str3, long j, boolean z) {
        t.b("BaseVideoController", "video local url " + str);
        if (TextUtils.isEmpty(str)) {
            t.e("BaseVideoController", "No video info");
            return false;
        }
        this.g = !str.startsWith("http");
        this.x = z;
        if (j > 0) {
            this.p = j;
            long j2 = this.q;
            long j3 = this.p;
            if (j2 <= j3) {
                j2 = j3;
            }
            this.q = j2;
        }
        h hVar = this.i;
        if (hVar != null) {
            hVar.e();
            this.i.d();
            this.i.c(i, i2);
            this.i.c(this.j);
        }
        if (this.n == null) {
            this.n = new com.bytedance.sdk.openadsdk.core.video.c.d(this.k);
        }
        this.m = 0L;
        try {
            a(str);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public com.bytedance.sdk.openadsdk.core.video.c.d t() {
        return this.n;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public h u() {
        return this.i;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public long m() {
        return this.p;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void a(long j) {
        this.p = j;
        long j2 = this.q;
        long j3 = this.p;
        if (j2 <= j3) {
            j2 = j3;
        }
        this.q = j2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void b(boolean z) {
        this.w = z;
        this.i.c(z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public boolean s() {
        return this.z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void b(long j) {
        this.y = j;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public long r() {
        return this.c;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void c(long j) {
        this.c = j;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public long n() {
        if (t() == null) {
            return 0L;
        }
        return t().n();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public long o() {
        com.bytedance.sdk.openadsdk.core.video.c.d dVar = this.n;
        if (dVar == null) {
            return 0L;
        }
        return dVar.o() + this.y;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void c(boolean z) {
        this.x = z;
        com.bytedance.sdk.openadsdk.core.video.c.d dVar = this.n;
        if (dVar != null) {
            dVar.a(z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public long p() {
        com.bytedance.sdk.openadsdk.core.video.c.d dVar = this.n;
        if (dVar == null) {
            return 0L;
        }
        return dVar.p() + this.y;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public boolean v() {
        return this.B;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void d(boolean z) {
        this.B = z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public boolean w() {
        return this.E;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void f(boolean z) {
        this.F = z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public int q() {
        return com.bytedance.sdk.openadsdk.core.video.d.a.a(this.q, this.c);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void a(Map<String, Object> map) {
        this.d = map;
    }

    private void a(String str) throws Exception {
        if (this.n != null) {
            com.bytedance.sdk.openadsdk.core.video.a.a aVar = new com.bytedance.sdk.openadsdk.core.video.a.a();
            aVar.f1830a = str;
            k kVar = this.f1833b;
            if (kVar != null) {
                if (kVar.w() != null) {
                    aVar.d = this.f1833b.w().j();
                }
                aVar.f1831b = String.valueOf(ah.d(this.f1833b.M()));
            }
            aVar.c = 1;
            this.n.a(aVar);
        }
        this.l = System.currentTimeMillis();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.i.d(8);
        this.i.d(0);
        a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.b.a.1
            @Override // java.lang.Runnable
            public void run() {
                a.this.l = System.currentTimeMillis();
                a.this.i.c(0);
                if (a.this.n == null || a.this.p != 0) {
                    if (a.this.n != null) {
                        a.this.n.a(true, a.this.p, !a.this.x);
                    }
                } else {
                    a.this.n.a(true, 0L, !a.this.x);
                }
                if (a.this.k != null) {
                    a.this.k.postDelayed(a.this.G, 100L);
                }
                a.this.D();
            }
        });
    }

    private void C() {
        int iK;
        int iA = a();
        if (iA == 2 || iA == 1) {
            iK = n.h().K() * 1000;
        } else {
            iK = iA == 3 ? n.h().f(String.valueOf(this.D)) : 5;
        }
        this.k.removeCallbacks(this.H);
        this.k.postDelayed(this.H, iK);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D() {
        E();
        this.k.postDelayed(this.I, 800L);
    }

    private void E() {
        this.k.removeCallbacks(this.I);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void a(e eVar) {
        this.C = new WeakReference<>(eVar);
    }

    private void b(int i) {
        if (F() && this.i != null) {
            this.k.removeCallbacks(this.H);
            this.i.w();
            this.m = System.currentTimeMillis() - this.l;
            c.a aVar = this.o;
            if (aVar != null) {
                aVar.a(this.m, com.bytedance.sdk.openadsdk.core.video.d.a.a(this.p, this.c));
            }
            if (ah.b(this.f1833b)) {
                this.i.a(this.f1833b, this.f1832a, true);
            }
            if (!this.v) {
                b();
                this.v = true;
                long j = this.c;
                a(j, j);
                long j2 = this.c;
                this.p = j2;
                this.q = j2;
            }
            this.B = true;
        }
    }

    private boolean F() {
        WeakReference<Context> weakReference = this.f1832a;
        return (weakReference == null || weakReference.get() == null) ? false : true;
    }

    private void a(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (this.i.k() && this.s) {
            runnable.run();
        } else {
            b(runnable);
        }
    }

    private void b(Runnable runnable) {
        if (this.r == null) {
            this.r = new ArrayList<>();
        }
        this.r.add(runnable);
    }

    private void G() {
        ArrayList<Runnable> arrayList = this.r;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Iterator it = new ArrayList(this.r).iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.r.clear();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void a(c.a aVar) {
        this.o = aVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void h() {
        this.h = o();
        com.bytedance.sdk.openadsdk.core.video.c.d dVar = this.n;
        if (dVar != null) {
            dVar.b();
        }
        if (this.v || !this.u) {
            return;
        }
        c();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void j() {
        h hVar = this.i;
        if (hVar != null) {
            hVar.e();
            this.i.q();
            this.i.u();
        }
        com.bytedance.sdk.openadsdk.core.video.c.d dVar = this.n;
        if (dVar != null) {
            dVar.a(false, this.p, !this.x);
            D();
        }
        if (this.v || !this.u) {
            return;
        }
        d();
    }

    public void x() {
        if (this.v || !this.u) {
            return;
        }
        d();
    }

    public void d(long j) {
        this.p = j;
        long j2 = this.q;
        long j3 = this.p;
        if (j2 <= j3) {
            j2 = j3;
        }
        this.q = j2;
        h hVar = this.i;
        if (hVar != null) {
            hVar.e();
        }
        com.bytedance.sdk.openadsdk.core.video.c.d dVar = this.n;
        if (dVar != null) {
            dVar.a(true, this.p, !this.x);
            D();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void k() {
        com.bytedance.sdk.openadsdk.core.video.c.d dVar = this.n;
        if (dVar != null) {
            dVar.c();
            this.n = null;
        }
        h hVar = this.i;
        if (hVar != null) {
            hVar.g();
        }
        ak akVar = this.k;
        if (akVar != null) {
            akVar.removeCallbacks(this.H);
            this.k.removeCallbacks(this.G);
            this.k.removeCallbacksAndMessages(null);
            E();
        }
        this.o = null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void a(boolean z) {
        k();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void l() {
        k();
    }

    @Override // com.bytedance.sdk.openadsdk.utils.ak.a
    public void a(Message message) {
        WeakReference<Context> weakReference;
        if (this.i == null || message == null || (weakReference = this.f1832a) == null || weakReference.get() == null) {
            return;
        }
        int i = message.what;
        if (i == 308) {
            a(TbsListener.ErrorCode.ERROR_CANLOADX5_RETURN_NULL, 0);
        }
        if (i == 311) {
            k kVar = this.f1833b;
            if (kVar != null && kVar.f() == 0) {
                J();
                return;
            } else {
                I();
                return;
            }
        }
        if (i == 314) {
            try {
                ((Boolean) message.obj).booleanValue();
            } catch (Throwable unused) {
            }
            this.e = SystemClock.elapsedRealtime();
            return;
        }
        switch (i) {
            case 108:
                if ((message.obj instanceof Long) && ((Long) message.obj).longValue() > 0) {
                    this.c = ((Long) message.obj).longValue();
                    break;
                }
                break;
            case 109:
                if (message.obj instanceof Long) {
                    this.p = ((Long) message.obj).longValue();
                    long j = this.q;
                    long j2 = this.p;
                    if (j <= j2) {
                        j = j2;
                    }
                    this.q = j;
                    a(this.p, this.c);
                }
                break;
            default:
                switch (i) {
                    case TbsListener.ErrorCode.ERROR_UNMATCH_TBSCORE_VER_THIRDPARTY /* 302 */:
                        b(message.what);
                        break;
                    case TbsListener.ErrorCode.ERROR_UNMATCH_TBSCORE_VER /* 303 */:
                        a(message.arg1, message.arg2);
                        this.k.removeCallbacks(this.H);
                        h hVar = this.i;
                        if (hVar != null) {
                            hVar.w();
                        }
                        c.a aVar = this.o;
                        if (aVar != null) {
                            aVar.b(this.m, com.bytedance.sdk.openadsdk.core.video.d.a.a(this.p, this.c));
                        }
                        break;
                    case TbsListener.ErrorCode.ERROR_HOST_UNAVAILABLE /* 304 */:
                        int i2 = message.arg1;
                        h hVar2 = this.i;
                        if (hVar2 != null) {
                            if (i2 == 3 || i2 == 702) {
                                this.i.w();
                                this.k.removeCallbacks(this.H);
                                this.E = false;
                            } else if (i2 == 701) {
                                hVar2.t();
                                C();
                                this.E = true;
                            }
                        }
                        if (this.t && i2 == 3 && !this.u) {
                            this.f = SystemClock.elapsedRealtime() - this.e;
                            e();
                            this.u = true;
                            break;
                        }
                        break;
                    case 305:
                        ak akVar = this.k;
                        if (akVar != null) {
                            akVar.removeCallbacks(this.H);
                        }
                        if (!this.t && !this.u) {
                            this.f = SystemClock.elapsedRealtime() - this.e;
                            f();
                            this.u = true;
                        }
                        h hVar3 = this.i;
                        if (hVar3 != null) {
                            hVar3.w();
                        }
                        break;
                    case TbsListener.ErrorCode.THROWABLE_QBSDK_INIT /* 306 */:
                        this.k.removeCallbacks(this.H);
                        h hVar4 = this.i;
                        if (hVar4 != null) {
                            hVar4.w();
                        }
                        break;
                }
                break;
        }
    }

    private boolean H() throws Throwable {
        com.bytedance.sdk.openadsdk.core.video.c.d dVar;
        k kVar;
        WeakReference<Context> weakReference = this.f1832a;
        return weakReference == null || weakReference.get() == null || K() == null || (dVar = this.n) == null || dVar.a() == null || (kVar = this.f1833b) == null || kVar.u() != null || this.f1833b.h() == 1;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0111  */
    private void I() {
        float f;
        try {
            t.c("changeVideoSize", "changeVideoSize start.......mMaterialMeta.getAdSlot()=" + this.f1833b.j());
            if (H()) {
                return;
            }
            t.c("changeVideoSize", "changeVideoSize start check condition complete ... go ..");
            int[] iArrB = ai.b(n.a());
            MediaPlayer mediaPlayerA = this.n.a();
            boolean z = true;
            boolean z2 = this.f1833b.N() == 15;
            float f2 = iArrB[0];
            float f3 = iArrB[1];
            float videoWidth = mediaPlayerA.getVideoWidth();
            float videoHeight = mediaPlayerA.getVideoHeight();
            if (z2) {
                if (videoWidth > videoHeight) {
                    t.b("changeVideoSize", "横转竖屏单独适配.....");
                    a(f2, f3, videoWidth, videoHeight, true);
                    return;
                }
            } else if (videoWidth < videoHeight) {
                t.b("changeVideoSize", "竖屏转横单独适配.....");
                a(f2, f3, videoWidth, videoHeight, false);
                return;
            }
            float f4 = videoWidth / videoHeight;
            float f5 = f2 / f3;
            t.b("changeVideoSize", "screenHeight=" + f3 + ",screenWidth=" + f2);
            t.b("changeVideoSize", "videoHeight=" + videoHeight + ",videoWidth=" + videoWidth);
            t.b("changeVideoSize", "视频宽高比,videoScale=" + f4 + ",屏幕宽高比.screenScale=" + f5 + ",VERTICAL_SCALE(9:16)=0.5625,HORIZONTAL_SCALE(16:9) =1.7777778");
            if (z2) {
                if (f5 >= 0.5625f || f4 != 0.5625f) {
                    f = videoHeight;
                    z = false;
                } else {
                    videoWidth = (9.0f * f3) / 16.0f;
                    f = f3;
                }
            } else if (f5 <= 1.7777778f || f4 != 1.7777778f) {
                f = videoHeight;
                z = false;
            } else {
                f = (9.0f * f2) / 16.0f;
                videoWidth = f2;
            }
            t.c("changeVideoSize", "适配后宽高：videoHeight=" + f + ",videoWidth=" + videoWidth);
            if (z) {
                f2 = videoWidth;
            } else {
                t.c("changeVideoSize", " 屏幕比例和视频比例相同，以及其他情况都按照屏幕宽高播放，videoHeight=" + f3 + "，videoWidth=" + f2);
                f = f3;
            }
            int i = (int) f2;
            int i2 = (int) f;
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i, i2);
            layoutParams.addRule(13);
            if (K() != null) {
                if (K() instanceof TextureView) {
                    ((TextureView) K()).setLayoutParams(layoutParams);
                } else if (K() instanceof SurfaceView) {
                    ((SurfaceView) K()).setLayoutParams(layoutParams);
                }
                ViewGroup.LayoutParams layoutParams2 = this.j.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = i2;
                    layoutParams2.width = i;
                    this.j.setLayoutParams(layoutParams2);
                }
            }
            t.b("changeVideoSize", "changeVideoSize .... complete ... end !!!");
        } catch (Throwable th) {
            t.c("changeVideoSize", "changeSize error", th);
        }
    }

    private void J() {
        try {
            if (this.f1832a != null && this.f1832a.get() != null && K() != null && this.n != null && this.n.a() != null && this.f1833b != null) {
                boolean z = this.f1833b.N() == 15;
                int[] iArrB = ai.b(n.a());
                float f = iArrB[0];
                float f2 = iArrB[1];
                MediaPlayer mediaPlayerA = this.n.a();
                a(f, f2, mediaPlayerA.getVideoWidth(), mediaPlayerA.getVideoHeight(), z);
                t.b("changeVideoSize", "changeSize=end");
            }
        } catch (Throwable th) {
            t.a("changeVideoSize", "changeSize error", th);
        }
    }

    private void a(float f, float f2, float f3, float f4, boolean z) {
        RelativeLayout.LayoutParams layoutParams;
        try {
            t.b("changeVideoSize", "screenWidth=" + f + ",screenHeight=" + f2);
            t.b("changeVideoSize", "videoHeight=" + f4 + ",videoWidth=" + f3);
            if (f3 <= 0.0f || f4 <= 0.0f) {
                f3 = this.f1833b.w().b();
                f4 = this.f1833b.w().a();
            }
            if (f4 > 0.0f && f3 > 0.0f) {
                if (z) {
                    if (f3 < f4) {
                        return;
                    }
                    t.b("changeVideoSize", "竖屏模式下按视频宽度计算放大倍数值");
                    RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams((int) f, (int) ((f4 * f) / f3));
                    layoutParams2.addRule(13);
                    layoutParams = layoutParams2;
                } else {
                    if (f3 > f4) {
                        return;
                    }
                    t.b("changeVideoSize", "横屏模式下按视频高度计算放大倍数值");
                    layoutParams = new RelativeLayout.LayoutParams((int) ((f3 * f2) / f4), (int) f2);
                    layoutParams.addRule(13);
                }
                if (K() != null) {
                    if (K() instanceof TextureView) {
                        ((TextureView) K()).setLayoutParams(layoutParams);
                    } else if (K() instanceof SurfaceView) {
                        ((SurfaceView) K()).setLayoutParams(layoutParams);
                    }
                }
            }
        } catch (Throwable th) {
            t.a("changeVideoSize", "changeSize error", th);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void a(com.bytedance.sdk.openadsdk.core.video.nativevideo.b bVar, View view) {
        if (this.n == null || !F()) {
            return;
        }
        if (this.n.g()) {
            h();
            this.i.b(true, false);
            this.i.c();
            return;
        }
        if (!this.n.i()) {
            h hVar = this.i;
            if (hVar != null) {
                hVar.c(this.j);
            }
            d(this.p);
            h hVar2 = this.i;
            if (hVar2 != null) {
                hVar2.b(false, false);
                return;
            }
            return;
        }
        j();
        h hVar3 = this.i;
        if (hVar3 != null) {
            hVar3.b(false, false);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void a(com.bytedance.sdk.openadsdk.core.video.nativevideo.b bVar, int i) {
        if (this.n == null) {
            return;
        }
        D();
        a(this.K, c(i));
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void b(com.bytedance.sdk.openadsdk.core.video.nativevideo.b bVar, int i) {
        if (this.n != null) {
            E();
        }
        h hVar = this.i;
        if (hVar != null) {
            hVar.c();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void a(com.bytedance.sdk.openadsdk.core.video.nativevideo.b bVar, int i, boolean z) {
        if (F()) {
            long jL = (long) (((((long) i) * this.c) * 1.0f) / ab.l(this.f1832a.get(), "tt_video_progress_max"));
            if (this.c > 0) {
                this.K = (int) jL;
            } else {
                this.K = 0L;
            }
            h hVar = this.i;
            if (hVar != null) {
                hVar.a(this.K);
            }
        }
    }

    private void a(long j, long j2) {
        this.p = j;
        this.c = j2;
        this.i.a(j, j2);
        this.i.a(com.bytedance.sdk.openadsdk.core.video.d.a.a(j, j2));
        try {
            if (this.o != null) {
                this.o.a(j, j2);
            }
        } catch (Throwable th) {
            t.c("BaseVideoController", "onProgressUpdate error: ", th);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void b(com.bytedance.sdk.openadsdk.core.video.nativevideo.b bVar, View view) {
        b(bVar, view, false, false);
    }

    public void b(com.bytedance.sdk.openadsdk.core.video.nativevideo.b bVar, View view, boolean z, boolean z2) {
        if (F()) {
            g(!this.J);
            if (!(this.f1832a.get() instanceof Activity)) {
                t.b("BaseVideoController", "context is not activity, not support this function.");
                return;
            }
            if (this.J) {
                a(z ? 8 : 0);
                h hVar = this.i;
                if (hVar != null) {
                    hVar.a(this.j);
                    this.i.b(false);
                }
            } else {
                a(1);
                h hVar2 = this.i;
                if (hVar2 != null) {
                    hVar2.b(this.j);
                    this.i.b(false);
                }
            }
            WeakReference<e> weakReference = this.C;
            e eVar = weakReference != null ? weakReference.get() : null;
            if (eVar != null) {
                eVar.a(this.J);
            }
        }
    }

    public void a(int i) {
        if (F()) {
            boolean z = i == 0 || i == 8;
            Context context = this.f1832a.get();
            if (context instanceof Activity) {
                Activity activity = (Activity) context;
                try {
                    activity.setRequestedOrientation(i);
                } catch (Throwable unused) {
                }
                if (!z) {
                    activity.getWindow().setFlags(WXMediaMessage.DESCRIPTION_LENGTH_LIMIT, WXMediaMessage.DESCRIPTION_LENGTH_LIMIT);
                } else {
                    activity.getWindow().clearFlags(WXMediaMessage.DESCRIPTION_LENGTH_LIMIT);
                }
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void c(com.bytedance.sdk.openadsdk.core.video.nativevideo.b bVar, View view) {
        h hVar = this.i;
        if (hVar != null) {
            hVar.g();
        }
        a(true);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void a(com.bytedance.sdk.openadsdk.core.video.nativevideo.b bVar, View view, boolean z, boolean z2) {
        if (this.w) {
            h();
        }
        if (z && !this.w && !y()) {
            this.i.b(!z(), false);
            this.i.a(z2, true, false);
        }
        com.bytedance.sdk.openadsdk.core.video.c.d dVar = this.n;
        if (dVar != null && dVar.g()) {
            this.i.c();
            this.i.b();
        } else {
            this.i.c();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void d(com.bytedance.sdk.openadsdk.core.video.nativevideo.b bVar, View view) {
        if (this.J) {
            g(false);
            h hVar = this.i;
            if (hVar != null) {
                hVar.b(this.j);
            }
            a(1);
            return;
        }
        a(true);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void e(com.bytedance.sdk.openadsdk.core.video.nativevideo.b bVar, View view) {
        a(bVar, view, false);
    }

    private void g(boolean z) {
        this.J = z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void a(com.bytedance.sdk.openadsdk.core.video.nativevideo.b bVar, SurfaceHolder surfaceHolder) {
        this.s = true;
        com.bytedance.sdk.openadsdk.core.video.c.d dVar = this.n;
        if (dVar == null) {
            return;
        }
        dVar.a(surfaceHolder);
        G();
    }

    private com.bytedance.sdk.openadsdk.core.video.renderview.b K() {
        h hVar;
        WeakReference<Context> weakReference = this.f1832a;
        if (weakReference == null || weakReference.get() == null || (hVar = this.i) == null) {
            return null;
        }
        return hVar.o();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void b(com.bytedance.sdk.openadsdk.core.video.nativevideo.b bVar, SurfaceHolder surfaceHolder) {
        this.s = false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void a(com.bytedance.sdk.openadsdk.core.video.nativevideo.b bVar, SurfaceTexture surfaceTexture) {
        this.s = true;
        com.bytedance.sdk.openadsdk.core.video.c.d dVar = this.n;
        if (dVar == null) {
            return;
        }
        dVar.a(surfaceTexture);
        G();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void b(com.bytedance.sdk.openadsdk.core.video.nativevideo.b bVar, SurfaceTexture surfaceTexture) {
        this.s = false;
    }

    public boolean y() {
        return this.n.l();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.a
    public void g() {
        h hVar = this.i;
        if (hVar != null) {
            hVar.b();
            this.i.e();
        }
        h hVar2 = this.i;
        if (hVar2 != null) {
            hVar2.u();
        }
        d(-1L);
        com.bytedance.sdk.openadsdk.core.video.c.d dVar = this.n;
        if (dVar != null) {
            dVar.m();
        }
    }

    public boolean z() {
        com.bytedance.sdk.openadsdk.core.video.c.d dVar = this.n;
        return dVar != null && dVar.g();
    }

    private void a(long j, boolean z) {
        if (this.n == null) {
            return;
        }
        if (z) {
            L();
        }
        this.n.a(j);
    }

    private boolean c(int i) {
        return this.i.b(i);
    }

    private void L() {
        h hVar = this.i;
        if (hVar != null) {
            hVar.c(0);
            this.i.a(false, false);
            this.i.b(false);
            this.i.b();
            this.i.d();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.d
    public void a(com.bytedance.sdk.openadsdk.core.widget.e.a aVar, String str) {
        switch (aVar) {
            case PAUSE_VIDEO:
                h();
                break;
            case RELEASE_VIDEO:
                a(true);
                break;
            case START_VIDEO:
                j();
                this.z = false;
                this.A = true;
                break;
        }
    }

    private boolean d(int i) {
        k kVar;
        int iC = w.c(n.a());
        if (iC != 4 && iC != 0) {
            h();
            this.z = true;
            this.A = false;
            h hVar = this.i;
            if (hVar != null && (kVar = this.f1833b) != null) {
                return hVar.a(i, kVar.w());
            }
        } else if (iC == 4) {
            this.z = false;
            h hVar2 = this.i;
            if (hVar2 != null) {
                hVar2.q();
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Context context) {
        int iC;
        if (F() && this.M != (iC = w.c(context))) {
            if (!this.A) {
                d(2);
            }
            this.M = iC;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.c
    public void i() {
        com.bytedance.sdk.openadsdk.core.video.c.d dVar = this.n;
        if (dVar != null) {
            dVar.d();
        }
    }

    protected Map<String, Object> A() {
        HashMap map = new HashMap();
        Map<String, Object> map2 = this.d;
        if (map2 != null) {
            for (Map.Entry<String, Object> entry : map2.entrySet()) {
                map.put(entry.getKey(), entry.getValue());
            }
        }
        Map<String, Object> mapA = ah.a(this.f, this.f1833b, t());
        if (mapA != null) {
            for (Map.Entry<String, Object> entry2 : mapA.entrySet()) {
                map.put(entry2.getKey(), entry2.getValue());
            }
        }
        return map;
    }

    protected Map<String, Object> B() {
        HashMap map = new HashMap();
        Map<String, Object> mapA = ah.a(this.f1833b, n(), t());
        if (mapA != null) {
            for (Map.Entry<String, Object> entry : mapA.entrySet()) {
                map.put(entry.getKey(), entry.getValue());
            }
        }
        Map<String, Object> map2 = this.d;
        if (map2 != null) {
            for (Map.Entry<String, Object> entry2 : map2.entrySet()) {
                map.put(entry2.getKey(), entry2.getValue());
            }
        }
        return map;
    }
}
