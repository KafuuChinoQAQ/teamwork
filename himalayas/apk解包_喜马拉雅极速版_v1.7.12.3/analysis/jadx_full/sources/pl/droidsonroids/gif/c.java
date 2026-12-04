package pl.droidsonroids.gif;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.widget.MediaController;
import java.io.IOException;
import java.util.Locale;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class c extends Drawable implements Animatable, MediaController.MediaPlayerControl {
    private final Rect HG;
    final ScheduledThreadPoolExecutor dTB;
    volatile boolean dTC;
    long dTD;
    final Bitmap dTE;
    final GifInfoHandle dTF;
    final ConcurrentLinkedQueue<a> dTG;
    final boolean dTH;
    final h dTI;
    private final m dTJ;
    ScheduledFuture<?> dTK;
    private int dTL;
    private int dTM;
    private pl.droidsonroids.gif.a.a dTN;
    protected final Paint ng;
    private PorterDuffColorFilter um;
    private final Rect vM;
    private ColorStateList vk;
    private PorterDuff.Mode vl;

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canPause() {
        return true;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getAudioSessionId() {
        return 0;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getBufferPercentage() {
        return 100;
    }

    public c(Resources resources, int i) throws Resources.NotFoundException, IOException {
        this(resources.openRawResourceFd(i));
        float fB = f.b(resources, i);
        this.dTM = (int) (this.dTF.getHeight() * fB);
        this.dTL = (int) (this.dTF.getWidth() * fB);
    }

    public c(AssetFileDescriptor assetFileDescriptor) throws IOException {
        this(new GifInfoHandle(assetFileDescriptor), null, null, true);
    }

    public c(ContentResolver contentResolver, Uri uri) throws IOException {
        this(GifInfoHandle.c(contentResolver, uri), null, null, true);
    }

    c(GifInfoHandle gifInfoHandle, c cVar, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor, boolean z) {
        this.dTC = true;
        this.dTD = Long.MIN_VALUE;
        this.HG = new Rect();
        this.ng = new Paint(6);
        this.dTG = new ConcurrentLinkedQueue<>();
        this.dTJ = new m(this);
        this.dTH = z;
        this.dTB = scheduledThreadPoolExecutor == null ? e.aGT() : scheduledThreadPoolExecutor;
        this.dTF = gifInfoHandle;
        Bitmap bitmap = null;
        if (cVar != null) {
            synchronized (cVar.dTF) {
                if (!cVar.dTF.isRecycled() && cVar.dTF.getHeight() >= this.dTF.getHeight() && cVar.dTF.getWidth() >= this.dTF.getWidth()) {
                    cVar.shutdown();
                    Bitmap bitmap2 = cVar.dTE;
                    bitmap2.eraseColor(0);
                    bitmap = bitmap2;
                }
            }
        }
        if (bitmap == null) {
            this.dTE = Bitmap.createBitmap(this.dTF.getWidth(), this.dTF.getHeight(), Bitmap.Config.ARGB_8888);
        } else {
            this.dTE = bitmap;
        }
        if (Build.VERSION.SDK_INT >= 12) {
            this.dTE.setHasAlpha(!gifInfoHandle.isOpaque());
        }
        this.vM = new Rect(0, 0, this.dTF.getWidth(), this.dTF.getHeight());
        this.dTI = new h(this);
        this.dTJ.aGK();
        this.dTL = this.dTF.getWidth();
        this.dTM = this.dTF.getHeight();
    }

    private void shutdown() {
        this.dTC = false;
        this.dTI.removeMessages(-1);
        this.dTF.recycle();
    }

    public boolean isRecycled() {
        return this.dTF.isRecycled();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.dTM;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.dTL;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.ng.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.ng.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return (!this.dTF.isOpaque() || this.ng.getAlpha() < 255) ? -2 : -1;
    }

    @Override // android.graphics.drawable.Animatable, android.widget.MediaController.MediaPlayerControl
    public void start() {
        synchronized (this) {
            if (this.dTC) {
                return;
            }
            this.dTC = true;
            cs(this.dTF.aGM());
        }
    }

    void cs(long j) {
        if (this.dTH) {
            this.dTD = 0L;
            this.dTI.sendEmptyMessageAtTime(-1, 0L);
        } else {
            aGH();
            this.dTK = this.dTB.schedule(this.dTJ, Math.max(j, 0L), TimeUnit.MILLISECONDS);
        }
    }

    public void reset() {
        this.dTB.execute(new n(this) { // from class: pl.droidsonroids.gif.c.1
            @Override // pl.droidsonroids.gif.n
            public void aGK() {
                if (c.this.dTF.reset()) {
                    c.this.start();
                }
            }
        });
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        synchronized (this) {
            if (this.dTC) {
                this.dTC = false;
                aGH();
                this.dTF.aGN();
            }
        }
    }

    private void aGH() {
        ScheduledFuture<?> scheduledFuture = this.dTK;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.dTI.removeMessages(-1);
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.dTC;
    }

    public String toString() {
        return String.format(Locale.ENGLISH, "GIF: size: %dx%d, frames: %d, error: %d", Integer.valueOf(this.dTF.getWidth()), Integer.valueOf(this.dTF.getHeight()), Integer.valueOf(this.dTF.getNumberOfFrames()), Integer.valueOf(this.dTF.aGO()));
    }

    public int getNumberOfFrames() {
        return this.dTF.getNumberOfFrames();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public void pause() {
        stop();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getDuration() {
        return this.dTF.getDuration();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getCurrentPosition() {
        return this.dTF.getCurrentPosition();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public void seekTo(final int i) {
        if (i < 0) {
            throw new IllegalArgumentException("Position is not positive");
        }
        this.dTB.execute(new n(this) { // from class: pl.droidsonroids.gif.c.2
            @Override // pl.droidsonroids.gif.n
            public void aGK() {
                c.this.dTF.a(i, c.this.dTE);
                this.dUL.dTI.sendEmptyMessageAtTime(-1, 0L);
            }
        });
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean isPlaying() {
        return this.dTC;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canSeekBackward() {
        return getNumberOfFrames() > 1;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canSeekForward() {
        return getNumberOfFrames() > 1;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        this.HG.set(rect);
        pl.droidsonroids.gif.a.a aVar = this.dTN;
        if (aVar != null) {
            aVar.onBoundsChange(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        boolean z;
        if (this.um == null || this.ng.getColorFilter() != null) {
            z = false;
        } else {
            this.ng.setColorFilter(this.um);
            z = true;
        }
        pl.droidsonroids.gif.a.a aVar = this.dTN;
        if (aVar == null) {
            canvas.drawBitmap(this.dTE, this.vM, this.HG, this.ng);
        } else {
            aVar.a(canvas, this.ng, this.dTE);
        }
        if (z) {
            this.ng.setColorFilter(null);
        }
        if (this.dTH && this.dTC) {
            long j = this.dTD;
            if (j != Long.MIN_VALUE) {
                long jMax = Math.max(0L, j - SystemClock.uptimeMillis());
                this.dTD = Long.MIN_VALUE;
                this.dTB.remove(this.dTJ);
                this.dTK = this.dTB.schedule(this.dTJ, jMax, TimeUnit.MILLISECONDS);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.ng.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z) {
        this.ng.setFilterBitmap(z);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    @Deprecated
    public void setDither(boolean z) {
        this.ng.setDither(z);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.ng.getColorFilter();
    }

    private PorterDuffColorFilter b(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.vk = colorStateList;
        this.um = b(colorStateList, this.vl);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.vl = mode;
        this.um = b(this.vk, mode);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.vk;
        if (colorStateList == null || (mode = this.vl) == null) {
            return false;
        }
        this.um = b(colorStateList, mode);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        return super.isStateful() || ((colorStateList = this.vk) != null && colorStateList.isStateful());
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        if (!this.dTH) {
            if (z) {
                if (z2) {
                    reset();
                }
                if (visible) {
                    start();
                }
            } else if (visible) {
                stop();
            }
        }
        return visible;
    }

    public int aGI() {
        return this.dTF.aGI();
    }

    public int aGJ() {
        int iAGJ = this.dTF.aGJ();
        return (iAGJ == 0 || iAGJ < this.dTF.getLoopCount()) ? iAGJ : iAGJ - 1;
    }
}
