package android.support.v7.view;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.view.LayoutInflater;

/* JADX INFO: loaded from: classes.dex */
public class d extends ContextWrapper {
    private Resources PF;
    private LayoutInflater RR;
    private int Zj;
    private Resources.Theme Zk;
    private Configuration Zl;

    public d() {
        super(null);
    }

    public d(Context context, int i) {
        super(context);
        this.Zj = i;
    }

    public d(Context context, Resources.Theme theme) {
        super(context);
        this.Zk = theme;
    }

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return kM();
    }

    private Resources kM() {
        if (this.PF == null) {
            if (this.Zl == null) {
                this.PF = super.getResources();
            } else if (Build.VERSION.SDK_INT >= 17) {
                this.PF = createConfigurationContext(this.Zl).getResources();
            }
        }
        return this.PF;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i) {
        if (this.Zj != i) {
            this.Zj = i;
            kO();
        }
    }

    public int kN() {
        return this.Zj;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.Zk;
        if (theme != null) {
            return theme;
        }
        if (this.Zj == 0) {
            this.Zj = android.support.v7.a.a.i.Theme_AppCompat_Light;
        }
        kO();
        return this.Zk;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if ("layout_inflater".equals(str)) {
            if (this.RR == null) {
                this.RR = LayoutInflater.from(getBaseContext()).cloneInContext(this);
            }
            return this.RR;
        }
        return getBaseContext().getSystemService(str);
    }

    protected void onApplyThemeResource(Resources.Theme theme, int i, boolean z) {
        theme.applyStyle(i, true);
    }

    private void kO() {
        boolean z = this.Zk == null;
        if (z) {
            this.Zk = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.Zk.setTo(theme);
            }
        }
        onApplyThemeResource(this.Zk, this.Zj, z);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return getResources().getAssets();
    }
}
