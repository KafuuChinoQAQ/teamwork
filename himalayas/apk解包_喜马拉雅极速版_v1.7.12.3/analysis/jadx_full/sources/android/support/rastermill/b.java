package android.support.rastermill;

import android.content.res.Resources;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    private static final Handler wi = new Handler(Looper.getMainLooper());

    public interface a {
        void l(android.support.rastermill.a aVar);
    }

    public static void a(InputStream inputStream, a aVar) {
        AsyncTask.execute(new RunnableC0012b(aVar, inputStream));
    }

    public static void a(File file, a aVar) {
        if (file == null || !file.exists()) {
            if (aVar != null) {
                aVar.l(null);
            }
        } else {
            try {
                a(new FileInputStream(file), aVar);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static void a(String str, a aVar) {
        a(new File(str), aVar);
    }

    public static void a(Resources resources, int i, a aVar) {
        if (resources == null || i <= 0) {
            return;
        }
        a(resources.openRawResource(i), aVar);
    }

    /* JADX INFO: renamed from: android.support.rastermill.b$b, reason: collision with other inner class name */
    private static class RunnableC0012b implements Runnable {
        private a wj;
        private final InputStream wk;

        public RunnableC0012b(a aVar, InputStream inputStream) {
            this.wj = aVar;
            this.wk = inputStream;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.wj == null) {
                return;
            }
            InputStream inputStream = this.wk;
            if (inputStream == null) {
                m(null);
                return;
            }
            try {
                android.support.rastermill.a aVar = new android.support.rastermill.a(FrameSequence.b(inputStream));
                m(aVar);
                aVar.start();
            } catch (Exception e) {
                e.printStackTrace();
                m(null);
            }
        }

        private void m(final android.support.rastermill.a aVar) {
            b.wi.post(new Runnable() { // from class: android.support.rastermill.b.b.1
                @Override // java.lang.Runnable
                public void run() {
                    if (RunnableC0012b.this.wj != null) {
                        RunnableC0012b.this.wj.l(aVar);
                    }
                    RunnableC0012b.this.wj = null;
                }
            });
        }
    }
}
