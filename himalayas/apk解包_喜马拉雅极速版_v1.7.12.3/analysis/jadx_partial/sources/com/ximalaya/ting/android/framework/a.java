package com.ximalaya.ting.android.framework;

import android.content.Context;
import android.os.Environment;
import android.util.Log;
import android.view.WindowManager;
import com.tencent.bugly.crashreport.CrashReport;
import com.ximalaya.ting.android.framework.g.u;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: loaded from: classes2.dex */
public class a implements Thread.UncaughtExceptionHandler {
    private static final String TAG = "a";
    private static a brq;
    private static SimpleDateFormat brr = new SimpleDateFormat("_yyyy_MM_dd_HH_mm_ss");
    private Thread.UncaughtExceptionHandler brp;
    private Context mContext;

    public static a Iq() {
        if (brq == null) {
            synchronized (a.class) {
                if (brq == null) {
                    brq = new a();
                }
            }
        }
        return brq;
    }

    private a() {
    }

    public static File bQ(Context context) {
        if (!Environment.getExternalStorageState().equals("mounted")) {
            return null;
        }
        File file = new File(Environment.getExternalStorageDirectory().getPath() + "/Android/data/" + context.getPackageName() + "/files/error/" + u.KH() + "_" + u.cA(context) + brr.format(new Date()) + ".log");
        if (!file.getParentFile().exists()) {
            file.getParentFile().mkdirs();
        }
        return file;
    }

    public void init(Context context) {
        this.mContext = context;
        this.brp = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(this);
        b.Ir().cI(true);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        if (b(th, thread)) {
            return;
        }
        d.Iu().bR(this.mContext);
        if (thread != null && th != null && com.ximalaya.ting.android.opensdk.a.b.isDebug) {
            a(this.mContext, thread, th);
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.brp;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        } else {
            System.exit(0);
        }
    }

    public static void a(Context context, Thread thread, Throwable th) {
        PrintWriter printWriter;
        File fileBQ = bQ(context);
        String.format("CustomUncaughtExceptionHandler.uncaughtException: Thread %d Message %s", Long.valueOf(thread.getId()), th.getMessage());
        try {
            printWriter = new PrintWriter(new FileWriter(fileBQ, true));
            try {
                printWriter.print(String.format("%s\r\n\r\n%s\r\n\r\nThread: %d\r\n\r\nMessage:\r\n\r\n%s\r\n\r\nStack Trace:\r\n\r\n%s", com.ximalaya.ting.android.framework.g.b.cp(context), new Date(), Long.valueOf(thread.getId()), th.getMessage(), Log.getStackTraceString(th)));
                printWriter.print("\n\n---------------------------------------------------------------------------\n\n");
            } catch (Throwable unused) {
                if (printWriter == null) {
                    return;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            printWriter = null;
        }
        printWriter.close();
    }

    public static boolean b(Throwable th, Thread thread) {
        if (thread.getId() == 1 || th == null || th.getMessage() == null || th.getStackTrace() == null) {
            return false;
        }
        String string = null;
        if (th.getStackTrace() != null && th.getStackTrace().length > 0) {
            string = th.getStackTrace()[0].toString();
        }
        if (string == null) {
            return false;
        }
        boolean z = th instanceof NullPointerException;
        if (z && th.getMessage().contains("ssl_session == null")) {
            CrashReport.postCatchedException(th);
            com.ximalaya.ting.android.xmutil.d.e("CrashHandle拦截", Log.getStackTraceString(th));
            return true;
        }
        if (z && th.getMessage().contains("com.lishu.net.LishuNet")) {
            CrashReport.postCatchedException(th);
            com.ximalaya.ting.android.xmutil.d.e("CrashHandle拦截", Log.getStackTraceString(th));
            return true;
        }
        if (z && th.getMessage().contains("jp.tkgktyk.flyingandroid.FlyingAndroid")) {
            CrashReport.postCatchedException(th);
            com.ximalaya.ting.android.xmutil.d.e("CrashHandle拦截", Log.getStackTraceString(th));
            return true;
        }
        if (z && th.getMessage().contains("de.robv.android.xposed.XposedBridge")) {
            CrashReport.postCatchedException(th);
            com.ximalaya.ting.android.xmutil.d.e("CrashHandle拦截", Log.getStackTraceString(th));
            return true;
        }
        if (!(th instanceof WindowManager.BadTokenException) || !th.getMessage().contains("com.android.webview.chromium.WebViewContentsClientAdapter.showDefaultJsDialog")) {
            return false;
        }
        CrashReport.postCatchedException(th);
        com.ximalaya.ting.android.xmutil.d.e("CrashHandle拦截", Log.getStackTraceString(th));
        return true;
    }
}
