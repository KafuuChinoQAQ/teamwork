package com.tencent.open.b;

import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.tencent.open.d.h;
import com.tencent.open.d.i;
import com.tencent.smtt.sdk.TbsConfig;
import com.vivo.push.util.VivoPushException;
import java.io.IOException;
import java.io.Serializable;
import java.net.SocketTimeoutException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.TimeZone;
import java.util.concurrent.Executor;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.conn.ConnectTimeoutException;
import org.apache.http.entity.ByteArrayEntity;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class g {
    protected static g bkm;
    protected HandlerThread bko;
    protected Handler f;
    protected Random bkn = new Random();
    protected List<Serializable> d = Collections.synchronizedList(new ArrayList());
    protected List<Serializable> c = Collections.synchronizedList(new ArrayList());
    protected Executor bkp = h.Gc();
    protected Executor bkq = h.Gc();

    public static synchronized g FX() {
        if (bkm == null) {
            bkm = new g();
        }
        return bkm;
    }

    private g() {
        this.bko = null;
        if (this.bko == null) {
            this.bko = new HandlerThread("opensdk.report.handlerthread", 10);
            this.bko.start();
        }
        if (!this.bko.isAlive() || this.bko.getLooper() == null) {
            return;
        }
        this.f = new Handler(this.bko.getLooper()) { // from class: com.tencent.open.b.g.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                switch (message.what) {
                    case 1000:
                        g.this.b();
                        break;
                    case CommonCode.StatusCode.API_CLIENT_EXPIRED /* 1001 */:
                        g.this.e();
                        break;
                }
                super.handleMessage(message);
            }
        };
    }

    public void a(final Bundle bundle, String str, final boolean z) {
        if (bundle == null) {
            return;
        }
        com.tencent.open.a.f.a("openSDK_LOG.ReportManager", "-->reportVia, bundle: " + bundle.toString());
        if (a("report_via", str) || z) {
            this.bkp.execute(new Runnable() { // from class: com.tencent.open.b.g.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Bundle bundle2 = new Bundle();
                        bundle2.putString("uin", "1000");
                        bundle2.putString("imei", c.b(com.tencent.open.d.d.a()));
                        bundle2.putString("imsi", c.c(com.tencent.open.d.d.a()));
                        bundle2.putString("android_id", c.d(com.tencent.open.d.d.a()));
                        bundle2.putString("mac", c.a());
                        bundle2.putString("platform", "1");
                        bundle2.putString("os_ver", Build.VERSION.RELEASE);
                        bundle2.putString("position", i.c(com.tencent.open.d.d.a()));
                        bundle2.putString("network", a.a(com.tencent.open.d.d.a()));
                        bundle2.putString(com.umeng.commonsdk.proguard.e.M, c.b());
                        bundle2.putString(com.umeng.commonsdk.proguard.e.y, c.a(com.tencent.open.d.d.a()));
                        bundle2.putString("apn", a.b(com.tencent.open.d.d.a()));
                        bundle2.putString("model_name", Build.MODEL);
                        bundle2.putString(com.umeng.commonsdk.proguard.e.L, TimeZone.getDefault().getID());
                        bundle2.putString("sdk_ver", "3.3.0.lite");
                        bundle2.putString("qz_ver", i.d(com.tencent.open.d.d.a(), TbsConfig.APP_QZONE));
                        bundle2.putString("qq_ver", i.c(com.tencent.open.d.d.a(), TbsConfig.APP_QQ));
                        bundle2.putString("qua", i.e(com.tencent.open.d.d.a(), com.tencent.open.d.d.b()));
                        bundle2.putString("packagename", com.tencent.open.d.d.b());
                        bundle2.putString("app_ver", i.d(com.tencent.open.d.d.a(), com.tencent.open.d.d.b()));
                        if (bundle != null) {
                            bundle2.putAll(bundle);
                        }
                        g.this.d.add(new b(bundle2));
                        int size = g.this.d.size();
                        int iA = com.tencent.open.d.e.S(com.tencent.open.d.d.a(), null).a("Agent_ReportTimeInterval");
                        if (iA == 0) {
                            iA = VivoPushException.REASON_CODE_ACCESS;
                        }
                        if (!g.this.a("report_via", size) && !z) {
                            if (g.this.f.hasMessages(CommonCode.StatusCode.API_CLIENT_EXPIRED)) {
                                return;
                            }
                            Message messageObtain = Message.obtain();
                            messageObtain.what = CommonCode.StatusCode.API_CLIENT_EXPIRED;
                            g.this.f.sendMessageDelayed(messageObtain, iA);
                            return;
                        }
                        g.this.e();
                        g.this.f.removeMessages(CommonCode.StatusCode.API_CLIENT_EXPIRED);
                    } catch (Exception e) {
                        com.tencent.open.a.f.b("openSDK_LOG.ReportManager", "--> reporVia, exception in sub thread.", e);
                    }
                }
            });
        }
    }

    public void a(String str, long j, long j2, long j3, int i) {
        a(str, j, j2, j3, i, "", false);
    }

    public void a(final String str, final long j, final long j2, final long j3, final int i, final String str2, final boolean z) {
        com.tencent.open.a.f.a("openSDK_LOG.ReportManager", "-->reportCgi, command: " + str + " | startTime: " + j + " | reqSize:" + j2 + " | rspSize: " + j3 + " | responseCode: " + i + " | detail: " + str2);
        if (a("report_cgi", "" + i) || z) {
            this.bkq.execute(new Runnable() { // from class: com.tencent.open.b.g.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        long jElapsedRealtime = SystemClock.elapsedRealtime() - j;
                        Bundle bundle = new Bundle();
                        String strA = a.a(com.tencent.open.d.d.a());
                        bundle.putString("apn", strA);
                        bundle.putString("appid", "1000067");
                        bundle.putString("commandid", str);
                        bundle.putString("detail", str2);
                        StringBuilder sb = new StringBuilder();
                        sb.append("network=");
                        sb.append(strA);
                        sb.append('&');
                        sb.append("sdcard=");
                        sb.append(Environment.getExternalStorageState().equals("mounted") ? 1 : 0);
                        sb.append('&');
                        sb.append("wifi=");
                        sb.append(a.e(com.tencent.open.d.d.a()));
                        bundle.putString("deviceInfo", sb.toString());
                        int iA = 100 / g.this.a(i);
                        if (iA <= 0) {
                            iA = 1;
                        } else if (iA > 100) {
                            iA = 100;
                        }
                        bundle.putString("frequency", iA + "");
                        bundle.putString("reqSize", j2 + "");
                        bundle.putString("resultCode", i + "");
                        bundle.putString("rspSize", j3 + "");
                        bundle.putString("timeCost", jElapsedRealtime + "");
                        bundle.putString("uin", "1000");
                        g.this.c.add(new b(bundle));
                        int size = g.this.c.size();
                        int iA2 = com.tencent.open.d.e.S(com.tencent.open.d.d.a(), null).a("Agent_ReportTimeInterval");
                        if (iA2 == 0) {
                            iA2 = VivoPushException.REASON_CODE_ACCESS;
                        }
                        if (g.this.a("report_cgi", size) || z) {
                            g.this.b();
                            g.this.f.removeMessages(1000);
                        } else if (!g.this.f.hasMessages(1000)) {
                            Message messageObtain = Message.obtain();
                            messageObtain.what = 1000;
                            g.this.f.sendMessageDelayed(messageObtain, iA2);
                        }
                    } catch (Exception e) {
                        com.tencent.open.a.f.b("openSDK_LOG.ReportManager", "--> reportCGI, exception in sub thread.", e);
                    }
                }
            });
        }
    }

    protected void b() {
        this.bkq.execute(new Runnable() { // from class: com.tencent.open.b.g.4
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Bundle bundleFY = g.this.FY();
                    if (bundleFY == null) {
                        return;
                    }
                    int iA = com.tencent.open.d.e.S(com.tencent.open.d.d.a(), null).a("Common_HttpRetryCount");
                    if (iA == 0) {
                        iA = 3;
                    }
                    com.tencent.open.a.f.b("openSDK_LOG.ReportManager", "-->doReportCgi, retryCount: " + iA);
                    boolean z = false;
                    int i = 0;
                    do {
                        i++;
                        try {
                            try {
                                HttpClient httpClientK = com.tencent.open.d.a.k(com.tencent.open.d.d.a(), null, "http://wspeed.qq.com/w.cgi");
                                HttpPost httpPost = new HttpPost("http://wspeed.qq.com/w.cgi");
                                httpPost.addHeader("Accept-Encoding", "gzip");
                                httpPost.setHeader("Content-Type", "application/x-www-form-urlencoded");
                                httpPost.setEntity(new ByteArrayEntity(i.i(com.tencent.open.d.a.z(bundleFY))));
                                int statusCode = httpClientK.execute(httpPost).getStatusLine().getStatusCode();
                                com.tencent.open.a.f.b("openSDK_LOG.ReportManager", "-->doReportCgi, statusCode: " + statusCode);
                                if (statusCode != 200) {
                                    break;
                                }
                                f.FW().b("report_cgi");
                                z = true;
                                break;
                            } catch (Exception e) {
                                com.tencent.open.a.f.b("openSDK_LOG.ReportManager", "-->doReportCgi, doupload exception", e);
                            }
                        } catch (SocketTimeoutException e2) {
                            com.tencent.open.a.f.b("openSDK_LOG.ReportManager", "-->doReportCgi, doupload exception", e2);
                        } catch (ConnectTimeoutException e3) {
                            com.tencent.open.a.f.b("openSDK_LOG.ReportManager", "-->doReportCgi, doupload exception", e3);
                        }
                    } while (i < iA);
                    if (!z) {
                        f.FW().e("report_cgi", g.this.c);
                    }
                    g.this.c.clear();
                } catch (Exception e4) {
                    com.tencent.open.a.f.b("openSDK_LOG.ReportManager", "-->doReportCgi, doupload exception out.", e4);
                }
            }
        });
    }

    protected boolean a(String str, String str2) {
        int iA;
        com.tencent.open.a.f.b("openSDK_LOG.ReportManager", "-->availableFrequency, report: " + str + " | ext: " + str2);
        boolean z = false;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (str.equals("report_cgi")) {
            try {
                iA = a(Integer.parseInt(str2));
                if (this.bkn.nextInt(100) < iA) {
                    z = true;
                }
            } catch (Exception unused) {
                return false;
            }
        } else if (str.equals("report_via")) {
            iA = e.a(str2);
            if (this.bkn.nextInt(100) < iA) {
                z = true;
            }
        } else {
            iA = 100;
        }
        com.tencent.open.a.f.b("openSDK_LOG.ReportManager", "-->availableFrequency, result: " + z + " | frequency: " + iA);
        return z;
    }

    protected boolean a(String str, int i) {
        int iA;
        if (str.equals("report_cgi")) {
            iA = com.tencent.open.d.e.S(com.tencent.open.d.d.a(), null).a("Common_CGIReportMaxcount");
            if (iA == 0) {
                iA = 5;
            }
        } else if (str.equals("report_via")) {
            iA = com.tencent.open.d.e.S(com.tencent.open.d.d.a(), null).a("Agent_ReportBatchCount");
            if (iA == 0) {
                iA = 5;
            }
        } else {
            iA = 0;
        }
        com.tencent.open.a.f.b("openSDK_LOG.ReportManager", "-->availableCount, report: " + str + " | dataSize: " + i + " | maxcount: " + iA);
        return i >= iA;
    }

    protected int a(int i) {
        if (i == 0) {
            int iA = com.tencent.open.d.e.S(com.tencent.open.d.d.a(), null).a("Common_CGIReportFrequencySuccess");
            if (iA == 0) {
                return 10;
            }
            return iA;
        }
        int iA2 = com.tencent.open.d.e.S(com.tencent.open.d.d.a(), null).a("Common_CGIReportFrequencyFailed");
        if (iA2 == 0) {
            return 100;
        }
        return iA2;
    }

    protected Bundle FY() {
        if (this.c.size() == 0) {
            return null;
        }
        b bVar = (b) this.c.get(0);
        if (bVar == null) {
            com.tencent.open.a.f.b("openSDK_LOG.ReportManager", "-->prepareCgiData, the 0th cgireportitem is null.");
            return null;
        }
        String str = bVar.f3546a.get("appid");
        List<Serializable> listA = f.FW().a("report_cgi");
        if (listA != null) {
            this.c.addAll(listA);
        }
        com.tencent.open.a.f.b("openSDK_LOG.ReportManager", "-->prepareCgiData, mCgiList size: " + this.c.size());
        if (this.c.size() == 0) {
            return null;
        }
        Bundle bundle = new Bundle();
        try {
            bundle.putString("appid", str);
            bundle.putString("releaseversion", "OpenSdk_3.3.0.lite");
            bundle.putString("device", Build.DEVICE);
            bundle.putString("qua", "V1_AND_OpenSDK_3.3.0.lite_1077_RDM_B");
            bundle.putString(com.ximalaya.ting.android.hybridview.e.a.KEY, "apn,frequency,commandid,resultcode,tmcost,reqsize,rspsize,detail,touin,deviceinfo");
            for (int i = 0; i < this.c.size(); i++) {
                b bVar2 = (b) this.c.get(i);
                bundle.putString(i + "_1", bVar2.f3546a.get("apn"));
                bundle.putString(i + "_2", bVar2.f3546a.get("frequency"));
                bundle.putString(i + "_3", bVar2.f3546a.get("commandid"));
                bundle.putString(i + "_4", bVar2.f3546a.get("resultCode"));
                bundle.putString(i + "_5", bVar2.f3546a.get("timeCost"));
                bundle.putString(i + "_6", bVar2.f3546a.get("reqSize"));
                bundle.putString(i + "_7", bVar2.f3546a.get("rspSize"));
                bundle.putString(i + "_8", bVar2.f3546a.get("detail"));
                bundle.putString(i + "_9", bVar2.f3546a.get("uin"));
                bundle.putString(i + "_10", c.e(com.tencent.open.d.d.a()) + "&" + bVar2.f3546a.get("deviceInfo"));
            }
            com.tencent.open.a.f.a("openSDK_LOG.ReportManager", "-->prepareCgiData, end. params: " + bundle.toString());
            return bundle;
        } catch (Exception e) {
            com.tencent.open.a.f.b("openSDK_LOG.ReportManager", "-->prepareCgiData, exception.", e);
            return null;
        }
    }

    protected Bundle FZ() {
        List<Serializable> listA = f.FW().a("report_via");
        if (listA != null) {
            this.d.addAll(listA);
        }
        com.tencent.open.a.f.b("openSDK_LOG.ReportManager", "-->prepareViaData, mViaList size: " + this.d.size());
        if (this.d.size() == 0) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        for (Serializable serializable : this.d) {
            JSONObject jSONObject = new JSONObject();
            b bVar = (b) serializable;
            for (String str : bVar.f3546a.keySet()) {
                try {
                    String str2 = bVar.f3546a.get(str);
                    if (str2 == null) {
                        str2 = "";
                    }
                    jSONObject.put(str, str2);
                } catch (JSONException e) {
                    com.tencent.open.a.f.b("openSDK_LOG.ReportManager", "-->prepareViaData, put bundle to json array exception", e);
                }
            }
            jSONArray.put(jSONObject);
        }
        com.tencent.open.a.f.a("openSDK_LOG.ReportManager", "-->prepareViaData, JSONArray array: " + jSONArray.toString());
        Bundle bundle = new Bundle();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("data", jSONArray);
            bundle.putString("data", jSONObject2.toString());
            return bundle;
        } catch (JSONException e2) {
            com.tencent.open.a.f.b("openSDK_LOG.ReportManager", "-->prepareViaData, put bundle to json array exception", e2);
            return null;
        }
    }

    protected void e() {
        this.bkp.execute(new Runnable() { // from class: com.tencent.open.b.g.5
            @Override // java.lang.Runnable
            public void run() {
                int i;
                long j;
                long j2;
                long j3;
                int i2;
                try {
                    Bundle bundleFZ = g.this.FZ();
                    if (bundleFZ == null) {
                        return;
                    }
                    com.tencent.open.a.f.a("openSDK_LOG.ReportManager", "-->doReportVia, params: " + bundleFZ.toString());
                    int iA = e.a();
                    int i3 = 0;
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    boolean z = false;
                    int iA2 = 0;
                    long j4 = 0;
                    long j5 = 0;
                    do {
                        i3++;
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            i.a aVarB = com.tencent.open.d.a.b(com.tencent.open.d.d.a(), "http://appsupport.qq.com/cgi-bin/appstage/mstats_batch_report", "POST", bundleFZ);
                                            try {
                                                i2 = i.aL(aVarB.f3574a).getInt("ret");
                                            } catch (JSONException unused) {
                                                i2 = -4;
                                            }
                                            if (i2 == 0 || !TextUtils.isEmpty(aVarB.f3574a)) {
                                                i3 = iA;
                                                z = true;
                                            }
                                            j4 = aVarB.f3575b;
                                            j5 = aVarB.c;
                                            i3 = i3;
                                        } catch (IOException e) {
                                            iA2 = com.tencent.open.d.a.a(e);
                                            j4 = 0;
                                            j5 = 0;
                                        }
                                    } catch (com.tencent.open.d.a.b unused2) {
                                        g.this.d.clear();
                                        com.tencent.open.a.f.b("openSDK_LOG.ReportManager", "doReportVia, NetworkUnavailableException.");
                                        return;
                                    }
                                } catch (com.tencent.open.d.a.C0165a e2) {
                                    try {
                                        iA2 = Integer.parseInt(e2.getMessage().replace("http status code error:", ""));
                                    } catch (Exception unused3) {
                                    }
                                    i = iA2;
                                    j = jElapsedRealtime;
                                    j2 = j4;
                                    j3 = j5;
                                } catch (SocketTimeoutException unused4) {
                                    jElapsedRealtime = SystemClock.elapsedRealtime();
                                    iA2 = -8;
                                    j4 = 0;
                                    j5 = 0;
                                }
                            } catch (ConnectTimeoutException unused5) {
                                jElapsedRealtime = SystemClock.elapsedRealtime();
                                iA2 = -7;
                                j4 = 0;
                                j5 = 0;
                            } catch (Exception unused6) {
                                i3 = iA;
                                iA2 = -6;
                                j4 = 0;
                                j5 = 0;
                            }
                        } catch (JSONException unused7) {
                            iA2 = -4;
                            j4 = 0;
                            j5 = 0;
                        }
                    } while (i3 < iA);
                    i = iA2;
                    j = jElapsedRealtime;
                    j2 = j4;
                    j3 = j5;
                    g.this.a("mapp_apptrace_sdk", j, j2, j3, i, null, false);
                    if (z) {
                        f.FW().b("report_via");
                    } else {
                        f.FW().e("report_via", g.this.d);
                    }
                    g.this.d.clear();
                    com.tencent.open.a.f.b("openSDK_LOG.ReportManager", "-->doReportVia, uploadSuccess: " + z);
                } catch (Exception e3) {
                    com.tencent.open.a.f.b("openSDK_LOG.ReportManager", "-->doReportVia, exception in serial executor.", e3);
                }
            }
        });
    }

    public void a(final String str, final String str2, final Bundle bundle, final boolean z) {
        h.a(new Runnable() { // from class: com.tencent.open.b.g.6
            @Override // java.lang.Runnable
            public void run() {
                HttpUriRequest httpGet;
                try {
                    if (bundle == null) {
                        com.tencent.open.a.f.e("openSDK_LOG.ReportManager", "-->httpRequest, params is null!");
                        return;
                    }
                    int iA = e.a();
                    if (iA == 0) {
                        iA = 3;
                    }
                    com.tencent.open.a.f.b("openSDK_LOG.ReportManager", "-->httpRequest, retryCount: " + iA);
                    HttpClient httpClientK = com.tencent.open.d.a.k(com.tencent.open.d.d.a(), null, str);
                    String strZ = com.tencent.open.d.a.z(bundle);
                    if (z) {
                        strZ = URLEncoder.encode(strZ);
                    }
                    if (str2.toUpperCase().equals("GET")) {
                        StringBuffer stringBuffer = new StringBuffer(str);
                        stringBuffer.append(strZ);
                        httpGet = new HttpGet(stringBuffer.toString());
                    } else if (str2.toUpperCase().equals("POST")) {
                        HttpPost httpPost = new HttpPost(str);
                        httpPost.setEntity(new ByteArrayEntity(i.i(strZ)));
                        httpGet = httpPost;
                    } else {
                        com.tencent.open.a.f.e("openSDK_LOG.ReportManager", "-->httpRequest unkonw request method return.");
                        return;
                    }
                    httpGet.addHeader("Accept-Encoding", "gzip");
                    httpGet.addHeader("Content-Type", "application/x-www-form-urlencoded");
                    int i = 0;
                    boolean z2 = false;
                    do {
                        i++;
                        try {
                            int statusCode = httpClientK.execute(httpGet).getStatusLine().getStatusCode();
                            com.tencent.open.a.f.b("openSDK_LOG.ReportManager", "-->httpRequest, statusCode: " + statusCode);
                            if (statusCode != 200) {
                                com.tencent.open.a.f.b("openSDK_LOG.ReportManager", "-->ReportCenter httpRequest : HttpStatuscode != 200");
                                break;
                            }
                            try {
                                com.tencent.open.a.f.b("openSDK_LOG.ReportManager", "-->ReportCenter httpRequest Thread success");
                                z2 = true;
                                break;
                            } catch (SocketTimeoutException unused) {
                                z2 = true;
                                com.tencent.open.a.f.b("openSDK_LOG.ReportManager", "-->ReportCenter httpRequest SocketTimeoutException");
                            } catch (ConnectTimeoutException unused2) {
                                z2 = true;
                                com.tencent.open.a.f.b("openSDK_LOG.ReportManager", "-->ReportCenter httpRequest ConnectTimeoutException");
                            } catch (Exception unused3) {
                                z2 = true;
                                com.tencent.open.a.f.b("openSDK_LOG.ReportManager", "-->ReportCenter httpRequest Exception");
                            }
                        } catch (SocketTimeoutException unused4) {
                        } catch (ConnectTimeoutException unused5) {
                        } catch (Exception unused6) {
                        }
                    } while (i < iA);
                    if (z2) {
                        com.tencent.open.a.f.b("openSDK_LOG.ReportManager", "-->ReportCenter httpRequest Thread request success");
                    } else {
                        com.tencent.open.a.f.b("openSDK_LOG.ReportManager", "-->ReportCenter httpRequest Thread request failed");
                    }
                } catch (Exception unused7) {
                    com.tencent.open.a.f.b("openSDK_LOG.ReportManager", "-->httpRequest, exception in serial executor.");
                }
            }
        });
    }
}
