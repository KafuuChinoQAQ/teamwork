package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;
import com.sina.weibo.sdk.auth.Oauth2AccessToken;
import java.io.File;
import java.io.IOException;
import java.util.Date;
import java.util.HashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class dd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile dd f4576a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f243a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final ConcurrentLinkedQueue<b> f244a = new ConcurrentLinkedQueue<>();

    class a extends b {
        a() {
            super();
        }

        @Override // com.xiaomi.push.dd.b, com.xiaomi.push.al.b
        public void b() {
            dd.this.b();
        }
    }

    class b extends al.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f4578a = System.currentTimeMillis();

        b() {
        }

        public boolean a() {
            return true;
        }

        @Override // com.xiaomi.push.al.b
        public void b() {
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        final boolean m191b() {
            return System.currentTimeMillis() - this.f4578a > 172800000;
        }
    }

    class c extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f4580a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        File f246a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        String f247a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        boolean f248a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f4581b;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        boolean f249b;

        c(String str, String str2, File file, boolean z) {
            super();
            this.f247a = str;
            this.f4581b = str2;
            this.f246a = file;
            this.f249b = z;
        }

        private boolean c() {
            int i;
            SharedPreferences sharedPreferences = dd.this.f243a.getSharedPreferences("log.timestamp", 0);
            String string = sharedPreferences.getString("log.requst", "");
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                JSONObject jSONObject = new JSONObject(string);
                jCurrentTimeMillis = jSONObject.getLong("time");
                i = jSONObject.getInt("times");
            } catch (JSONException unused) {
                i = 0;
            }
            if (System.currentTimeMillis() - jCurrentTimeMillis >= 86400000) {
                jCurrentTimeMillis = System.currentTimeMillis();
                i = 0;
            } else if (i > 10) {
                return false;
            }
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("time", jCurrentTimeMillis);
                jSONObject2.put("times", i + 1);
                sharedPreferences.edit().putString("log.requst", jSONObject2.toString()).commit();
            } catch (JSONException e) {
                com.xiaomi.channel.commonutils.logger.b.c("JSONException on put " + e.getMessage());
            }
            return true;
        }

        @Override // com.xiaomi.push.dd.b
        public boolean a() {
            return as.d(dd.this.f243a) || (this.f249b && as.b(dd.this.f243a));
        }

        @Override // com.xiaomi.push.dd.b, com.xiaomi.push.al.b
        public void b() throws Throwable {
            try {
                if (c()) {
                    HashMap map = new HashMap();
                    map.put(Oauth2AccessToken.KEY_UID, com.xiaomi.push.service.ba.m553a());
                    map.put("token", this.f4581b);
                    map.put("net", as.m102a(dd.this.f243a));
                    as.a(this.f247a, map, this.f246a, "file");
                }
                this.f248a = true;
            } catch (IOException unused) {
            }
        }

        @Override // com.xiaomi.push.al.b
        /* JADX INFO: renamed from: c, reason: collision with other method in class */
        public void mo192c() {
            if (!this.f248a) {
                this.f4580a++;
                if (this.f4580a < 3) {
                    dd.this.f244a.add(this);
                }
            }
            if (this.f248a || this.f4580a >= 3) {
                this.f246a.delete();
            }
            dd.this.a((1 << this.f4580a) * 1000);
        }
    }

    private dd(Context context) {
        this.f243a = context;
        this.f244a.add(new a());
        b(0L);
    }

    public static dd a(Context context) {
        if (f4576a == null) {
            synchronized (dd.class) {
                if (f4576a == null) {
                    f4576a = new dd(context);
                }
            }
        }
        f4576a.f243a = context;
        return f4576a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(long j) {
        b bVarPeek = this.f244a.peek();
        if (bVarPeek == null || !bVarPeek.a()) {
            return;
        }
        b(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        if (aa.b() || aa.m93a()) {
            return;
        }
        try {
            File file = new File(this.f243a.getExternalFilesDir(null) + "/.logcache");
            if (file.exists() && file.isDirectory()) {
                for (File file2 : file.listFiles()) {
                    file2.delete();
                }
            }
        } catch (NullPointerException unused) {
        }
    }

    private void b(long j) {
        if (this.f244a.isEmpty()) {
            return;
        }
        gp.a(new df(this), j);
    }

    private void c() {
        while (!this.f244a.isEmpty()) {
            b bVarPeek = this.f244a.peek();
            if (bVarPeek != null) {
                if (!bVarPeek.m191b() && this.f244a.size() <= 6) {
                    return;
                }
                com.xiaomi.channel.commonutils.logger.b.c("remove Expired task");
                this.f244a.remove(bVarPeek);
            }
        }
    }

    public void a() {
        c();
        a(0L);
    }

    public void a(String str, String str2, Date date, Date date2, int i, boolean z) {
        this.f244a.add(new de(this, i, date, date2, str, str2, z));
        b(0L);
    }
}
