package android.support.transition;

import android.os.IBinder;

/* JADX INFO: loaded from: classes.dex */
class bc implements be {
    private final IBinder AY;

    bc(IBinder iBinder) {
        this.AY = iBinder;
    }

    public boolean equals(Object obj) {
        return (obj instanceof bc) && ((bc) obj).AY.equals(this.AY);
    }

    public int hashCode() {
        return this.AY.hashCode();
    }
}
