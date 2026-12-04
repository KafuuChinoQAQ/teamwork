package android.support.v7.view;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Build;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes.dex */
public class a {
    private Context mContext;

    public static a S(Context context) {
        return new a(context);
    }

    private a(Context context) {
        this.mContext = context;
    }

    public int kF() {
        Configuration configuration = this.mContext.getResources().getConfiguration();
        int i = configuration.screenWidthDp;
        int i2 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i > 600) {
            return 5;
        }
        if (i > 960 && i2 > 720) {
            return 5;
        }
        if (i > 720 && i2 > 960) {
            return 5;
        }
        if (i >= 500) {
            return 4;
        }
        if (i > 640 && i2 > 480) {
            return 4;
        }
        if (i <= 480 || i2 <= 640) {
            return i >= 360 ? 3 : 2;
        }
        return 4;
    }

    public boolean kG() {
        if (Build.VERSION.SDK_INT >= 19) {
            return true;
        }
        return !ViewConfiguration.get(this.mContext).hasPermanentMenuKey();
    }

    public int kH() {
        return this.mContext.getResources().getDisplayMetrics().widthPixels / 2;
    }

    public boolean kI() {
        return this.mContext.getResources().getBoolean(android.support.v7.a.a.b.abc_action_bar_embed_tabs);
    }

    public int kJ() {
        TypedArray typedArrayObtainStyledAttributes = this.mContext.obtainStyledAttributes(null, android.support.v7.a.a.j.ActionBar, android.support.v7.a.a.C0028a.actionBarStyle, 0);
        int layoutDimension = typedArrayObtainStyledAttributes.getLayoutDimension(android.support.v7.a.a.j.ActionBar_height, 0);
        Resources resources = this.mContext.getResources();
        if (!kI()) {
            layoutDimension = Math.min(layoutDimension, resources.getDimensionPixelSize(android.support.v7.a.a.d.abc_action_bar_stacked_max_height));
        }
        typedArrayObtainStyledAttributes.recycle();
        return layoutDimension;
    }

    public boolean kK() {
        return this.mContext.getApplicationInfo().targetSdkVersion < 14;
    }

    public int kL() {
        return this.mContext.getResources().getDimensionPixelSize(android.support.v7.a.a.d.abc_action_bar_stacked_tab_max_width);
    }
}
