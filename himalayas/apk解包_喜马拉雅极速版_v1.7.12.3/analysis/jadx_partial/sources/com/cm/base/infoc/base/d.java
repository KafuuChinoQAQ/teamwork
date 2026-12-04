package com.cm.base.infoc.base;

import android.content.Context;
import android.text.TextUtils;
import com.cm.base.infoc.e.h;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

/* JADX INFO: loaded from: classes.dex */
public final class d {
    com.cm.base.infoc.e.a<String, com.cm.base.infoc.c.d> aLb;

    /* JADX WARN: Code duplicated, block: B:27:0x0041 A[Catch: IOException -> 0x003d, TRY_LEAVE, TryCatch #6 {IOException -> 0x003d, blocks: (B:23:0x0039, B:27:0x0041), top: B:51:0x0039 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0049 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x0056 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x0058 A[Catch: IOException -> 0x0054, TRY_LEAVE, TryCatch #4 {IOException -> 0x0054, blocks: (B:35:0x0050, B:39:0x0058), top: B:48:0x0050 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0050 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x0039 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public d(Context context, InputStream inputStream) throws Throwable {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        if (inputStream == null) {
            try {
                inputStream = context.getAssets().open("kfmt.dat");
            } catch (IOException unused) {
                bufferedReader = null;
                inputStream = null;
                this.aLb = null;
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException e) {
                        h.a(e);
                        return;
                    }
                }
                if (inputStream != null) {
                    inputStream.close();
                }
            } catch (Throwable th) {
                th = th;
                inputStream = null;
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                        if (inputStream != null) {
                            inputStream.close();
                        }
                    } catch (IOException e2) {
                        h.a(e2);
                        throw th;
                    }
                } else if (inputStream != null) {
                    inputStream.close();
                }
                throw th;
            }
        }
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
            try {
                try {
                    c(bufferedReader);
                    try {
                        bufferedReader.close();
                        if (inputStream != null) {
                            inputStream.close();
                        }
                    } catch (IOException e3) {
                        h.a(e3);
                    }
                } catch (IOException unused2) {
                    this.aLb = null;
                    if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                    if (inputStream != null) {
                        inputStream.close();
                    }
                }
            } catch (Throwable th2) {
                bufferedReader2 = bufferedReader;
                th = th2;
                if (bufferedReader2 != null) {
                    bufferedReader2.close();
                    if (inputStream != null) {
                        inputStream.close();
                    }
                } else if (inputStream != null) {
                    inputStream.close();
                }
                throw th;
            }
        } catch (IOException unused3) {
            bufferedReader = null;
        } catch (Throwable th3) {
            th = th3;
            if (bufferedReader2 != null) {
                bufferedReader2.close();
                if (inputStream != null) {
                    inputStream.close();
                }
            } else if (inputStream != null) {
                inputStream.close();
            }
            throw th;
        }
    }

    private void c(BufferedReader bufferedReader) throws IOException {
        this.aLb = new com.cm.base.infoc.e.a<>();
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                return;
            }
            if (TextUtils.isEmpty(line) || !line.contains(Constants.COLON_SEPARATOR)) {
                h.b("kfmt.dat 文件可能被篡改，请检查");
            } else {
                String strSubstring = line.substring(0, line.indexOf(Constants.COLON_SEPARATOR));
                com.cm.base.infoc.c.d dVar = new com.cm.base.infoc.c.d();
                dVar.d = strSubstring;
                dVar.f2511a = line;
                this.aLb.put(strSubstring, dVar);
            }
        }
    }
}
