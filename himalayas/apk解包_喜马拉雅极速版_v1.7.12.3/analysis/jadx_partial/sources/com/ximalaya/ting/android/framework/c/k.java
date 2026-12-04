package com.ximalaya.ting.android.framework.c;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.d.a.q;
import com.xiaomi.mipush.sdk.Constants;
import com.ximalaya.ting.android.framework.BaseApplication;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import okhttp3.aa;
import okhttp3.ac;
import okhttp3.ad;
import okhttp3.x;

/* JADX INFO: loaded from: classes2.dex */
public final class k implements com.d.a.j {
    private static String mUserAgent = "";
    private static String mVersionName = "";
    private okhttp3.c baA;
    private okhttp3.e.a baz;
    private Context mContext;

    public k(Context context, x xVar) {
        this.baz = xVar;
        this.baA = xVar.aCZ();
        if (context != null) {
            this.mContext = context.getApplicationContext();
        } else {
            this.mContext = BaseApplication.mAppInstance;
        }
    }

    public void a(x xVar) {
        this.baz = xVar;
        this.baA = xVar.aCZ();
    }

    @Override // com.d.a.j
    public com.d.a.j.a a(Uri uri, int i) throws IOException {
        okhttp3.d dVarABZ;
        ac acVarACb;
        if (i == 0) {
            dVarABZ = null;
        } else if (q.gn(i)) {
            dVarABZ = okhttp3.d.dHr;
        } else {
            okhttp3.d.a aVar = new okhttp3.d.a();
            if (!q.gl(i)) {
                aVar.aBW();
            }
            if (!q.gm(i)) {
                aVar.aBX();
            }
            dVarABZ = aVar.aBZ();
        }
        String strAK = com.ximalaya.ting.android.opensdk.util.e.aK(BaseApplication.getMyApplicationContext(), uri.toString());
        aa.a aVarBA = new aa.a().ox(strAK).bA("User-Agent", getUserAgent());
        if (dVarABZ != null) {
            aVarBA.a(dVarABZ);
        }
        com.ximalaya.ting.android.routeservice.service.b.a aVarAkW = com.ximalaya.ting.android.opensdk.httputil.util.freeflow.a.akW();
        if (strAK != null && strAK.startsWith("https") && aVarAkW != null && aVarAkW.Xe()) {
            acVarACb = com.ximalaya.ting.android.opensdk.httputil.b.akQ().Xq().g(aVarBA.aDB()).aCb();
        } else {
            acVarACb = this.baz.g(aVarBA.aDB()).aCb();
        }
        int iADD = acVarACb.aDD();
        if (iADD >= 300) {
            if (acVarACb.aDE() != null) {
                acVarACb.aDE().close();
            }
            throw new com.d.a.j.b(iADD + " " + acVarACb.message(), i, iADD);
        }
        boolean z = acVarACb.aDH() != null;
        ad adVarADE = acVarACb.aDE();
        if (h.fh(strAK)) {
            b.e eVarJz = adVarADE.Jz();
            byte[] bArrAFQ = eVarJz.aFQ();
            Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrAFQ, 0, bArrAFQ.length);
            try {
                eVarJz.close();
            } catch (Exception unused) {
            }
            return new com.d.a.j.a(bitmapDecodeByteArray, z);
        }
        return new com.d.a.j.a(adVarADE.byteStream(), z, adVarADE.contentLength());
    }

    @Override // com.d.a.j
    public void shutdown() {
        okhttp3.c cVar = this.baA;
        if (cVar != null) {
            try {
                cVar.close();
            } catch (IOException unused) {
            }
        }
    }

    public String getVersionName() throws Exception {
        String[] strArrSplit;
        if (this.mContext == null) {
            return "";
        }
        if (TextUtils.isEmpty(mVersionName)) {
            try {
                mVersionName = this.mContext.getPackageManager().getPackageInfo(this.mContext.getPackageName(), 0).versionName;
                if (!TextUtils.isEmpty(mVersionName) && (strArrSplit = mVersionName.split("\\.")) != null && strArrSplit.length > 3) {
                    StringBuilder sb = null;
                    for (int i = 0; i < 3; i++) {
                        if (sb == null) {
                            sb = new StringBuilder();
                            sb.append(strArrSplit[i]);
                        } else {
                            sb.append(".");
                            sb.append(strArrSplit[i]);
                        }
                    }
                    if (sb != null) {
                        mVersionName = sb.toString();
                    }
                }
            } catch (Exception unused) {
                mVersionName = "";
            }
        }
        return mVersionName;
    }

    public String getUserAgent() {
        if (this.mContext == null) {
            return "";
        }
        if (TextUtils.isEmpty(mUserAgent)) {
            StringBuilder sb = new StringBuilder();
            sb.append("ting_");
            try {
                sb.append(getVersionName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            sb.append("(");
            try {
                sb.append(URLEncoder.encode(Build.MODEL, "utf-8"));
            } catch (UnsupportedEncodingException unused) {
            }
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append("Android");
            sb.append(Build.VERSION.SDK_INT);
            sb.append(")");
            mUserAgent = sb.toString();
        }
        return mUserAgent;
    }
}
