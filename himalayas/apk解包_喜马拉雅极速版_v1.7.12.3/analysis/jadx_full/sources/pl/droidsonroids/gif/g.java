package pl.droidsonroids.gif;

import android.content.res.AssetManager;
import android.content.res.Resources;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class g {
    abstract GifInfoHandle aGV() throws IOException;

    private g() {
    }

    public static final class a extends g {
        private final AssetManager dUE;
        private final String dUF;

        public a(AssetManager assetManager, String str) {
            super();
            this.dUE = assetManager;
            this.dUF = str;
        }

        @Override // pl.droidsonroids.gif.g
        GifInfoHandle aGV() throws IOException {
            return new GifInfoHandle(this.dUE.openFd(this.dUF));
        }
    }

    public static class b extends g {
        private final int Hb;
        private final Resources PF;

        public b(Resources resources, int i) {
            super();
            this.PF = resources;
            this.Hb = i;
        }

        @Override // pl.droidsonroids.gif.g
        GifInfoHandle aGV() throws IOException {
            return new GifInfoHandle(this.PF.openRawResourceFd(this.Hb));
        }
    }
}
