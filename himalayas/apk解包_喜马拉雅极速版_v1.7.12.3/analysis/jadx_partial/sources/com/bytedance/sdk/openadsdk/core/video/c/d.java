package com.bytedance.sdk.openadsdk.core.video.c;

import android.annotation.SuppressLint;
import android.graphics.SurfaceTexture;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemClock;
import android.util.SparseIntArray;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.utils.ak;
import com.bytedance.sdk.openadsdk.utils.t;
import com.tencent.smtt.sdk.TbsListener;
import com.xiaomi.mipush.sdk.Constants;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class d implements c.a, c.b, c.InterfaceC0064c, c.d, c.e, c.f, c.g, ak.a {
    private static boolean m = false;
    private static final SparseIntArray o = new SparseIntArray();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f1846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f1847b;
    private boolean c;
    private boolean d;
    private boolean e;
    private int f;
    private long g;
    private final Handler h;
    private Handler i;
    private ArrayList<Runnable> j;
    private int k;
    private int l;
    private String n;
    private boolean p;
    private final Object q;
    private StringBuilder r;
    private boolean s;
    private long t;
    private long u;
    private long v;
    private long w;
    private boolean x;

    public d(Handler handler) {
        this(handler, -1);
    }

    @SuppressLint({"unused"})
    public d(Handler handler, int i) {
        this.f1846a = null;
        this.f1847b = false;
        this.c = false;
        this.f = TbsListener.ErrorCode.EXCEED_UNZIP_RETRY_NUM;
        this.g = -1L;
        this.k = 0;
        this.n = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT;
        this.q = new Object();
        this.r = null;
        this.s = false;
        this.t = 0L;
        this.u = 0L;
        this.v = 0L;
        this.w = 0L;
        this.x = false;
        this.k = 0;
        this.i = handler;
        HandlerThread handlerThread = new HandlerThread("VideoManager");
        handlerThread.start();
        this.h = new ak(handlerThread.getLooper(), this);
        this.x = Build.VERSION.SDK_INT >= 17;
        q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q() {
        if (this.f1846a == null) {
            t.b("SSMediaPlayeWrapper", "SSMediaPlayerWrapper use System Mediaplayer");
            this.f1846a = new b();
            this.n = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT;
            this.f1846a.a((c.e) this);
            this.f1846a.a((c.b) this);
            this.f1846a.a((c.InterfaceC0064c) this);
            this.f1846a.a((c.a) this);
            this.f1846a.a((c.f) this);
            this.f1846a.a((c.d) this);
            this.f1846a.a((c.g) this);
            try {
                this.f1846a.b(this.f1847b);
            } catch (Throwable th) {
                t.a("SSMediaPlayeWrapper", "setLooping error: ", th);
            }
            this.c = false;
        }
    }

    public MediaPlayer a() throws Throwable {
        c cVar = this.f1846a;
        if (cVar != null) {
            return ((b) cVar).e();
        }
        return null;
    }

    public void a(boolean z, long j, boolean z2) {
        t.b("tag_video_play", "[video] MediaPlayerProxy#start firstSeekToPosition=" + j + ",firstPlay :" + z + ",isPauseOtherMusicVolume=" + z2);
        this.p = false;
        if (!z2) {
            if (this.f1846a != null) {
                a(true);
            }
        } else if (this.f1846a != null) {
            a(false);
        }
        if (z) {
            r();
            this.g = j;
            return;
        }
        C();
        c cVar = this.f1846a;
        if (cVar != null) {
            try {
                if (j <= cVar.i()) {
                    j = this.f1846a.i();
                }
                this.g = j;
            } catch (Throwable th) {
                t.b("tag_video_play", "[video] MediaPlayerProxy#start  error: getCurrentPosition :" + th.toString());
            }
        }
        b(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.c.d.1
            @Override // java.lang.Runnable
            public void run() {
                d.this.h.sendEmptyMessageDelayed(100, 0L);
                t.b("tag_video_play", "[video] MediaPlayerProxy#start not first play ! sendMsg --> OP_START , video start to play !");
            }
        });
    }

    public void b() {
        this.h.removeMessages(100);
        this.p = true;
        this.h.sendEmptyMessage(101);
        D();
    }

    public void c() {
        this.f = TbsListener.ErrorCode.APK_VERSION_ERROR;
        D();
        z();
        if (this.h != null) {
            try {
                b("release");
                this.h.removeCallbacksAndMessages(null);
                if (this.f1846a != null) {
                    this.e = true;
                    this.h.sendEmptyMessage(103);
                }
            } catch (Throwable th) {
                t();
                t.a("SSMediaPlayeWrapper", "release error: ", th);
            }
        }
    }

    private void r() {
        t.b("tag_video_play", "[video] MediaPlayerProxy#start first play prepare invoke !");
        b(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.c.d.2
            @Override // java.lang.Runnable
            public void run() {
                if (d.this.h != null) {
                    d.this.h.sendEmptyMessage(104);
                    t.b("tag_video_play", "[video] MediaPlayerProxy#start first play prepare invoke ! sendMsg --> OP_PREPARE_ASYNC");
                }
            }
        });
    }

    public void d() {
        b(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.c.d.3
            @Override // java.lang.Runnable
            public void run() {
                if (d.this.h != null) {
                    d.this.h.sendEmptyMessage(105);
                }
            }
        });
    }

    public void a(final long j) {
        D();
        int i = this.f;
        if (i == 207 || i == 206 || i == 209) {
            b(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.c.d.4
                @Override // java.lang.Runnable
                public void run() {
                    if (d.this.h != null) {
                        d.this.h.obtainMessage(106, Long.valueOf(j)).sendToTarget();
                    }
                }
            });
        }
    }

    public void a(final SurfaceTexture surfaceTexture) {
        b(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.c.d.5
            @Override // java.lang.Runnable
            public void run() {
                d.this.q();
                if (d.this.h != null) {
                    d.this.h.obtainMessage(111, surfaceTexture).sendToTarget();
                }
            }
        });
    }

    public void a(final SurfaceHolder surfaceHolder) {
        b(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.c.d.6
            @Override // java.lang.Runnable
            public void run() {
                d.this.q();
                if (d.this.h != null) {
                    d.this.h.obtainMessage(110, surfaceHolder).sendToTarget();
                }
            }
        });
    }

    public void e() {
        Handler handler = this.h;
        if (handler != null) {
            handler.obtainMessage(108).sendToTarget();
        }
    }

    public void f() {
        Handler handler = this.h;
        if (handler != null) {
            handler.obtainMessage(109).sendToTarget();
        }
    }

    public void a(final com.bytedance.sdk.openadsdk.core.video.a.a aVar) {
        b(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.c.d.7
            @Override // java.lang.Runnable
            public void run() {
                d.this.q();
                if (d.this.h != null) {
                    d.this.h.obtainMessage(107, aVar).sendToTarget();
                }
            }
        });
    }

    public boolean g() {
        return (this.f == 206 || this.h.hasMessages(100)) && !this.p;
    }

    public boolean h() {
        return k() || g() || i();
    }

    public boolean i() {
        return (this.f == 207 || this.p) && !this.h.hasMessages(100);
    }

    public boolean j() {
        return this.f == 203;
    }

    public boolean k() {
        return this.f == 205;
    }

    public boolean l() {
        return this.f == 209;
    }

    @Override // com.bytedance.sdk.openadsdk.utils.ak.a
    public void a(Message message) {
        boolean z;
        int i;
        boolean z2;
        long jI;
        int i2 = message.what;
        t.b("tag_video_play", "[video]  execute , mCurrentState = ");
        if (this.f1846a != null && (i = message.what) != 201) {
            long j = 0;
            switch (i) {
                case 100:
                    z = false;
                    int i3 = this.f;
                    if (i3 == 205 || i3 == 206 || i3 == 207 || i3 == 209) {
                        try {
                            this.f1846a.f();
                            t.b("tag_video_play", "[video] OP_START execute , mMediaPlayer real start !");
                            this.f = TbsListener.ErrorCode.UNZIP_IO_ERROR;
                            if (this.g >= 0) {
                                this.f1846a.a(this.g);
                                this.g = -1L;
                            }
                            if (this.i != null) {
                                this.i.removeMessages(TbsListener.ErrorCode.ERROR_TBSCORE_SHARE_DIR);
                                this.i.sendEmptyMessage(TbsListener.ErrorCode.ERROR_CANLOADVIDEO_RETURN_FALSE);
                            }
                        } catch (Throwable th) {
                            t.a("tag_video_play", "OP_START error: ", th);
                        }
                    } else {
                        z = true;
                    }
                    break;
                case 101:
                    int i4 = this.f;
                    if (i4 == 206 || i4 == 207 || i4 == 209) {
                        try {
                            this.f1846a.h();
                            this.f = TbsListener.ErrorCode.UNZIP_OTHER_ERROR;
                            z = false;
                            try {
                                this.p = false;
                            } catch (Throwable th2) {
                                th = th2;
                                t.a("NativeVideoController", "OP_PAUSE error: ", th);
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            z = false;
                        }
                    } else {
                        z = true;
                    }
                    break;
                case 102:
                    try {
                        this.f1846a.l();
                        t.b("tag_video_play", "[video] OP_RELEASE execute , releaseMediaplayer !");
                        this.f = TbsListener.ErrorCode.EXCEED_UNZIP_RETRY_NUM;
                        z = false;
                    } catch (Throwable th4) {
                        t.a("SSMediaPlayeWrapper", "OP_RESET error: ", th4);
                        z = false;
                    }
                    break;
                case 103:
                    try {
                        s();
                        t.b("tag_video_play", "[video] OP_RELEASE execute , releaseMediaplayer !");
                        z2 = false;
                    } catch (Throwable th5) {
                        t.c("NativeVideoController", "OP_RELEASE error: ", th5);
                        z2 = false;
                    }
                    this.e = z2;
                    a(309, (Object) null);
                    this.f = TbsListener.ErrorCode.APK_VERSION_ERROR;
                    this.f1846a = null;
                    y();
                    z = false;
                    break;
                case 104:
                    int i5 = this.f;
                    if (i5 == 202 || i5 == 208) {
                        try {
                            ((b) this.f1846a).e().prepareAsync();
                            t.b("tag_video_play", "[video] OP_PREPARE_ASYNC execute , mMediaPlayer real prepareAsync !");
                            if (this.i != null) {
                                this.i.sendEmptyMessageDelayed(TbsListener.ErrorCode.ERROR_TBSCORE_SHARE_DIR, 10000L);
                            }
                        } catch (Throwable th6) {
                            t.c("NativeVideoController", "OP_PREPARE_ASYNC error: ", th6);
                        }
                        z = false;
                    } else {
                        z = true;
                    }
                    break;
                case 105:
                    int i6 = this.f;
                    if (i6 == 205 || i6 == 206 || i6 == 208 || i6 == 207 || i6 == 209) {
                        try {
                            this.f1846a.g();
                            this.f = TbsListener.ErrorCode.EXCEED_DEXOPT_RETRY_NUM;
                        } catch (Throwable th7) {
                            t.a("SSMediaPlayeWrapper", "OP_STOP error: ", th7);
                        }
                        z = false;
                    } else {
                        z = true;
                    }
                    break;
                case 106:
                    int i7 = this.f;
                    if (i7 == 206 || i7 == 207 || i7 == 209) {
                        try {
                            this.f1846a.a(((Long) message.obj).longValue());
                        } catch (Throwable th8) {
                            t.a("SSMediaPlayeWrapper", "OP_SEEKTO error: ", th8);
                        }
                        z = false;
                    } else {
                        z = true;
                    }
                    break;
                case 107:
                    int i8 = this.f;
                    if (i8 == 201 || i8 == 203) {
                        try {
                            com.bytedance.sdk.openadsdk.core.video.a.a aVar = (com.bytedance.sdk.openadsdk.core.video.a.a) message.obj;
                            String str = aVar.f1830a;
                            boolean z3 = str != null && str.startsWith("/");
                            if ((str != null && str.startsWith("/")) || aVar.c == 1) {
                                if (com.bytedance.sdk.openadsdk.multipro.b.b() && str != null && str.startsWith("/")) {
                                    a(str);
                                } else {
                                    this.f1846a.a(str);
                                }
                            } else {
                                String strB = com.bytedance.sdk.openadsdk.h.f.a.a().b(new com.bytedance.sdk.openadsdk.h.f.b().a(aVar.f1830a).b(aVar.d));
                                t.e("cache009", "使用Video缓存-OP_SET_DATASOURCE-proxyurl=" + strB);
                                z3 = strB != null && strB.startsWith("file");
                                if (strB != null && com.bytedance.sdk.openadsdk.multipro.b.b() && strB.startsWith("file")) {
                                    Uri uri = Uri.parse(strB);
                                    t.e("cache010", "使用uri parse =" + uri.getPath());
                                    a(uri.getPath());
                                } else {
                                    this.f1846a.a(strB);
                                }
                            }
                            this.f = TbsListener.ErrorCode.APK_PATH_ERROR;
                            if (this.i != null) {
                                this.i.obtainMessage(TbsListener.ErrorCode.ERROR_CANLOADVIDEO_RETURN_NULL, Boolean.valueOf(z3)).sendToTarget();
                            }
                        } catch (Throwable th9) {
                            t.a("SSMediaPlayeWrapper", "OP_SET_DATASOURCE error: ", th9);
                        }
                        z = false;
                    } else {
                        z = true;
                    }
                    break;
                case 108:
                    int i9 = this.f;
                    if (i9 == 206 || i9 == 207) {
                        try {
                            j = this.f1846a.j();
                        } catch (Throwable th10) {
                            t.a("SSMediaPlayeWrapper", "OP_REQUEST_DURATION error: ", th10);
                        }
                    }
                    a(108, Long.valueOf(j));
                    z = false;
                    break;
                case 109:
                    int i10 = this.f;
                    if (i10 == 206 || i10 == 207) {
                        try {
                            jI = this.f1846a.i();
                        } catch (Throwable th11) {
                            t.a("SSMediaPlayeWrapper", "OP_REQUEST_CUR_POSITION error: ", th11);
                            jI = 0;
                        }
                    } else {
                        jI = 0;
                    }
                    if (jI <= 0) {
                        z = false;
                    } else {
                        a(109, Long.valueOf(jI));
                        z = false;
                    }
                    break;
                case 110:
                    try {
                        this.f1846a.a((SurfaceHolder) message.obj);
                        if (this.k == 2) {
                            this.f1846a.a(n.a(), 10);
                        }
                        this.f1846a.a(true);
                        z = false;
                    } catch (Throwable th12) {
                        t.a("SSMediaPlayeWrapper", "OP_SET_DISPLAY error: ", th12);
                        z = false;
                    }
                    break;
                case 111:
                    try {
                        if (Build.VERSION.SDK_INT >= 14) {
                            this.f1846a.a(new Surface((SurfaceTexture) message.obj));
                        }
                        this.f1846a.a(true);
                        this.f1846a.a(n.a(), 10);
                        x();
                        z = false;
                    } catch (Throwable th13) {
                        t.a("SSMediaPlayeWrapper", "OP_SET_SURFACE error: ", th13);
                        z = false;
                    }
                    break;
                default:
                    z = false;
                    break;
            }
        } else {
            z = false;
        }
        if (z) {
            this.f = 200;
            if (this.c) {
                return;
            }
            a(TbsListener.ErrorCode.ERROR_CANLOADX5_RETURN_NULL, Integer.valueOf(i2));
            this.c = true;
        }
    }

    private void a(String str) throws Throwable {
        FileInputStream fileInputStream = new FileInputStream(str);
        this.f1846a.a(fileInputStream.getFD());
        fileInputStream.close();
    }

    private void s() {
        c cVar = this.f1846a;
        if (cVar == null) {
            return;
        }
        try {
            cVar.l();
        } catch (Throwable th) {
            t.a("SSMediaPlayeWrapper", "releaseMediaplayer error1: ", th);
        }
        this.f1846a.a((c.b) null);
        this.f1846a.a((c.g) null);
        this.f1846a.a((c.a) null);
        this.f1846a.a((c.d) null);
        this.f1846a.a((c.InterfaceC0064c) null);
        this.f1846a.a((c.e) null);
        this.f1846a.a((c.f) null);
        try {
            this.f1846a.k();
        } catch (Throwable th2) {
            t.a("SSMediaPlayeWrapper", "releaseMediaplayer error2: ", th2);
        }
    }

    private void t() {
        Handler handler = this.h;
        if (handler == null || handler.getLooper() == null) {
            return;
        }
        try {
            t.b("SSMediaPlayeWrapper", "onDestory............");
            this.h.getLooper().quit();
        } catch (Throwable th) {
            t.a("SSMediaPlayeWrapper", "onDestroy error: ", th);
        }
    }

    private void a(int i, Object obj) {
        if (i == 309) {
            B();
        }
        Handler handler = this.i;
        if (handler != null) {
            handler.obtainMessage(i, obj).sendToTarget();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.c.c.a
    public void a(c cVar, int i) {
        Handler handler;
        if (this.f1846a == cVar && (handler = this.i) != null) {
            handler.obtainMessage(301, Integer.valueOf(i)).sendToTarget();
        }
    }

    private void u() {
        Integer numValueOf = Integer.valueOf(o.get(this.k));
        if (numValueOf == null) {
            o.put(this.k, 1);
        } else {
            o.put(this.k, Integer.valueOf(numValueOf.intValue() + 1).intValue());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.c.c.b
    public void a(c cVar) {
        this.f = !this.f1847b ? TbsListener.ErrorCode.DEXOPT_EXCEPTION : TbsListener.ErrorCode.UNZIP_IO_ERROR;
        o.delete(this.k);
        Handler handler = this.i;
        if (handler != null) {
            handler.obtainMessage(TbsListener.ErrorCode.ERROR_UNMATCH_TBSCORE_VER_THIRDPARTY).sendToTarget();
        }
        b("completion");
        D();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.c.c.InterfaceC0064c
    public boolean a(c cVar, int i, int i2) {
        t.e("SSMediaPlayeWrapper", "what=" + i + "extra=" + i2);
        u();
        this.f = 200;
        Handler handler = this.i;
        if (handler != null) {
            handler.obtainMessage(TbsListener.ErrorCode.ERROR_UNMATCH_TBSCORE_VER, i, i2).sendToTarget();
        }
        Handler handler2 = this.h;
        if (handler2 != null) {
            handler2.removeMessages(108);
            this.h.removeMessages(109);
        }
        if (!this.c) {
            a(TbsListener.ErrorCode.ERROR_CANLOADX5_RETURN_NULL, Integer.valueOf(i));
            this.c = true;
        }
        if (a(i, i2)) {
            t();
        }
        return true;
    }

    private boolean a(int i, int i2) {
        t.b("SSMediaPlayeWrapper", "OnError - Error code: " + i + " Extra code: " + i2);
        boolean z = i == -1010 || i == -1007 || i == -1004 || i == -110 || i == 100 || i == 200;
        if (i2 == 1 || i2 == 700 || i2 == 800) {
            return true;
        }
        return z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.c.c.d
    public boolean b(c cVar, int i, int i2) {
        t.e("SSMediaPlayeWrapper", "what,extra:" + i + Constants.ACCEPT_TIME_SEPARATOR_SP + i2);
        if (this.f1846a != cVar) {
            return false;
        }
        Handler handler = this.i;
        if (handler != null) {
            handler.obtainMessage(TbsListener.ErrorCode.ERROR_HOST_UNAVAILABLE, i, i2).sendToTarget();
            if (i2 == -1004) {
                this.i.obtainMessage(TbsListener.ErrorCode.ERROR_UNMATCH_TBSCORE_VER, i, i2).sendToTarget();
            }
        }
        b(i, i2);
        return false;
    }

    private void b(int i, int i2) {
        if (i == 701) {
            D();
            this.v = SystemClock.elapsedRealtime();
            return;
        }
        if (i != 702) {
            if (this.x && i == 3 && this.u <= 0) {
                this.u = System.currentTimeMillis();
                return;
            }
            return;
        }
        if (this.u <= 0) {
            this.u = System.currentTimeMillis();
        }
        if (this.v > 0) {
            this.w += SystemClock.elapsedRealtime() - this.v;
            this.v = 0L;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.c.c.e
    public void b(c cVar) {
        this.f = TbsListener.ErrorCode.UNZIP_DIR_ERROR;
        if (this.p) {
            this.h.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.c.d.8
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        d.this.f1846a.h();
                        d.this.f = TbsListener.ErrorCode.UNZIP_OTHER_ERROR;
                        d.this.p = false;
                    } catch (Throwable th) {
                        t.a("SSMediaPlayeWrapper", "onPrepared error: ", th);
                    }
                }
            });
        } else {
            Handler handler = this.h;
            handler.sendMessage(handler.obtainMessage(100, -1, -1));
        }
        o.delete(this.k);
        Handler handler2 = this.i;
        if (handler2 != null) {
            handler2.sendEmptyMessage(305);
        }
        v();
    }

    private void v() {
        if (this.x || this.u > 0) {
            return;
        }
        this.u = System.currentTimeMillis();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.c.c.f
    public void c(c cVar) {
        Handler handler = this.i;
        if (handler != null) {
            handler.sendEmptyMessage(TbsListener.ErrorCode.THROWABLE_QBSDK_INIT);
        }
    }

    private void a(Runnable runnable) {
        if (this.j == null) {
            this.j = new ArrayList<>();
        }
        this.j.add(runnable);
    }

    private void w() {
        if (this.d) {
            return;
        }
        this.d = true;
        Iterator it = new ArrayList(this.j).iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.j.clear();
        this.d = false;
    }

    private void x() {
        ArrayList<Runnable> arrayList = this.j;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        w();
    }

    private void y() {
        ArrayList<Runnable> arrayList = this.j;
        if (arrayList == null || arrayList.isEmpty()) {
            t();
        } else {
            w();
        }
    }

    private void z() {
        ArrayList<Runnable> arrayList = this.j;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        this.j.clear();
    }

    private void b(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (!this.e) {
            runnable.run();
        } else {
            a(runnable);
        }
    }

    private void a(int i, boolean z) {
        int iA;
        if (z && (iA = A()) != i) {
            m = true;
            this.l = iA;
        }
        AudioManager audioManager = (AudioManager) n.a().getSystemService("audio");
        if (audioManager != null) {
            audioManager.setStreamVolume(3, i, 0);
        }
    }

    private int A() {
        AudioManager audioManager = (AudioManager) n.a().getSystemService("audio");
        if (audioManager != null) {
            return audioManager.getStreamVolume(3);
        }
        return -1;
    }

    private void B() {
        if (m) {
            a(this.l, false);
            m = false;
        }
    }

    public void a(boolean z) {
        try {
            if (z) {
                this.f1846a.a(0.0f, 0.0f);
            } else {
                this.f1846a.a(1.0f, 1.0f);
            }
        } catch (Throwable th) {
            t.a("SSMediaPlayeWrapper", "setQuietPlay error: ", th);
        }
    }

    private void b(String str) {
        Handler handler = this.h;
        if (handler != null) {
            handler.removeMessages(TbsListener.ErrorCode.EXCEED_UNZIP_RETRY_NUM);
        }
        synchronized (this.q) {
            if (this.r != null) {
                this.r = null;
            }
        }
    }

    private void C() {
        if (this.u <= 0) {
            this.u = System.currentTimeMillis();
        }
    }

    public void m() {
        this.t = 0L;
        this.u = System.currentTimeMillis();
    }

    private void D() {
        if (this.u > 0) {
            this.t += System.currentTimeMillis() - this.u;
            this.u = 0L;
        }
    }

    public long n() {
        return this.w;
    }

    public long o() {
        D();
        return this.t;
    }

    public long p() {
        if (this.u > 0) {
            this.t += System.currentTimeMillis() - this.u;
            this.u = System.currentTimeMillis();
        }
        return this.t;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.c.c.g
    public void a(c cVar, int i, int i2, int i3, int i4) {
        Handler handler = this.i;
        if (handler != null) {
            handler.obtainMessage(311, i, i2).sendToTarget();
        }
    }
}
