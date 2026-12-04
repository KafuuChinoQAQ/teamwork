package android.support.v4.f;

import android.util.Log;
import com.tencent.smtt.sdk.TbsListener;
import java.io.Writer;

/* JADX INFO: loaded from: classes.dex */
public class e extends Writer {
    private final String Co;
    private StringBuilder Ld = new StringBuilder(TbsListener.ErrorCode.DOWNLOAD_INTERRUPT);

    public e(String str) {
        this.Co = str;
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        hw();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        hw();
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            char c = cArr[i + i3];
            if (c == '\n') {
                hw();
            } else {
                this.Ld.append(c);
            }
        }
    }

    private void hw() {
        if (this.Ld.length() > 0) {
            Log.d(this.Co, this.Ld.toString());
            StringBuilder sb = this.Ld;
            sb.delete(0, sb.length());
        }
    }
}
