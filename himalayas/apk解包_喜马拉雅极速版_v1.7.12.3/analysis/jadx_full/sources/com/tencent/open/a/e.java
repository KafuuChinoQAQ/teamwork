package com.tencent.open.a;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class e extends i {
    public static final e bkb = new e();

    @Override // com.tencent.open.a.i
    protected void a(int i, Thread thread, long j, String str, String str2, Throwable th) {
        if (i == 4) {
            Log.i(str, str2, th);
            return;
        }
        if (i == 8) {
            Log.w(str, str2, th);
            return;
        }
        if (i == 16) {
            Log.e(str, str2, th);
            return;
        }
        if (i != 32) {
            switch (i) {
                case 1:
                    Log.v(str, str2, th);
                    break;
                case 2:
                    Log.d(str, str2, th);
                    break;
            }
            return;
        }
        Log.e(str, str2, th);
    }
}
