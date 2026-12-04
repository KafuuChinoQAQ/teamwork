package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.support.api.entity.core.CommonCode;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class el implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Context f4636a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ ek f341a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ String f342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f4637b;
    final /* synthetic */ String c;

    el(ek ekVar, String str, Context context, String str2, String str3) {
        this.f341a = ekVar;
        this.f342a = str;
        this.f4636a = context;
        this.f4637b = str2;
        this.c = str3;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context;
        String str;
        String str2;
        ek ekVar;
        em emVar;
        Context context2;
        if (TextUtils.isEmpty(this.f342a)) {
            context = this.f4636a;
            str = "null";
            str2 = "A receive a incorrect message with empty info";
        } else {
            try {
                eg.a(this.f4636a, this.f342a, CommonCode.StatusCode.API_CLIENT_EXPIRED, "get message");
                JSONObject jSONObject = new JSONObject(this.f342a);
                String strOptString = jSONObject.optString(com.ximalaya.ting.android.hybridview.e.a.ACTION);
                String strOptString2 = jSONObject.optString("awakened_app_packagename");
                String strOptString3 = jSONObject.optString("awake_app_packagename");
                String strOptString4 = jSONObject.optString("awake_app");
                String strOptString5 = jSONObject.optString("awake_type");
                if (this.f4637b.equals(strOptString3) && this.c.equals(strOptString4)) {
                    if (TextUtils.isEmpty(strOptString5) || TextUtils.isEmpty(strOptString3) || TextUtils.isEmpty(strOptString4) || TextUtils.isEmpty(strOptString2)) {
                        eg.a(this.f4636a, this.f342a, 1008, "A receive a incorrect message with empty type");
                        return;
                    }
                    this.f341a.b(strOptString3);
                    this.f341a.a(strOptString4);
                    ej ejVar = new ej();
                    ejVar.b(strOptString);
                    ejVar.a(strOptString2);
                    ejVar.d(this.f342a);
                    if (com.ximalaya.ting.android.hybridview.e.a.cHJ.equals(strOptString5)) {
                        if (TextUtils.isEmpty(strOptString)) {
                            ejVar.c("com.xiaomi.mipush.sdk.PushMessageHandler");
                            ekVar = this.f341a;
                            emVar = em.SERVICE_COMPONENT;
                            context2 = this.f4636a;
                        } else {
                            ekVar = this.f341a;
                            emVar = em.SERVICE_ACTION;
                            context2 = this.f4636a;
                        }
                    } else if (em.ACTIVITY.f344a.equals(strOptString5)) {
                        ekVar = this.f341a;
                        emVar = em.ACTIVITY;
                        context2 = this.f4636a;
                    } else {
                        if (!em.PROVIDER.f344a.equals(strOptString5)) {
                            eg.a(this.f4636a, this.f342a, 1008, "A receive a incorrect message with unknown type " + strOptString5);
                            return;
                        }
                        ekVar = this.f341a;
                        emVar = em.PROVIDER;
                        context2 = this.f4636a;
                    }
                    ekVar.a(emVar, context2, ejVar);
                    return;
                }
                eg.a(this.f4636a, this.f342a, 1008, "A receive a incorrect message with incorrect package info" + strOptString3);
                return;
            } catch (JSONException e) {
                com.xiaomi.channel.commonutils.logger.b.a(e);
                context = this.f4636a;
                str = this.f342a;
                str2 = "A meet a exception when receive the message";
            }
        }
        eg.a(context, str, 1008, str2);
    }
}
