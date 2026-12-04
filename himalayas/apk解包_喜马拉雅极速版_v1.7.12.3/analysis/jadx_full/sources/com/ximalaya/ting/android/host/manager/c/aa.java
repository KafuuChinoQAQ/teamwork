package com.ximalaya.ting.android.host.manager.c;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.tencent.smtt.sdk.WebView;
import com.ximalaya.ting.android.host.activity.MainActivity;
import com.ximalaya.ting.android.host.fragment.web.nativeweb.NativeHybridFragment;

/* JADX INFO: loaded from: classes2.dex */
public class aa {
    public static long bYd;
    public static boolean bYe;
    public static String bYf;
    public static String bYg;

    public static void l(MainActivity mainActivity) {
        if (TextUtils.isEmpty(bYg)) {
            return;
        }
        a(mainActivity, bYg);
    }

    private static void a(MainActivity mainActivity, String str) {
        if (mainActivity == null || mainActivity.isFinishing()) {
            return;
        }
        if (str.startsWith("iting://")) {
            try {
                com.ximalaya.ting.android.host.manager.bundleframework.route.a.i.UU().UF().a(mainActivity, Uri.parse(str));
                bYg = null;
                return;
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        if (str.startsWith("http")) {
            Bundle bundle = new Bundle();
            bundle.putString("extra_url", str);
            mainActivity.a(NativeHybridFragment.H(bundle), (View) null);
            bYg = null;
            return;
        }
        if (str.startsWith(WebView.SCHEME_TEL) || str.startsWith(WebView.SCHEME_MAILTO) || str.startsWith("sms:")) {
            try {
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(Uri.parse(str));
                mainActivity.startActivity(intent);
                bYg = null;
            } catch (ActivityNotFoundException e2) {
                e2.printStackTrace();
            }
        }
    }
}
