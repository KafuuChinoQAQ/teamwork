package android.support.v7.app;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {
    private static int Ve = -1;
    private static boolean Vf = false;

    public abstract void addContentView(View view, ViewGroup.LayoutParams layoutParams);

    public abstract <T extends View> T findViewById(int i);

    public abstract MenuInflater getMenuInflater();

    public abstract void invalidateOptionsMenu();

    public abstract ActionBar jh();

    public abstract void jl();

    public abstract boolean jm();

    public abstract void onConfigurationChanged(Configuration configuration);

    public abstract void onCreate(Bundle bundle);

    public abstract void onDestroy();

    public abstract void onPostCreate(Bundle bundle);

    public abstract void onPostResume();

    public abstract void onSaveInstanceState(Bundle bundle);

    public abstract void onStart();

    public abstract void onStop();

    public abstract boolean requestWindowFeature(int i);

    public abstract void setContentView(int i);

    public abstract void setContentView(View view);

    public abstract void setContentView(View view, ViewGroup.LayoutParams layoutParams);

    public abstract void setTitle(CharSequence charSequence);

    public static f a(Activity activity, e eVar) {
        return a(activity, activity.getWindow(), eVar);
    }

    public static f a(Dialog dialog, e eVar) {
        return a(dialog.getContext(), dialog.getWindow(), eVar);
    }

    private static f a(Context context, Window window, e eVar) {
        if (Build.VERSION.SDK_INT >= 24) {
            return new h(context, window, eVar);
        }
        if (Build.VERSION.SDK_INT >= 23) {
            return new j(context, window, eVar);
        }
        return new i(context, window, eVar);
    }

    f() {
    }

    public static int jn() {
        return Ve;
    }

    public static boolean jo() {
        return Vf;
    }
}
