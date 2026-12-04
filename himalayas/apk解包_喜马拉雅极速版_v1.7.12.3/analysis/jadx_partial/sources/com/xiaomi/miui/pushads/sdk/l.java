package com.xiaomi.miui.pushads.sdk;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.coloros.mcssdk.PushManager;
import com.xiaomi.mipush.sdk.MiPushClient;
import com.xiaomi.push.cd;
import com.xiaomi.push.ce;
import com.xiaomi.push.cg;
import com.xiaomi.push.cj;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class l extends MiPushClient.MiPushClientCallback implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static l f4485a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    static final /* synthetic */ boolean f121a = !l.class.desiredAssertionStatus();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private int f122a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f123a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private SharedPreferences f124a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Handler f125a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private e f126a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private g f127a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private cd f128a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private cj f129a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String f130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f4486b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private String f131b;
    private String c;

    private PendingIntent a(h hVar, int i) {
        Intent intent = new Intent(this.f123a, (Class<?>) MiPushRelayTraceService.class);
        Bundle bundle = new Bundle();
        bundle.putAll(hVar.a());
        bundle.putInt("intenttype", i);
        if (i == 2 && this.f126a != null) {
            PendingIntent pendingIntentA = this.f126a.a(new h(hVar));
            if (pendingIntentA != null) {
                bundle.putParcelable("pendingintent", pendingIntentA);
            }
        }
        intent.putExtras(bundle);
        int i2 = (int) hVar.f199a;
        return PendingIntent.getService(this.f123a, (i2 * i2) + i, intent, 134217728);
    }

    public static synchronized l a() {
        return f4485a;
    }

    private void a(h hVar) {
        Bitmap bitmapDecodeFile;
        a("sdk handle notify");
        int iHashCode = hVar.f4476a.hashCode() + hVar.d.hashCode();
        int iA = this.f126a.a();
        Notification.Builder builder = new Notification.Builder(this.f123a);
        if (iA != 0) {
            builder.setSmallIcon(iA);
        }
        NotificationBaseRemoteView notificationBaseRemoteView = new NotificationBaseRemoteView(this.f123a);
        notificationBaseRemoteView.a(hVar.d, hVar.e);
        notificationBaseRemoteView.a(iA);
        a(hVar, iHashCode, notificationBaseRemoteView);
        builder.setContent(notificationBaseRemoteView);
        builder.setTicker(hVar.c).setAutoCancel(true);
        builder.setContentIntent(a(hVar, 2));
        builder.setDeleteIntent(a(hVar, 1));
        Notification notificationBuild = builder.build();
        if (!TextUtils.isEmpty(hVar.a()) && (bitmapDecodeFile = BitmapFactory.decodeFile(hVar.a())) != null) {
            a("big picture");
            NotificationBigRemoteView notificationBigRemoteView = new NotificationBigRemoteView(this.f123a);
            notificationBigRemoteView.a(hVar.d, hVar.e);
            notificationBigRemoteView.a(iA);
            notificationBigRemoteView.a(bitmapDecodeFile);
            a(hVar, iHashCode, notificationBigRemoteView);
            notificationBuild.bigContentView = notificationBigRemoteView;
        }
        ((NotificationManager) this.f123a.getSystemService(PushManager.MESSAGE_TYPE_NOTI)).notify(iHashCode, notificationBuild);
    }

    private void a(h hVar, int i, NotificationBaseRemoteView notificationBaseRemoteView) {
        e eVar;
        PendingIntent pendingIntentB = (hVar.g == null || TextUtils.isEmpty(hVar.g.trim()) || (eVar = this.f126a) == null) ? null : eVar.b(new h(hVar));
        if (pendingIntentB == null) {
            return;
        }
        Intent intent = new Intent(this.f123a, (Class<?>) MiPushRelayTraceService.class);
        Bundle bundle = new Bundle();
        bundle.putAll(hVar.a());
        bundle.putInt("intenttype", 2);
        bundle.putInt("notifyid", i);
        bundle.putParcelable("pendingintent", pendingIntentB);
        intent.putExtras(bundle);
        int i2 = (int) hVar.f199a;
        notificationBaseRemoteView.a(hVar.g, PendingIntent.getService(this.f123a, (i2 * i2) + 3, intent, 134217728));
    }

    private void a(ce ceVar) {
        if (this.f129a != null) {
            a(this.f131b + "--->receivedT " + ceVar.f199a);
            this.f129a.c(new cg(ceVar));
        }
    }

    public static void a(String str) {
        Log.d("ads-notify-fd5dfce4", str);
    }

    private void a(String str, int i, String str2) {
        new j(this.f123a, this.f124a, str, i, str2, this).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new String[0]);
    }

    private void a(String str, long j, int i) {
        this.f4486b++;
        d.a("存入cache 的数量: " + this.f4486b);
        g gVar = this.f127a;
        if (gVar != null) {
            gVar.a(str, j, i);
            this.f127a.a();
        }
    }

    private void a(String str, String str2) {
        a(str, 0, str2);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private boolean m89a(ce ceVar) {
        int i;
        SharedPreferences sharedPreferences;
        String str;
        int i2;
        if (ceVar.c <= 0) {
            a("white user");
            return true;
        }
        switch (ceVar.f4550a) {
            case 1:
                i = ceVar.c * 4;
                a("bubble uplimit: " + i);
                sharedPreferences = this.f124a;
                str = "bubblecount";
                i2 = sharedPreferences.getInt(str, 0);
                break;
            case 2:
                i = ceVar.c;
                a("notify uplimit: " + i);
                sharedPreferences = this.f124a;
                str = "notifycount";
                i2 = sharedPreferences.getInt(str, 0);
                break;
            default:
                i = 0;
                i2 = 0;
                break;
        }
        if (i2 <= i) {
            return true;
        }
        a("reach up limit---already count： " + i2 + " 上限: " + i);
        return false;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private boolean m90a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.optInt("showType") != 1000) {
                return false;
            }
            if (this.f128a != null) {
                this.f128a.a(jSONObject.optString("content"));
                return true;
            }
            Log.e("ads-notify-fd5dfce4", "接受到外部的消息，但是外部的listener");
            return true;
        } catch (JSONException unused) {
            return true;
        }
    }

    private void b(ce ceVar) {
        a(ceVar);
        if (ceVar.f4550a == 1) {
            a aVar = (a) ceVar;
            e eVar = this.f126a;
            if (eVar != null) {
                eVar.a(aVar);
                return;
            }
            return;
        }
        if (ceVar.f4550a == 2) {
            h hVar = (h) ceVar;
            try {
                a(this.f131b + "--->get notify");
                if (this.f126a != null) {
                    if (this.f126a.m85a(new h(hVar))) {
                        return;
                    }
                    a(hVar);
                }
            } catch (Exception unused) {
                Log.e("ads-notify-fd5dfce4", "SDK 发出notification 失败");
            }
        }
    }

    public synchronized int a(int i) {
        int i2;
        SharedPreferences sharedPreferences;
        String str;
        i2 = 0;
        try {
            if (i == 2) {
                sharedPreferences = this.f124a;
                str = "notifycount";
            } else if (i == 1) {
                sharedPreferences = this.f124a;
                str = "bubblecount";
            }
            i2 = sharedPreferences.getInt(str, 0);
        } catch (Throwable th) {
            throw th;
        }
        return i2;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized void m91a(int i) {
        SharedPreferences.Editor editorPutInt;
        try {
            if (i == 2) {
                editorPutInt = this.f124a.edit().putInt("notifycount", this.f124a.getInt("notifycount", 0) + 1);
            } else if (i == 1) {
                editorPutInt = this.f124a.edit().putInt("bubblecount", this.f124a.getInt("bubblecount", 0) + 1);
            }
            editorPutInt.commit();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.xiaomi.miui.pushads.sdk.c
    public void a(int i, ce ceVar, j jVar) {
        String str;
        if (ceVar == null) {
            a(this.f131b + "--->cell is null");
            return;
        }
        if (i == -1) {
            a(this.f131b + "--->download failed: " + ceVar.f199a);
            ceVar.d = ceVar.d + 1;
            if (ceVar.d < 10) {
                d.a("下载失败写入缓存 " + ceVar.h + "  " + ceVar.f201b + "  " + ceVar.d);
                a(ceVar.h, ceVar.f201b, ceVar.d);
            } else {
                str = "下载失败次数超过 10 不写入缓存";
                d.a(str);
            }
        } else if (i == 0) {
            if (ceVar.c > 0) {
                this.f122a++;
                a().m91a(ceVar.f4550a);
            }
            a(this.f131b + "--->download sucess: id: " + ceVar.f199a + " type: " + ceVar.f4550a + " count: " + a().a(ceVar.f4550a));
        } else {
            Log.w("com.miui.ads", "广告无效或者超过限制 " + i);
            str = "广告无效或者超过限制";
            d.a(str);
        }
        if (this.f126a == null || i != 0) {
            return;
        }
        if (m89a(ceVar)) {
            b(ceVar);
            return;
        }
        a(this.f131b + "--->reach limit, no return to app");
    }

    @Override // com.xiaomi.mipush.sdk.MiPushClient.MiPushClientCallback
    public void onCommandResult(String str, long j, String str2, List<String> list) {
        a(this.f131b + "--->onCommandResult == " + str + " resultCode: " + j + " reason: " + str2);
        for (int i = 0; i < list.size(); i++) {
            a("param: " + list.get(i));
        }
        if (TextUtils.equals(MiPushClient.COMMAND_SET_ALIAS, str)) {
            boolean z = false;
            for (int i2 = 0; i2 < list.size(); i2++) {
                if (TextUtils.equals(this.f130a, list.get(i2))) {
                    a(this.f131b + "--->alias ok: ");
                    z = true;
                }
            }
            if (z) {
                return;
            }
            a(this.f131b + "--->alias failed, retry: ");
        }
    }

    @Override // com.xiaomi.mipush.sdk.MiPushClient.MiPushClientCallback
    public void onInitializeResult(long j, String str, String str2) {
        if (this.f126a != null) {
            Message messageObtainMessage = this.f125a.obtainMessage();
            messageObtainMessage.what = 4;
            messageObtainMessage.arg1 = (int) j;
            messageObtainMessage.obj = str2;
            this.f125a.sendMessage(messageObtainMessage);
        }
        if (0 != j) {
            a(this.f131b + "--->chanle failed， need app reopen");
            return;
        }
        a(this.f131b + "--->cahnel OK");
        this.f125a.sendEmptyMessage(3);
        if (!f.a(this.c)) {
            this.f125a.sendEmptyMessage(6);
        }
        this.f125a.sendEmptyMessage(5);
    }

    @Override // com.xiaomi.mipush.sdk.MiPushClient.MiPushClientCallback
    public void onReceiveMessage(String str, String str2, String str3, boolean z) {
        a(this.f131b + "--->##" + str3);
        if (f.a(this.f130a) && f.a(this.c)) {
            a(this.f131b + "--->no alias，ignore the msg " + str + "##" + str3);
            return;
        }
        if (!f.a(str2) && !f.a(this.f130a) && !TextUtils.equals(this.f130a, str2)) {
            a(this.f131b + "--->get msg for different alias. unset " + str + "##" + str3);
            MiPushClient.unsetAlias(this.f123a, str2, getCategory());
            return;
        }
        if (f.a(str3) || f.a(this.c) || TextUtils.equals(this.c, str3)) {
            if (m90a(str)) {
                return;
            }
            a(str, this.f131b);
            return;
        }
        a(this.f131b + "--->get msg for old topic, unset " + str + "##" + str3);
        MiPushClient.unsubscribe(this.f123a, str3, getCategory());
    }

    @Override // com.xiaomi.mipush.sdk.MiPushClient.MiPushClientCallback
    public void onSubscribeResult(long j, String str, String str2) {
        a(this.f131b + "--->topic resultCode: " + j + " reason: " + str + " topic: " + str2);
        if (j != 0) {
            this.f125a.sendEmptyMessageDelayed(6, 3600000L);
        }
    }

    @Override // com.xiaomi.mipush.sdk.MiPushClient.MiPushClientCallback
    public void onUnsubscribeResult(long j, String str, String str2) {
        a(this.f131b + "--->unsuscribe topic resultCode: " + j + " reason: " + str + " topic: " + str2);
    }
}
