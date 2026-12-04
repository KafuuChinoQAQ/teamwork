package com.ss.android.downloadlib.d;

import android.annotation.TargetApi;
import android.os.AsyncTask;

/* JADX INFO: loaded from: classes.dex */
public class b {
    static final a bdz = new C0130b();

    private static class a {
        private a() {
        }

        public <T> void a(AsyncTask<T, ?, ?> asyncTask, T... tArr) {
            try {
                asyncTask.execute(tArr);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.ss.android.downloadlib.d.b$b, reason: collision with other inner class name */
    @TargetApi(11)
    private static class C0130b extends a {
        private C0130b() {
            super();
        }

        @Override // com.ss.android.downloadlib.d.b.a
        public <T> void a(AsyncTask<T, ?, ?> asyncTask, T... tArr) {
            try {
                asyncTask.executeOnExecutor(com.ss.android.downloadlib.c.CP().CQ(), tArr);
            } catch (Throwable unused) {
            }
        }
    }

    public static <T> void a(AsyncTask<T, ?, ?> asyncTask, T... tArr) {
        bdz.a(asyncTask, tArr);
    }
}
