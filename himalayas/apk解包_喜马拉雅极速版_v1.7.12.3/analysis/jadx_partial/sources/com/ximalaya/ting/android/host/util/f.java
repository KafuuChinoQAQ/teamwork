package com.ximalaya.ting.android.host.util;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import com.ximalaya.ting.android.detect.PhoneGrade;
import com.ximalaya.ting.android.framework.BaseApplication;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;

/* JADX INFO: loaded from: classes2.dex */
public class f {

    public interface a {
        void Zo();
    }

    public static void a(final Activity activity, final Context context, final File file, final a aVar) {
        new com.ximalaya.ting.android.opensdk.util.j<Void, Void, Void>() { // from class: com.ximalaya.ting.android.host.util.f.1
            /* JADX INFO: Access modifiers changed from: protected */
            /* JADX WARN: Code duplicated, block: B:29:0x02b4 A[PHI: r0
              0x02b4: PHI (r0v10 com.ximalaya.ting.android.host.util.f$a) = (r0v9 com.ximalaya.ting.android.host.util.f$a), (r0v13 com.ximalaya.ting.android.host.util.f$a) binds: [B:28:0x02b2, B:13:0x0297] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Code duplicated, block: B:39:0x02c7  */
            /* JADX WARN: Code duplicated, block: B:46:0x02bb A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:52:? A[SYNTHETIC] */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public Void doInBackground(Void... voidArr) throws Throwable {
                BufferedOutputStream bufferedOutputStream;
                Throwable th;
                a aVar2;
                a aVar3;
                try {
                    bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file, true));
                    try {
                        try {
                            f.a(bufferedOutputStream, "\r\n\r\n追加一些device信息 --- " + com.ximalaya.ting.android.host.util.a.b.f(System.currentTimeMillis(), "MM月dd日 HH:mm") + "  \r\n");
                            String strL = f.L(activity);
                            if (!TextUtils.isEmpty(strL)) {
                                f.a(bufferedOutputStream, "<<<debug info>>>\r\n\r\n");
                                f.a(bufferedOutputStream, strL);
                                f.a(bufferedOutputStream, "\r\n\r\n");
                                bufferedOutputStream.flush();
                            }
                            f.a(bufferedOutputStream, "<<<network info>>>\r\n\r\n");
                            f.a(bufferedOutputStream, "getDnsStr: " + com.ximalaya.ting.android.host.util.c.c.afW() + "\r\n");
                            f.a(bufferedOutputStream, "getNetTypeDetail: " + com.ximalaya.ting.android.host.util.c.c.eH(context) + "\r\n");
                            f.a(bufferedOutputStream, "getNetType: " + com.ximalaya.ting.android.host.util.c.c.ez(context) + "\r\n");
                            f.a(bufferedOutputStream, "getNetworkClass: " + com.ximalaya.ting.android.host.util.c.c.eE(context) + "\r\n");
                            f.a(bufferedOutputStream, "getNetWorkDetailStr: " + com.ximalaya.ting.android.host.util.c.c.ey(context) + "\r\n");
                            f.a(bufferedOutputStream, "getOperatorName: " + com.ximalaya.ting.android.host.util.c.c.eG(context) + "\r\n");
                            f.a(bufferedOutputStream, "getOperator: " + com.ximalaya.ting.android.host.util.c.c.eF(context) + "\r\n");
                            f.a(bufferedOutputStream, "getPhoneIP: " + com.ximalaya.ting.android.host.util.c.c.eC(context) + "\r\n");
                            f.a(bufferedOutputStream, "getNetTypeDetail: " + com.ximalaya.ting.android.host.util.c.c.eH(context) + "\r\n");
                            f.a(bufferedOutputStream, "getNetworkType: " + com.ximalaya.ting.android.host.util.c.c.eA(context) + "\r\n");
                            f.a(bufferedOutputStream, "\r\n\r\n");
                            bufferedOutputStream.flush();
                            f.a(bufferedOutputStream, "<<<device in public network info>>>\r\n\r\n");
                            f.a(bufferedOutputStream, f.Zn());
                            f.a(bufferedOutputStream, "\r\n\r\n");
                            f.a(bufferedOutputStream, "<<<common cdn info>>>\r\n\r\n");
                            f.a(bufferedOutputStream, "audio.xmcdn.com: " + com.sina.util.dnscache.g.co("audio.xmcdn.com") + "\r\n");
                            f.a(bufferedOutputStream, "audio2.xmcdn.com: " + com.sina.util.dnscache.g.co("audio2.xmcdn.com") + "\r\n");
                            f.a(bufferedOutputStream, "audio.pay.xmcdn.com: " + com.sina.util.dnscache.g.co("audio.pay.xmcdn.com") + "\r\n");
                            f.a(bufferedOutputStream, "aod.tx.xmcdn.com: " + com.sina.util.dnscache.g.co("aod.tx.xmcdn.com") + "\r\n");
                            f.a(bufferedOutputStream, "imagev2.xmcdn.com: " + com.sina.util.dnscache.g.co("imagev2.xmcdn.com") + "\r\n");
                            f.a(bufferedOutputStream, "fdfs.xmcdn.com: " + com.sina.util.dnscache.g.co("fdfs.xmcdn.com") + "\r\n");
                            f.a(bufferedOutputStream, "\r\n\r\n");
                            f.a(bufferedOutputStream, "<<<user-agent info>>>\r\n\r\n");
                            f.a(bufferedOutputStream, "user_agent: " + f.getUserAgent() + "\r\n");
                            f.a(bufferedOutputStream, "\r\n\r\n");
                            bufferedOutputStream.flush();
                            try {
                                bufferedOutputStream.close();
                            } catch (IOException e) {
                                e.printStackTrace();
                            }
                            aVar3 = aVar;
                            if (aVar3 != null) {
                                aVar3.Zo();
                            }
                        } catch (Exception e2) {
                            e = e2;
                            e.printStackTrace();
                            if (bufferedOutputStream != null) {
                                try {
                                    bufferedOutputStream.close();
                                } catch (IOException e3) {
                                    e3.printStackTrace();
                                }
                            }
                            aVar3 = aVar;
                            if (aVar3 != null) {
                                aVar3.Zo();
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (bufferedOutputStream != null) {
                            try {
                                bufferedOutputStream.close();
                            } catch (IOException e4) {
                                e4.printStackTrace();
                            }
                        }
                        aVar2 = aVar;
                        if (aVar2 != null) {
                            aVar2.Zo();
                            throw th;
                        }
                        throw th;
                    }
                } catch (Exception e5) {
                    e = e5;
                    bufferedOutputStream = null;
                } catch (Throwable th3) {
                    bufferedOutputStream = null;
                    th = th3;
                    if (bufferedOutputStream != null) {
                        bufferedOutputStream.close();
                    }
                    aVar2 = aVar;
                    if (aVar2 != null) {
                        aVar2.Zo();
                        throw th;
                    }
                    throw th;
                }
                return null;
            }
        }.o(new Void[0]);
    }

