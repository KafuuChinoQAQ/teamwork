package android.support.v7.widget;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.os.Build;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class bb extends ContextWrapper {
    private static final Object arM = new Object();
    private static ArrayList<WeakReference<bb>> arN;
    private final Resources PF;
    private final Resources.Theme Zk;

    public static Context aa(Context context) {
        if (!ab(context)) {
            return context;
        }
        synchronized (arM) {
            if (arN == null) {
                arN = new ArrayList<>();
            } else {
                for (int size = arN.size() - 1; size >= 0; size--) {
                    WeakReference<bb> weakReference = arN.get(size);
                    if (weakReference == null || weakReference.get() == null) {
                        arN.remove(size);
                    }
                }
                for (int size2 = arN.size() - 1; size2 >= 0; size2--) {
                    WeakReference<bb> weakReference2 = arN.get(size2);
                    bb bbVar = weakReference2 != null ? weakReference2.get() : null;
                    if (bbVar != null && bbVar.getBaseContext() == context) {
                        return bbVar;
                    }
                }
            }
            bb bbVar2 = new bb(context);
            arN.add(new WeakReference<>(bbVar2));
            return bbVar2;
        }
    }

    private static boolean ab(Context context) {
        if ((context instanceof bb) || (context.getResources() instanceof bd) || (context.getResources() instanceof bl)) {
            return false;
        }
        return Build.VERSION.SDK_INT < 21 || bl.re();
    }

    private bb(Context context) {
        super(context);
        if (bl.re()) {
            this.PF = new bl(this, context.getResources());
            this.Zk = this.PF.newTheme();
            this.Zk.setTo(context.getTheme());
        } else {
            this.PF = new bd(this, context.getResources());
            this.Zk = null;
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.Zk;
        return theme == null ? super.getTheme() : theme;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i) {
        Resources.Theme theme = this.Zk;
        if (theme == null) {
            super.setTheme(i);
        } else {
            theme.applyStyle(i, true);
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return this.PF;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return this.PF.getAssets();
    }
}
