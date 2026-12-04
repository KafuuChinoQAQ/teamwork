package com.ximalaya.ting.android.xmpushservice;

import android.content.Context;
import android.content.IntentFilter;
import android.os.AsyncTask;
import android.text.TextUtils;
import com.huawei.hms.support.api.push.PushEventReceiver;
import com.sina.weibo.sdk.auth.Oauth2AccessToken;
import com.xiaomi.assemble.control.COSPushManager;
import com.xiaomi.assemble.control.FTOSPushMessageReceiver;
import com.xiaomi.assemble.control.HmsPushReceiver;
import com.xiaomi.mipush.sdk.MiPushClient;
import com.xiaomi.mipush.sdk.PushConfiguration;
import com.ximalaya.ting.android.encryptservice.EncryptUtil;
import com.ximalaya.ting.android.xmpushservice.model.PushStat;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import okhttp3.aa;
import okhttp3.ac;
import okhttp3.ad;
import okhttp3.q;
import okhttp3.x;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class g {
    private static volatile boolean bTP = false;
    private static g cZo;
    private x aXl;
    private b cZp;
    private c cZq;
    private volatile f cZr;
    private d cZs;
    private volatile String cZt;
    private volatile String cZu;
    private volatile String cZv;

    private g() {
    }

    public static g asf() {
        if (cZo == null) {
            synchronized (g.class) {
                if (cZo == null) {
                    cZo = new g();
                }
            }
        }
        return cZo;
    }

    public boolean asg() {
        return bTP;
    }

    public void dX(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.huawei.android.push.intent.REGISTRATION");
        intentFilter.addAction("com.huawei.android.push.intent.RECEIVE");
        intentFilter.addAction("com.huawei.android.push.intent.CLICK");
        intentFilter.addAction("com.huawei.intent.action.PUSH_STATE");
        context.registerReceiver(new HmsPushReceiver(), intentFilter);
        IntentFilter intentFilter2 = new IntentFilter();
        intentFilter2.addAction("com.huawei.intent.action.PUSH");
        context.registerReceiver(new PushEventReceiver(), intentFilter2);
        IntentFilter intentFilter3 = new IntentFilter();
        intentFilter3.addAction("com.vivo.pushclient.action.RECEIVE");
        context.registerReceiver(new FTOSPushMessageReceiver(), intentFilter3);
    }

    public void a(f fVar, d dVar) {
        this.cZr = fVar;
        this.cZs = dVar;
    }

    /* JADX WARN: Type inference failed for: r3v9, types: [com.ximalaya.ting.android.xmpushservice.g$1] */
    public void a(final Context context, x xVar) {
        if (this.cZr == null) {
            return;
        }
        this.aXl = xVar;
        COSPushManager.mAppKey = this.cZr.cZl;
        COSPushManager.mAppSecret = this.cZr.cZm;
        if (android.support.v4.content.a.o(context, "android.permission.READ_PHONE_STATE") == 0 && !bTP) {
            bTP = true;
            PushStat.init(context);
            new AsyncTask<Void, Void, Void>() { // from class: com.ximalaya.ting.android.xmpushservice.g.1
                /* JADX INFO: Access modifiers changed from: protected */
                @Override // android.os.AsyncTask
                /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
                public Void doInBackground(Void... voidArr) {
                    if (g.this.cZr == null) {
                        return null;
                    }
                    MiPushClient.registerPush(context.getApplicationContext(), String.valueOf(g.this.cZr.cZj), g.this.cZr.cZk, new PushConfiguration.PushConfigurationBuilder().openHmsPush(true).openCOSPush(true).openFTOSPush(true).build());
                    return null;
                }
            }.execute(new Void[0]);
        }
    }

    public void fB(final Context context) {
        AsyncTask.execute(new Runnable() { // from class: com.ximalaya.ting.android.xmpushservice.g.2
            @Override // java.lang.Runnable
            public void run() {
                g.this.f(context, "", "", "");
            }
        });
    }

    b ash() {
        return this.cZp;
    }

    public void a(c cVar) {
        this.cZq = cVar;
    }

    c asi() {
        return this.cZq;
    }

    f asj() {
        return this.cZr;
    }

    void f(Context context, String str, String str2, String str3) {
        this.cZt = str;
        this.cZu = str2;
        this.cZv = str3;
        x xVarAsk = ask();
        android.support.v4.f.a aVar = new android.support.v4.f.a();
        aVar.put("regId", str);
        if (this.cZr.deviceToken != null) {
            aVar.put("deviceId", this.cZr.deviceToken);
        }
        if (this.cZr.version != null) {
            aVar.put(com.ximalaya.ting.android.hybridview.e.a.cHK, this.cZr.version);
        }
        if (this.cZr.packageName != null) {
            aVar.put("bundleId", this.cZr.packageName);
        }
        if (this.cZr.channel != null) {
            aVar.put("channel", this.cZr.channel);
        }
        if (this.cZr.manufacturer != null) {
            aVar.put("manufacturer", this.cZr.manufacturer);
        }
        aVar.put("isOpenPush", String.valueOf(!TextUtils.isEmpty(str) && this.cZr.cZi));
        aVar.put(com.ximalaya.ting.android.host.xdcs.a.b.CAR_LINK_DEVICE_TYPE, "2");
        aVar.put("pushProvider", "xiaomi");
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            aVar.put("refPushProvider", str2);
            aVar.put("refToken", str3);
        }
        if (this.cZr.uid > 0) {
            aVar.put(Oauth2AccessToken.KEY_UID, String.valueOf(this.cZr.uid));
        }
        aVar.put(com.ximalaya.ting.android.hybridview.e.a.a.cIe, EncryptUtil.bH(context).j(context, aVar));
        q.a aVar2 = new q.a();
        Iterator it = aVar.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (entry.getValue() != null) {
                aVar2.bs((String) entry.getKey(), (String) entry.getValue());
            }
        }
        q qVarACq = aVar2.aCq();
        String strNb = com.ximalaya.ting.android.xmpushservice.a.b.nb(this.cZr.cZn);
        aa.a aVar3 = new aa.a();
        d dVar = this.cZs;
        if (dVar != null) {
            dVar.a(aVar3, strNb);
        }
        xVarAsk.g(aVar3.ox(strNb).b(qVarACq).aDB()).a(new okhttp3.f() { // from class: com.ximalaya.ting.android.xmpushservice.g.3
            @Override // okhttp3.f
            public void a(okhttp3.e eVar, IOException iOException) {
                com.ximalaya.ting.android.xmutil.d.i("XmPushManager", "bindApp failure: " + iOException);
            }

            @Override // okhttp3.f
            public void a(okhttp3.e eVar, ac acVar) throws IOException {
                ad adVarADE = acVar.aDE();
                com.ximalaya.ting.android.xmutil.d.i("XmPushManager", "bindApp response: " + (adVarADE == null ? "response is null" : adVarADE.string()));
            }
        });
    }

    public JSONObject pushReceive(Map<String, String> map) {
        if (this.cZr == null) {
            return null;
        }
        String strP = com.ximalaya.ting.android.xmpushservice.a.b.p(com.ximalaya.ting.android.xmpushservice.a.b.nc(this.cZr.cZn), map);
        aa.a aVarOx = new aa.a().ox(strP);
        d dVar = this.cZs;
        if (dVar != null) {
            aVarOx = dVar.a(aVarOx, strP);
        }
        try {
            return new JSONObject(ask().g(aVarOx.aDB()).aCb().aDE().string());
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public JSONObject pushClick(Map<String, String> map) {
        if (this.cZr == null) {
            return null;
        }
        String strP = com.ximalaya.ting.android.xmpushservice.a.b.p(com.ximalaya.ting.android.xmpushservice.a.b.nd(this.cZr.cZn), map);
        aa.a aVarOx = new aa.a().ox(strP);
        d dVar = this.cZs;
        if (dVar != null) {
            aVarOx = dVar.a(aVarOx, strP);
        }
        try {
            return new JSONObject(ask().g(aVarOx.aDB()).aCb().aDE().string());
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void m(Context context, long j) {
        if (this.cZr == null) {
            return;
        }
        this.cZr.uid = j;
        if (TextUtils.isEmpty(this.cZt)) {
            return;
        }
        f(context, this.cZt, this.cZu, this.cZv);
    }

    private x ask() {
        if (this.aXl == null) {
            this.aXl = new x();
        }
        return this.aXl;
    }

    public String genSignature(Context context, Map<String, String> map) {
        d dVar = this.cZs;
        return dVar == null ? "" : com.ximalaya.ting.android.xmpushservice.a.a.a(context, dVar.TV(), map);
    }
}