    public static String L(Activity activity) {
        if (activity == null) {
            return null;
        }
        String str = "";
        if (com.ximalaya.ting.android.host.manager.a.c.SH().SL() != null) {
            str = "用户uid:" + com.ximalaya.ting.android.host.manager.a.c.SH().SL().getUid();
        }
        String str2 = (str + "\r\nAndroidId:" + com.ximalaya.ting.android.host.util.a.c.getAndroidId(activity)) + "\r\nAndroid version : " + Build.VERSION.RELEASE;
        PackageManager packageManager = activity.getPackageManager();
        try {
            String channelInApk = com.ximalaya.ting.android.host.util.a.c.getChannelInApk(activity);
            String str3 = (str2 + "\r\n版本versionCode:" + packageManager.getPackageInfo(activity.getPackageName(), 0).versionCode) + "\r\napk渠道channel:" + channelInApk;
            String strEh = com.ximalaya.ting.android.host.util.a.c.eh(activity);
            StringBuilder sb = new StringBuilder();
            sb.append(str3);
            sb.append("\r\n激活渠道channel:");
            if (strEh == null) {
                strEh = "";
            }
            sb.append(strEh);
            str2 = (((sb.toString() + ("\r\n构建日期:" + com.ximalaya.ting.android.host.util.a.l.aC(activity, "BUILD_DATE"))) + ("\r\n构建序号:" + com.ximalaya.ting.android.host.util.a.l.aC(activity, "BUILD_NUMBER"))) + ("\r\nxmGradle:" + PhoneGrade.HD().getDeviceType())) + "\r\nDeviceToken:" + com.ximalaya.ting.android.host.util.a.c.getDeviceToken(activity);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return str2 + "\r\n" + M(activity);
    }

    public static String getUserAgent() {
        StringBuilder sb = new StringBuilder();
        sb.append("ting_");
        sb.append(getVersionName());
        sb.append("(");
        try {
            sb.append(URLEncoder.encode(Build.MODEL, "utf-8"));
        } catch (UnsupportedEncodingException unused) {
        }
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append("Android" + Build.VERSION.SDK_INT);
        sb.append(")");
        return sb.toString();
    }

    public static String getVersionName() {
        String[] strArrSplit;
        try {
            String str = BaseApplication.getMyApplicationContext().getPackageManager().getPackageInfo(BaseApplication.getMyApplicationContext().getPackageName(), 0).versionName;
            if (TextUtils.isEmpty(str) || (strArrSplit = str.split("\\.")) == null || strArrSplit.length <= 3) {
                return str;
            }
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
            return sb != null ? sb.toString() : str;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    private static String M(Activity activity) {
        StringBuilder sb = new StringBuilder();
        sb.append(F(activity.getCacheDir().getParentFile()));
        if (activity.getExternalCacheDir() != null) {
            sb.append(F(activity.getExternalCacheDir().getParentFile()));
        }
        return sb.toString();
    }

    private static String F(File file) {
        StringBuilder sb = new StringBuilder();
        sb.append(file.getAbsoluteFile());
        sb.append(Constants.COLON_SEPARATOR);
        long j = 0;
        for (File file2 : file.listFiles()) {
            long jB = com.ximalaya.ting.android.framework.g.k.B(file2);
            j += jB;
            String strJ = com.ximalaya.ting.android.host.util.a.j.j(jB);
            sb.append("\r\n");
            sb.append(file2.getName());
            sb.append(": ");
            sb.append(strJ);
        }
        String strJ2 = com.ximalaya.ting.android.host.util.a.j.j(j);
        sb.append("\r\n");
        sb.append("total: ");
        sb.append(strJ2);
        sb.append("\r\n\r\n");
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a(BufferedOutputStream bufferedOutputStream, String str) throws IOException {
        bufferedOutputStream.write(str.getBytes("UTF-8"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String Zn() {
        return "======start======\r\n通过https://ip.cn/获取的设备公网ip信息\r\n" + l.Zw() + "\r\n\r\n通过http://www.ip138.com/获取的设备公网ip信息\r\n" + l.Zx() + "\r\n======end======";
    }
}
