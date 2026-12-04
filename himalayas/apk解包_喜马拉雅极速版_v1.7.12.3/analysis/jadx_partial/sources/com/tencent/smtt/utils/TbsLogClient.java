package com.tencent.smtt.utils;

import android.content.Context;
import android.os.Environment;
import android.os.Looper;
import android.os.Process;
import android.widget.TextView;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class TbsLogClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static TbsLogClient f3832a = null;
    static File c = null;
    static String d = null;
    static byte[] e = null;
    private static boolean i = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    TextView f3833b;
    private SimpleDateFormat f;
    private Context g;
    private StringBuffer h = new StringBuffer();

    private class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f3834a;

        a(String str) {
            this.f3834a = null;
            this.f3834a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (TbsLogClient.this.f3833b != null) {
                TbsLogClient.this.f3833b.append(this.f3834a + "\n");
            }
        }
    }

    public TbsLogClient(Context context) {
        this.f = null;
        this.g = null;
        try {
            this.g = context.getApplicationContext();
            this.f = new SimpleDateFormat("yyyy-MM-dd_HH:mm:ss.SSS", Locale.US);
        } catch (Exception unused) {
            this.f = new SimpleDateFormat("yyyy-MM-dd_HH:mm:ss.SSS");
        }
    }

    private void a() {
        String strA;
        try {
            if (c == null) {
                if (!Environment.getExternalStorageState().equals("mounted") || (strA = k.a(this.g, 6)) == null) {
                    c = null;
                } else {
                    c = new File(strA, "tbslog.txt");
                    d = LogFileUtils.createKey();
                    e = LogFileUtils.createHeaderText(c.getName(), d);
                }
            }
        } catch (NullPointerException e2) {
            e2.printStackTrace();
        } catch (SecurityException e3) {
            e3.printStackTrace();
        }
    }

    public static void setWriteLogJIT(boolean z) {
        i = z;
    }

    public void d(String str, String str2) {
    }

    public void e(String str, String str2) {
    }

    public void i(String str, String str2) {
    }

    public void setLogView(TextView textView) {
        this.f3833b = textView;
    }

    public void showLog(String str) {
        TextView textView = this.f3833b;
        if (textView != null) {
            textView.post(new a(str));
        }
    }

    public void v(String str, String str2) {
    }

    public void w(String str, String str2) {
    }

    public void writeLog(String str) {
        try {
            String str2 = this.f.format(Long.valueOf(System.currentTimeMillis()));
            StringBuffer stringBuffer = this.h;
            stringBuffer.append(str2);
            stringBuffer.append(" pid=");
            stringBuffer.append(Process.myPid());
            stringBuffer.append(" tid=");
            stringBuffer.append(Process.myTid());
            stringBuffer.append(str);
            stringBuffer.append("\n");
            if (Thread.currentThread() != Looper.getMainLooper().getThread() || i) {
                writeLogToDisk();
            }
            if (this.h.length() > 524288) {
                this.h.delete(0, this.h.length());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void writeLogToDisk() {
        try {
            a();
            if (c != null) {
                LogFileUtils.writeDataToStorage(c, d, e, this.h.toString(), true);
                this.h.delete(0, this.h.length());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
