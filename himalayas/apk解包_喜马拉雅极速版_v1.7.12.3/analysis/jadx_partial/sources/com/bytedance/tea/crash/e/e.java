package com.bytedance.tea.crash.e;

import android.os.Build;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class e {
    /* JADX WARN: Code duplicated, block: B:14:0x0065 A[DONT_GENERATE, PHI: r4
      0x0065: PHI (r4v4 java.lang.Process) = (r4v3 java.lang.Process), (r4v5 java.lang.Process) binds: [B:13:0x0063, B:7:0x005a] A[DONT_GENERATE, DONT_INLINE]] */
    public static List<String> ba(int i, int i2) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        String[] strArr = {"logcat", "-t", String.valueOf(i), a(i2)};
        Process processExec = null;
        try {
            processExec = Runtime.getRuntime().exec(strArr);
            new a(processExec.getInputStream(), copyOnWriteArrayList).start();
            new a(processExec.getErrorStream(), copyOnWriteArrayList).start();
            new b(processExec, 3000L).start();
            if (Build.VERSION.SDK_INT >= 26) {
                processExec.waitFor(3000L, TimeUnit.MILLISECONDS);
            } else {
                processExec.waitFor();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        } finally {
            if (0 != 0) {
                processExec.destroy();
            }
        }
        return copyOnWriteArrayList;
    }

    private static class a extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private InputStream f2385a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List<String> f2386b;

        a(InputStream inputStream, List<String> list) {
            this.f2385a = inputStream;
            this.f2386b = list;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.f2385a));
            int length = WXMediaMessage.THUMB_LENGTH_LIMIT;
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    if (!line.startsWith("---------")) {
                        length -= line.getBytes("UTF-8").length;
                        if (length < 0) {
                            break;
                        } else {
                            this.f2386b.add(line);
                        }
                    }
                } catch (IOException unused) {
                } finally {
                    com.bytedance.tea.crash.g.f.a(bufferedReader);
                }
            }
        }
    }

    private static class b extends Thread {
        private Process aGN;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f2387b;

        public b(Process process, long j) {
            this.aGN = process;
            this.f2387b = j;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                sleep(this.f2387b);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            Process process = this.aGN;
            if (process != null) {
                process.destroy();
            }
        }
    }

    private static String a(int i) {
        String[] strArr = {"*:V", "*:D", "*:I", "*:W", "*:E", "*:F"};
        return (i < 0 || i >= strArr.length) ? "*:V" : strArr[i];
    }
}
