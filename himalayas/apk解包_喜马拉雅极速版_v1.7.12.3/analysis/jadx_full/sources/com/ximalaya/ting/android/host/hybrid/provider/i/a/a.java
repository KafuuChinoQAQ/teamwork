package com.ximalaya.ting.android.host.hybrid.provider.i.a;

import android.content.Context;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.ximalaya.ting.android.framework.g.a.c;
import com.ximalaya.ting.android.host.hybrid.b.d;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.e.g.b;
import com.ximalaya.ting.android.hybridview.f;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a extends b {
    private static String jZ(int i) {
        if (i <= 160 && i > 0) {
            return "mdpi";
        }
        if (i <= 240) {
            return "hdpi";
        }
        return i <= 320 ? "xhdpi" : "xxhdpi";
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    protected static String a(String str, Component component, Context context) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if ("search".equals(str)) {
            return "component_titlebar_search_selector";
        }
        if ("scan".equals(str)) {
            return "component_home_saoyisao_selector";
        }
        if ("share".equals(str)) {
            return "host_image_share";
        }
        if ("more".equals(str)) {
            return "component_titlebar_more_selector";
        }
        if ("camera".equals(str)) {
            return "component_icon_camera";
        }
        if ("buy".equals(str)) {
            return "component_buy_selector";
        }
        if (f.aC(str, "drawable") > 0) {
            return str;
        }
        if (context == null || component == null || TextUtils.isEmpty(str)) {
            return "component_titlebar_more_selector";
        }
        String strA = a(component, str, context);
        return d.hj(strA) ? strA : "component_titlebar_more_selector";
    }

    protected static String b(String str, Component component, Context context) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if ("search".equals(str)) {
            return "component_titlebar_search_selector";
        }
        if ("scan".equals(str)) {
            return "component_icon_nav_saoyisao_normal";
        }
        if ("share".equals(str)) {
            return "host_image_share";
        }
        if ("more".equals(str)) {
            return "component_titlebar_more_selector";
        }
        if ("camera".equals(str)) {
            return "component_icon_camera";
        }
        if ("buy".equals(str)) {
            return "component_icon_shoppingcart_pink_normal";
        }
        if (f.aC(str, "drawable") > 0) {
            return str;
        }
        if (context == null || component == null || TextUtils.isEmpty(str)) {
            return "host_image_share";
        }
        String strA = a(component, str, context);
        return d.hj(strA) ? strA : "host_image_share";
    }

    private static String a(Component component, String str, Context context) {
        int i = 0;
        for (int i2 = 0; i2 < str.length(); i2++) {
            if (str.charAt(i2) == '/' || str.charAt(i2) == '\\') {
                i++;
            }
        }
        if (i > 0) {
            str = str.substring(i, str.length());
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        String absolutePath = context.getFileStreamPath("comps").getAbsolutePath();
        String strAe = absolutePath + "/" + component.getID() + "/" + component.getVersion() + "/res/img/" + jZ(displayMetrics.densityDpi) + "/" + str;
        if (!d.hj(strAe)) {
            strAe = ae(absolutePath + "/" + component.getID() + "/" + component.getVersion() + "/res/img/", str);
        }
        if (f.isDebug()) {
            if (!d.hj(strAe != null ? strAe : "")) {
                c.a(context, "path: " + strAe + " not exist!", 0).show();
            }
        }
        return strAe;
    }

    private static String ae(String str, String str2) {
        String[] strArr = {"mdpi", "hdpi", "xhdpi", "xxhdpi"};
        for (int length = strArr.length - 1; length >= 0; length--) {
            File file = new File(str + strArr[length] + "/" + str2);
            if (file.exists() && file.isFile()) {
                return str + strArr[length] + "/" + str2;
            }
        }
        return "";
    }
}
