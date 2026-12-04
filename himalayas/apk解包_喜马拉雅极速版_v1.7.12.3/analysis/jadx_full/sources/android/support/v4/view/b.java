package android.support.v4.view;

import android.content.Context;
import android.util.Log;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    private a LJ;
    private InterfaceC0026b LK;
    private final Context mContext;

    public interface a {
        void W(boolean z);
    }

    /* JADX INFO: renamed from: android.support.v4.view.b$b, reason: collision with other inner class name */
    public interface InterfaceC0026b {
        void onActionProviderVisibilityChanged(boolean z);
    }

    public boolean hasSubMenu() {
        return false;
    }

    public boolean isVisible() {
        return true;
    }

    public abstract View onCreateActionView();

    public boolean onPerformDefaultAction() {
        return false;
    }

    public void onPrepareSubMenu(SubMenu subMenu) {
    }

    public boolean overridesItemVisibility() {
        return false;
    }

    public b(Context context) {
        this.mContext = context;
    }

    public View onCreateActionView(MenuItem menuItem) {
        return onCreateActionView();
    }

    public void V(boolean z) {
        a aVar = this.LJ;
        if (aVar != null) {
            aVar.W(z);
        }
    }

    public void a(a aVar) {
        this.LJ = aVar;
    }

    public void a(InterfaceC0026b interfaceC0026b) {
        if (this.LK != null && interfaceC0026b != null) {
            Log.w("ActionProvider(support)", "setVisibilityListener: Setting a new ActionProvider.VisibilityListener when one is already set. Are you reusing this " + getClass().getSimpleName() + " instance while it is still in use somewhere else?");
        }
        this.LK = interfaceC0026b;
    }

    public void reset() {
        this.LK = null;
        this.LJ = null;
    }
}
