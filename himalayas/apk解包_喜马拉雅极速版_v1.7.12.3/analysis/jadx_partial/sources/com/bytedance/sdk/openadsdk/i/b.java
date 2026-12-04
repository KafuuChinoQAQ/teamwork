package com.bytedance.sdk.openadsdk.i;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.sdk.a.b.i;
import com.bytedance.sdk.a.d.p;
import com.bytedance.sdk.openadsdk.core.i.j;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.utils.r;
import com.bytedance.sdk.openadsdk.utils.t;
import com.bytedance.sdk.openadsdk.utils.w;
import com.bytedance.sdk.openadsdk.utils.x;
import com.vivo.push.util.VivoPushException;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public class b implements com.bytedance.sdk.openadsdk.i.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f2197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f2198b;
    private final ExecutorService c = Executors.newSingleThreadExecutor();

    public b(Context context, f fVar) {
        this.f2197a = context;
        this.f2198b = fVar;
    }

    public Context b() {
        Context context = this.f2197a;
        return context == null ? n.a() : context;
    }

    @Override // com.bytedance.sdk.openadsdk.i.a
    public void a(String str, List<String> list, boolean z) {
        if (j.a() && r.b(list)) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                new a(new e(UUID.randomUUID().toString() + "_" + System.currentTimeMillis(), it.next(), z, 5), str).executeOnExecutor(this.c, new Void[0]);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.i.a
    public void a(final String str) {
        if (j.a()) {
            this.c.submit(new Runnable() { // from class: com.bytedance.sdk.openadsdk.i.b.1
                @Override // java.lang.Runnable
                public void run() {
                    final List<e> listA = b.this.f2198b.a();
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.i.b.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            b.this.a(listA, str);
                        }
                    });
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.i.a
    public void a() {
        try {
            this.c.shutdownNow();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(List<e> list, String str) {
        if (r.b(list)) {
            Iterator<e> it = list.iterator();
            while (it.hasNext()) {
                new a(it.next(), str).executeOnExecutor(this.c, new Void[0]);
            }
        }
    }

    @SuppressLint({"StaticFieldLeak"})
    private class a extends AsyncTask<Void, Void, Void> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final e f2204b;
        private final String c;

        private a(e eVar, String str) {
            this.f2204b = eVar;
            this.c = str;
        }

        private String c(String str) {
            if (TextUtils.isEmpty(str)) {
                return str;
            }
            if (str.contains("{TS}") || str.contains("__TS__")) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                str = str.replace("{TS}", String.valueOf(jCurrentTimeMillis)).replace("__TS__", String.valueOf(jCurrentTimeMillis));
            }
            if ((str.contains("{UID}") || str.contains("__UID__")) && !TextUtils.isEmpty(this.c)) {
                str = str.replace("{UID}", this.c).replace("__UID__", this.c);
            }
            String strA = x.a();
            return ((str.contains("{OAID}") || str.contains("__OAID__")) && !TextUtils.isEmpty(strA)) ? str.replace("{OAID}", strA).replace("__OAID__", strA) : str;
        }

        boolean a(String str) {
            return !TextUtils.isEmpty(str) && (str.startsWith("http://") || str.startsWith("https://"));
        }

        String b(String str) {
            if (TextUtils.isEmpty(str)) {
                return str;
            }
            try {
                return str.replace("[ss_random]", String.valueOf(new Random().nextLong())).replace("[ss_timestamp]", String.valueOf(System.currentTimeMillis()));
            } catch (Exception e) {
                e.printStackTrace();
                return str;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(Void... voidArr) {
            p pVar;
            if (!j.a() || !a(this.f2204b.b())) {
                return null;
            }
            if (this.f2204b.d() == 0) {
                b.this.f2198b.c(this.f2204b);
                return null;
            }
            while (this.f2204b.d() > 0 && !isCancelled()) {
                try {
                    if (this.f2204b.d() == 5) {
                        b.this.f2198b.a(this.f2204b);
                    }
                    if (!w.a(b.this.b())) {
                        break;
                    }
                    String strC = c(this.f2204b.b());
                    if (this.f2204b.c()) {
                        strC = b(strC);
                    }
                    i iVarUU = i.uU();
                    new com.bytedance.sdk.a.b.j(0, strC, iVarUU).setRetryPolicy(com.bytedance.sdk.openadsdk.g.e.b().fh(VivoPushException.REASON_CODE_ACCESS)).build(com.bytedance.sdk.openadsdk.g.e.a(b.this.b()).d());
                    try {
                        pVar = iVarUU.get();
                    } catch (Throwable unused) {
                        pVar = null;
                    }
                    if (pVar != null && pVar.a()) {
                        b.this.f2198b.c(this.f2204b);
                        if (!t.c()) {
                            break;
                        }
                        t.c("trackurl", "track success : " + this.f2204b.b());
                        break;
                    }
                    if (t.c()) {
                        t.c("trackurl", "track fail : " + this.f2204b.b());
                    }
                    this.f2204b.a(this.f2204b.d() - 1);
                    if (this.f2204b.d() == 0) {
                        b.this.f2198b.c(this.f2204b);
                        if (!t.c()) {
                            break;
                        }
                        t.c("trackurl", "track fail and delete : " + this.f2204b.b());
                        break;
                    }
                    b.this.f2198b.b(this.f2204b);
                } catch (Throwable unused2) {
                }
            }
            return null;
        }
    }

    public static com.bytedance.sdk.openadsdk.i.a c() {
        return d.b();
    }
}
