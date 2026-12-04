package com.bytedance.sdk.openadsdk.core.video.d;

import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.os.AsyncTask;
import com.bytedance.sdk.openadsdk.utils.t;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.video.d.b$b, reason: collision with other inner class name */
    public interface InterfaceC0065b {
        void a(Bitmap bitmap);
    }

    public static void a(long j, String str, InterfaceC0065b interfaceC0065b) {
        new a(interfaceC0065b, j).execute(str);
    }

    public static class a extends AsyncTask<String, Integer, Bitmap> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private InterfaceC0065b f1861a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f1862b;

        public a(InterfaceC0065b interfaceC0065b, long j) {
            this.f1862b = 0L;
            this.f1861a = interfaceC0065b;
            this.f1862b = j;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Bitmap doInBackground(String... strArr) {
            Bitmap frameAtTime = null;
            try {
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                String str = strArr[0];
                if (str.startsWith("http")) {
                    mediaMetadataRetriever.setDataSource(str, new HashMap());
                } else {
                    mediaMetadataRetriever.setDataSource(str);
                }
                frameAtTime = mediaMetadataRetriever.getFrameAtTime(this.f1862b * 1000, 3);
                mediaMetadataRetriever.release();
                return frameAtTime;
            } catch (Throwable th) {
                t.c("MediaUtils", "MediaUtils doInBackground : ", th);
                return frameAtTime;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Bitmap bitmap) {
            super.onPostExecute(bitmap);
            InterfaceC0065b interfaceC0065b = this.f1861a;
            if (interfaceC0065b != null) {
                interfaceC0065b.a(bitmap);
            }
        }
    }
}
