package com.d.a;

import android.content.Context;
import android.net.Uri;
import com.squareup.okhttp.Cache;
import com.squareup.okhttp.CacheControl;
import com.squareup.okhttp.OkHttpClient;
import com.squareup.okhttp.Request;
import com.squareup.okhttp.Response;
import com.squareup.okhttp.ResponseBody;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class t implements j {
    private boolean baB;
    private final OkHttpClient baC;

    private static OkHttpClient BB() {
        OkHttpClient okHttpClient = new OkHttpClient();
        okHttpClient.setConnectTimeout(15000L, TimeUnit.MILLISECONDS);
        okHttpClient.setReadTimeout(20000L, TimeUnit.MILLISECONDS);
        okHttpClient.setWriteTimeout(20000L, TimeUnit.MILLISECONDS);
        return okHttpClient;
    }

    public t(Context context) {
        this(ah.bh(context));
    }

    public t(File file) {
        this(file, ah.u(file));
    }

    public t(File file, long j) {
        this(BB());
        this.baB = false;
        this.baC.setCache(new Cache(file, j));
    }

    public t(OkHttpClient okHttpClient) {
        this.baB = true;
        this.baC = okHttpClient;
    }

    @Override // com.d.a.j
    public j.a a(Uri uri, int i) throws IOException {
        CacheControl cacheControlBuild;
        if (i == 0) {
            cacheControlBuild = null;
        } else if (q.gn(i)) {
            cacheControlBuild = CacheControl.FORCE_CACHE;
        } else {
            CacheControl.Builder builder = new CacheControl.Builder();
            if (!q.gl(i)) {
                builder.noCache();
            }
            if (!q.gm(i)) {
                builder.noStore();
            }
            cacheControlBuild = builder.build();
        }
        Request.Builder builderUrl = new Request.Builder().url(uri.toString());
        if (cacheControlBuild != null) {
            builderUrl.cacheControl(cacheControlBuild);
        }
        Response responseExecute = this.baC.newCall(builderUrl.build()).execute();
        int iCode = responseExecute.code();
        if (iCode >= 300) {
            responseExecute.body().close();
            throw new j.b(iCode + " " + responseExecute.message(), i, iCode);
        }
        boolean z = responseExecute.cacheResponse() != null;
        ResponseBody responseBodyBody = responseExecute.body();
        return new j.a(responseBodyBody.byteStream(), z, responseBodyBody.contentLength());
    }

    @Override // com.d.a.j
    public void shutdown() {
        Cache cache;
        if (this.baB || (cache = this.baC.getCache()) == null) {
            return;
        }
        try {
            cache.close();
        } catch (IOException unused) {
        }
    }
}
