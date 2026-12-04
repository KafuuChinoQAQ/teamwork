package com.bytedance.sdk.openadsdk.downloadnew.a;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.View;
import android.widget.Toast;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.ITTAppDownloadListener;
import com.bytedance.sdk.openadsdk.TTAppDownloadListener;
import com.bytedance.sdk.openadsdk.TTCustomController;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.y;
import com.bytedance.sdk.openadsdk.utils.ab;
import com.bytedance.sdk.openadsdk.utils.ah;
import com.bytedance.sdk.openadsdk.utils.ak;
import com.bytedance.sdk.openadsdk.utils.g;
import com.bytedance.sdk.openadsdk.utils.j;
import com.bytedance.sdk.openadsdk.utils.t;
import com.bytedance.sdk.openadsdk.utils.w;
import com.ss.android.a.a.c.e;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public class b implements com.bytedance.sdk.openadsdk.downloadnew.core.a, ak.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected IListenerManager f2027a;
    private WeakReference<Context> c;
    private final com.bytedance.sdk.openadsdk.core.e.b d;
    private final k e;
    private String f;
    private int g;
    private com.ss.android.a.a.b.a h;
    private com.ss.android.a.a.b.b i;
    private com.ss.android.a.a.b.c j;
    private boolean n;
    private WeakReference<View> q;
    private HashSet<Integer> s;
    private com.bytedance.sdk.openadsdk.downloadnew.core.c t;
    private String w;
    private final AtomicInteger k = new AtomicInteger(1);
    private final AtomicBoolean l = new AtomicBoolean(false);
    private boolean m = false;
    private final AtomicLong o = new AtomicLong();
    private final AtomicBoolean p = new AtomicBoolean(false);
    private boolean r = false;
    private final ak u = new ak(Looper.getMainLooper(), this);
    private boolean v = true;
    private final com.ss.android.a.a.b.d x = new com.ss.android.a.a.b.d() { // from class: com.bytedance.sdk.openadsdk.downloadnew.a.b.1
        @Override // com.ss.android.a.a.b.d
        public void a() {
            b.this.k.set(1);
            b.b("onIdle");
            if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                b.this.a("onIdle", 0L, 0L, null, null);
            } else if (b.this.t != null) {
                b.this.t.onIdle();
            }
        }

        @Override // com.ss.android.a.a.b.d
        public void a(com.ss.android.a.a.b.c cVar, com.ss.android.a.a.b.a aVar) {
            b.this.k.set(2);
            b.b("onDownloadStart: " + cVar.b());
            b.this.a(cVar.b());
            if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                b.this.a("onIdle", 0L, 0L, null, null);
            } else if (b.this.t != null) {
                b.this.t.onIdle();
            }
        }

        @Override // com.ss.android.a.a.b.d
        public void a(e eVar, int i) {
            b.this.k.set(3);
            b.this.l.set(false);
            b.this.a(eVar.f3130a);
            b.b("onDownloadActive: " + eVar.c + ", " + eVar.d);
            if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                b.this.a("onDownloadActive", eVar.c, eVar.d, eVar.e, b.this.d.c());
            } else if (b.this.t != null) {
                b.this.t.onDownloadActive(eVar.c, eVar.d, eVar.e, b.this.d.c());
            }
        }

        @Override // com.ss.android.a.a.b.d
        public void b(e eVar, int i) {
            b.this.k.set(4);
            b.this.l.set(false);
            b.this.a(eVar.f3130a);
            b.b("onDownloadPaused: " + eVar.c + ", " + eVar.d);
            if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                b.this.a("onDownloadPaused", eVar.c, eVar.d, eVar.e, b.this.d.c());
            } else if (b.this.t != null) {
                b.this.t.onDownloadPaused(eVar.c, eVar.d, eVar.e, b.this.d.c());
            }
        }

        @Override // com.ss.android.a.a.b.d
        public void a(e eVar) {
            b.this.k.set(5);
            b.this.a(eVar.f3130a);
            b.b("onDownloadFailed: " + eVar.c + ", " + eVar.d);
            if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                b.this.a("onDownloadFailed", eVar.c, eVar.d, eVar.e, b.this.d.c());
            } else if (b.this.t != null) {
                b.this.t.onDownloadFailed(eVar.c, eVar.d, eVar.e, b.this.d.c());
            }
        }

        @Override // com.ss.android.a.a.b.d
        public void b(e eVar) {
            b.this.k.set(7);
            b.this.l.set(true);
            b.this.a(eVar.f3130a);
            b.b("onInstalled: " + eVar.c + ", " + eVar.d);
            if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                b.this.a("onInstalled", eVar.c, eVar.d, eVar.e, b.this.d.c());
            } else if (b.this.t != null) {
                b.this.t.onInstalled(eVar.e, b.this.d.c());
            }
        }

        @Override // com.ss.android.a.a.b.d
        public void c(e eVar) {
            b.this.k.set(6);
            b.this.a(eVar.f3130a);
            b.b("onDownloadFinished: " + eVar.c + ", " + eVar.d);
            if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                b.this.a("onDownloadFinished", eVar.c, eVar.d, eVar.e, b.this.d.c());
            } else if (b.this.t != null) {
                b.this.t.onDownloadFinished(eVar.c, eVar.e, b.this.d.c());
            }
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected ExecutorService f2028b = Executors.newSingleThreadExecutor();
    private a y = new a();
    private List<ITTAppDownloadListener> z = new ArrayList();

    private void n() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, long j, long j2, String str2, String str3) {
        a aVar = this.y;
        if (aVar == null) {
            this.y = new a(str, j, j2, str2, str3);
        } else {
            aVar.a(str);
            this.y.a(j);
            this.y.b(j2);
            this.y.b(str2);
            this.y.c(str3);
        }
        this.f2028b.execute(this.y);
    }

    protected IListenerManager l() {
        if (this.f2027a == null) {
            this.f2027a = com.bytedance.sdk.openadsdk.multipro.aidl.a.b.asInterface(com.bytedance.sdk.openadsdk.multipro.aidl.a.a(n.a()).a(3));
        }
        return this.f2027a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(String str) {
        t.b("DMLibManager", str);
    }

    public b(Context context, k kVar, String str) {
        this.g = -1;
        this.c = new WeakReference<>(context);
        this.e = kVar;
        this.d = kVar.K();
        this.f = str;
        this.g = ah.c(kVar.M());
        this.w = j.a(this.e.hashCode() + this.e.aa().toString());
        b("====tag===" + str);
        if (this.d == null) {
            t.e("DMLibManager", "download create error: not a App type Ad!");
            return;
        }
        if (n.a() == null) {
            n.a(context);
        }
        this.t = new com.bytedance.sdk.openadsdk.downloadnew.core.c();
        this.j = com.bytedance.sdk.openadsdk.downloadnew.a.b.b.a(this.f, this.e, null).Cq();
        this.h = com.bytedance.sdk.openadsdk.downloadnew.a.b.b.a(this.e).Co();
        this.i = com.bytedance.sdk.openadsdk.downloadnew.a.b.b.a(this.e, this.f).Cp();
        a();
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public void a() {
        q();
        n();
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public void b() {
        if (n.a() == null) {
            n.a(s());
        }
        this.n = true;
        q();
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public void c() {
        this.n = false;
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public void d() {
        com.bytedance.sdk.openadsdk.downloadnew.core.c cVar = this.t;
        if (cVar != null) {
            cVar.a();
        }
        p();
        HashSet<Integer> hashSet = this.s;
        if (hashSet != null) {
            Iterator<Integer> it = hashSet.iterator();
            while (it.hasNext()) {
                d.a(it.next().intValue());
                it.remove();
            }
        }
        WeakReference<Context> weakReference = this.c;
        if (weakReference != null) {
            weakReference.clear();
            this.c = null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public void a(Activity activity) {
        t.e("DMLibManager", "setActivity==activity:" + activity.getLocalClassName());
        if (activity == null) {
            return;
        }
        this.c = new WeakReference<>(activity);
        q();
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public void a(View view) {
        if (view != null) {
            this.q = new WeakReference<>(view);
        }
    }

    private void o() {
        b("tryReleaseResource==");
        WeakReference<Context> weakReference = this.c;
        if (weakReference == null) {
            b("tryReleaseResource==  mContext is null");
            return;
        }
        Activity activity = weakReference.get() instanceof Activity ? (Activity) this.c.get() : null;
        if (activity == null) {
            b("tryReleaseResource==  activity is null");
        } else if (h.b().a(activity)) {
            b("tryReleaseResource==  isActivityAlive is true");
        } else {
            w();
        }
    }

    public void c(boolean z) {
        this.r = z;
    }

    private synchronized void p() {
        b("unbindDownload==" + this.p.get());
        if (this.d == null) {
            return;
        }
        if (this.p.get()) {
            this.p.set(false);
            d.d().a(this.j.a(), hashCode());
        }
        o();
    }

    private synchronized void q() {
        b("bindDownload==" + this.p.get());
        if (this.d == null) {
            return;
        }
        this.p.get();
        this.p.set(true);
        d.d().a(s(), hashCode(), this.x, this.j);
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public boolean e() {
        return this.l.get();
    }

    public void a(long j) {
        this.o.set(j);
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public void f() {
        if (s() == null || this.d == null) {
            return;
        }
        TTCustomController tTCustomControllerC = h.b().c();
        if (tTCustomControllerC != null && !tTCustomControllerC.isCanUseWriteExternal()) {
            try {
                String str = d.f2043a;
                String absolutePath = Environment.getDataDirectory().getAbsolutePath();
                if (str != null && !str.startsWith(absolutePath)) {
                    return;
                }
            } catch (Throwable unused) {
            }
        }
        if (!this.e.p() && d.a(s(), this.d.b())) {
            b("changeDownloadStatus, not support pause/continue function");
            Toast.makeText(s(), "应用正在下载...", 0).show();
            return;
        }
        b("changeDownloadStatus, the current status is1: " + this.k);
        d.d().a(this.d.b(), this.j.b(), 2, this.i, this.h);
        b("changeDownloadStatus, the current status is2: " + this.k);
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public void g() {
        b(0L);
    }

    public void b(long j) {
        if (this.d == null) {
            return;
        }
        this.p.set(false);
        d.d().a(this.j.a(), true);
        q();
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public void h() {
        if (s() == null || this.d == null) {
            return;
        }
        if (m()) {
            this.l.set(true);
            return;
        }
        if (k()) {
            return;
        }
        if (r()) {
            this.l.set(true);
        } else if (b(this.v)) {
            this.l.set(true);
        } else {
            x();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public boolean i() {
        k kVar = this.e;
        return (kVar == null || kVar.v() == null || this.d == null || this.e.v().b() != 3 || this.d.a() == null) ? false : true;
    }

    private boolean r() {
        if (this.d == null || !i()) {
            return false;
        }
        boolean zA = a(s(), this.d.a(), this.e, this.f);
        if (zA) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 9;
            this.u.sendMessageDelayed(messageObtain, 3000L);
        } else {
            d(false);
        }
        return zA;
    }

    public static boolean a(Context context, String str, k kVar, String str2) {
        if (context == null) {
            return false;
        }
        try {
            if (n.h().b()) {
                ah.a(kVar, str2);
            }
            Uri uri = Uri.parse(str);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(uri);
            intent.addFlags(268435456);
            intent.putExtra("open_url", str);
            context.startActivity(intent);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean b(Context context, String str, k kVar, String str2) {
        if (context == null || TextUtils.isEmpty(str) || !str.contains("market")) {
            return false;
        }
        try {
            if (n.h().b()) {
                ah.a(kVar, str2);
            }
            Uri uri = Uri.parse(str);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(uri);
            intent.addFlags(268435456);
            context.startActivity(intent);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    private Context s() {
        WeakReference<Context> weakReference = this.c;
        return (weakReference == null || weakReference.get() == null) ? n.a() : this.c.get();
    }

    public boolean m() {
        if (this.e.L() != null) {
            String strA = this.e.L().a();
            if (!TextUtils.isEmpty(strA)) {
                Uri uri = Uri.parse(strA);
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(uri);
                if (ah.a(s(), intent)) {
                    if (!(s() instanceof Activity)) {
                        intent.addFlags(268435456);
                    }
                    try {
                        if (n.h().b()) {
                            ah.a(this.e, this.f);
                        }
                        s().startActivity(intent);
                        if (!a(this.f, "open_url_app", this.e)) {
                            com.bytedance.sdk.openadsdk.c.d.p(s(), this.e, this.f, "open_url_app", null);
                        }
                        com.bytedance.sdk.openadsdk.c.k.a().a(this.e, this.f);
                        return true;
                    } catch (Throwable unused) {
                        if (this.e.B() != null) {
                            y.a(s(), this.e.B(), this.e, ah.a(this.f), this.f, true);
                        }
                        return false;
                    }
                }
            }
            if (this.k.get() != 4 && this.k.get() != 3 && (!this.m || this.l.get())) {
                this.m = true;
                if (!a(this.f, "open_fallback_url", this.e)) {
                    com.bytedance.sdk.openadsdk.c.d.p(s(), this.e, this.f, "open_fallback_url", null);
                }
            }
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public boolean a(boolean z) {
        this.v = z;
        return r();
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public boolean j() {
        if (this.k.get() == 1) {
            int iC = w.c(s());
            if (iC == 0) {
                Toast.makeText(s(), ab.b(s(), "tt_no_network"), 0).show();
                return true;
            }
            if (a(iC)) {
                t();
                return true;
            }
            u();
            return true;
        }
        f();
        if (this.k.get() == 3 || this.k.get() == 4) {
            this.l.set(false);
        } else if (this.k.get() == 6) {
            this.l.set(true);
        }
        return false;
    }

    private boolean a(int i) {
        switch (n.h().d()) {
            case -1:
                return !h.b().b(i);
            case 0:
                return false;
            case 1:
            default:
                if (h.b().b(i)) {
                    return false;
                }
                int iG = 104857600;
                com.bytedance.sdk.openadsdk.core.e.b bVar = this.d;
                if (bVar != null && bVar.g() > 0) {
                    iG = this.d.g();
                }
                return iG > n.h().e();
            case 2:
                return i != 4;
            case 3:
                return true;
        }
    }

    private void t() {
        Context contextS;
        String str;
        String strA = ab.a(s(), "tt_confirm_download");
        com.bytedance.sdk.openadsdk.core.e.b bVar = this.d;
        boolean zIsFinishing = false;
        if (bVar != null && !TextUtils.isEmpty(bVar.c())) {
            strA = String.format(ab.a(s(), "tt_confirm_download_have_app_name"), this.d.c());
        }
        String strA2 = ab.a(s(), "tt_tip");
        if (s() != null && (s() instanceof Activity)) {
            Activity activity = (Activity) s();
            if (Build.VERSION.SDK_INT >= 17) {
                if (activity.isDestroyed() || activity.isFinishing()) {
                    zIsFinishing = true;
                }
            } else {
                zIsFinishing = activity.isFinishing();
            }
        }
        if (s() == null || !(s() instanceof Activity) || zIsFinishing) {
            a(strA2, strA);
            return;
        }
        if (Build.VERSION.SDK_INT >= 21) {
            contextS = s();
            str = "Theme.Dialog.TTDownload";
        } else {
            contextS = s();
            str = "Theme.Dialog.TTDownloadOld";
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(s(), ab.g(contextS, str));
        builder.setTitle(strA2).setMessage(strA).setPositiveButton(ab.a(s(), "tt_label_ok"), new DialogInterface.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.downloadnew.a.b.4
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                b.this.u();
            }
        }).setNegativeButton(ab.a(s(), "tt_label_cancel"), new DialogInterface.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.downloadnew.a.b.3
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
            }
        }).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.bytedance.sdk.openadsdk.downloadnew.a.b.2
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
            }
        });
        builder.show();
    }

    private void a(String str, String str2) {
        com.bytedance.sdk.openadsdk.core.e.b bVar;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || (bVar = this.d) == null) {
            return;
        }
        g.a(bVar.b(), str, str2, new g.a() { // from class: com.bytedance.sdk.openadsdk.downloadnew.a.b.5
            @Override // com.bytedance.sdk.openadsdk.utils.g.a
            public void b() {
            }

            @Override // com.bytedance.sdk.openadsdk.utils.g.a
            public void c() {
            }

            @Override // com.bytedance.sdk.openadsdk.utils.g.a
            public void a() {
                b.this.u();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u() {
        v();
        this.l.set(true);
        if (n.h().b()) {
            ah.a(this.e, this.f);
        }
    }

    private void v() {
        f();
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public boolean k() {
        com.bytedance.sdk.openadsdk.core.e.b bVar = this.d;
        if (bVar == null) {
            return false;
        }
        String strD = bVar.d();
        if (TextUtils.isEmpty(strD) || !a(s(), strD)) {
            return false;
        }
        this.l.set(true);
        if (!a(this.f, "click_open", this.e)) {
            com.bytedance.sdk.openadsdk.c.d.q(s(), this.e, this.f, ah.f(this.e), null);
        }
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public boolean b(boolean z) {
        this.v = z;
        k kVar = this.e;
        if (kVar == null || TextUtils.isEmpty(kVar.V())) {
            return false;
        }
        boolean zB = b(s(), this.e.V(), this.e, this.f);
        com.bytedance.sdk.openadsdk.c.d.b(s(), this.e, this.f, "open_market_url");
        if (zB) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 10;
            this.u.sendMessageDelayed(messageObtain, 3000L);
        } else {
            e(false);
        }
        return zB;
    }

    public boolean a(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            if (ah.c(context, str)) {
                try {
                    Intent intentB = ah.b(context, str);
                    if (intentB == null) {
                        return false;
                    }
                    if (n.h().b()) {
                        ah.a(this.e, this.f);
                    }
                    intentB.putExtra("START_ONLY_FOR_ANDROID", true);
                    context.startActivity(intentB);
                    return true;
                } catch (Exception unused) {
                    if (this.e.B() != null) {
                        y.a(s(), this.e.B(), this.e, ah.a(this.f), this.f, true);
                    }
                    return true;
                }
            }
        } catch (Throwable unused2) {
        }
        return false;
    }

    private boolean a(String str, String str2, k kVar) {
        return d.a(str, str2, kVar, 1);
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public void a(TTAppDownloadListener tTAppDownloadListener) {
        a(tTAppDownloadListener, true);
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public void a(TTAppDownloadListener tTAppDownloadListener, boolean z) {
        if (tTAppDownloadListener == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.downloadnew.core.c cVar = this.t;
        if (cVar != null) {
            cVar.a(tTAppDownloadListener);
        }
        if (z) {
            b(tTAppDownloadListener);
        }
        p();
        q();
    }

    private void b(final TTAppDownloadListener tTAppDownloadListener) {
        t.e("DMLibManager", hashCode() + "registerMultiProcessListener, mMetaMd5:" + this.w);
        if (!com.bytedance.sdk.openadsdk.multipro.b.b() || tTAppDownloadListener == null) {
            return;
        }
        new Thread(new Runnable() { // from class: com.bytedance.sdk.openadsdk.downloadnew.a.b.6
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.multipro.aidl.a aVarA = com.bytedance.sdk.openadsdk.multipro.aidl.a.a(n.a());
                com.bytedance.sdk.openadsdk.multipro.aidl.b.e eVar = new com.bytedance.sdk.openadsdk.multipro.aidl.b.e(tTAppDownloadListener);
                IListenerManager iListenerManagerAsInterface = com.bytedance.sdk.openadsdk.multipro.aidl.a.b.asInterface(aVarA.a(3));
                if (iListenerManagerAsInterface != null) {
                    try {
                        iListenerManagerAsInterface.registerTTAppDownloadListener(b.this.w, eVar);
                        b.this.z.add(eVar);
                        t.e("DMLibManager", "registerMultiProcessListener, mTTAppDownloadListenerList size:" + b.this.z.size());
                    } catch (RemoteException e) {
                        e.printStackTrace();
                    }
                }
            }
        }).start();
    }

    private void w() {
        t.e("DMLibManager", hashCode() + "unregisterMultiProcessListener, mMetaMd5:" + this.w);
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            new Thread(new Runnable() { // from class: com.bytedance.sdk.openadsdk.downloadnew.a.b.7
                @Override // java.lang.Runnable
                public void run() {
                    IListenerManager iListenerManagerAsInterface = com.bytedance.sdk.openadsdk.multipro.aidl.a.b.asInterface(com.bytedance.sdk.openadsdk.multipro.aidl.a.a(n.a()).a(3));
                    try {
                        t.e("DMLibManager", "unregisterMultiProcessListener, mTTAppDownloadListenerList size:" + b.this.z.size());
                        if (iListenerManagerAsInterface == null || b.this.z.size() <= 0) {
                            return;
                        }
                        Iterator it = b.this.z.iterator();
                        while (it.hasNext()) {
                            iListenerManagerAsInterface.unregisterTTAppDownloadListener(b.this.w, (ITTAppDownloadListener) it.next());
                        }
                        b.this.z.clear();
                    } catch (RemoteException e) {
                        e.printStackTrace();
                    }
                }
            }).start();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public void a(int i, com.bytedance.sdk.openadsdk.downloadnew.core.a.InterfaceC0068a interfaceC0068a) {
        if (this.s == null) {
            this.s = new HashSet<>();
        }
        this.s.add(Integer.valueOf(i));
        d.a(i, interfaceC0068a);
    }

    @Override // com.bytedance.sdk.openadsdk.utils.ak.a
    public void a(Message message) {
        switch (message.what) {
            case 9:
                if (h.b() != null && !h.b().a()) {
                    d(false);
                    boolean z = this.v;
                    if (z && !b(z)) {
                        x();
                        break;
                    }
                } else {
                    d(true);
                    break;
                }
                break;
            case 10:
                if (h.b() != null && !h.b().a()) {
                    e(false);
                    if (this.v) {
                        x();
                    }
                } else {
                    e(true);
                }
                break;
        }
    }

    private void d(boolean z) {
        if (z) {
            com.bytedance.sdk.openadsdk.c.d.a(s(), this.e, this.f, "quickapp_success");
        } else {
            com.bytedance.sdk.openadsdk.c.d.a(s(), this.e, this.f, "quickapp_fail");
        }
    }

    private void e(boolean z) {
        if (z) {
            com.bytedance.sdk.openadsdk.c.d.b(s(), this.e, this.f, "open_market_suc");
        } else {
            com.bytedance.sdk.openadsdk.c.d.b(s(), this.e, this.f, "open_market_fail");
        }
    }

    private void x() {
        com.bytedance.sdk.openadsdk.core.e.b bVar = this.d;
        if (bVar == null || bVar.b() == null) {
            return;
        }
        j();
    }

    private class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f2037a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f2038b;
        long c;
        String d;
        String e;

        public a() {
        }

        public a(String str, long j, long j2, String str2, String str3) {
            this.f2037a = str;
            this.f2038b = j;
            this.c = j2;
            this.d = str2;
            this.e = str3;
        }

        public void a(String str) {
            this.f2037a = str;
        }

        public void a(long j) {
            this.f2038b = j;
        }

        public void b(long j) {
            this.c = j;
        }

        public void b(String str) {
            this.d = str;
        }

        public void c(String str) {
            this.e = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                b.this.l().executeAppDownloadCallback(b.this.w, this.f2037a, this.f2038b, this.c, this.d, this.e);
            } catch (Throwable th) {
                t.c("DMLibManager", "executeRewardVideoCallback execute throw Exception : ", th);
            }
        }
    }
}
