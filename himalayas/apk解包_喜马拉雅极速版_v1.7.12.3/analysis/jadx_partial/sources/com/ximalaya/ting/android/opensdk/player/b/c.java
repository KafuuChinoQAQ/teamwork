package com.ximalaya.ting.android.opensdk.player.b;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.support.v4.app.w;
import android.text.TextUtils;
import android.widget.RemoteViews;
import com.ximalaya.ting.android.opensdk.model.PlayableModel;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.opensdk.player.receive.PlayerReceiver;
import com.ximalaya.ting.android.opensdk.player.service.XmPlayerService;
import com.ximalaya.ting.android.opensdk.player.service.f;
import com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.MixTrack;
import com.ximalaya.ting.android.xmutil.d;
import com.ximalaya.ting.android.xmutil.e;

/* JADX INFO: loaded from: classes.dex */
public class c {
    private static c cMM = null;
    private static String cMO = "点击收听";
    public static String cMP;
    private RemoteViews cMB;
    private RemoteViews cMC;
    private PendingIntent cMD;
    private PendingIntent cME;
    private PendingIntent cMF;
    private PendingIntent cMG;
    private PendingIntent cMH;
    private PendingIntent cMI;
    private PendingIntent cMJ;
    private PendingIntent cMK;
    private Resources cML;
    private Class cMN;
    private Notification cMR;
    private Context mContext;
    private String packageName;
    private int version = Build.VERSION.SDK_INT;
    private int cMQ = 2;
    private a cMS = new a();
    private Handler mHandler = new Handler(Looper.getMainLooper());

    private c(Context context) {
        this.packageName = "";
        this.mContext = context;
        this.cML = context.getResources();
        this.packageName = this.mContext.getPackageName();
    }

    public <T> Notification a(Context context, Class<T> cls, int i) {
        d(null);
        g(null);
        c(null);
        h(null);
        this.cMN = cls;
        this.cMQ = 2;
        if (amy()) {
            return fb(context);
        }
        return a(context, cls);
    }

    public Notification amx() {
        return this.cMR;
    }

    public void a(NotificationManager notificationManager, int i) {
        if (this.cMR == null) {
            return;
        }
        boolean z = XmPlayerService.anZ() != null && XmPlayerService.anZ().isPlaying();
        if (!amy() || z) {
            a(notificationManager, this.cMR, i);
        }
    }

