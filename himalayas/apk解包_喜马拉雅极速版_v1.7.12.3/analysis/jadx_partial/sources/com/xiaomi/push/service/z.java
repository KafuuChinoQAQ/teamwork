package com.xiaomi.push.service;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import android.util.Pair;
import android.widget.RemoteViews;
import com.coloros.mcssdk.PushManager;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.xiaomi.push.ev;
import com.xiaomi.push.hg;
import com.xiaomi.push.ht;
import com.xiaomi.push.ic;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static long f4953a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final LinkedList<Pair<Integer, ic>> f959a = new LinkedList<>();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static ExecutorService f960a = Executors.newCachedThreadPool();

    private static class a implements Callable<Bitmap> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Context f4954a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private String f961a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private boolean f962a;

        public a(String str, Context context, boolean z) {
            this.f4954a = context;
            this.f961a = str;
            this.f962a = z;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Bitmap call() throws Throwable {
            String str;
            Bitmap bitmapA = null;
            if (TextUtils.isEmpty(this.f961a)) {
                str = "Failed get online picture/icon resource cause picUrl is empty";
            } else {
                if (this.f961a.startsWith("http")) {
                    af.b bVarA = af.a(this.f4954a, this.f961a, this.f962a);
                    if (bVarA != null) {
                        return bVarA.f867a;
                    }
                } else {
                    bitmapA = af.a(this.f4954a, this.f961a);
                    if (bitmapA != null) {
                        return bitmapA;
                    }
                }
                str = "Failed get online picture/icon resource";
            }
            com.xiaomi.channel.commonutils.logger.b.m17a(str);
            return bitmapA;
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f4955a = 0;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        Notification f963a;
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f4956a = 0;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public String f964a;
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public boolean f965a = false;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public HashMap<String, Integer> f4957a = new HashMap<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public HashMap<String, HashSet<Integer>> f4958b = new HashMap<>();
    }

    static int a(Context context, String str) {
        return context.getSharedPreferences("pref_notify_type", 0).getInt(str, Integer.MAX_VALUE);
    }

    private static int a(Context context, String str, String str2) {
        if (str.equals(context.getPackageName())) {
            return context.getResources().getIdentifier(str2, "drawable", str);
        }
        return 0;
    }

    private static int a(String str, String str2) {
        return (((str + str2).hashCode() / 10) * 10) + WXMediaMessage.THUMB_LENGTH_LIMIT;
    }

    private static int a(Map<String, String> map) {
        String str = map == null ? null : map.get("timeout");
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            return Integer.parseInt(str);
        } catch (Exception unused) {
            return 0;
        }
    }

    @TargetApi(16)
    private static Notification.Builder a(Notification.Builder builder, Context context, String str, Map<String, String> map) {
        PendingIntent pendingIntentA = a(context, str, 1, map);
        if (pendingIntentA != null && !TextUtils.isEmpty(map.get("notification_style_button_left_name"))) {
            builder.addAction(0, map.get("notification_style_button_left_name"), pendingIntentA);
        }
        PendingIntent pendingIntentA2 = a(context, str, 2, map);
        if (pendingIntentA2 != null && !TextUtils.isEmpty(map.get("notification_style_button_mid_name"))) {
            builder.addAction(0, map.get("notification_style_button_mid_name"), pendingIntentA2);
        }
        PendingIntent pendingIntentA3 = a(context, str, 3, map);
        if (pendingIntentA3 != null && !TextUtils.isEmpty(map.get("notification_style_button_right_name"))) {
            builder.addAction(0, map.get("notification_style_button_right_name"), pendingIntentA3);
        }
        return builder;
    }

    @TargetApi(16)
    private static Notification.Builder a(Context context, Map<String, String> map, Notification.Builder builder, String str) {
        if ("2".equals(map.get("notification_style_type"))) {
            Notification.BigPictureStyle bigPictureStyle = new Notification.BigPictureStyle(builder);
            Bitmap bitmapA = map == null ? null : a(context, map.get("notification_bigPic_uri"), false);
            if (bitmapA == null) {
                return builder;
            }
            bigPictureStyle.bigPicture(bitmapA);
            bigPictureStyle.setSummaryText(str);
            bigPictureStyle.bigLargeIcon((Bitmap) null);
            builder.setStyle(bigPictureStyle);
        } else if ("1".equals(map.get("notification_style_type"))) {
            builder.setStyle(new Notification.BigTextStyle().bigText(str));
        }
        return builder;
    }

    private static Notification a(Notification notification) {
        Object objA = com.xiaomi.push.at.a(notification, "extraNotification");
        if (objA != null) {
            com.xiaomi.push.at.a(objA, "setCustomizedIcon", true);
        }
        return notification;
    }

    private static Notification a(Notification notification, String str) {
        try {
            Field declaredField = Notification.class.getDeclaredField("extraNotification");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(notification);
            Method declaredMethod = obj.getClass().getDeclaredMethod("setTargetPkg", CharSequence.class);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(obj, str);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
        }
        return notification;
    }

    private static PendingIntent a(Context context, ic icVar, ht htVar, byte[] bArr) {
        int i;
        Intent intent;
        ComponentName componentName;
        if (c(icVar)) {
            i = 1000;
        } else {
            i = m582a(icVar) ? 3000 : -1;
        }
        String strM393a = htVar != null ? htVar.m393a() : "";
        if (htVar != null && !TextUtils.isEmpty(htVar.f555e)) {
            Intent intent2 = new Intent("android.intent.action.VIEW");
            intent2.setData(Uri.parse(htVar.f555e));
            intent2.addFlags(268435456);
            intent2.putExtra("messageId", strM393a);
            intent2.putExtra("eventMessageType", i);
            return PendingIntent.getActivity(context, 0, intent2, 134217728);
        }
        if (m582a(icVar)) {
            intent = new Intent();
            componentName = new ComponentName("com.xiaomi.xmsf", "com.xiaomi.mipush.sdk.PushMessageHandler");
        } else {
            intent = new Intent("com.xiaomi.mipush.RECEIVE_MESSAGE");
            componentName = new ComponentName(icVar.f639b, "com.xiaomi.mipush.sdk.PushMessageHandler");
        }
        intent.setComponent(componentName);
        intent.putExtra("mipush_payload", bArr);
        intent.putExtra("mipush_notified", true);
        intent.addCategory(String.valueOf(htVar.c()));
        intent.putExtra("messageId", strM393a);
        intent.putExtra("eventMessageType", i);
        if (!f.b(context, icVar.f639b, "com.xiaomi.mipush.MESSAGE_CLICKED")) {
            return PendingIntent.getService(context, 0, intent, 134217728);
        }
        Intent intent3 = new Intent();
        intent3.setAction("com.xiaomi.mipush.MESSAGE_CLICKED");
        intent3.setClassName(icVar.f639b, "com.xiaomi.mipush.sdk.BridgeActivity");
        intent3.addFlags(276824064);
        intent3.putExtra("mipush_serviceIntent", intent);
        intent3.addCategory(String.valueOf(htVar.c()));
        return PendingIntent.getActivity(context, 0, intent3, 134217728);
    }

    private static PendingIntent a(Context context, String str, int i, Map<String, String> map) {
        Intent intentM577a;
        if (map == null || (intentM577a = m577a(context, str, i, map)) == null) {
            return null;
        }
        return PendingIntent.getActivity(context, 0, intentM577a, 0);
    }

    private static Intent a(Context context, Intent intent) {
        try {
            if (context.getPackageManager().getPackageInfo("com.android.browser", 4) != null) {
                intent.setClassName("com.android.browser", "com.android.browser.BrowserActivity");
            }
            return intent;
        } catch (PackageManager.NameNotFoundException e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            return intent;
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00af  */
    /* JADX WARN: Code duplicated, block: B:74:0x0142  */
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static Intent m577a(Context context, String str, int i, Map<String, String> map) {
        String str2;
        Intent launchIntentForPackage;
        String str3;
        Intent intent;
        StringBuilder sb;
        String message;
        String str4;
        String str5;
        if (i < 2) {
            str2 = "notification_style_button_left_notify_effect";
        } else {
            str2 = i < 3 ? "notification_style_button_mid_notify_effect" : "notification_style_button_right_notify_effect";
        }
        String str6 = map.get(str2);
        if (TextUtils.isEmpty(str6)) {
            return null;
        }
        if (ap.f4882a.equals(str6)) {
            try {
                launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(str);
            } catch (Exception e) {
                com.xiaomi.channel.commonutils.logger.b.d("Cause: " + e.getMessage());
                launchIntentForPackage = null;
            }
        } else {
            if (ap.f4883b.equals(str6)) {
                if (i < 2) {
                    str4 = "notification_style_button_left_intent_uri";
                } else {
                    str4 = i < 3 ? "notification_style_button_mid_intent_uri" : "notification_style_button_right_intent_uri";
                }
                if (i < 2) {
                    str5 = "notification_style_button_left_intent_class";
                } else {
                    str5 = i < 3 ? "notification_style_button_mid_intent_class" : "notification_style_button_right_intent_class";
                }
                if (map.containsKey(str4)) {
                    String str7 = map.get(str4);
                    if (str7 != null) {
                        try {
                            intent = Intent.parseUri(str7, 1);
                            try {
                                intent.setPackage(str);
                            } catch (URISyntaxException e2) {
                                e = e2;
                                sb = new StringBuilder();
                                sb.append("Cause: ");
                                message = e.getMessage();
                                sb.append(message);
                                com.xiaomi.channel.commonutils.logger.b.d(sb.toString());
                            }
                        } catch (URISyntaxException e3) {
                            e = e3;
                            intent = null;
                        }
                    } else {
                        intent = null;
                    }
                } else if (map.containsKey(str5)) {
                    String str8 = map.get(str5);
                    Intent intent2 = new Intent();
                    intent2.setComponent(new ComponentName(str, str8));
                    intent = intent2;
                } else {
                    intent = null;
                }
                launchIntentForPackage = intent;
            } else if (ap.c.equals(str6)) {
                if (i < 2) {
                    str3 = "notification_style_button_left_web_uri";
                } else {
                    str3 = i < 3 ? "notification_style_button_mid_web_uri" : "notification_style_button_right_web_uri";
                }
                String str9 = map.get(str3);
                if (TextUtils.isEmpty(str9)) {
                    launchIntentForPackage = null;
                } else {
                    String strTrim = str9.trim();
                    if (!strTrim.startsWith("http://") && !strTrim.startsWith("https://")) {
                        strTrim = "http://" + strTrim;
                    }
                    try {
                        String protocol = new URL(strTrim).getProtocol();
                        if ("http".equals(protocol) || "https".equals(protocol)) {
                            intent = new Intent("android.intent.action.VIEW");
                            try {
                                intent.setData(Uri.parse(strTrim));
                                launchIntentForPackage = a(context, intent);
                            } catch (MalformedURLException e4) {
                                e = e4;
                                sb = new StringBuilder();
                                sb.append("Cause: ");
                                message = e.getMessage();
                                sb.append(message);
                                com.xiaomi.channel.commonutils.logger.b.d(sb.toString());
                                launchIntentForPackage = intent;
                            }
                        } else {
                            launchIntentForPackage = null;
                        }
                    } catch (MalformedURLException e5) {
                        e = e5;
                        intent = null;
                    }
                }
            } else {
                launchIntentForPackage = null;
            }
            sb.append(message);
            com.xiaomi.channel.commonutils.logger.b.d(sb.toString());
            launchIntentForPackage = intent;
        }
        if (launchIntentForPackage != null) {
            launchIntentForPackage.addFlags(268435456);
            try {
                if (context.getPackageManager().resolveActivity(launchIntentForPackage, 65536) != null) {
                    return launchIntentForPackage;
                }
            } catch (Exception e6) {
                com.xiaomi.channel.commonutils.logger.b.d("Cause: " + e6.getMessage());
            }
        }
        return null;
    }

    private static Bitmap a(Context context, int i) {
        return a(context.getResources().getDrawable(i));
    }

    private static Bitmap a(Context context, String str, boolean z) {
        Bitmap bitmap;
        Future futureSubmit = f960a.submit(new a(str, context, z));
        try {
            try {
                bitmap = (Bitmap) futureSubmit.get(180L, TimeUnit.SECONDS);
                if (bitmap == null) {
                    futureSubmit.cancel(true);
                }
            } catch (Throwable th) {
                futureSubmit.cancel(true);
                throw th;
            }
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            futureSubmit.cancel(true);
            bitmap = null;
        }
        return bitmap;
    }

    public static Bitmap a(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        if (intrinsicWidth <= 0) {
            intrinsicWidth = 1;
        }
        int intrinsicHeight = drawable.getIntrinsicHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight > 0 ? intrinsicHeight : 1, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    private static RemoteViews a(Context context, ic icVar, byte[] bArr) {
        ht htVarM428a = icVar.m428a();
        String strA = a(icVar);
        Map<String, String> mapM394a = htVarM428a.m394a();
        if (mapM394a == null) {
            return null;
        }
        String str = mapM394a.get("layout_name");
        String str2 = mapM394a.get("layout_value");
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                Resources resourcesForApplication = context.getPackageManager().getResourcesForApplication(strA);
                int identifier = resourcesForApplication.getIdentifier(str, "layout", strA);
                if (identifier == 0) {
                    return null;
                }
                RemoteViews remoteViews = new RemoteViews(strA, identifier);
                try {
                    JSONObject jSONObject = new JSONObject(str2);
                    if (jSONObject.has("text")) {
                        JSONObject jSONObject2 = jSONObject.getJSONObject("text");
                        Iterator<String> itKeys = jSONObject2.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            String string = jSONObject2.getString(next);
                            int identifier2 = resourcesForApplication.getIdentifier(next, "id", strA);
                            if (identifier2 > 0) {
                                remoteViews.setTextViewText(identifier2, string);
                            }
                        }
                    }
                    if (jSONObject.has("image")) {
                        JSONObject jSONObject3 = jSONObject.getJSONObject("image");
                        Iterator<String> itKeys2 = jSONObject3.keys();
                        while (itKeys2.hasNext()) {
                            String next2 = itKeys2.next();
                            String string2 = jSONObject3.getString(next2);
                            int identifier3 = resourcesForApplication.getIdentifier(next2, "id", strA);
                            int identifier4 = resourcesForApplication.getIdentifier(string2, "drawable", strA);
                            if (identifier3 > 0) {
                                remoteViews.setImageViewResource(identifier3, identifier4);
                            }
                        }
                    }
                    if (jSONObject.has("time")) {
                        JSONObject jSONObject4 = jSONObject.getJSONObject("time");
                        Iterator<String> itKeys3 = jSONObject4.keys();
                        while (itKeys3.hasNext()) {
                            String next3 = itKeys3.next();
                            String string3 = jSONObject4.getString(next3);
                            if (string3.length() == 0) {
                                string3 = "yy-MM-dd hh:mm";
                            }
                            int identifier5 = resourcesForApplication.getIdentifier(next3, "id", strA);
                            if (identifier5 > 0) {
                                remoteViews.setTextViewText(identifier5, new SimpleDateFormat(string3).format(new Date(System.currentTimeMillis())));
                            }
                        }
                    }
                    return remoteViews;
                } catch (JSONException e) {
                    com.xiaomi.channel.commonutils.logger.b.a(e);
                    return null;
                }
            } catch (PackageManager.NameNotFoundException e2) {
                com.xiaomi.channel.commonutils.logger.b.a(e2);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:114:0x0250  */
    /* JADX WARN: Code duplicated, block: B:119:0x0276  */
    /* JADX WARN: Code duplicated, block: B:121:0x0292  */
    /* JADX WARN: Code duplicated, block: B:122:0x0294  */
    /* JADX WARN: Code duplicated, block: B:124:0x029a  */
    /* JADX WARN: Code duplicated, block: B:128:0x02d4 A[Catch: Exception -> 0x03e4, TryCatch #2 {Exception -> 0x03e4, blocks: (B:126:0x02c8, B:128:0x02d4, B:130:0x0309, B:132:0x0319, B:134:0x032a, B:135:0x0339, B:139:0x0344, B:143:0x0358, B:144:0x0361, B:145:0x036e, B:147:0x0378, B:149:0x037c, B:151:0x0380, B:154:0x0387, B:156:0x038d, B:159:0x03a9, B:161:0x03ad, B:163:0x03b1, B:165:0x03b7, B:167:0x03d1, B:169:0x03d7), top: B:204:0x02c8 }] */
    /* JADX WARN: Code duplicated, block: B:130:0x0309 A[Catch: Exception -> 0x03e4, TryCatch #2 {Exception -> 0x03e4, blocks: (B:126:0x02c8, B:128:0x02d4, B:130:0x0309, B:132:0x0319, B:134:0x032a, B:135:0x0339, B:139:0x0344, B:143:0x0358, B:144:0x0361, B:145:0x036e, B:147:0x0378, B:149:0x037c, B:151:0x0380, B:154:0x0387, B:156:0x038d, B:159:0x03a9, B:161:0x03ad, B:163:0x03b1, B:165:0x03b7, B:167:0x03d1, B:169:0x03d7), top: B:204:0x02c8 }] */
    /* JADX WARN: Code duplicated, block: B:132:0x0319 A[Catch: Exception -> 0x03e4, TryCatch #2 {Exception -> 0x03e4, blocks: (B:126:0x02c8, B:128:0x02d4, B:130:0x0309, B:132:0x0319, B:134:0x032a, B:135:0x0339, B:139:0x0344, B:143:0x0358, B:144:0x0361, B:145:0x036e, B:147:0x0378, B:149:0x037c, B:151:0x0380, B:154:0x0387, B:156:0x038d, B:159:0x03a9, B:161:0x03ad, B:163:0x03b1, B:165:0x03b7, B:167:0x03d1, B:169:0x03d7), top: B:204:0x02c8 }] */
    /* JADX WARN: Code duplicated, block: B:134:0x032a A[Catch: Exception -> 0x03e4, TryCatch #2 {Exception -> 0x03e4, blocks: (B:126:0x02c8, B:128:0x02d4, B:130:0x0309, B:132:0x0319, B:134:0x032a, B:135:0x0339, B:139:0x0344, B:143:0x0358, B:144:0x0361, B:145:0x036e, B:147:0x0378, B:149:0x037c, B:151:0x0380, B:154:0x0387, B:156:0x038d, B:159:0x03a9, B:161:0x03ad, B:163:0x03b1, B:165:0x03b7, B:167:0x03d1, B:169:0x03d7), top: B:204:0x02c8 }] */
    /* JADX WARN: Code duplicated, block: B:137:0x0341  */
    /* JADX WARN: Code duplicated, block: B:138:0x0343  */
    /* JADX WARN: Code duplicated, block: B:141:0x0355  */
    /* JADX WARN: Code duplicated, block: B:142:0x0357  */
    /* JADX WARN: Code duplicated, block: B:147:0x0378 A[Catch: Exception -> 0x03e4, TryCatch #2 {Exception -> 0x03e4, blocks: (B:126:0x02c8, B:128:0x02d4, B:130:0x0309, B:132:0x0319, B:134:0x032a, B:135:0x0339, B:139:0x0344, B:143:0x0358, B:144:0x0361, B:145:0x036e, B:147:0x0378, B:149:0x037c, B:151:0x0380, B:154:0x0387, B:156:0x038d, B:159:0x03a9, B:161:0x03ad, B:163:0x03b1, B:165:0x03b7, B:167:0x03d1, B:169:0x03d7), top: B:204:0x02c8 }] */
    /* JADX WARN: Code duplicated, block: B:156:0x038d A[Catch: Exception -> 0x03e4, TryCatch #2 {Exception -> 0x03e4, blocks: (B:126:0x02c8, B:128:0x02d4, B:130:0x0309, B:132:0x0319, B:134:0x032a, B:135:0x0339, B:139:0x0344, B:143:0x0358, B:144:0x0361, B:145:0x036e, B:147:0x0378, B:149:0x037c, B:151:0x0380, B:154:0x0387, B:156:0x038d, B:159:0x03a9, B:161:0x03ad, B:163:0x03b1, B:165:0x03b7, B:167:0x03d1, B:169:0x03d7), top: B:204:0x02c8 }] */
    /* JADX WARN: Code duplicated, block: B:158:0x03a7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:194:0x0462  */
    /* JADX WARN: Code duplicated, block: B:197:0x048a  */
    /* JADX WARN: Code duplicated, block: B:200:0x03f6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:202:0x0119 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:208:0x03e1 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x0109  */
    /* JADX WARN: Code duplicated, block: B:43:0x010b  */
    /* JADX WARN: Code duplicated, block: B:75:0x0180  */
    /* JADX WARN: Instruction removed from duplicated block: B:119:0x0276, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:124:0x029a, please report this as an issue */
    @SuppressLint({"NewApi"})
    private static b a(Context context, ic icVar, byte[] bArr, RemoteViews remoteViews, PendingIntent pendingIntent) throws Throwable {
        boolean z;
        int iA;
        Uri uri;
        Notification notification;
        Object objA;
        int iA2;
        String str;
        String str2;
        String strA;
        NotificationManager notificationManager;
        Object objA2;
        List list;
        int i;
        Object objA3;
        Object objNewInstance;
        int i2;
        int i3;
        int i4;
        boolean z2;
        boolean z3;
        String str3;
        Bitmap bitmapA;
        StringBuilder sb;
        String str4;
        String str5;
        b bVar = new b();
        ht htVarM428a = icVar.m428a();
        String strA2 = a(icVar);
        Map<String, String> mapM394a = htVarM428a.m394a();
        Notification.Builder builder = new Notification.Builder(context);
        String[] strArrA = a(context, htVarM428a);
        builder.setContentTitle(strArrA[0]);
        builder.setContentText(strArrA[1]);
        if (remoteViews != null) {
            builder.setContent(remoteViews);
        } else if (Build.VERSION.SDK_INT >= 16 && mapM394a != null && mapM394a.containsKey("notification_style_type")) {
            builder = a(context, mapM394a, builder, strArrA[1]);
        }
        Notification.Builder builderA = a(builder, context, icVar.b(), mapM394a);
        builderA.setWhen(System.currentTimeMillis());
        String str6 = mapM394a == null ? null : mapM394a.get("notification_show_when");
        if (!TextUtils.isEmpty(str6)) {
            builderA.setShowWhen(Boolean.parseBoolean(str6));
        } else if (Build.VERSION.SDK_INT >= 24) {
            builderA.setShowWhen(true);
        }
        builderA.setContentIntent(pendingIntent);
        int iA3 = a(context, strA2, "mipush_notification");
        int iA4 = a(context, strA2, "mipush_small_notification");
        if (iA3 <= 0 || iA4 <= 0) {
            builderA.setSmallIcon(b(context, strA2));
        } else {
            builderA.setLargeIcon(a(context, iA3));
            builderA.setSmallIcon(iA4);
        }
        if (Build.VERSION.SDK_INT >= 23) {
            Bitmap bitmapA2 = mapM394a == null ? null : a(context, mapM394a.get("notification_small_icon_uri"), true);
            if (bitmapA2 != null) {
                Object objA4 = com.xiaomi.push.at.a("android.graphics.drawable.Icon", "createWithBitmap", bitmapA2);
                if (objA4 != null) {
                    com.xiaomi.push.at.a(builderA, "setSmallIcon", objA4);
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("miui.isGrayscaleIcon", true);
                    builderA.addExtras(bundle);
                } else {
                    sb = new StringBuilder();
                    sb.append("failed te get small icon with url:");
                }
                if (mapM394a == null) {
                    str5 = null;
                } else {
                    str5 = mapM394a.get("notification_small_icon_color");
                }
                if (!TextUtils.isEmpty(str5)) {
                    try {
                        com.xiaomi.push.at.a(builderA, "setColor", Integer.valueOf(Color.parseColor(str5)));
                    } catch (Exception e) {
                        com.xiaomi.channel.commonutils.logger.b.a(e);
                    }
                }
            } else {
                sb = new StringBuilder();
                sb.append("failed to get small icon url:");
                if (mapM394a == null) {
                    str4 = null;
                }
                sb.append(str4);
                com.xiaomi.channel.commonutils.logger.b.m17a(sb.toString());
                if (mapM394a == null) {
                    str5 = null;
                } else {
                    str5 = mapM394a.get("notification_small_icon_color");
                }
                if (!TextUtils.isEmpty(str5)) {
                    com.xiaomi.push.at.a(builderA, "setColor", Integer.valueOf(Color.parseColor(str5)));
                }
            }
            str4 = mapM394a.get("notification_small_icon_uri");
            sb.append(str4);
            com.xiaomi.channel.commonutils.logger.b.m17a(sb.toString());
            if (mapM394a == null) {
                str5 = null;
            } else {
                str5 = mapM394a.get("notification_small_icon_color");
            }
            if (!TextUtils.isEmpty(str5)) {
                com.xiaomi.push.at.a(builderA, "setColor", Integer.valueOf(Color.parseColor(str5)));
            }
        }
        String str7 = mapM394a == null ? null : mapM394a.get("__dynamic_icon_uri");
        boolean z4 = (mapM394a != null && Boolean.parseBoolean(mapM394a.get("__adiom"))) || !com.xiaomi.push.l.m511a();
        if (str7 == null || !z4) {
            z = false;
        } else {
            if (str7.startsWith("http")) {
                af.b bVarA = af.a(context, str7, true);
                if (bVarA != null) {
                    bitmapA = bVarA.f867a;
                    bVar.f4955a = bVarA.f4863a;
                } else {
                    bitmapA = null;
                }
            } else {
                bitmapA = af.a(context, str7);
            }
            if (bitmapA != null) {
                builderA.setLargeIcon(bitmapA);
                z = true;
            } else {
                z = false;
            }
        }
        Bitmap bitmapA3 = mapM394a == null ? null : a(context, mapM394a.get("notification_large_icon_uri"), true);
        if (bitmapA3 != null) {
            builderA.setLargeIcon(bitmapA3);
        }
        if (mapM394a != null && Build.VERSION.SDK_INT >= 24) {
            String strA3 = mapM394a.get("notification_group");
            boolean z5 = Boolean.parseBoolean(mapM394a.get("notification_is_summary"));
            if (TextUtils.isEmpty(strA3)) {
                strA3 = a(icVar);
            }
            com.xiaomi.push.at.a(builderA, "setGroup", strA3);
            com.xiaomi.push.at.a(builderA, "setGroupSummary", Boolean.valueOf(z5));
        }
        builderA.setAutoCancel(true);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (mapM394a != null && mapM394a.containsKey("ticker")) {
            builderA.setTicker(mapM394a.get("ticker"));
        }
        if (jCurrentTimeMillis - f4953a > 10000) {
            f4953a = jCurrentTimeMillis;
            iA = htVarM428a.f542a;
            if (m586b(context, strA2)) {
                iA = a(context, strA2);
            }
            builderA.setDefaults(iA);
            if (mapM394a != null && (iA & 1) != 0) {
                String str8 = mapM394a.get("sound_uri");
                if (!TextUtils.isEmpty(str8)) {
                    if (str8.startsWith("android.resource://" + strA2)) {
                        builderA.setDefaults(iA ^ 1);
                        uri = Uri.parse(str8);
                        builderA.setSound(uri);
                    }
                }
            }
            if (mapM394a != null && Build.VERSION.SDK_INT >= 26) {
                iA2 = a(mapM394a);
                if (iA2 > 0) {
                    com.xiaomi.push.at.a(builderA, "setTimeoutAfter", Long.valueOf(iA2 * 1000));
                }
                str = mapM394a.get("channel_id");
                if (TextUtils.isEmpty(str) || context.getApplicationInfo().targetSdkVersion >= 26) {
                    str2 = "mipush_" + strA2 + "_default";
                    if (TextUtils.isEmpty(str)) {
                        str = str2;
                    } else if (com.xiaomi.push.l.m511a()) {
                        str = "mipush_" + strA2 + "_" + str;
                    }
                    com.xiaomi.push.at.a(builderA, "setChannelId", str);
                    strA = a(context, strA2, mapM394a);
                    notificationManager = (NotificationManager) context.getSystemService(PushManager.MESSAGE_TYPE_NOTI);
                    try {
                        if (com.xiaomi.push.at.a(notificationManager, "getNotificationChannel", str) == null) {
                            objNewInstance = Class.forName("android.app.NotificationChannel").getConstructor(String.class, CharSequence.class, Integer.TYPE).newInstance(str, strA, 3);
                            if (iA > -100) {
                                builderA.setSound((Uri) null, (AudioAttributes) null);
                                builderA.setDefaults(0);
                                i2 = iA & 1;
                                i3 = iA & 2;
                                i4 = iA & 4;
                                if (i2 != 1) {
                                    com.xiaomi.push.at.a(objNewInstance, "setSound", null, null);
                                }
                                if (uri != null) {
                                    com.xiaomi.push.at.a(objNewInstance, "setSound", uri, Notification.AUDIO_ATTRIBUTES_DEFAULT);
                                }
                                Object[] objArr = new Object[1];
                                if (i3 == 2) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                objArr[0] = Boolean.valueOf(z2);
                                com.xiaomi.push.at.a(objNewInstance, "enableVibration", objArr);
                                Object[] objArr2 = new Object[1];
                                if (i4 == 4) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                objArr2[0] = Boolean.valueOf(z3);
                                com.xiaomi.push.at.a(objNewInstance, "enableLights", objArr2);
                            }
                            a(objNewInstance, mapM394a);
                            com.xiaomi.push.at.a(notificationManager, "createNotificationChannel", objNewInstance);
                        }
                        objA2 = com.xiaomi.push.at.a(notificationManager, "getNotificationChannels", new Object[0]);
                        if (objA2 != null && (objA2 instanceof List) && (list = (List) objA2) != null && list.size() > 0) {
                            for (i = 0; i < list.size(); i++) {
                                Object obj = list.get(i);
                                objA3 = com.xiaomi.push.at.a(obj, "getName", new Object[0]);
                                Object objA5 = com.xiaomi.push.at.a(obj, "getId", new Object[0]);
                                String strB = com.xiaomi.push.g.b(context, strA2);
                                if (objA3 == null && objA5 != null && (objA3 instanceof CharSequence) && (objA5 instanceof String) && objA3.equals(strB)) {
                                    if (((String) objA5).startsWith("mipush_" + strA2) && !objA5.equals(str2)) {
                                        com.xiaomi.push.at.a(notificationManager, "deleteNotificationChannel", objA5);
                                    }
                                }
                            }
                        }
                    } catch (Exception e2) {
                        com.xiaomi.channel.commonutils.logger.b.a(e2);
                    }
                }
                str3 = mapM394a.get("background_color");
                if (!TextUtils.isEmpty(str3)) {
                    try {
                        int i5 = Integer.parseInt(str3);
                        builderA.setOngoing(true);
                        builderA.setColor(i5);
                        com.xiaomi.push.at.a(builderA, "setColorized", true);
                    } catch (Exception e3) {
                        com.xiaomi.channel.commonutils.logger.b.a(e3);
                    }
                }
            }
            if (com.xiaomi.push.l.c() && "com.xiaomi.xmsf".equals(context.getPackageName())) {
                com.xiaomi.push.at.a("miui.util.NotificationHelper", "setTargetPkg", context, builderA, a(icVar));
            }
            notification = builderA.getNotification();
            if (z && com.xiaomi.push.l.m511a()) {
                a(notification);
            }
            if (mapM394a != null && (objA = com.xiaomi.push.at.a(notification, "extraNotification")) != null) {
                if (!TextUtils.isEmpty(mapM394a.get("enable_keyguard"))) {
                    com.xiaomi.push.at.a(objA, "setEnableKeyguard", Boolean.valueOf(Boolean.parseBoolean(mapM394a.get("enable_keyguard"))));
                }
                if (!TextUtils.isEmpty(mapM394a.get("enable_float"))) {
                    com.xiaomi.push.at.a(objA, "setEnableFloat", Boolean.valueOf(Boolean.parseBoolean(mapM394a.get("enable_float"))));
                }
            }
            bVar.f963a = notification;
            return bVar;
        }
        iA = -100;
        uri = null;
        if (mapM394a != null) {
            iA2 = a(mapM394a);
            if (iA2 > 0) {
                com.xiaomi.push.at.a(builderA, "setTimeoutAfter", Long.valueOf(iA2 * 1000));
            }
            str = mapM394a.get("channel_id");
            if (TextUtils.isEmpty(str)) {
                str2 = "mipush_" + strA2 + "_default";
                if (TextUtils.isEmpty(str)) {
                    str = str2;
                } else if (com.xiaomi.push.l.m511a()) {
                    str = "mipush_" + strA2 + "_" + str;
                }
                com.xiaomi.push.at.a(builderA, "setChannelId", str);
                strA = a(context, strA2, mapM394a);
                notificationManager = (NotificationManager) context.getSystemService(PushManager.MESSAGE_TYPE_NOTI);
                if (com.xiaomi.push.at.a(notificationManager, "getNotificationChannel", str) == null) {
                    objNewInstance = Class.forName("android.app.NotificationChannel").getConstructor(String.class, CharSequence.class, Integer.TYPE).newInstance(str, strA, 3);
                    if (iA > -100) {
                        builderA.setSound((Uri) null, (AudioAttributes) null);
                        builderA.setDefaults(0);
                        i2 = iA & 1;
                        i3 = iA & 2;
                        i4 = iA & 4;
                        if (i2 != 1) {
                            com.xiaomi.push.at.a(objNewInstance, "setSound", null, null);
                        }
                        if (uri != null) {
                            com.xiaomi.push.at.a(objNewInstance, "setSound", uri, Notification.AUDIO_ATTRIBUTES_DEFAULT);
                        }
                        Object[] objArr3 = new Object[1];
                        if (i3 == 2) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objArr3[0] = Boolean.valueOf(z2);
                        com.xiaomi.push.at.a(objNewInstance, "enableVibration", objArr3);
                        Object[] objArr4 = new Object[1];
                        if (i4 == 4) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        objArr4[0] = Boolean.valueOf(z3);
                        com.xiaomi.push.at.a(objNewInstance, "enableLights", objArr4);
                    }
                    a(objNewInstance, mapM394a);
                    com.xiaomi.push.at.a(notificationManager, "createNotificationChannel", objNewInstance);
                }
                objA2 = com.xiaomi.push.at.a(notificationManager, "getNotificationChannels", new Object[0]);
                if (objA2 != null) {
                    while (i < list.size()) {
                        Object obj2 = list.get(i);
                        objA3 = com.xiaomi.push.at.a(obj2, "getName", new Object[0]);
                        Object objA6 = com.xiaomi.push.at.a(obj2, "getId", new Object[0]);
                        String strB2 = com.xiaomi.push.g.b(context, strA2);
                        if (objA3 == null) {
                        }
                    }
                }
            } else {
                str2 = "mipush_" + strA2 + "_default";
                if (TextUtils.isEmpty(str)) {
                    str = str2;
                } else if (com.xiaomi.push.l.m511a()) {
                    str = "mipush_" + strA2 + "_" + str;
                }
                com.xiaomi.push.at.a(builderA, "setChannelId", str);
                strA = a(context, strA2, mapM394a);
                notificationManager = (NotificationManager) context.getSystemService(PushManager.MESSAGE_TYPE_NOTI);
                if (com.xiaomi.push.at.a(notificationManager, "getNotificationChannel", str) == null) {
                    objNewInstance = Class.forName("android.app.NotificationChannel").getConstructor(String.class, CharSequence.class, Integer.TYPE).newInstance(str, strA, 3);
                    if (iA > -100) {
                        builderA.setSound((Uri) null, (AudioAttributes) null);
                        builderA.setDefaults(0);
                        i2 = iA & 1;
                        i3 = iA & 2;
                        i4 = iA & 4;
                        if (i2 != 1) {
                            com.xiaomi.push.at.a(objNewInstance, "setSound", null, null);
                        }
                        if (uri != null) {
                            com.xiaomi.push.at.a(objNewInstance, "setSound", uri, Notification.AUDIO_ATTRIBUTES_DEFAULT);
                        }
                        Object[] objArr5 = new Object[1];
                        if (i3 == 2) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objArr5[0] = Boolean.valueOf(z2);
                        com.xiaomi.push.at.a(objNewInstance, "enableVibration", objArr5);
                        Object[] objArr6 = new Object[1];
                        if (i4 == 4) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        objArr6[0] = Boolean.valueOf(z3);
                        com.xiaomi.push.at.a(objNewInstance, "enableLights", objArr6);
                    }
                    a(objNewInstance, mapM394a);
                    com.xiaomi.push.at.a(notificationManager, "createNotificationChannel", objNewInstance);
                }
                objA2 = com.xiaomi.push.at.a(notificationManager, "getNotificationChannels", new Object[0]);
                if (objA2 != null) {
                    while (i < list.size()) {
                        Object obj3 = list.get(i);
                        objA3 = com.xiaomi.push.at.a(obj3, "getName", new Object[0]);
                        Object objA7 = com.xiaomi.push.at.a(obj3, "getId", new Object[0]);
                        String strB3 = com.xiaomi.push.g.b(context, strA2);
                        if (objA3 == null) {
                        }
                    }
                }
            }
            str3 = mapM394a.get("background_color");
            if (!TextUtils.isEmpty(str3)) {
                int i6 = Integer.parseInt(str3);
                builderA.setOngoing(true);
                builderA.setColor(i6);
                com.xiaomi.push.at.a(builderA, "setColorized", true);
            }
        }
        if (com.xiaomi.push.l.c()) {
            com.xiaomi.push.at.a("miui.util.NotificationHelper", "setTargetPkg", context, builderA, a(icVar));
        }
        notification = builderA.getNotification();
        if (z) {
            a(notification);
        }
        if (mapM394a != null) {
            if (!TextUtils.isEmpty(mapM394a.get("enable_keyguard"))) {
                com.xiaomi.push.at.a(objA, "setEnableKeyguard", Boolean.valueOf(Boolean.parseBoolean(mapM394a.get("enable_keyguard"))));
            }
            if (!TextUtils.isEmpty(mapM394a.get("enable_float"))) {
                com.xiaomi.push.at.a(objA, "setEnableFloat", Boolean.valueOf(Boolean.parseBoolean(mapM394a.get("enable_float"))));
            }
        }
        bVar.f963a = notification;
        return bVar;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0114 A[PHI: r0
      0x0114: PHI (r0v7 'e' java.lang.Throwable) = 
      (r0v4 'e' java.lang.Throwable)
      (r0v5 'e' java.lang.Throwable)
      (r0v6 'e' java.lang.Throwable)
      (r0v9 'e' java.lang.Throwable)
     binds: [B:22:0x0106, B:31:0x0112, B:25:0x010a, B:28:0x010e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static c m578a(Context context, ic icVar, byte[] bArr) {
        Notification notification;
        String str;
        c cVar = new c();
        if (com.xiaomi.push.g.m321a(context, a(icVar)) == com.xiaomi.push.g.a.NOT_ALLOWED) {
            ht htVarM428a = icVar.m428a();
            if (htVarM428a != null) {
                ev.a(context.getApplicationContext()).a(icVar.b(), b(icVar), htVarM428a.m393a(), "Do not notify because user block " + a(icVar) + "‘s notification");
            }
            str = "Do not notify because user block " + a(icVar) + "‘s notification";
        } else {
            NotificationManager notificationManager = (NotificationManager) context.getSystemService(PushManager.MESSAGE_TYPE_NOTI);
            ht htVarM428a2 = icVar.m428a();
            RemoteViews remoteViewsA = a(context, icVar, bArr);
            PendingIntent pendingIntentA = a(context, icVar, htVarM428a2, bArr);
            if (pendingIntentA != null) {
                if (Build.VERSION.SDK_INT >= 11) {
                    b bVarA = a(context, icVar, bArr, remoteViewsA, pendingIntentA);
                    cVar.f4956a = bVarA.f4955a;
                    cVar.f964a = a(icVar);
                    notification = bVarA.f963a;
                } else {
                    notification = new Notification(b(context, a(icVar)), null, System.currentTimeMillis());
                    String[] strArrA = a(context, htVarM428a2);
                    try {
                        notification.getClass().getMethod("setLatestEventInfo", Context.class, CharSequence.class, CharSequence.class, PendingIntent.class).invoke(notification, context, strArrA[0], strArrA[1], pendingIntentA);
                    } catch (IllegalAccessException e) {
                        e = e;
                        if (htVarM428a2 != null) {
                            ev.a(context.getApplicationContext()).a(icVar.b(), b(icVar), htVarM428a2.m393a(), e);
                        }
                        com.xiaomi.channel.commonutils.logger.b.a(e);
                    } catch (IllegalArgumentException e2) {
                        e = e2;
                        if (htVarM428a2 != null) {
                            ev.a(context.getApplicationContext()).a(icVar.b(), b(icVar), htVarM428a2.m393a(), e);
                        }
                        com.xiaomi.channel.commonutils.logger.b.a(e);
                    } catch (NoSuchMethodException e3) {
                        e = e3;
                        if (htVarM428a2 != null) {
                            ev.a(context.getApplicationContext()).a(icVar.b(), b(icVar), htVarM428a2.m393a(), e);
                        }
                        com.xiaomi.channel.commonutils.logger.b.a(e);
                    } catch (InvocationTargetException e4) {
                        e = e4;
                        if (htVarM428a2 != null) {
                            ev.a(context.getApplicationContext()).a(icVar.b(), b(icVar), htVarM428a2.m393a(), e);
                        }
                        com.xiaomi.channel.commonutils.logger.b.a(e);
                    }
                    Map<String, String> mapM394a = htVarM428a2.m394a();
                    if (mapM394a != null && mapM394a.containsKey("ticker")) {
                        notification.tickerText = mapM394a.get("ticker");
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (jCurrentTimeMillis - f4953a > 10000) {
                        f4953a = jCurrentTimeMillis;
                        int iA = htVarM428a2.f542a;
                        if (m586b(context, a(icVar))) {
                            iA = a(context, a(icVar));
                        }
                        notification.defaults = iA;
                        if (mapM394a != null && (iA & 1) != 0) {
                            String str2 = mapM394a.get("sound_uri");
                            if (!TextUtils.isEmpty(str2)) {
                                if (str2.startsWith("android.resource://" + a(icVar))) {
                                    notification.defaults = iA ^ 1;
                                    notification.sound = Uri.parse(str2);
                                }
                            }
                        }
                    }
                    notification.flags |= 16;
                    if (remoteViewsA != null) {
                        notification.contentView = remoteViewsA;
                    }
                }
                if (com.xiaomi.push.l.m511a() && Build.VERSION.SDK_INT >= 19) {
                    if (!TextUtils.isEmpty(htVarM428a2.m393a())) {
                        notification.extras.putString("message_id", htVarM428a2.m393a());
                    }
                    String str3 = htVarM428a2.m399b() == null ? null : htVarM428a2.m399b().get("score_info");
                    if (!TextUtils.isEmpty(str3)) {
                        notification.extras.putString("score_info", str3);
                    }
                    int i = -1;
                    if (c(icVar)) {
                        i = 1000;
                    } else if (m582a(icVar)) {
                        i = 3000;
                    }
                    notification.extras.putString("eventMessageType", String.valueOf(i));
                    notification.extras.putString("target_package", a(icVar));
                }
                String str4 = htVarM428a2.m394a() != null ? htVarM428a2.m394a().get("message_count") : null;
                if (com.xiaomi.push.l.m511a() && str4 != null) {
                    try {
                        a(notification, Integer.parseInt(str4));
                    } catch (NumberFormatException e5) {
                        if (htVarM428a2 != null) {
                            ev.a(context.getApplicationContext()).a(icVar.b(), b(icVar), htVarM428a2.m393a(), e5);
                        }
                        com.xiaomi.channel.commonutils.logger.b.a(e5);
                    }
                }
                if (!com.xiaomi.push.l.c() && "com.xiaomi.xmsf".equals(context.getPackageName())) {
                    a(notification, a(icVar));
                }
                int iHashCode = ((a(icVar).hashCode() / 10) * 10) + htVarM428a2.c();
                notificationManager.notify(iHashCode, notification);
                if (com.xiaomi.push.l.m511a() && "com.xiaomi.xmsf".equals(context.getPackageName())) {
                    a(context, notification, iHashCode, a(icVar));
                }
                if (m582a(icVar)) {
                    ev.a(context.getApplicationContext()).a(icVar.b(), b(icVar), htVarM428a2.m393a(), com.ximalaya.ting.android.hybridview.b.a.cHu, "try show business message");
                }
                if (c(icVar)) {
                    ev.a(context.getApplicationContext()).a(icVar.b(), b(icVar), htVarM428a2.m393a(), 1002, "try show notification message");
                }
                if (Build.VERSION.SDK_INT < 26) {
                    com.xiaomi.push.ai aiVarA = com.xiaomi.push.ai.a(context);
                    aiVarA.m97a(iHashCode);
                    int iA2 = a(htVarM428a2.m394a());
                    if (iA2 > 0) {
                        aiVarA.b(new aa(iHashCode, notificationManager), iA2);
                    }
                }
                Pair<Integer, ic> pair = new Pair<>(Integer.valueOf(iHashCode), icVar);
                synchronized (f959a) {
                    f959a.add(pair);
                    if (f959a.size() > 100) {
                        f959a.remove();
                    }
                }
                return cVar;
            }
            if (htVarM428a2 != null) {
                ev.a(context.getApplicationContext()).a(icVar.b(), b(icVar), htVarM428a2.m393a(), "The click PendingIntent is null. ");
            }
            str = "The click PendingIntent is null. ";
        }
        com.xiaomi.channel.commonutils.logger.b.m17a(str);
        return cVar;
    }

    private static d a(NotificationManager notificationManager, String str, String str2) {
        StatusBarNotification[] activeNotifications;
        Object objA;
        d dVar = new d();
        if (notificationManager != null && Build.VERSION.SDK_INT >= 23 && !TextUtils.isEmpty(str) && (activeNotifications = notificationManager.getActiveNotifications()) != null && activeNotifications.length > 0) {
            for (StatusBarNotification statusBarNotification : activeNotifications) {
                if (statusBarNotification != null) {
                    String packageName = statusBarNotification.getPackageName();
                    String group = statusBarNotification.getNotification() != null ? statusBarNotification.getNotification().getGroup() : "";
                    if (!TextUtils.isEmpty(group)) {
                        String str3 = packageName + group;
                        if (str2.equals(str3) && (objA = com.xiaomi.push.at.a(statusBarNotification.getNotification(), "isGroupSummary", (Object[]) null)) != null && (objA instanceof Boolean) && ((Boolean) Boolean.class.cast(objA)).booleanValue()) {
                            dVar.f965a = true;
                        } else {
                            dVar.f4957a.put(str3, Integer.valueOf((dVar.f4957a.containsKey(str3) ? dVar.f4957a.get(str3).intValue() : 0) + 1));
                            HashSet<Integer> hashSet = dVar.f4958b.containsKey(str3) ? dVar.f4958b.get(str3) : null;
                            if (hashSet == null) {
                                hashSet = new HashSet<>();
                                dVar.f4958b.put(str3, hashSet);
                            }
                            hashSet.add(Integer.valueOf(statusBarNotification.getId()));
                        }
                    }
                }
            }
        }
        return dVar;
    }

    private static String a(Context context, String str, Map<String, String> map) {
        return (map == null || TextUtils.isEmpty(map.get("channel_name"))) ? com.xiaomi.push.g.b(context, str) : map.get("channel_name");
    }

    static String a(ic icVar) {
        ht htVarM428a;
        if ("com.xiaomi.xmsf".equals(icVar.f639b) && (htVarM428a = icVar.m428a()) != null && htVarM428a.m394a() != null) {
            String str = htVarM428a.m394a().get("miui_package_name");
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
        }
        return icVar.f639b;
    }

    private static void a(Notification notification, int i) {
        Object objA = com.xiaomi.push.at.a(notification, "extraNotification");
        if (objA != null) {
            com.xiaomi.push.at.a(objA, "setMessageCount", Integer.valueOf(i));
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static void m579a(NotificationManager notificationManager, String str, String str2) {
        int iA = a(str, str2);
        com.xiaomi.channel.commonutils.logger.b.b("GROUPSUMMARY  : cancelGroupSummarytargetPackageName = " + str + " id = " + iA);
        notificationManager.cancel(iA);
    }

    @TargetApi(23)
    private static void a(Context context, Notification notification, int i, String str) {
        HashSet<Integer> hashSet;
        NotificationManager notificationManager = (NotificationManager) context.getSystemService(PushManager.MESSAGE_TYPE_NOTI);
        String str2 = context.getPackageName() + notification.getGroup();
        d dVarA = a(notificationManager, notification.getGroup(), str2);
        boolean z = false;
        int iIntValue = dVarA.f4957a.containsKey(str2) ? dVarA.f4957a.get(str2).intValue() : 0;
        if (dVarA.f4958b.containsKey(str2) && (hashSet = dVarA.f4958b.get(str2)) != null && hashSet.contains(Integer.valueOf(i))) {
            z = true;
        }
        if (iIntValue > 1 || (iIntValue == 1 && !z)) {
            if (dVarA.f965a) {
                return;
            }
            a(context, str, notification, notificationManager);
        } else {
            if (iIntValue >= 1 || !dVarA.f965a) {
                return;
            }
            m579a(notificationManager, str, notification.getGroup());
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static void m580a(Context context, String str) {
        a(context, str, -1);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static void a(Context context, String str, int i) {
        NotificationManager notificationManager = (NotificationManager) context.getSystemService(PushManager.MESSAGE_TYPE_NOTI);
        int iHashCode = ((str.hashCode() / 10) * 10) + i;
        LinkedList linkedList = new LinkedList();
        if (i >= 0) {
            notificationManager.cancel(iHashCode);
        }
        synchronized (f959a) {
            for (Pair<Integer, ic> pair : f959a) {
                ic icVar = (ic) pair.second;
                if (icVar != null) {
                    String strA = a(icVar);
                    if (i >= 0) {
                        if (iHashCode == ((Integer) pair.first).intValue() && TextUtils.equals(strA, str)) {
                            linkedList.add(pair);
                        }
                    } else if (i == -1 && TextUtils.equals(strA, str)) {
                        notificationManager.cancel(((Integer) pair.first).intValue());
                        linkedList.add(pair);
                    }
                }
            }
            if (f959a != null) {
                f959a.removeAll(linkedList);
                a(context, (LinkedList<? extends Object>) linkedList);
            }
        }
    }

    @TargetApi(23)
    private static void a(Context context, String str, Notification notification, NotificationManager notificationManager) {
        try {
            if (Build.VERSION.SDK_INT >= 23) {
                String group = notification.getGroup();
                Notification notificationBuild = null;
                if (Build.VERSION.SDK_INT >= 26) {
                    if (com.xiaomi.push.at.a(notificationManager, "getNotificationChannel", "groupSummary") == null) {
                        com.xiaomi.push.at.a(notificationManager, "createNotificationChannel", Class.forName("android.app.NotificationChannel").getConstructor(String.class, CharSequence.class, Integer.TYPE).newInstance("groupSummary", "group_summary", 3));
                    }
                    if (!TextUtils.isEmpty(group)) {
                        Notification.Builder builder = new Notification.Builder(context);
                        builder.setContentTitle("GroupSummary").setContentText("GroupSummary").setLargeIcon(notification.getLargeIcon()).setSmallIcon(notification.getSmallIcon()).setAutoCancel(true).setGroup(group).setGroupSummary(true);
                        com.xiaomi.push.at.a(builder, "setChannelId", "groupSummary");
                        notificationBuild = builder.build();
                    }
                } else if (!TextUtils.isEmpty(group)) {
                    Notification.Builder builder2 = new Notification.Builder(context);
                    builder2.setContentTitle("GroupSummary").setContentText("GroupSummary").setLargeIcon(notification.getLargeIcon()).setSmallIcon(notification.getSmallIcon()).setPriority(0).setDefaults(-1).setAutoCancel(true).setGroup(group).setGroupSummary(true);
                    notificationBuild = builder2.build();
                }
                if (notificationBuild != null && !com.xiaomi.push.l.c() && "com.xiaomi.xmsf".equals(context.getPackageName())) {
                    a(notificationBuild, str);
                    if (notificationBuild.extras != null) {
                        notificationBuild.extras.putString("target_package", str);
                    }
                }
                int iA = a(str, group);
                if (notificationBuild != null) {
                    notificationManager.notify(iA, notificationBuild);
                    com.xiaomi.channel.commonutils.logger.b.b("GROUPSUMMARY  : showGroupSummary targetPackageName = " + str + " id = " + iA);
                }
            }
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static void a(Context context, String str, String str2, String str3) {
        if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
            return;
        }
        NotificationManager notificationManager = (NotificationManager) context.getSystemService(PushManager.MESSAGE_TYPE_NOTI);
        LinkedList linkedList = new LinkedList();
        synchronized (f959a) {
            for (Pair<Integer, ic> pair : f959a) {
                ic icVar = (ic) pair.second;
                if (icVar != null) {
                    String strA = a(icVar);
                    ht htVarM428a = icVar.m428a();
                    if (htVarM428a != null && TextUtils.equals(strA, str)) {
                        String strM401c = htVarM428a.m401c();
                        String strD = htVarM428a.d();
                        if (!TextUtils.isEmpty(strM401c) && !TextUtils.isEmpty(strD) && m583a(str2, strM401c) && m583a(str3, strD)) {
                            notificationManager.cancel(((Integer) pair.first).intValue());
                            linkedList.add(pair);
                        }
                    }
                }
            }
            if (f959a != null) {
                f959a.removeAll(linkedList);
                a(context, (LinkedList<? extends Object>) linkedList);
            }
        }
    }

    public static void a(Context context, LinkedList<? extends Object> linkedList) {
        if (linkedList == null || linkedList.size() <= 0) {
            return;
        }
        be.a(context, "category_clear_notification", "clear_notification", linkedList.size(), "");
    }

    private static void a(Object obj, Map<String, String> map) {
        if (map == null || TextUtils.isEmpty(map.get("channel_description"))) {
            return;
        }
        com.xiaomi.push.at.a(obj, "setDescription", map.get("channel_description"));
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m581a(Context context, String str) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
        if (runningAppProcesses == null) {
            return false;
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.importance == 100 && Arrays.asList(runningAppProcessInfo.pkgList).contains(str)) {
                return true;
            }
        }
        return false;
    }

    private static boolean a(ht htVar) {
        if (htVar == null) {
            return false;
        }
        String strM393a = htVar.m393a();
        return !TextUtils.isEmpty(strM393a) && strM393a.length() == 22 && "satuigm".indexOf(strM393a.charAt(0)) >= 0;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m582a(ic icVar) {
        ht htVarM428a = icVar.m428a();
        return a(htVarM428a) && htVarM428a.l();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static boolean m583a(String str, String str2) {
        return TextUtils.isEmpty(str) || str2.contains(str);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m584a(Map<String, String> map) {
        if (map == null || !map.containsKey("notify_foreground")) {
            return true;
        }
        return "1".equals(map.get("notify_foreground"));
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0072 A[PHI: r0 r3
      0x0072: PHI (r0v4 java.lang.String) = (r0v2 java.lang.String), (r0v5 java.lang.String) binds: [B:18:0x0070, B:10:0x004e] A[DONT_GENERATE, DONT_INLINE]
      0x0072: PHI (r3v15 java.lang.String) = (r3v14 java.lang.String), (r3v21 java.lang.String) binds: [B:18:0x0070, B:10:0x004e] A[DONT_GENERATE, DONT_INLINE]] */
    private static String[] a(Context context, ht htVar) {
        String str;
        String strM401c = htVar.m401c();
        String strD = htVar.d();
        Map<String, String> mapM394a = htVar.m394a();
        if (mapM394a != null) {
            int iIntValue = Float.valueOf((context.getResources().getDisplayMetrics().widthPixels / context.getResources().getDisplayMetrics().density) + 0.5f).intValue();
            if (iIntValue <= 320) {
                String str2 = mapM394a.get("title_short");
                if (!TextUtils.isEmpty(str2)) {
                    strM401c = str2;
                }
                str = mapM394a.get("description_short");
                if (!TextUtils.isEmpty(str)) {
                    strD = str;
                }
            } else if (iIntValue > 360) {
                String str3 = mapM394a.get("title_long");
                if (!TextUtils.isEmpty(str3)) {
                    strM401c = str3;
                }
                str = mapM394a.get("description_long");
                if (!TextUtils.isEmpty(str)) {
                    strD = str;
                }
            }
        }
        return new String[]{strM401c, strD};
    }

    private static int b(Context context, String str) {
        int iA = a(context, str, "mipush_notification");
        int iA2 = a(context, str, "mipush_small_notification");
        if (iA <= 0) {
            iA = iA2 > 0 ? iA2 : context.getApplicationInfo().icon;
        }
        return (iA != 0 || Build.VERSION.SDK_INT < 9) ? iA : context.getApplicationInfo().logo;
    }

    public static String b(ic icVar) {
        if (m582a(icVar)) {
            return "E100002";
        }
        if (c(icVar)) {
            return "E100000";
        }
        if (m587b(icVar)) {
            return "E100001";
        }
        return d(icVar) ? "E100003" : "";
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    static void m585b(Context context, String str) {
        context.getSharedPreferences("pref_notify_type", 0).edit().remove(str).commit();
    }

    static void b(Context context, String str, int i) {
        context.getSharedPreferences("pref_notify_type", 0).edit().putInt(str, i).commit();
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    static boolean m586b(Context context, String str) {
        return context.getSharedPreferences("pref_notify_type", 0).contains(str);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public static boolean m587b(ic icVar) {
        ht htVarM428a = icVar.m428a();
        return a(htVarM428a) && htVarM428a.f548b == 1 && !m582a(icVar);
    }

    public static boolean c(ic icVar) {
        ht htVarM428a = icVar.m428a();
        return a(htVarM428a) && htVarM428a.f548b == 0 && !m582a(icVar);
    }

    public static boolean d(ic icVar) {
        return icVar.a() == hg.Registration;
    }

    public static boolean e(ic icVar) {
        return m582a(icVar) || c(icVar) || m587b(icVar);
    }
}
