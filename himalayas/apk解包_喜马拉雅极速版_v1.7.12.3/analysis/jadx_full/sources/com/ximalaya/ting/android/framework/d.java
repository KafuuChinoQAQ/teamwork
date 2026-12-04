package com.ximalaya.ting.android.framework;

import android.content.Context;
import com.tencent.bugly.crashreport.CrashReport;
import com.umeng.commonsdk.proguard.e;
import com.ximalaya.ting.android.framework.c.h;
import com.ximalaya.ting.android.framework.g.k;
import com.ximalaya.ting.android.opensdk.util.l;
import com.ximalaya.ting.android.opensdk.util.m;
import com.ximalaya.ting.android.player.n;
import java.io.File;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public class d {
    private static d brv;

    public static d Iu() {
        if (brv == null) {
            synchronized (d.class) {
                brv = new d();
            }
        }
        return brv;
    }

    public void bR(Context context) {
        long jCurrentTimeMillis = System.currentTimeMillis() - BaseApplication.startTime;
        com.ximalaya.ting.android.xmutil.d.log("SafeStartManager___crash diff" + (jCurrentTimeMillis / 1000) + e.ap);
        if (jCurrentTimeMillis > 10000) {
            return;
        }
        int iBT = bT(context) + 1;
        com.ximalaya.ting.android.xmutil.d.log("SafeStartManager___crash 第" + iBT + "次");
        com.ximalaya.ting.android.xmutil.d.log("SafeStartManager_________________________________________________");
        m.fr(context).m("crash_times_in_ten", iBT);
    }

    public void bS(Context context) {
        if (System.currentTimeMillis() - BaseApplication.startTime > 10000) {
            com.ximalaya.ting.android.xmutil.d.log("SafeStartManager___resetCrashTimes");
            m.fr(context).m("crash_times_in_ten", 0);
        }
    }

    public void clearCache(Context context) {
        com.ximalaya.ting.android.xmutil.d.log("SafeStartManager___clear cache level" + bT(context));
        switch (bT(context)) {
            case 0:
                break;
            case 1:
                bU(context);
                break;
            case 2:
                bV(context);
                break;
            case 3:
                bW(context);
                break;
            default:
                bU(context);
                bV(context);
                bW(context);
                break;
        }
    }

    public int bT(Context context) {
        return m.fr(context).getInt("crash_times_in_ten", 0);
    }

    private void bU(Context context) {
        m mVarFr = m.fr(context);
        mVarFr.jW("loadingAd_list");
        mVarFr.jW("home_bottom_ad");
        mVarFr.jW("home_pop");
        mVarFr.jW("jingpin_pop");
        com.ximalaya.ting.android.xmutil.d.log("SafeStartManager___广告缓存");
        mVarFr.jW("is_push_all");
        mVarFr.jW("isPush");
        mVarFr.jW("editorPush");
        mVarFr.jW("pushSubscribe");
        mVarFr.jW("pushQura");
        mVarFr.jW("pushLive");
        mVarFr.jW("pushComment");
        com.ximalaya.ting.android.xmutil.d.log("SafeStartManager___推送设置");
        m.fr(context).jW("will_post_dynamic_list");
        m.fr(context).jW("sina_access_token");
        com.ximalaya.ting.android.xmutil.d.log("SafeStartManager___清除听友圈发布动态的缓存");
        new l(context, "recommend_flow_data").clear();
        com.ximalaya.ting.android.xmutil.d.log("SafeStartManager___推荐流缓存清除");
        h.Jv();
        com.ximalaya.ting.android.xmutil.d.log("SafeStartManager___图片缓存");
        bX(context);
        k.A(new File(context.getCacheDir(), n.jr("http://mobile.ximalaya.com/mobile/discovery/v4/recommend")));
        k.A(new File(context.getCacheDir(), n.jr("http://mobile.ximalaya.com/discovery-feed/v3/mix")));
    }

    private void bV(Context context) {
        m mVarFr = m.fr(context);
        mVarFr.jW("loginforesult");
        mVarFr.jW("loginforesult_new");
        mVarFr.jW("account");
        mVarFr.jW("password");
        mVarFr.jW("timeline");
        com.ximalaya.ting.android.xmutil.d.log("SafeStartManager___用户信息");
        com.ximalaya.ting.android.routeservice.service.c.b bVar = (com.ximalaya.ting.android.routeservice.service.c.b) com.ximalaya.ting.android.routeservice.a.arl().x(com.ximalaya.ting.android.routeservice.service.c.b.class);
        if (bVar != null) {
            bVar.JZ();
        }
        com.ximalaya.ting.android.xmutil.d.log("SafeStartManager___清除声音的播放记录");
        mVarFr.jW("history_radio_track_data");
        mVarFr.jW("history_listener_data");
        com.ximalaya.ting.android.xmutil.d.log("SafeStartManager___清除播放历史");
    }

    private void bW(Context context) {
        int iBT = bT(context);
        m.fr(context).clear();
        context.getSharedPreferences("plugin_share_file", 4).edit().clear().apply();
        try {
            File dir = context.getDir("bundle_download", 0);
            if (dir.exists()) {
                k.C(dir);
            }
        } catch (Throwable unused) {
        }
        try {
            File dir2 = context.getDir("dex", 0);
            if (dir2.exists()) {
                k.C(dir2);
            }
        } catch (Throwable unused2) {
        }
        try {
            File dir3 = context.getDir("outdex", 0);
            if (dir3.exists()) {
                k.C(dir3);
            }
        } catch (Throwable unused3) {
        }
        try {
            File dir4 = context.getDir("bundle_dir", 0);
            if (dir4.exists()) {
                k.C(dir4);
            }
        } catch (Throwable unused4) {
        }
        m.fr(context).m("crash_times_in_ten", iBT);
        com.ximalaya.ting.android.xmutil.d.log("SafeStartManager___剩下的所有缓存");
    }

    private void bX(Context context) {
        try {
            Class<?> cls = Class.forName("cn.feng.skin.manager.loader.SkinManager");
            cls.getMethod("clearSkin", Context.class).invoke(cls.getMethod("getInstance", new Class[0]).invoke(null, new Object[0]), context);
            Class.forName("com.ximalaya.ting.android.host.data.model.setting.SkinInfo").getMethod("clear", Context.class).invoke(null, context);
        } catch (ClassNotFoundException e) {
            CrashReport.postCatchedException(e);
        } catch (IllegalAccessException e2) {
            CrashReport.postCatchedException(e2);
        } catch (NoSuchMethodException e3) {
            CrashReport.postCatchedException(e3);
        } catch (InvocationTargetException e4) {
            CrashReport.postCatchedException(e4);
        }
    }
}
