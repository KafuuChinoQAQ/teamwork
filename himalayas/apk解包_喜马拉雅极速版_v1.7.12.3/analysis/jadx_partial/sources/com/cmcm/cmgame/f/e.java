package com.cmcm.cmgame.f;

import android.net.Uri;
import android.text.TextUtils;
import com.cmcm.cmgame.utils.m;
import com.gm.commonlib.gpvm;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import com.xiaomi.mipush.sdk.Constants;
import java.util.LinkedHashMap;
import java.util.Map;
import okhttp3.aa;
import okhttp3.ab;
import okhttp3.v;

/* JADX INFO: loaded from: classes.dex */
public final class e {
    public static final a aOS = new a(null);
    private final h aOR;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f2573b;
    private String c;
    private final Map<String, String> d;
    private String e;

    public e(h hVar) {
        a.b.b.c.i(hVar, "method");
        this.aOR = hVar;
        this.f2573b = "gamesdk_HappyRequest";
        this.c = "";
        this.d = new LinkedHashMap();
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(a.b.b.a aVar) {
            this();
        }
    }

    static {
        System.loadLibrary("native-gamesdk");
    }

    public final e bm(String str) {
        a.b.b.c.i(str, TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL);
        this.e = str;
        return this;
    }

    public final e bn(String str) {
        a.b.b.c.i(str, "param");
        this.c = str;
        return this;
    }

    public final void a(com.cmcm.cmgame.f.a.a aVar) {
        d.aON.a(yq(), aVar);
    }

    private final aa yq() {
        switch (f.f2574a[this.aOR.ordinal()]) {
            case 1:
                return yr();
            case 2:
                return ys();
            default:
                throw new a.b();
        }
    }

    private final aa yr() {
        aa.a aVar = new aa.a();
        String str = this.e;
        if (str == null) {
            a.b.b.c.nV("requestUrl");
        }
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        a.b.b.c.h(builderBuildUpon, "Uri.parse(requestUrl).buildUpon()");
        for (Map.Entry<String, String> entry : this.d.entrySet()) {
            builderBuildUpon.appendQueryParameter(entry.getKey(), entry.getValue());
        }
        aa aaVarADB = aVar.ox(builderBuildUpon.build().toString()).aDz().aDB();
        a.b.b.c.h(aaVarADB, "requestBuilder.url(urlBu…toString()).get().build()");
        return aaVarADB;
    }

    private final aa ys() {
        String str = "{\"common\":" + this.c + '}';
        aa.a aVar = new aa.a();
        if (!TextUtils.isEmpty(str)) {
            aVar.b(ab.a(v.ot("application/octet-stream"), str)).bA("X-Md5-Secret", gpvm.stringFromJNI(str, str.length())).bA("X-Access-Key", m.f() + Constants.COLON_SEPARATOR + "201903046679381196927");
        }
        String str2 = this.e;
        if (str2 == null) {
            a.b.b.c.nV("requestUrl");
        }
        aa aaVarADB = aVar.ox(str2).aDB();
        a.b.b.c.h(aaVarADB, "builder.url(requestUrl).build()");
        return aaVarADB;
    }
}