    public void a(NotificationManager notificationManager, Notification notification, int i) {
        Track track;
        if (notification == null) {
            return;
        }
        if (!this.cMS.cNi) {
            boolean z = false;
            XmPlayerService xmPlayerServiceAnZ = XmPlayerService.anZ();
            if (xmPlayerServiceAnZ != null && (track = (Track) xmPlayerServiceAnZ.aoh().anp()) != null && track.getType() == 4) {
                z = true;
            }
            if (z) {
                return;
            }
        }
        this.cMR = notification;
        try {
            notificationManager.notify(i, notification);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static boolean amy() {
        return (amz() || amB()) && Build.VERSION.SDK_INT >= 21;
    }

    public static boolean amz() {
        return "and-d8".equals(cMP) && amA();
    }

    public static boolean amA() {
        String str = Build.BRAND;
        return !TextUtils.isEmpty(str) && str.toLowerCase().contains("oppo");
    }

    public static boolean amB() {
        int i;
        try {
            i = Integer.parseInt(com.ximalaya.ting.android.xmutil.a.getSystemProperty("ro.miui.ui.version.code", "7"));
        } catch (Exception e) {
            e.printStackTrace();
            i = 0;
        }
        return e.ato() || (i >= 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public <T> Notification fb(Context context) {
        d.i("XmNotificationCreater", "createMediaStyleNotification invoked");
        w.c cVarEW = com.ximalaya.ting.android.opensdk.player.b.a.eW(context);
        Intent intent = new Intent(context, (Class<?>) this.cMN);
        intent.putExtra("notification_entry", "com.ximalaya.ting.android.EXTRY_NOTIFICATION_TO_MAINACTIVITY");
        cVarEW.a(PendingIntent.getActivity(context, 0, intent, 134217728)).e(TextUtils.isEmpty(this.cMS.cMY) ? cMO : this.cMS.cMY).f(TextUtils.isEmpty(this.cMS.nickName) ? "暂无播放内容" : this.cMS.nickName).d(this.cMS.cMZ).bl(aP(Build.VERSION.SDK_INT >= 21 ? "notification_icon" : "notification_ting", "drawable"));
        if (!this.cMS.cNi) {
            if (XmPlayerService.anZ() != null) {
                cVarEW.P(XmPlayerService.anZ().isPlaying());
            }
        } else if (com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.b.aoD() != null) {
            cVarEW.P(com.ximalaya.ting.android.opensdk.player.simplePlayer.mixplay.b.aoD().aoC());
        }
        if (Build.VERSION.SDK_INT >= 21 && !this.cMS.cNh) {
            b(cVarEW);
            cVarEW.a(new android.support.v4.media.a.a.C0020a().i(1, 2, 3));
        }
        if (Build.VERSION.SDK_INT >= 16) {
            cVarEW.bn(2);
        }
        if (Build.VERSION.SDK_INT >= 17) {
            cVarEW.O(true);
        }
        if (Build.VERSION.SDK_INT >= 16) {
            return cVarEW.build();
        }
        return cVarEW.getNotification();
    }

    private int b(w.c cVar) {
        int i;
        int i2;
        String str;
        int i3;
        int i4;
        boolean zAto = e.ato();
        if (this.cMQ == 1) {
            if (this.cMH == null) {
                amC();
            }
            if (this.cMH != null) {
                cVar.a(com.ximalaya.ting.android.opensdk.a.C0274a.notify_btn_media_style_list_selector, "播放列表", this.cMH);
            }
        } else {
            if (this.cMK == null) {
                f(null);
            }
            if (this.cMK != null) {
                cVar.a(zAto ? com.ximalaya.ting.android.opensdk.a.C0274a.notify_btn_media_style_less_selector : com.ximalaya.ting.android.opensdk.a.C0274a.bg_white_notify_btn_media_style_less_selector, "减15s", this.cMK);
            }
        }
        if (this.cMF == null) {
            g(null);
        }
        if (this.cMF != null) {
            if (this.cMS.cNb) {
                i4 = zAto ? com.ximalaya.ting.android.opensdk.a.C0274a.reflect_ic_notification_previous_for_media_style_disable : com.ximalaya.ting.android.opensdk.a.C0274a.bg_whrite_reflect_ic_notification_previous_for_media_style_disable_new;
            } else {
                i4 = zAto ? com.ximalaya.ting.android.opensdk.a.C0274a.reflect_ic_notification_previous_for_media_style : com.ximalaya.ting.android.opensdk.a.C0274a.bg_whrite_reflect_ic_notification_previous_for_media_style_new;
            }
            cVar.a(i4, "上一首", this.cMF);
            i = 1;
        } else {
            i = 0;
        }
        if (this.cMS.bKn) {
            i2 = zAto ? com.ximalaya.ting.android.opensdk.a.C0274a.reflect_ic_notification_play_for_media_style : com.ximalaya.ting.android.opensdk.a.C0274a.bg_whrite_reflect_ic_notification_play_for_media_style_new;
            str = "播放";
        } else {
            i2 = zAto ? com.ximalaya.ting.android.opensdk.a.C0274a.reflect_ic_notification_pause_for_media_style : com.ximalaya.ting.android.opensdk.a.C0274a.bg_whrite_reflect_ic_notification_pause_for_media_style_new;
            str = "暂停";
        }
        if (this.cMD == null) {
            c(null);
        }
        PendingIntent pendingIntent = this.cMD;
        if (pendingIntent != null) {
            cVar.a(i2, str, pendingIntent);
        }
        if (this.cME == null) {
            d(null);
        }
        if (this.cME != null) {
            if (this.cMS.cNc) {
                i3 = zAto ? com.ximalaya.ting.android.opensdk.a.C0274a.reflect_ic_notification_next_for_media_style_disable : com.ximalaya.ting.android.opensdk.a.C0274a.bg_whrite_reflect_ic_notification_next_for_media_style_disable_new;
            } else {
                i3 = zAto ? com.ximalaya.ting.android.opensdk.a.C0274a.reflect_ic_notification_next_for_media_style : com.ximalaya.ting.android.opensdk.a.C0274a.bg_whrite_reflect_ic_notification_next_for_media_style_new;
            }
            cVar.a(i3, str, this.cME);
        }
        if (this.cMQ == 1) {
            if (this.cMI == null) {
                amD();
            }
            if (this.cMI != null) {
                cVar.a(com.ximalaya.ting.android.opensdk.a.C0274a.notify_btn_sign_in_selector, "签到", this.cMI);
            }
        } else {
            if (this.cMJ == null) {
                e(null);
            }
            if (this.cMJ != null) {
                cVar.a(zAto ? com.ximalaya.ting.android.opensdk.a.C0274a.notify_btn_media_style_plus_selector : com.ximalaya.ting.android.opensdk.a.C0274a.bg_white_notify_btn_media_style_plus_selector, "加15s", this.cMJ);
            }
        }
        return i;
    }

    public static c fc(Context context) {
        if (cMM == null) {
            synchronized (c.class) {
                if (cMM == null) {
                    cMM = new c(context.getApplicationContext());
                }
            }
        }
        return cMM;
    }

    public void c(PendingIntent pendingIntent) {
        if (pendingIntent == null) {
            Intent intent = new Intent("com.ximalaya.ting.lite".equals(this.packageName) ? "com.ximalaya.ting.android.ACTION_CONTROL_START_PAUSE_MAIN" : "com.ximalaya.ting.android.ACTION_CONTROL_START_PAUSE");
            intent.putExtra("from_notification", true);
            intent.setClass(this.mContext, PlayerReceiver.class);
            this.cMD = PendingIntent.getBroadcast(this.mContext, 0, intent, 134217728);
            return;
        }
        this.cMD = pendingIntent;
    }

    public void d(PendingIntent pendingIntent) {
        if (pendingIntent == null) {
            Intent intent = new Intent("com.ximalaya.ting.lite".equals(this.packageName) ? "com.ximalaya.ting.android.ACTION_CONTROL_PLAY_NEXT_MAIN" : "com.ximalaya.ting.android.ACTION_CONTROL_PLAY_NEXT");
            intent.putExtra("from_notification", true);
            intent.setClass(this.mContext, PlayerReceiver.class);
            this.cME = PendingIntent.getBroadcast(this.mContext, 0, intent, 134217728);
            return;
        }
        this.cME = pendingIntent;
    }

    private void amC() {
        Class cls;
        if (this.cMH != null || (cls = this.cMN) == null) {
            return;
        }
        Intent intent = new Intent(this.mContext, (Class<?>) cls);
        intent.setAction("com.ximalaya.ting.android.ACTION_SHOW_LIST");
        intent.putExtra("notification_entry", "com.ximalaya.ting.android.EXTRY_NOTIFICATION_TO_MAINACTIVITY");
        this.cMH = PendingIntent.getActivity(this.mContext, 0, intent, 134217728);
    }

    private void amD() {
        Class cls;
        if (this.cMI != null || (cls = this.cMN) == null) {
            return;
        }
        Intent intent = new Intent(this.mContext, (Class<?>) cls);
        intent.setAction("com.ximalaya.ting.android.ACTION_SHOW_SIGNIN");
        intent.putExtra("notification_entry", "com.ximalaya.ting.android.EXTRY_NOTIFICATION_TO_MAINACTIVITY");
        this.cMI = PendingIntent.getActivity(this.mContext, 0, intent, 134217728);
    }

    private void e(PendingIntent pendingIntent) {
        if (pendingIntent == null) {
            Intent intent = new Intent("com.ximalaya.ting.lite".equals(this.packageName) ? "com.ximalaya.ting.android.ACTION_PLUS_TIME_MAIN" : "com.ximalaya.ting.android.ACTION_PLUS_TIME");
            intent.putExtra("from_notification", true);
            intent.setClass(this.mContext, PlayerReceiver.class);
            this.cMJ = PendingIntent.getBroadcast(this.mContext, 0, intent, 134217728);
            return;
        }
        this.cMJ = pendingIntent;
    }

    private void f(PendingIntent pendingIntent) {
        if (pendingIntent == null) {
            Intent intent = new Intent("com.ximalaya.ting.lite".equals(this.packageName) ? "com.ximalaya.ting.android.ACTION_LESS_TIME_MAIN" : "com.ximalaya.ting.android.ACTION_LESS_TIME");
            intent.putExtra("from_notification", true);
            intent.setClass(this.mContext, PlayerReceiver.class);
            this.cMK = PendingIntent.getBroadcast(this.mContext, 0, intent, 134217728);
            return;
        }
        this.cMK = pendingIntent;
    }

    public void g(PendingIntent pendingIntent) {
        if (pendingIntent == null) {
            Intent intent = new Intent("com.ximalaya.ting.lite".equals(this.packageName) ? "com.ximalaya.ting.android.ACTION_CONTROL_PLAY_PRE_MAIN" : "com.ximalaya.ting.android.ACTION_CONTROL_PLAY_PRE");
            intent.putExtra("from_notification", true);
            intent.setClass(this.mContext, PlayerReceiver.class);
            this.cMF = PendingIntent.getBroadcast(this.mContext, 0, intent, 134217728);
            return;
        }
        this.cMF = pendingIntent;
    }

    public void h(PendingIntent pendingIntent) {
        if (pendingIntent == null) {
            Intent intent = new Intent("com.ximalaya.ting.lite".equals(this.packageName) ? "com.ximalaya.ting.android.ACTION_CLOSE_MAIN" : "com.ximalaya.ting.android.ACTION_CLOSE");
            intent.setClass(this.mContext, PlayerReceiver.class);
            intent.putExtra("from_notification", true);
            this.cMG = PendingIntent.getBroadcast(this.mContext, 0, intent, 134217728);
            return;
        }
        this.cMG = pendingIntent;
    }

    private boolean amE() {
        return this.version >= 16;
    }

    public static w.c a(Context context, w.c cVar) {
        return cVar.bl(context.getResources().getIdentifier(Build.VERSION.SDK_INT >= 21 ? "notification_icon" : "notification_ting", "drawable", context.getPackageName()));
    }

    public <T> Notification a(Context context, Class<T> cls) {
        d.i("XmNotificationCreater", "createNotification invoked");
        boolean zEY = b.eY(context);
        this.cMC = q(context, zEY);
        this.cMB = r(context, zEY);
        a(zEY, this.cMC, this.cMB);
        w.c cVarEW = com.ximalaya.ting.android.opensdk.player.b.a.eW(context);
        Intent intent = new Intent(context, (Class<?>) cls);
        intent.putExtra("notification_entry", "com.ximalaya.ting.android.EXTRY_NOTIFICATION_TO_MAINACTIVITY");
        cVarEW.a(PendingIntent.getActivity(context, 0, intent, 134217728)).e(cMO).f("暂无播放内容").P(true).bl(aP(Build.VERSION.SDK_INT >= 21 ? "notification_icon" : "notification_ting", "drawable"));
        if (Build.VERSION.SDK_INT >= 16) {
            cVarEW.bn(2);
        }
        if (Build.VERSION.SDK_INT >= 24) {
            cVarEW.a(this.cMB);
            cVarEW.b(this.cMC);
        }
        Notification notificationBuild = null;
        if (Build.VERSION.SDK_INT >= 16) {
            try {
                notificationBuild = cVarEW.build();
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            notificationBuild = cVarEW.getNotification();
        }
        if (Build.VERSION.SDK_INT < 24 && notificationBuild != null) {
            notificationBuild.contentView = this.cMB;
            if (Build.VERSION.SDK_INT >= 16) {
                notificationBuild.bigContentView = this.cMC;
            }
        }
        return notificationBuild;
    }

    private RemoteViews q(Context context, boolean z) {
        RemoteViews remoteViews;
        if (!amE()) {
            return null;
        }
        if (z) {
            remoteViews = new RemoteViews(context.getPackageName(), com.ximalaya.ting.android.opensdk.a.c.view_notify_dark_play_big);
        } else {
            remoteViews = new RemoteViews(context.getPackageName(), com.ximalaya.ting.android.opensdk.a.c.view_notify_light_play_big);
        }
        if (this.cMF == null) {
            g(null);
        }
        if (this.cMF != null) {
            remoteViews.setOnClickPendingIntent(com.ximalaya.ting.android.opensdk.a.b.tsdk_iv_notify_pre, this.cMF);
        }
        if (this.cMG == null) {
            h(null);
        }
        if (this.cMG != null) {
            remoteViews.setOnClickPendingIntent(com.ximalaya.ting.android.opensdk.a.b.tsdk_iv_notify_close, this.cMG);
        }
        if (this.cMD == null) {
            c(null);
        }
        if (this.cMD != null) {
            remoteViews.setOnClickPendingIntent(com.ximalaya.ting.android.opensdk.a.b.tsdk_iv_notify_play_or_pause, this.cMD);
        }
        if (this.cME == null) {
            d(null);
        }
        if (this.cME != null) {
            remoteViews.setOnClickPendingIntent(com.ximalaya.ting.android.opensdk.a.b.tsdk_iv_notify_next, this.cME);
        }
        if (this.cMQ == 1) {
            amC();
            if (this.cMH != null) {
                remoteViews.setOnClickPendingIntent(com.ximalaya.ting.android.opensdk.a.b.tsdk_iv_notify_list, this.cMH);
            }
            amD();
            if (this.cMI != null) {
                remoteViews.setOnClickPendingIntent(com.ximalaya.ting.android.opensdk.a.b.tsdk_notify_signin_iv, this.cMI);
            }
        } else {
            e(null);
            if (this.cMJ != null) {
                remoteViews.setViewVisibility(com.ximalaya.ting.android.opensdk.a.b.tsdk_iv_notify_list, 8);
                remoteViews.setViewVisibility(com.ximalaya.ting.android.opensdk.a.b.tsdk_notify_plus_iv, 0);
                remoteViews.setOnClickPendingIntent(com.ximalaya.ting.android.opensdk.a.b.tsdk_notify_plus_iv, this.cMJ);
            }
            f(null);
            if (this.cMK != null) {
                remoteViews.setViewVisibility(com.ximalaya.ting.android.opensdk.a.b.tsdk_notify_signin_iv, 8);
                remoteViews.setViewVisibility(com.ximalaya.ting.android.opensdk.a.b.tsdk_notify_less_iv, 0);
                remoteViews.setOnClickPendingIntent(com.ximalaya.ting.android.opensdk.a.b.tsdk_notify_less_iv, this.cMK);
            }
        }
        if (this.cMS.cNh) {
            remoteViews.setViewVisibility(com.ximalaya.ting.android.opensdk.a.b.tsdk_notify_container_ll, 8);
        } else {
            remoteViews.setViewVisibility(com.ximalaya.ting.android.opensdk.a.b.tsdk_notify_container_ll, 0);
        }
        return remoteViews;
    }

    private RemoteViews r(Context context, boolean z) {
        RemoteViews remoteViews;
        if (z) {
            remoteViews = new RemoteViews(context.getPackageName(), com.ximalaya.ting.android.opensdk.a.c.view_notify_dark_play);
        } else {
            remoteViews = new RemoteViews(context.getPackageName(), com.ximalaya.ting.android.opensdk.a.c.view_notify_light_play);
        }
        if (this.cMD == null) {
            c(null);
        }
        if (this.cMD != null) {
            remoteViews.setOnClickPendingIntent(com.ximalaya.ting.android.opensdk.a.b.tsdk_iv_notify_play_or_pause, this.cMD);
        }
        if (this.cMF == null) {
            g(null);
        }
        if (this.cMF != null) {
            remoteViews.setOnClickPendingIntent(com.ximalaya.ting.android.opensdk.a.b.tsdk_iv_notify_pre, this.cMF);
        }
        if (this.cME == null) {
            d(null);
        }
        if (this.cME != null) {
            remoteViews.setOnClickPendingIntent(com.ximalaya.ting.android.opensdk.a.b.tsdk_iv_notify_next, this.cME);
        }
        if (this.cMG == null) {
            h(null);
        }
        if (this.cMG != null) {
            remoteViews.setOnClickPendingIntent(com.ximalaya.ting.android.opensdk.a.b.tsdk_iv_notify_close, this.cMG);
        }
        if (this.cMQ == 1) {
            amC();
            if (this.cMH != null) {
                remoteViews.setOnClickPendingIntent(com.ximalaya.ting.android.opensdk.a.b.tsdk_iv_notify_list, this.cMH);
            }
            amD();
            if (this.cMI != null) {
                remoteViews.setOnClickPendingIntent(com.ximalaya.ting.android.opensdk.a.b.tsdk_notify_signin_iv, this.cMI);
            }
        } else {
            e(null);
            if (this.cMJ != null) {
                remoteViews.setViewVisibility(com.ximalaya.ting.android.opensdk.a.b.tsdk_iv_notify_list, 8);
                remoteViews.setViewVisibility(com.ximalaya.ting.android.opensdk.a.b.tsdk_notify_plus_iv, 0);
                remoteViews.setOnClickPendingIntent(com.ximalaya.ting.android.opensdk.a.b.tsdk_notify_plus_iv, this.cMJ);
            }
            f(null);
            if (this.cMK != null) {
                remoteViews.setViewVisibility(com.ximalaya.ting.android.opensdk.a.b.tsdk_notify_signin_iv, 8);
                remoteViews.setViewVisibility(com.ximalaya.ting.android.opensdk.a.b.tsdk_notify_less_iv, 0);
                remoteViews.setOnClickPendingIntent(com.ximalaya.ting.android.opensdk.a.b.tsdk_notify_less_iv, this.cMK);
            }
        }
        if (this.cMS.cNh) {
            remoteViews.setViewVisibility(com.ximalaya.ting.android.opensdk.a.b.tsdk_notify_container_ll, 8);
        } else {
            remoteViews.setViewVisibility(com.ximalaya.ting.android.opensdk.a.b.tsdk_notify_container_ll, 0);
        }
        return remoteViews;
    }

    private int aP(String str, String str2) {
        return this.cML.getIdentifier(str, str2, this.mContext.getPackageName());
    }

    public void a(NotificationManager notificationManager, Notification notification, int i, boolean z, boolean z2) {
        if (notification == null) {
            return;
        }
        a aVar = this.cMS;
        aVar.cNa = z;
        aVar.bKn = true;
        aVar.cNi = z2;
        if (amy()) {
            a(notificationManager, fb(this.mContext), i);
            return;
        }
        this.cMC = q(this.mContext, z);
        if (Build.VERSION.SDK_INT >= 16) {
            notification.bigContentView = this.cMC;
        }
        this.cMB = r(this.mContext, z);
        notification.contentView = this.cMB;
        try {
            a(this.cMS, notificationManager, notification, i);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void a(NotificationManager notificationManager, Notification notification, int i, boolean z, boolean z2, boolean z3) {
        if (notification == null) {
            return;
        }
        a aVar = this.cMS;
        aVar.cNa = z;
        aVar.bKn = false;
        aVar.cNh = z2;
        aVar.cNi = z3;
        if (amy()) {
            a(notificationManager, fb(this.mContext), i);
            return;
        }
        this.cMC = q(this.mContext, z);
        if (Build.VERSION.SDK_INT >= 16) {
            notification.bigContentView = this.cMC;
        }
        this.cMB = r(this.mContext, z);
        notification.contentView = this.cMB;
        a(this.cMS, notificationManager, notification, i);
    }

    private void a(RemoteViews remoteViews, int i, int i2, int i3, int i4, int i5, boolean z, boolean z2) {
        if (!amE() || this.cMB == null) {
            return;
        }
        if (z) {
            i2 = z2 ? i5 : i3;
        } else if (z2) {
            i2 = i4;
        }
        try {
            remoteViews.setImageViewResource(i, i2);
            if (z) {
                remoteViews.setOnClickPendingIntent(i, null);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void a(f fVar, final NotificationManager notificationManager, final Notification notification, final int i, boolean z) {
        if (notification == null) {
            return;
        }
        PlayableModel playableModelAnp = fVar.anp();
        String albumTitle = null;
        if (playableModelAnp != null && notificationManager != null) {
            Track track = (Track) playableModelAnp;
            String trackTitle = track.getTrackTitle();
            if (TextUtils.isEmpty(trackTitle)) {
                trackTitle = "";
            }
            if ("track".equals(playableModelAnp.getKind()) && track.getAlbum() != null) {
                albumTitle = track.getAlbum().getAlbumTitle();
            }
            if ("track".equals(playableModelAnp.getKind())) {
                a aVar = this.cMS;
                aVar.cNd = false;
                aVar.cNf = false;
                aVar.cNe = false;
                aVar.cNg = false;
                aVar.cNh = false;
            } else {
                a aVar2 = this.cMS;
                aVar2.cNd = true;
                aVar2.cNf = true;
                aVar2.cNe = true;
                aVar2.cNg = true;
                aVar2.cNh = true;
            }
            if (TextUtils.isEmpty(albumTitle)) {
                albumTitle = "";
            }
            a aVar3 = this.cMS;
            aVar3.cMY = trackTitle;
            aVar3.nickName = albumTitle;
            aVar3.cNa = z;
            if (fVar != null && fVar.alo() != null && fVar.alo().size() > 0) {
                int iAmO = fVar.amO();
                int size = fVar.alo().size();
                if (playableModelAnp instanceof Track) {
                    if (iAmO == 0) {
                        a aVar4 = this.cMS;
                        aVar4.cNb = true;
                        if (size == 1) {
                            aVar4.cNc = true;
                        } else {
                            aVar4.cNc = false;
                        }
                    } else if (iAmO == size - 1) {
                        a aVar5 = this.cMS;
                        aVar5.cNc = true;
                        if (size >= 2) {
                            aVar5.cNb = false;
                        } else {
                            aVar5.cNb = true;
                        }
                    } else {
                        a aVar6 = this.cMS;
                        aVar6.cNb = false;
                        aVar6.cNc = false;
                    }
                }
            }
            int iD = d(this.mContext, 64.0f);
            if (amE()) {
                iD = d(this.mContext, 110.0f);
            }
            com.ximalaya.ting.android.opensdk.util.e.a(this.mContext, track, iD, iD, new com.ximalaya.ting.android.opensdk.util.e.b() { // from class: com.ximalaya.ting.android.opensdk.player.b.c.1
                @Override // com.ximalaya.ting.android.opensdk.util.e.b
                public void p(Bitmap bitmap) {
                    c.this.cMS.cMZ = bitmap;
                    if (c.amy()) {
                        c cVar = c.this;
                        c.this.a(notificationManager, cVar.fb(cVar.mContext), i);
                    } else {
                        c cVar2 = c.this;
                        cVar2.a(cVar2.cMS, notificationManager, notification, i);
                    }
                }
            });
        } else {
            a aVar7 = this.cMS;
            aVar7.cMY = "暂无播放内容";
            aVar7.nickName = cMO;
            aVar7.cNa = z;
            aVar7.bKn = true;
            aVar7.cMZ = null;
            aVar7.cNc = true;
            aVar7.cNb = true;
            aVar7.cNd = true;
            aVar7.cNg = true;
            aVar7.cNe = true;
            aVar7.cNf = true;
        }
        if (amy()) {
            if (notificationManager != null) {
                a(notificationManager, fb(this.mContext), i);
                return;
            }
            return;
        }
        this.cMC = q(this.mContext, z);
        if (amE() && Build.VERSION.SDK_INT >= 16) {
            notification.bigContentView = this.cMC;
        }
        this.cMB = r(this.mContext, z);
        notification.contentView = this.cMB;
        a(this.cMS, notificationManager, notification, i);
    }

    public void a(MixTrack mixTrack, final NotificationManager notificationManager, final Notification notification, final int i, boolean z) {
        if (notification == null) {
            return;
        }
        a aVar = this.cMS;
        aVar.cNd = true;
        aVar.cNf = true;
        aVar.cNe = true;
        aVar.cNg = true;
        aVar.cNh = false;
        aVar.cNi = true;
        aVar.cMY = mixTrack.getTitle() == null ? "" : mixTrack.getTitle();
        a aVar2 = this.cMS;
        aVar2.nickName = "";
        aVar2.cNa = z;
        aVar2.cNb = true;
        aVar2.cNc = true;
        int iD = d(this.mContext, 64.0f);
        if (amE()) {
            iD = d(this.mContext, 110.0f);
        }
        Track track = new Track();
        track.setCoverUrlLarge(mixTrack.getCoverUrl());
        com.ximalaya.ting.android.opensdk.util.e.a(this.mContext, track, iD, iD, new com.ximalaya.ting.android.opensdk.util.e.b() { // from class: com.ximalaya.ting.android.opensdk.player.b.c.2
            @Override // com.ximalaya.ting.android.opensdk.util.e.b
            public void p(Bitmap bitmap) {
                c.this.cMS.cMZ = bitmap;
                if (c.amy()) {
                    c cVar = c.this;
                    c.this.a(notificationManager, cVar.fb(cVar.mContext), i);
                } else {
                    c cVar2 = c.this;
                    cVar2.a(cVar2.cMS, notificationManager, notification, i);
                }
            }
        });
        if (amy()) {
            if (notificationManager != null) {
                a(notificationManager, fb(this.mContext), i);
                return;
            }
            return;
        }
        this.cMC = q(this.mContext, z);
        if (amE() && Build.VERSION.SDK_INT >= 16) {
            notification.bigContentView = this.cMC;
        }
        this.cMB = r(this.mContext, z);
        notification.contentView = this.cMB;
        a(this.cMS, notificationManager, notification, i);
    }

    /* JADX INFO: loaded from: classes2.dex */
    private class a {
        boolean bKn;
        String cMY;
        Bitmap cMZ;
        boolean cNa;
        boolean cNb;
        boolean cNc;
        boolean cNd;
        boolean cNe;
        boolean cNf;
        boolean cNg;
        boolean cNh;
        boolean cNi;
        String nickName;

        private a() {
            this.bKn = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final a aVar, final NotificationManager notificationManager, final Notification notification, final int i) {
        RemoteViews remoteViews;
        RemoteViews remoteViews2;
        if (!amF()) {
            this.mHandler.post(new Runnable() { // from class: com.ximalaya.ting.android.opensdk.player.b.c.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        c.this.a(aVar, notificationManager, notification, i);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
            return;
        }
        if (notificationManager == null || notification == null) {
            return;
        }
        if (TextUtils.isEmpty(aVar.nickName)) {
            aVar.nickName = cMO;
        }
        if (TextUtils.isEmpty(aVar.cMY)) {
            aVar.cMY = "暂无播放内容";
        }
        a(aVar.cNa, this.cMC, this.cMB);
        if (amE() && (remoteViews2 = this.cMC) != null) {
            remoteViews2.setTextViewText(com.ximalaya.ting.android.opensdk.a.b.tsdk_tv_notify_track_name, aVar.cMY);
            this.cMC.setTextViewText(com.ximalaya.ting.android.opensdk.a.b.tsdk_tv_notify_nick_name, aVar.nickName);
            try {
                if (aVar.cNh) {
                    this.cMC.setViewVisibility(com.ximalaya.ting.android.opensdk.a.b.tsdk_notify_container_ll, 8);
                } else if (aVar.cNa) {
                    this.cMC.setViewVisibility(com.ximalaya.ting.android.opensdk.a.b.tsdk_notify_container_ll, 0);
                    if (aVar.bKn) {
                        this.cMC.setImageViewResource(com.ximalaya.ting.android.opensdk.a.b.tsdk_iv_notify_play_or_pause, com.ximalaya.ting.android.opensdk.a.C0274a.notify_btn_light_play_selector);
                    } else {
                        this.cMC.setImageViewResource(com.ximalaya.ting.android.opensdk.a.b.tsdk_iv_notify_play_or_pause, com.ximalaya.ting.android.opensdk.a.C0274a.notify_btn_light_pause_selector);
                    }
                } else {
                    this.cMC.setViewVisibility(com.ximalaya.ting.android.opensdk.a.b.tsdk_notify_container_ll, 0);
                    if (aVar.bKn) {
                        this.cMC.setImageViewResource(com.ximalaya.ting.android.opensdk.a.b.tsdk_iv_notify_play_or_pause, com.ximalaya.ting.android.opensdk.a.C0274a.notify_btn_dark_play_selector);
                    } else {
                        this.cMC.setImageViewResource(com.ximalaya.ting.android.opensdk.a.b.tsdk_iv_notify_play_or_pause, com.ximalaya.ting.android.opensdk.a.C0274a.notify_btn_dark_pause_selector);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        this.cMB.setTextViewText(com.ximalaya.ting.android.opensdk.a.b.tsdk_tv_notify_track_name, aVar.cMY);
        this.cMB.setTextViewText(com.ximalaya.ting.android.opensdk.a.b.tsdk_tv_notify_nick_name, aVar.nickName);
        if (aVar.cNh) {
            this.cMB.setViewVisibility(com.ximalaya.ting.android.opensdk.a.b.tsdk_notify_container_ll, 8);
        } else {
            this.cMB.setViewVisibility(com.ximalaya.ting.android.opensdk.a.b.tsdk_notify_container_ll, 0);
            if (aVar.cNa) {
                try {
                    if (aVar.bKn) {
                        this.cMB.setImageViewResource(com.ximalaya.ting.android.opensdk.a.b.tsdk_iv_notify_play_or_pause, com.ximalaya.ting.android.opensdk.a.C0274a.notify_btn_light_play_selector);
                    } else {
                        this.cMB.setImageViewResource(com.ximalaya.ting.android.opensdk.a.b.tsdk_iv_notify_play_or_pause, com.ximalaya.ting.android.opensdk.a.C0274a.notify_btn_light_pause_selector);
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            } else {
                try {
                    if (aVar.bKn) {
                        this.cMB.setImageViewResource(com.ximalaya.ting.android.opensdk.a.b.tsdk_iv_notify_play_or_pause, com.ximalaya.ting.android.opensdk.a.C0274a.notify_btn_dark_play_selector);
                    } else {
                        this.cMB.setImageViewResource(com.ximalaya.ting.android.opensdk.a.b.tsdk_iv_notify_play_or_pause, com.ximalaya.ting.android.opensdk.a.C0274a.notify_btn_dark_pause_selector);
                    }
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }
            a(this.cMB, com.ximalaya.ting.android.opensdk.a.b.tsdk_iv_notify_next, com.ximalaya.ting.android.opensdk.a.C0274a.notify_btn_dark_next_selector, com.ximalaya.ting.android.opensdk.a.C0274a.notify_btn_pressed_next, com.ximalaya.ting.android.opensdk.a.C0274a.notify_btn_light_next_selector, com.ximalaya.ting.android.opensdk.a.C0274a.notify_btn_pressed_next, aVar.cNc, aVar.cNa);
            a(this.cMC, com.ximalaya.ting.android.opensdk.a.b.tsdk_iv_notify_next, com.ximalaya.ting.android.opensdk.a.C0274a.notify_btn_dark_next_selector, com.ximalaya.ting.android.opensdk.a.C0274a.notify_btn_pressed_next, com.ximalaya.ting.android.opensdk.a.C0274a.notify_btn_light_next_selector, com.ximalaya.ting.android.opensdk.a.C0274a.notify_btn_pressed_next, aVar.cNc, aVar.cNa);
            a(this.cMB, com.ximalaya.ting.android.opensdk.a.b.tsdk_iv_notify_pre, com.ximalaya.ting.android.opensdk.a.C0274a.notify_btn_dark_prev_selector, com.ximalaya.ting.android.opensdk.a.C0274a.notify_btn_pressed_prev, com.ximalaya.ting.android.opensdk.a.C0274a.notify_btn_light_prev_selector, com.ximalaya.ting.android.opensdk.a.C0274a.notify_btn_pressed_prev, aVar.cNb, aVar.cNa);
            a(this.cMC, com.ximalaya.ting.android.opensdk.a.b.tsdk_iv_notify_pre, com.ximalaya.ting.android.opensdk.a.C0274a.notify_btn_dark_prev_selector, com.ximalaya.ting.android.opensdk.a.C0274a.notify_btn_pressed_prev, com.ximalaya.ting.android.opensdk.a.C0274a.notify_btn_light_prev_selector, com.ximalaya.ting.android.opensdk.a.C0274a.notify_btn_pressed_prev, aVar.cNb, aVar.cNa);
            if (this.cMQ == 1) {
                a(this.cMB, com.ximalaya.ting.android.opensdk.a.b.tsdk_iv_notify_list, com.ximalaya.ting.android.opensdk.a.C0274a.notify_btn_dark_list_selector, com.ximalaya.ting.android.opensdk.a.C0274a.notify_btn_pressed_list, com.ximalaya.ting.android.opensdk.a.C0274a.notify_btn_light_list_selector, com.ximalaya.ting.android.opensdk.a.C0274a.notify_btn_pressed_list, aVar.cNd, aVar.cNa);
                a(this.cMC, com.ximalaya.ting.android.opensdk.a.b.tsdk_iv_notify_list, com.ximalaya.ting.android.opensdk.a.C0274a.notify_btn_dark_list_selector, com.ximalaya.ting.android.opensdk.a.C0274a.notify_btn_pressed_list, com.ximalaya.ting.android.opensdk.a.C0274a.notify_btn_light_list_selector, com.ximalaya.ting.android.opensdk.a.C0274a.notify_btn_pressed_list, aVar.cNd, aVar.cNa);
                a(this.cMB, com.ximalaya.ting.android.opensdk.a.b.tsdk_notify_signin_iv, com.ximalaya.ting.android.opensdk.a.C0274a.notify_btn_sign_in_selector, com.ximalaya.ting.android.opensdk.a.C0274a.notify_btn_signin_pressed, com.ximalaya.ting.android.opensdk.a.C0274a.notify_btn_sign_in_selector, com.ximalaya.ting.android.opensdk.a.C0274a.notify_btn_signin_pressed, aVar.cNg, aVar.cNa);
                a(this.cMC, com.ximalaya.ting.android.opensdk.a.b.tsdk_notify_signin_iv, com.ximalaya.ting.android.opensdk.a.C0274a.notify_btn_sign_in_selector, com.ximalaya.ting.android.opensdk.a.C0274a.notify_btn_signin_pressed, com.ximalaya.ting.android.opensdk.a.C0274a.notify_btn_sign_in_selector, com.ximalaya.ting.android.opensdk.a.C0274a.notify_btn_signin_pressed, aVar.cNg, aVar.cNa);
            } else {
                a(this.cMB, com.ximalaya.ting.android.opensdk.a.b.tsdk_notify_plus_iv, com.ximalaya.ting.android.opensdk.a.C0274a.notify_btn_plus_15s_selector, com.ximalaya.ting.android.opensdk.a.C0274a.notify_btn_plus_15s_pressed, com.ximalaya.ting.android.opensdk.a.C0274a.notify_btn_plus_15s_selector, com.ximalaya.ting.android.opensdk.a.C0274a.notify_btn_plus_15s_pressed, aVar.cNe, aVar.cNa);
                a(this.cMC, com.ximalaya.ting.android.opensdk.a.b.tsdk_notify_plus_iv, com.ximalaya.ting.android.opensdk.a.C0274a.notify_btn_plus_15s_selector, com.ximalaya.ting.android.opensdk.a.C0274a.notify_btn_plus_15s_pressed, com.ximalaya.ting.android.opensdk.a.C0274a.notify_btn_plus_15s_selector, com.ximalaya.ting.android.opensdk.a.C0274a.notify_btn_plus_15s_pressed, aVar.cNe, aVar.cNa);
                a(this.cMB, com.ximalaya.ting.android.opensdk.a.b.tsdk_notify_less_iv, com.ximalaya.ting.android.opensdk.a.C0274a.notify_btn_less_15s_selector, com.ximalaya.ting.android.opensdk.a.C0274a.notify_btn_less_15s_pressed, com.ximalaya.ting.android.opensdk.a.C0274a.notify_btn_less_15s_selector, com.ximalaya.ting.android.opensdk.a.C0274a.notify_btn_less_15s_pressed, aVar.cNf, aVar.cNa);
                a(this.cMC, com.ximalaya.ting.android.opensdk.a.b.tsdk_notify_less_iv, com.ximalaya.ting.android.opensdk.a.C0274a.notify_btn_less_15s_selector, com.ximalaya.ting.android.opensdk.a.C0274a.notify_btn_less_15s_pressed, com.ximalaya.ting.android.opensdk.a.C0274a.notify_btn_less_15s_selector, com.ximalaya.ting.android.opensdk.a.C0274a.notify_btn_less_15s_pressed, aVar.cNf, aVar.cNa);
            }
            if (aVar.cNi) {
                RemoteViews remoteViews3 = this.cMB;
                if (remoteViews3 != null) {
                    remoteViews3.setViewVisibility(com.ximalaya.ting.android.opensdk.a.b.tsdk_iv_notify_list, 4);
                    this.cMB.setViewVisibility(com.ximalaya.ting.android.opensdk.a.b.tsdk_notify_signin_iv, 4);
                    this.cMB.setViewVisibility(com.ximalaya.ting.android.opensdk.a.b.tsdk_notify_plus_iv, 4);
                    this.cMB.setViewVisibility(com.ximalaya.ting.android.opensdk.a.b.tsdk_notify_less_iv, 4);
                }
                RemoteViews remoteViews4 = this.cMC;
                if (remoteViews4 != null) {
                    remoteViews4.setViewVisibility(com.ximalaya.ting.android.opensdk.a.b.tsdk_notify_less_iv, 4);
                    this.cMC.setViewVisibility(com.ximalaya.ting.android.opensdk.a.b.tsdk_notify_plus_iv, 4);
                    this.cMC.setViewVisibility(com.ximalaya.ting.android.opensdk.a.b.tsdk_notify_signin_iv, 4);
                    this.cMC.setViewVisibility(com.ximalaya.ting.android.opensdk.a.b.tsdk_iv_notify_list, 4);
                }
            }
        }
        if (aVar.cMZ != null && !aVar.cMZ.isRecycled()) {
            try {
                if (this.cMB != null) {
                    this.cMB.setImageViewBitmap(com.ximalaya.ting.android.opensdk.a.b.tsdk_iv_notify_cover, aVar.cMZ);
                }
                if (amE() && this.cMC != null) {
                    this.cMC.setImageViewBitmap(com.ximalaya.ting.android.opensdk.a.b.tsdk_iv_notify_cover, aVar.cMZ);
                }
            } catch (Exception e4) {
                e4.printStackTrace();
            }
        } else {
            RemoteViews remoteViews5 = this.cMB;
            if (remoteViews5 != null) {
                try {
                    remoteViews5.setInt(com.ximalaya.ting.android.opensdk.a.b.tsdk_iv_notify_cover, "setImageResource", com.ximalaya.ting.android.opensdk.a.C0274a.notify_default);
                } catch (Exception e5) {
                    e5.printStackTrace();
                }
            }
            if (amE() && (remoteViews = this.cMC) != null) {
                try {
                    remoteViews.setInt(com.ximalaya.ting.android.opensdk.a.b.tsdk_iv_notify_cover, "setImageResource", com.ximalaya.ting.android.opensdk.a.C0274a.notify_default);
                } catch (Exception e6) {
                    e6.printStackTrace();
                }
            }
        }
        a(notificationManager, notification, i);
    }

    private static int d(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static void release() {
        c cVar = cMM;
        if (cVar != null) {
            cVar.cMB = null;
            cVar.cMC = null;
            cVar.cMB = null;
            cVar.cMC = null;
            cMM = null;
        }
    }

    private void a(boolean z, RemoteViews remoteViews, RemoteViews remoteViews2) {
        if (remoteViews != null) {
            b.a(this.mContext, remoteViews, com.ximalaya.ting.android.opensdk.a.b.tsdk_tv_notify_track_name);
            b.b(this.mContext, remoteViews, com.ximalaya.ting.android.opensdk.a.b.tsdk_tv_notify_nick_name);
        }
        b.a(this.mContext, remoteViews2, com.ximalaya.ting.android.opensdk.a.b.tsdk_tv_notify_track_name);
        b.b(this.mContext, remoteViews2, com.ximalaya.ting.android.opensdk.a.b.tsdk_tv_notify_nick_name);
    }

    private boolean amF() {
        return Looper.getMainLooper() == Looper.myLooper();
    }
}
