package android.support.transition;

import android.view.View;
import android.view.WindowId;

/* JADX INFO: loaded from: classes.dex */
class bd implements be {
    private final WindowId AZ;

    bd(View view) {
        this.AZ = view.getWindowId();
    }

    public boolean equals(Object obj) {
        return (obj instanceof bd) && ((bd) obj).AZ.equals(this.AZ);
    }

    public int hashCode() {
        return this.AZ.hashCode();
    }
}
