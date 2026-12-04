package com.xiaomi.push.service;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.cq;
import com.xiaomi.push.ct;
import com.xiaomi.push.cu;
import com.xiaomi.push.ed;
import com.xiaomi.push.ee;
import com.xiaomi.push.fb;
import com.xiaomi.push.fm;
import com.xiaomi.push.go;
import com.xiaomi.push.gy;
import com.xiaomi.push.ha;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class aq extends ba.a implements cu.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f4884a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private XMPushService f891a;

    static class a implements cu.b {
        a() {
        }

        @Override // com.xiaomi.push.cu.b
        public String a(String str) throws IOException {
            Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
            builderBuildUpon.appendQueryParameter("sdkver", String.valueOf(38));
            builderBuildUpon.appendQueryParameter("osver", String.valueOf(Build.VERSION.SDK_INT));
            builderBuildUpon.appendQueryParameter(com.umeng.commonsdk.proguard.e.w, go.a(Build.MODEL + Constants.COLON_SEPARATOR + Build.VERSION.INCREMENTAL));
            builderBuildUpon.appendQueryParameter("mi", String.valueOf(com.xiaomi.push.t.a()));
            String string = builderBuildUpon.toString();
            com.xiaomi.channel.commonutils.logger.b.c("fetch bucket from : " + string);
            URL url = new URL(string);
            int port = url.getPort() == -1 ? 80 : url.getPort();
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                String strA = com.xiaomi.push.as.a(com.xiaomi.push.t.m588a(), url);
                ha.a(url.getHost() + Constants.COLON_SEPARATOR + port, (int) (System.currentTimeMillis() - jCurrentTimeMillis), null);
                return strA;
            } catch (IOException e) {
                ha.a(url.getHost() + Constants.COLON_SEPARATOR + port, -1, e);
                throw e;
            }
        }
    }

    static class b extends cu {
        protected b(Context context, ct ctVar, cu.b bVar, String str) {
            super(context, ctVar, bVar, str);
        }

        @Override // com.xiaomi.push.cu
        protected String a(ArrayList<String> arrayList, String str, String str2, boolean z) throws IOException {
            try {
                if (gy.m350a().m355a()) {
                    str2 = ba.m553a();
                }
                return super.a(arrayList, str, str2, z);
            } catch (IOException e) {
                ha.a(0, fb.GSLB_ERR.a(), 1, null, com.xiaomi.push.as.b(f4566a) ? 1 : 0);
                throw e;
            }
        }
    }

    aq(XMPushService xMPushService) {
        this.f891a = xMPushService;
    }

    public static void a(XMPushService xMPushService) {
        aq aqVar = new aq(xMPushService);
        ba.a().a(aqVar);
        synchronized (cu.class) {
            cu.a(aqVar);
            cu.a(xMPushService, null, new a(), com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT, "push", "2.2");
        }
    }

    @Override // com.xiaomi.push.cu.a
    public cu a(Context context, ct ctVar, cu.b bVar, String str) {
        return new b(context, ctVar, bVar, str);
    }

    @Override // com.xiaomi.push.service.ba.a
    public void a(ed.a aVar) {
    }

    @Override // com.xiaomi.push.service.ba.a
    public void a(ee.b bVar) {
        cq cqVarB;
        if (bVar.m224b() && bVar.m223a() && System.currentTimeMillis() - this.f4884a > 3600000) {
            com.xiaomi.channel.commonutils.logger.b.m17a("fetch bucket :" + bVar.m223a());
            this.f4884a = System.currentTimeMillis();
            cu cuVarA = cu.a();
            cuVarA.m180a();
            cuVarA.m183b();
            fm fmVarM527a = this.f891a.m527a();
            if (fmVarM527a == null || (cqVarB = cuVarA.b(fmVarM527a.m307a().c())) == null) {
                return;
            }
            ArrayList<String> arrayListM168a = cqVarB.m168a();
            boolean z = true;
            Iterator<String> it = arrayListM168a.iterator();
            while (it.hasNext()) {
                if (it.next().equals(fmVarM527a.mo308a())) {
                    z = false;
                    break;
                }
            }
            if (!z || arrayListM168a.isEmpty()) {
                return;
            }
            com.xiaomi.channel.commonutils.logger.b.m17a("bucket changed, force reconnect");
            this.f891a.a(0, (Exception) null);
            this.f891a.a(false);
        }
    }
}
