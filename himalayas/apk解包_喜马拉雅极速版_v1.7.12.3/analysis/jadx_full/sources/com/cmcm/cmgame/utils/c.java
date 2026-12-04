package com.cmcm.cmgame.utils;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class c {
    public static int aPc = 0;
    public static String aPd = "";
    public static boolean mX5InitSuccess = false;

    public static void d(Application application) {
        if (Build.VERSION.SDK_INT > 22) {
            return;
        }
        try {
            Class.forName("com.cmgame.x5fit.X5CmGameSdk").getMethod("initX5Sdk", Application.class).invoke(null, application);
        } catch (Exception e) {
            ac.a("X5Helper", e.getMessage());
        }
    }

    public static boolean yz() {
        return mX5InitSuccess;
    }

    public static View aG(Context context) {
        try {
            return (View) Class.forName("com.tencent.smtt.sdk.WebView").getConstructor(Context.class).newInstance(context);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static a cS(View view) {
        if (view == null) {
            return null;
        }
        try {
            return (a) Class.forName("com.cmgame.x5fit.X5WebViewModule", false, view.getClass().getClassLoader()).getConstructor(view.getClass()).newInstance(view);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
