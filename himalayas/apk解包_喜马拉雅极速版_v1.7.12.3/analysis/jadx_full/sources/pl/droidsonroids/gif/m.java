package pl.droidsonroids.gif;

import android.os.SystemClock;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
class m extends n {
    m(c cVar) {
        super(cVar);
    }

    @Override // pl.droidsonroids.gif.n
    public void aGK() {
        long jT = this.dUL.dTF.t(this.dUL.dTE);
        if (jT >= 0) {
            this.dUL.dTD = SystemClock.uptimeMillis() + jT;
            if (this.dUL.isVisible() && this.dUL.dTC && !this.dUL.dTH) {
                this.dUL.dTB.remove(this);
                this.dUL.dTK = this.dUL.dTB.schedule(this, jT, TimeUnit.MILLISECONDS);
            }
            if (!this.dUL.dTG.isEmpty() && this.dUL.aGI() == this.dUL.dTF.getNumberOfFrames() - 1) {
                this.dUL.dTI.sendEmptyMessageAtTime(this.dUL.aGJ(), this.dUL.dTD);
            }
        } else {
            this.dUL.dTD = Long.MIN_VALUE;
            this.dUL.dTC = false;
        }
        if (!this.dUL.isVisible() || this.dUL.dTI.hasMessages(-1)) {
            return;
        }
        this.dUL.dTI.sendEmptyMessageAtTime(-1, 0L);
    }
}
