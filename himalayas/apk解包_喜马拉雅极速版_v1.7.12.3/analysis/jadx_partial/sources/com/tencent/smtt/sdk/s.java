package com.tencent.smtt.sdk;

import android.content.Context;
import android.os.Build;
import com.tencent.smtt.utils.TbsLog;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

/* JADX INFO: loaded from: classes.dex */
class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static boolean f3809a = false;
    private static s d = null;
    private static int g = 0;
    private static int h = 0;
    private static int i = 3;
    private static String k;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private bn f3810b = null;
    private bn c = null;
    private boolean e = false;
    private boolean f = false;
    private File j = null;

    private s() {
    }

    public static s a(boolean z) {
        if (d == null && z) {
            synchronized (s.class) {
                if (d == null) {
                    d = new s();
                }
            }
        }
        return d;
    }

    static void a(int i2) {
        g = i2;
    }

    private void b(int i2) {
        String strValueOf = String.valueOf(i2);
        Properties properties = new Properties();
        properties.setProperty(k, strValueOf);
        try {
            properties.store(new FileOutputStream(new File(this.j, "count.prop")), (String) null);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    public static int d() {
        return g;
    }

    private int i() throws Throwable {
        BufferedInputStream bufferedInputStream = null;
        try {
            try {
                File file = new File(this.j, "count.prop");
                if (!file.exists()) {
                    return 0;
                }
                BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(file));
                try {
                    Properties properties = new Properties();
                    properties.load(bufferedInputStream2);
                    int iIntValue = Integer.valueOf(properties.getProperty(k, "1")).intValue();
                    try {
                        bufferedInputStream2.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    return iIntValue;
                } catch (Exception e2) {
                    e = e2;
                    bufferedInputStream = bufferedInputStream2;
                    e.printStackTrace();
                    if (bufferedInputStream != null) {
                        try {
                            bufferedInputStream.close();
                        } catch (IOException e3) {
                            e3.printStackTrace();
                        }
                    }
                    return 0;
                } catch (Throwable th) {
                    th = th;
                    bufferedInputStream = bufferedInputStream2;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e4) {
            e = e4;
        }
        if (bufferedInputStream != null) {
            try {
                bufferedInputStream.close();
            } catch (IOException e5) {
                e5.printStackTrace();
            }
        }
        throw th;
    }

    public bn a() {
        if (this.e) {
            return this.f3810b;
        }
        return null;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized void a(Context context, boolean z, boolean z2) {
        File fileQ;
        Context applicationContext;
        File fileQ2;
        TbsLog.addLog(TbsLog.TBSLOG_CODE_SDK_INIT, null, new Object[0]);
        TbsLog.initIfNeed(context);
        TbsLog.i("SDKEngine", "init -- context: " + context + ", isPreIniting: " + z2);
        h = h + 1;
        TbsCoreLoadStat.getInstance().a();
        aq.a().b(context, h == 1);
        aq.a().k(context);
        TbsShareManager.forceToLoadX5ForThirdApp(context, true);
        boolean zA = QbSdk.a(context, z, z2);
        boolean z3 = Build.VERSION.SDK_INT >= 7;
        boolean zG = zA && z3;
        if (zG) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            zG = aq.a().g(context, d());
            TbsLog.i("SDKEngine", "isTbsCoreLegal: " + zG + "; cost: " + (System.currentTimeMillis() - jCurrentTimeMillis));
        }
        if (!zG) {
            String str = "can_load_x5=" + zA + "; is_compatible=" + z3;
            TbsLog.e("SDKEngine", "SDKEngine.init canLoadTbs=false; failure: " + str);
            if (!QbSdk.f3598a || !this.e) {
                this.e = false;
                TbsCoreLoadStat.getInstance().a(context, TbsListener.ErrorCode.INFO_CAN_NOT_LOAD_TBS, new Throwable(str));
            }
        } else {
            if (this.e) {
                return;
            }
            try {
                if (TbsShareManager.isThirdPartyApp(context)) {
                    TbsLog.addLog(TbsLog.TBSLOG_CODE_SDK_THIRD_MODE, null, new Object[0]);
                    if (!TbsShareManager.j(context)) {
                        this.e = false;
                        QbSdk.a(context, "SDKEngine::useSystemWebView by error_host_unavailable");
                        return;
                    }
                    fileQ = new File(TbsShareManager.c(context));
                    fileQ2 = aq.a().q(context);
                    applicationContext = TbsShareManager.e(context);
                    if (fileQ2 == null) {
                        this.e = false;
                        QbSdk.a(context, "SDKEngine::useSystemWebView by error_tbs_core_dexopt_dir null!");
                        return;
                    }
                } else {
                    TbsLog.addLog(TbsLog.TBSLOG_CODE_SDK_SELF_MODE, null, new Object[0]);
                    fileQ = aq.a().q(context);
                    applicationContext = g == 25436 || g == 25437 ? context.getApplicationContext() : context;
                    if (fileQ == null) {
                        this.e = false;
                        QbSdk.a(context, "SDKEngine::useSystemWebView by tbs_core_share_dir null!");
                        return;
                    }
                    fileQ2 = fileQ;
                }
                Context context2 = applicationContext;
                String[] dexLoaderFileList = QbSdk.getDexLoaderFileList(context, context2, fileQ.getAbsolutePath());
                for (int i2 = 0; i2 < dexLoaderFileList.length; i2++) {
                }
                String hostCorePathAppDefined = TbsShareManager.getHostCorePathAppDefined() != null ? TbsShareManager.getHostCorePathAppDefined() : fileQ2.getAbsolutePath();
                TbsLog.i("SDKEngine", "SDKEngine init optDir is " + hostCorePathAppDefined);
                if (this.c != null) {
                    this.f3810b = this.c;
                    this.f3810b.a(context, context2, fileQ.getAbsolutePath(), hostCorePathAppDefined, dexLoaderFileList, QbSdk.d);
                } else {
                    this.f3810b = new bn(context, context2, fileQ.getAbsolutePath(), hostCorePathAppDefined, dexLoaderFileList, QbSdk.d);
                }
                this.e = true;
            } catch (Throwable th) {
                TbsLog.e("SDKEngine", "useSystemWebView by exception: " + th);
                TbsCoreLoadStat.getInstance().a(context, TbsListener.ErrorCode.TEST_THROWABLE_ISNOT_NULL, th);
                this.e = false;
                QbSdk.a(context, "SDKEngine::useSystemWebView by exception: " + th);
            }
        }
        this.j = aq.s(context);
        this.f = true;
    }

    void a(String str) {
        k = str;
    }

    public boolean b() {
        return this.e;
    }

    boolean b(boolean z) {
        f3809a = z;
        return z;
    }

    bn c() {
        return this.f3810b;
    }

    public String e() {
        return (this.f3810b == null || QbSdk.f3598a) ? "system webview get nothing..." : this.f3810b.a();
    }

    boolean f() throws Throwable {
        if (f3809a) {
            if (k == null) {
                return false;
            }
            int i2 = i();
            if (i2 == 0) {
                b(1);
            } else {
                int i3 = i2 + 1;
                if (i3 > i) {
                    return false;
                }
                b(i3);
            }
        }
        return f3809a;
    }

    boolean g() {
        return this.f;
    }

    public boolean h() {
        return QbSdk.useSoftWare();
    }
}
