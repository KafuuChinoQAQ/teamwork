package com.xiaomi.miui.pushads.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.xiaomi.mipush.sdk.MiPushClient;
import com.xiaomi.push.ce;
import com.xiaomi.push.cf;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class k extends MiPushClient.MiPushClientCallback implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static k f4481a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private int f112a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f113a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private SharedPreferences f114a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Handler f115a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private g f116a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private cf f117a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String f118a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f4482b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private String f119b;

    public enum a {
        NONE,
        Wifi,
        MN2G,
        MN3G,
        MN4G
    }

    public static synchronized k a() {
        return f4481a;
    }

    public static void a(String str) {
        Log.d("ads-notify-fd5dfce4", str);
    }

    private void a(String str, int i, String str2) {
        new j(this.f113a, this.f114a, str, i, str2, this).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new String[0]);
    }

    private void a(String str, long j, int i) {
        this.f4482b++;
        d.a("存入cache 的数量: " + this.f4482b);
        this.f116a.a(str, j, i);
        this.f116a.a();
    }

    private void a(String str, String str2) {
        a(str, 0, str2);
    }

    private boolean a(ce ceVar) {
        int i;
        SharedPreferences sharedPreferences;
        String str;
        int i2;
        if (ceVar.c <= 0) {
            a("白名单用户");
            return true;
        }
        switch (ceVar.f4550a) {
            case 1:
                i = ceVar.c * 4;
                a("冒泡上限: " + i);
                sharedPreferences = this.f114a;
                str = "bubblecount";
                i2 = sharedPreferences.getInt(str, 0);
                break;
            case 2:
                i = ceVar.c;
                a("通知上限: " + i);
                sharedPreferences = this.f114a;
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
        a("广告次数超过上限---已经获得次数： " + i2 + " 上限: " + i);
        return false;
    }

    public synchronized int a(int i) {
        int i2;
        SharedPreferences sharedPreferences;
        String str;
        i2 = 0;
        try {
            if (i == 2) {
                sharedPreferences = this.f114a;
                str = "notifycount";
            } else if (i == 1) {
                sharedPreferences = this.f114a;
                str = "bubblecount";
            }
            i2 = sharedPreferences.getInt(str, 0);
        } catch (Throwable th) {
            throw th;
        }
        return i2;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized void m88a(int i) {
        SharedPreferences.Editor editorPutInt;
        try {
            if (i == 2) {
                editorPutInt = this.f114a.edit().putInt("notifycount", this.f114a.getInt("notifycount", 0) + 1);
            } else if (i == 1) {
                editorPutInt = this.f114a.edit().putInt("bubblecount", this.f114a.getInt("bubblecount", 0) + 1);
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
            a("返回广告为null");
            return;
        }
        if (i == -1) {
            a("广告下载失败: " + ceVar.f199a);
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
                this.f112a++;
                a().m88a(ceVar.f4550a);
            }
            a("广告下载成功: id: " + ceVar.f199a + " 类型: " + ceVar.f4550a + " 成功次数: " + a().a(ceVar.f4550a));
        } else {
            Log.w("com.miui.ads", "广告无效或者超过限制 " + i);
            str = "广告无效或者超过限制";
            d.a(str);
        }
        if (this.f117a == null || i != 0) {
            return;
        }
        if (!a(ceVar)) {
            a("广告数量超过限制，不返回给APP");
        } else {
            a("===========给APP 发送广告信息");
            this.f117a.a(ceVar);
        }
    }

    @Override // com.xiaomi.mipush.sdk.MiPushClient.MiPushClientCallback
    public void onCommandResult(String str, long j, String str2, List<String> list) {
        if (j != 0) {
            a("命令失败: " + str + " code: " + j + " reason: " + str2);
            for (int i = 0; i < list.size(); i++) {
                a("param: " + list.get(i));
            }
        }
        if (TextUtils.equals(MiPushClient.COMMAND_SET_ALIAS, str)) {
            boolean z = false;
            for (int i2 = 0; i2 < list.size(); i2++) {
                if (TextUtils.equals(this.f118a, list.get(i2))) {
                    a("设置别名成功: ");
                    z = true;
                }
            }
            if (z) {
                return;
            }
            a("设置别名失败，重新设置: ");
            this.f115a.sendEmptyMessage(2);
        }
    }

    @Override // com.xiaomi.mipush.sdk.MiPushClient.MiPushClientCallback
    public void onInitializeResult(long j, String str, String str2) {
        if (this.f117a != null) {
            Message messageObtainMessage = this.f115a.obtainMessage();
            messageObtainMessage.what = 4;
            messageObtainMessage.arg1 = (int) j;
            messageObtainMessage.obj = str2;
            this.f115a.sendMessage(messageObtainMessage);
        }
        if (0 != j) {
            a("通道初始化失败， 已经通知了app，需要重新 open 通道");
            return;
        }
        a("通道进行初始化OK");
        this.f115a.sendEmptyMessage(3);
        this.f115a.sendEmptyMessage(5);
    }

    @Override // com.xiaomi.mipush.sdk.MiPushClient.MiPushClientCallback
    public void onReceiveMessage(String str, String str2, String str3, boolean z) {
        a("接受到消息 " + str + "##" + str3 + "##");
        if (f.a(this.f118a)) {
            a("没有有效alias，忽略消息 " + str + "##" + str3 + "##");
            return;
        }
        if (f.a(str2) || f.a(this.f118a) || TextUtils.equals(this.f118a, str2)) {
            a(str, this.f119b);
            return;
        }
        a("接受到不同alias 的消息，注销旧的 " + str + "##" + str3 + "##");
        MiPushClient.unsetAlias(this.f113a, str2, getCategory());
    }

    @Override // com.xiaomi.mipush.sdk.MiPushClient.MiPushClientCallback
    public void onSubscribeResult(long j, String str, String str2) {
    }

    @Override // com.xiaomi.mipush.sdk.MiPushClient.MiPushClientCallback
    public void onUnsubscribeResult(long j, String str, String str2) {
    }
}
