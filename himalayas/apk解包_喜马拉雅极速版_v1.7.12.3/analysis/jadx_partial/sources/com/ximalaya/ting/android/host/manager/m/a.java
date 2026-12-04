package com.ximalaya.ting.android.host.manager.m;

import android.R;
import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.support.v4.app.o;
import com.coloros.mcssdk.mode.CommandMessage;
import com.google.gson.n;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.framework.fragment.BaseFragment;
import com.ximalaya.ting.android.framework.g.u;
import com.ximalaya.ting.android.host.activity.MainActivity;
import com.ximalaya.ting.android.host.fragment.web.nativeweb.NativeHybridFragment;
import com.ximalaya.ting.android.host.manager.a.c;
import com.ximalaya.ting.android.host.manager.login.model.LoginInfoModelNew;
import com.ximalaya.ting.android.host.xdcs.a.b;
import com.ximalaya.ting.lite.main.model.album.h;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    public static void WA() {
        LoginInfoModelNew loginInfoModelNewSL;
        Activity topActivity = BaseApplication.getTopActivity();
        if (topActivity == null) {
            return;
        }
        HashMap map = new HashMap();
        n nVar = new n();
        nVar.r("system", "Android");
        nVar.r(com.ximalaya.ting.android.hybridview.e.a.cHK, u.cA(topActivity));
        if (c.SI() && (loginInfoModelNewSL = c.SH().SL()) != null) {
            nVar.r("isVip", loginInfoModelNewSL.isVip() ? "是" : "否");
            map.put("tel", loginInfoModelNewSL.getMobile());
            map.put("uname", loginInfoModelNewSL.getNickname());
            map.put("partnerId", loginInfoModelNewSL.getUid() + "");
        }
        map.put(CommandMessage.PARAMS, nVar.toString());
        map.put("titleFlag", "2");
        map.put("customTitle", "在线客服");
        map.put(b.MODULE_TYPE, "2");
        map.put(h.RECOMMEND_TARGET_GROUP_ID, "0881216cf21a480c9fadfd65824130cf");
        Bundle bundle = new Bundle();
        bundle.putString("extra_url", g("https://www.sobot.com/chat/h5/index.html?sysNum=5d7fe6fbeb72499f9c562f24d6401a50", map));
        bundle.putBoolean("fit_soft_keyboard", true);
        if (topActivity instanceof MainActivity) {
            ((MainActivity) topActivity).a(NativeHybridFragment.class, bundle);
            return;
        }
        if (!(topActivity instanceof FragmentActivity) || topActivity.isFinishing()) {
            return;
        }
        if (Build.VERSION.SDK_INT < 17 || !topActivity.isDestroyed()) {
            BaseFragment baseFragmentH = NativeHybridFragment.H(bundle);
            o oVarFK = ((FragmentActivity) topActivity).getSupportFragmentManager().fK();
            oVarFK.a(R.id.content, baseFragmentH);
            oVarFK.X(null);
            oVarFK.commitAllowingStateLoss();
        }
    }

    private static String g(String str, Map<String, String> map) {
        if (map == null) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str);
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            sb.append("&");
            sb.append(key);
            sb.append("=");
            sb.append(value);
        }
        return sb.toString();
    }
}
