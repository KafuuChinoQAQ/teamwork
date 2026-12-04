package android.support.v4.view;

import android.os.Build;
import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public class ab {
    private final Object Of;

    private ab(Object obj) {
        this.Of = obj;
    }

    public int getSystemWindowInsetLeft() {
        if (Build.VERSION.SDK_INT >= 20) {
            return ((WindowInsets) this.Of).getSystemWindowInsetLeft();
        }
        return 0;
    }

    public int getSystemWindowInsetTop() {
        if (Build.VERSION.SDK_INT >= 20) {
            return ((WindowInsets) this.Of).getSystemWindowInsetTop();
        }
        return 0;
    }

    public int getSystemWindowInsetRight() {
        if (Build.VERSION.SDK_INT >= 20) {
            return ((WindowInsets) this.Of).getSystemWindowInsetRight();
        }
        return 0;
    }

    public int getSystemWindowInsetBottom() {
        if (Build.VERSION.SDK_INT >= 20) {
            return ((WindowInsets) this.Of).getSystemWindowInsetBottom();
        }
        return 0;
    }

    public boolean hasSystemWindowInsets() {
        if (Build.VERSION.SDK_INT >= 20) {
            return ((WindowInsets) this.Of).hasSystemWindowInsets();
        }
        return false;
    }

    public boolean isConsumed() {
        if (Build.VERSION.SDK_INT >= 21) {
            return ((WindowInsets) this.Of).isConsumed();
        }
        return false;
    }

    public ab hU() {
        if (Build.VERSION.SDK_INT >= 20) {
            return new ab(((WindowInsets) this.Of).consumeSystemWindowInsets());
        }
        return null;
    }

    public ab j(int i, int i2, int i3, int i4) {
        if (Build.VERSION.SDK_INT >= 20) {
            return new ab(((WindowInsets) this.Of).replaceSystemWindowInsets(i, i2, i3, i4));
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ab abVar = (ab) obj;
        Object obj2 = this.Of;
        if (obj2 == null) {
            return abVar.Of == null;
        }
        return obj2.equals(abVar.Of);
    }

    public int hashCode() {
        Object obj = this.Of;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    static ab au(Object obj) {
        if (obj == null) {
            return null;
        }
        return new ab(obj);
    }

    static Object f(ab abVar) {
        if (abVar == null) {
            return null;
        }
        return abVar.Of;
    }
}
