package com.ximalaya.ting.android.host.util;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.host.activity.LockScreenActivity;
import com.ximalaya.ting.android.opensdk.model.PlayableModel;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.MixTrack;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    public static void ea(Context context) {
    }

    public static void az(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str) || com.ximalaya.ting.android.opensdk.player.a.eS(context) == null) {
            com.ximalaya.ting.android.xmutil.d.d("LockScreenUtil", "context or action or XmPlayerManager null exception");
            return;
        }
        if (Zv()) {
            return;
        }
        if (Build.VERSION.SDK_INT < 29 || eb(context)) {
            com.ximalaya.ting.android.opensdk.player.a aVarES = com.ximalaya.ting.android.opensdk.player.a.eS(context);
            boolean z = (aVarES.alh() instanceof Track) && aVarES.isPlaying();
            boolean z2 = aVarES.alL() && aVarES.alK() != null;
            if (!z2 && !z) {
                com.ximalaya.ting.android.xmutil.d.d("LockScreenUtil", "!mixPlayServiceOk && !playServiceOk is true mixPlayServiceOk: " + z2 + ", playServiceOk: " + z);
                return;
            }
            if (z) {
                PlayableModel playableModelAlh = aVarES.alh();
                if (!(playableModelAlh instanceof Track)) {
                    com.ximalaya.ting.android.xmutil.d.d("LockScreenUtil", "playableModel instanceof Track is false");
                    return;
                }
                if (!"track".equals(playableModelAlh.getKind())) {
                    com.ximalaya.ting.android.xmutil.d.d("LockScreenUtil", "playableModel.getKind() is not PlayableModel.KIND_TRACK");
                    return;
                }
                Track track = (Track) playableModelAlh;
                if (track.getType() == 4 || track.getType() == 2) {
                    com.ximalaya.ting.android.xmutil.d.d("LockScreenUtil", "track.getType() is Track.TYPE_DUBSHOW or Track.TYPE_LIVE " + track.getType());
                    return;
                }
                if (TextUtils.isEmpty(track.getTrackTitle()) || TextUtils.isEmpty(track.getCoverUrlLarge())) {
                    com.ximalaya.ting.android.xmutil.d.d("LockScreenUtil", "track.getTrackTitle() or track.getCoverUrlLarge() null exception");
                    return;
                }
            }
            if (z2) {
                MixTrack mixTrackAlK = aVarES.alK();
                if (TextUtils.isEmpty(mixTrackAlK.getCoverUrl()) || TextUtils.isEmpty(mixTrackAlK.getTitle())) {
                    com.ximalaya.ting.android.xmutil.d.d("LockScreenUtil", "mixTrack.getCoverUrl() or mixTrack.getTitle() null exception");
                    return;
                }
            }
            ea(context);
            if ("android.intent.action.SCREEN_OFF".equals(str)) {
                com.ximalaya.ting.android.xmutil.d.d("LockScreenUtil", "Intent.ACTION_SCREEN_OFF startLockScreenActivity " + System.currentTimeMillis());
                jC(str);
            }
            if ("android.intent.action.SCREEN_ON".equals(str)) {
                com.ximalaya.ting.android.xmutil.d.d("LockScreenUtil", "Intent.ACTION_SCREEN_ON startLockScreenActivity " + System.currentTimeMillis());
                jC(str);
            }
        }
    }

    public static boolean Zv() {
        String upperCase = Build.MANUFACTURER.toUpperCase(Locale.US);
        return !TextUtils.isEmpty(upperCase) && upperCase.contains("MEIZU");
    }

    private static void jC(String str) {
        Context myApplicationContext = null;
        try {
            if (BaseApplication.getMainActivity() != null) {
                myApplicationContext = BaseApplication.getMainActivity();
            } else if (BaseApplication.getTopActivity() != null) {
                myApplicationContext = BaseApplication.getTopActivity();
            } else if (BaseApplication.getMyApplicationContext() != null) {
                myApplicationContext = BaseApplication.getMyApplicationContext();
            }
            if (myApplicationContext == null) {
                return;
            }
            Intent intent = new Intent(myApplicationContext, (Class<?>) LockScreenActivity.class);
            intent.setPackage("com.ximalaya.ting.lite");
            intent.addFlags(814415876);
            PendingIntent activity = PendingIntent.getActivity(myApplicationContext, 0, intent, 0);
            com.ximalaya.ting.android.xmutil.d.d("LockScreenUtil", "pendingIntent.send() " + System.currentTimeMillis());
            activity.send();
        } catch (Exception e) {
            com.ximalaya.ting.android.xmutil.d.e("LockScreenUtil", "startLockScreenActivity exception -> cause: " + e.getCause() + ", message: " + e.getMessage());
        }
    }

    public static boolean eb(Context context) {
        if (context != null && Build.VERSION.SDK_INT >= 23) {
            return Settings.canDrawOverlays(context);
        }
        return false;
    }

    public static void ec(Context context) {
        if (Build.VERSION.SDK_INT >= 23) {
            try {
                Intent intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION");
                intent.setFlags(268435456);
                intent.setData(Uri.parse("package:" + context.getPackageName()));
                context.startActivity(intent);
            } catch (Exception e) {
                com.ximalaya.ting.android.xmutil.d.e(e);
            }
        }
    }
}
