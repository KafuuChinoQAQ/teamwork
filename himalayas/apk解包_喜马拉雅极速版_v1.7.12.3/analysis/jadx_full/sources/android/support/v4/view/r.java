package android.support.v4.view;

import android.content.Context;
import android.os.Build;
import android.view.PointerIcon;

/* JADX INFO: loaded from: classes.dex */
public final class r {
    private Object MA;

    private r(Object obj) {
        this.MA = obj;
    }

    public Object hD() {
        return this.MA;
    }

    public static r n(Context context, int i) {
        if (Build.VERSION.SDK_INT >= 24) {
            return new r(PointerIcon.getSystemIcon(context, i));
        }
        return new r(null);
    }
}
