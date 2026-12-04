package com.huawei.hms.support.log.a;

import android.content.Context;
import android.util.Log;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public class a implements com.huawei.hms.support.log.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private File f2876a;

    @Override // com.huawei.hms.support.log.c
    public void a(Context context, String str) {
        File externalFilesDir;
        if (context == null || str == null || str.isEmpty()) {
            Log.e("FileLogNode", "Failed to initialize the file logger, parameter error.");
            return;
        }
        if (this.f2876a == null && (externalFilesDir = context.getExternalFilesDir(null)) != null) {
            File file = new File(externalFilesDir, "Log");
            if (file.isDirectory() || file.mkdirs()) {
                this.f2876a = new File(file, str + ".log");
                this.f2876a.setReadable(true);
                this.f2876a.setWritable(true);
                this.f2876a.setExecutable(false, false);
                return;
            }
        }
        Log.e("FileLogNode", "Failed to initialize the file logger.");
    }

    @Override // com.huawei.hms.support.log.c
    public void a(String str, int i, String str2, String str3) throws Throwable {
        if (this.f2876a == null || str == null) {
            return;
        }
        String str4 = str + '\n';
        if (a(str4)) {
            b(str4);
        }
    }

    private boolean a(String str) {
        if (this.f2876a.length() + ((long) str.length()) <= 524288) {
            return true;
        }
        if (this.f2876a.renameTo(new File(this.f2876a.getPath() + ".bak"))) {
            return true;
        }
        Log.w("FileLogNode", "Failed to backup the log file.");
        return false;
    }

    private void b(String str) throws Throwable {
        FileOutputStream fileOutputStream;
        BufferedOutputStream bufferedOutputStream;
        OutputStreamWriter outputStreamWriter = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(this.f2876a, true);
                try {
                    bufferedOutputStream = new BufferedOutputStream(fileOutputStream);
                    try {
                        OutputStreamWriter outputStreamWriter2 = new OutputStreamWriter(bufferedOutputStream, "UTF-8");
                        try {
                            outputStreamWriter2.write(str);
                            outputStreamWriter2.flush();
                            a(outputStreamWriter2);
                        } catch (FileNotFoundException unused) {
                            outputStreamWriter = outputStreamWriter2;
                            Log.w("FileLogNode", "Exception when writing the log file.");
                            a(outputStreamWriter);
                        } catch (IOException unused2) {
                            outputStreamWriter = outputStreamWriter2;
                            Log.w("FileLogNode", "Exception when writing the log file.");
                            a(outputStreamWriter);
                        } catch (Throwable th) {
                            th = th;
                            outputStreamWriter = outputStreamWriter2;
                            a(outputStreamWriter);
                            a(bufferedOutputStream);
                            a(fileOutputStream);
                            throw th;
                        }
                    } catch (FileNotFoundException unused3) {
                    } catch (IOException unused4) {
                    }
                } catch (FileNotFoundException unused5) {
                    bufferedOutputStream = null;
                } catch (IOException unused6) {
                    bufferedOutputStream = null;
                } catch (Throwable th2) {
                    th = th2;
                    bufferedOutputStream = null;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (FileNotFoundException unused7) {
            fileOutputStream = null;
            bufferedOutputStream = null;
        } catch (IOException unused8) {
            fileOutputStream = null;
            bufferedOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
            bufferedOutputStream = null;
        }
        a(bufferedOutputStream);
        a(fileOutputStream);
    }

    private static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
                Log.w("FileLogNode", "Exception when closing the closeable.");
            }
        }
    }

    /* JADX INFO: renamed from: com.huawei.hms.support.log.a.a$a, reason: collision with other inner class name */
    public static class C0116a implements com.huawei.hms.support.log.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.huawei.hms.support.log.c f2877a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private com.huawei.hms.support.log.c f2878b;
        private final Executor c = Executors.newSingleThreadExecutor();

        public C0116a(com.huawei.hms.support.log.c cVar) {
            this.f2877a = cVar;
        }

        @Override // com.huawei.hms.support.log.c
        public void a(Context context, String str) {
            this.c.execute(new b(this, context, str));
            com.huawei.hms.support.log.c cVar = this.f2878b;
            if (cVar != null) {
                cVar.a(context, str);
            }
        }

        @Override // com.huawei.hms.support.log.c
        public void a(String str, int i, String str2, String str3) {
            this.c.execute(new c(this, str, i, str2, str3));
            com.huawei.hms.support.log.c cVar = this.f2878b;
            if (cVar != null) {
                cVar.a(str, i, str2, str3);
            }
        }
    }
}
