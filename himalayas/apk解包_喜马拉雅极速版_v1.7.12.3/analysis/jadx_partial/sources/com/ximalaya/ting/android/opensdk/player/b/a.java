package com.ximalaya.ting.android.opensdk.player.b;

import android.annotation.TargetApi;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.support.v4.app.w;
import android.text.TextUtils;
import com.coloros.mcssdk.PushManager;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private static String cMi = "#1";
    public static String cMj = "player" + cMi;
    public static String cMk = "通知栏";
    public static int cMl = 2;
    private static boolean cMm = false;

    public static w.c eW(Context context) {
        if (Build.VERSION.SDK_INT >= 26) {
            eX(context);
            w.c cVar = new w.c(context, cMj);
            cVar.a(new long[]{0});
            cVar.d((Uri) null);
            cVar.bm(0);
            return cVar;
        }
        return new w.c(context);
    }

    @TargetApi(26)
    private static void eX(Context context) {
        NotificationManager notificationManager;
        NotificationChannel next;
        if (context == null || cMm || (notificationManager = (NotificationManager) context.getSystemService(PushManager.MESSAGE_TYPE_NOTI)) == null) {
            return;
        }
        List<NotificationChannel> notificationChannels = notificationManager.getNotificationChannels();
        if (notificationChannels != null && !notificationChannels.isEmpty()) {
            Iterator<NotificationChannel> it = notificationChannels.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (next == null) {
                        return;
                    }
                }
            } while (!TextUtils.equals(cMk, next.getName()));
        } else {
            next = null;
            break;
        }
        if (next == null || !TextUtils.equals(cMj, next.getId())) {
            if (next != null && !TextUtils.equals(cMj, next.getId())) {
                notificationManager.deleteNotificationChannel(next.getId());
            }
            NotificationChannel notificationChannel = new NotificationChannel(cMj, cMk, cMl);
            notificationChannel.enableVibration(false);
            notificationChannel.setVibrationPattern(new long[]{0});
            notificationChannel.setSound(null, null);
            notificationManager.createNotificationChannel(notificationChannel);
            cMm = true;
        }
    }
}
