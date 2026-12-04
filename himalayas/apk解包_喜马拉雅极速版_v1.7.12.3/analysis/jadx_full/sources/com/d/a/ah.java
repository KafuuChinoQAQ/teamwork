package com.d.a;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.StatFs;
import android.provider.Settings;
import android.util.Log;
import com.coloros.mcssdk.mode.Message;
import com.xiaomi.clientreport.data.Config;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes.dex */
final class ah {
    static final StringBuilder bbU = new StringBuilder();

    static int k(Bitmap bitmap) {
        int allocationByteCount = Build.VERSION.SDK_INT >= 19 ? bitmap.getAllocationByteCount() : bitmap.getByteCount();
        if (allocationByteCount >= 0) {
            return allocationByteCount;
        }
        throw new IllegalStateException("Negative size: " + bitmap);
    }

    static <T> T f(T t, String str) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(str);
    }

    static void Cc() {
        if (!Cd()) {
            throw new IllegalStateException("Method call should happen from the main thread.");
        }
    }

    static boolean Cd() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    static String i(com.d.a.c cVar) {
        return a(cVar, "");
    }

    static String a(com.d.a.c cVar, String str) {
        StringBuilder sb = new StringBuilder(str);
        com.d.a.a aVarBw = cVar.Bw();
        if (aVarBw != null) {
            sb.append(aVarBw.aZd.BE());
        }
        List<com.d.a.a> actions = cVar.getActions();
        if (actions != null) {
            int size = actions.size();
            for (int i = 0; i < size; i++) {
                if (i > 0 || aVarBw != null) {
                    sb.append(", ");
                }
                sb.append(actions.get(i).aZd.BE());
            }
        }
        return sb.toString();
    }

    static void log(String str, String str2, String str3) {
        f(str, str2, str3, "");
    }

    static void f(String str, String str2, String str3, String str4) {
        Log.d("Picasso", String.format("%1$-11s %2$-12s %3$s %4$s", str, str2, str3, str4));
    }

    static String g(x xVar) {
        String strA = a(xVar, bbU);
        bbU.setLength(0);
        return strA;
    }

    static String a(x xVar, StringBuilder sb) {
        if (xVar.bbl != null) {
            sb.ensureCapacity(xVar.bbl.length() + 50);
            sb.append(xVar.bbl);
        } else if (xVar.uri != null) {
            String string = xVar.uri.toString();
            sb.ensureCapacity(string.length() + 50);
            sb.append(string);
        } else {
            sb.ensureCapacity(50);
            sb.append(xVar.resourceId);
        }
        sb.append('\n');
        if (xVar.bbt != 0.0f) {
            sb.append("rotation:");
            sb.append(xVar.bbt);
            if (xVar.bbw) {
                sb.append('@');
                sb.append(xVar.bbu);
                sb.append('x');
                sb.append(xVar.bbv);
            }
            sb.append('\n');
        }
        if (xVar.BG()) {
            sb.append("resize:");
            sb.append(xVar.bbn);
            sb.append('x');
            sb.append(xVar.bbo);
            sb.append('\n');
        }
        if (xVar.bbp) {
            sb.append("centerCrop:");
            sb.append(xVar.bbq);
            sb.append('\n');
        } else if (xVar.bbr) {
            sb.append("centerInside");
            sb.append('\n');
        }
        if (xVar.bbm != null) {
            int size = xVar.bbm.size();
            for (int i = 0; i < size; i++) {
                sb.append(xVar.bbm.get(i).Cb());
                sb.append('\n');
            }
        }
        return sb.toString();
    }

    static void i(InputStream inputStream) {
        if (inputStream == null) {
            return;
        }
        try {
            inputStream.close();
        } catch (IOException unused) {
        }
    }

    static boolean cX(String str) {
        if (str == null) {
            return false;
        }
        String[] strArrSplit = str.split(" ", 2);
        if ("CACHE".equals(strArrSplit[0])) {
            return true;
        }
        if (strArrSplit.length == 1) {
            return false;
        }
        try {
            return "CONDITIONAL_CACHE".equals(strArrSplit[0]) && Integer.parseInt(strArrSplit[1]) == 304;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    static j bg(Context context) {
        try {
            try {
                Class.forName("okhttp3.x");
                return a.bk(context);
            } catch (ClassNotFoundException unused) {
                return new ag(context);
            }
        } catch (ClassNotFoundException unused2) {
            Class.forName("com.squareup.okhttp.OkHttpClient");
            return b.bk(context);
        }
    }

    static File bh(Context context) {
        File file = new File(context.getApplicationContext().getCacheDir(), "picasso-cache");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    @TargetApi(18)
    static long u(File file) {
        long blockCount;
        try {
            StatFs statFs = new StatFs(file.getAbsolutePath());
            blockCount = ((Build.VERSION.SDK_INT < 18 ? statFs.getBlockCount() : statFs.getBlockCountLong()) * (Build.VERSION.SDK_INT < 18 ? statFs.getBlockSize() : statFs.getBlockSizeLong())) / 50;
        } catch (IllegalArgumentException unused) {
            blockCount = 5242880;
        }
        return Math.max(Math.min(blockCount, 52428800L), 5242880L);
    }

    static int bi(Context context) {
        ActivityManager activityManager = (ActivityManager) L(context, "activity");
        return (int) ((((long) ((context.getApplicationInfo().flags & 1048576) != 0 ? activityManager.getLargeMemoryClass() : activityManager.getMemoryClass())) * Config.DEFAULT_MAX_FILE_LENGTH) / 7);
    }

    static boolean bj(Context context) {
        ContentResolver contentResolver = context.getContentResolver();
        try {
            if (Build.VERSION.SDK_INT < 17) {
                return Settings.System.getInt(contentResolver, "airplane_mode_on", 0) != 0;
            }
            return Settings.Global.getInt(contentResolver, "airplane_mode_on", 0) != 0;
        } catch (NullPointerException unused) {
            return false;
        } catch (SecurityException unused2) {
            return false;
        }
    }

    static <T> T L(Context context, String str) {
        return (T) context.getSystemService(str);
    }

    static boolean M(Context context, String str) {
        return context.checkCallingOrSelfPermission(str) == 0;
    }

    static byte[] j(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[Message.MESSAGE_BASE];
        while (true) {
            int i = inputStream.read(bArr);
            if (-1 != i) {
                byteArrayOutputStream.write(bArr, 0, i);
            } else {
                return byteArrayOutputStream.toByteArray();
            }
        }
    }

    static boolean k(InputStream inputStream) throws IOException {
        byte[] bArr = new byte[12];
        return inputStream.read(bArr, 0, 12) == 12 && "RIFF".equals(new String(bArr, 0, 4, "US-ASCII")) && "WEBP".equals(new String(bArr, 8, 4, "US-ASCII"));
    }

    static int a(Resources resources, x xVar) throws FileNotFoundException {
        if (xVar.resourceId != 0 || xVar.uri == null) {
            return xVar.resourceId;
        }
        String authority = xVar.uri.getAuthority();
        if (authority == null) {
            throw new FileNotFoundException("No package provided: " + xVar.uri);
        }
        List<String> pathSegments = xVar.uri.getPathSegments();
        if (pathSegments == null || pathSegments.isEmpty()) {
            throw new FileNotFoundException("No path segments: " + xVar.uri);
        }
        if (pathSegments.size() == 1) {
            try {
                return Integer.parseInt(pathSegments.get(0));
            } catch (NumberFormatException unused) {
                throw new FileNotFoundException("Last path segment is not a resource ID: " + xVar.uri);
            }
        }
        if (pathSegments.size() == 2) {
            return resources.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority);
        }
        throw new FileNotFoundException("More than two path segments: " + xVar.uri);
    }

    static Resources a(Context context, x xVar) throws FileNotFoundException {
        if (xVar.resourceId != 0 || xVar.uri == null) {
            return context.getResources();
        }
        String authority = xVar.uri.getAuthority();
        if (authority == null) {
            throw new FileNotFoundException("No package provided: " + xVar.uri);
        }
        try {
            return context.getPackageManager().getResourcesForApplication(authority);
        } catch (PackageManager.NameNotFoundException unused) {
            throw new FileNotFoundException("Unable to obtain resources for package: " + xVar.uri);
        }
    }

    static void a(Looper looper) {
        Handler handler = new Handler(looper) { // from class: com.d.a.ah.1
            @Override // android.os.Handler
            public void handleMessage(android.os.Message message) {
                sendMessageDelayed(obtainMessage(), 1000L);
            }
        };
        handler.sendMessageDelayed(handler.obtainMessage(), 1000L);
    }

    static class d implements ThreadFactory {
        d() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new c(runnable);
        }
    }

    private static class c extends Thread {
        public c(Runnable runnable) {
            super(runnable);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Process.setThreadPriority(10);
            super.run();
        }
    }

    private static class b {
        static j bk(Context context) {
            return new t(context);
        }
    }

    private static class a {
        static j bk(Context context) {
            return new s(context);
        }
    }
}
