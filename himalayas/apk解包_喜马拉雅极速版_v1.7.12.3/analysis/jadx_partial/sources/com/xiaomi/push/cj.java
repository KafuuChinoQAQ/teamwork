package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class cj implements co {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static cj f4556a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private int f206a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f207a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ci f208a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String f209a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private HashMap<String, ch> f210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f4557b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private String f211b;
    private int c;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    private String f212c;
    private int d;

    public static synchronized cj a() {
        return f4556a;
    }

    private String a(ArrayList<cg> arrayList, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (!TextUtils.isEmpty(this.f209a)) {
            jSONObject.put("imei", cm.a(this.f209a));
        }
        jSONObject.put("actionType", str);
        jSONObject.put("actionTime", System.currentTimeMillis());
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            JSONObject jSONObject2 = null;
            if (TextUtils.isEmpty(arrayList.get(i).f203a)) {
                jSONObject2 = new JSONObject();
            } else {
                try {
                    jSONObject2 = new JSONObject(arrayList.get(i).f203a);
                } catch (Exception unused) {
                    Log.e("com.xiaomi.miui.ads.pushsdk", "content 不是json串");
                }
            }
            if (jSONObject2 == null) {
                jSONObject2 = new JSONObject();
            }
            jSONObject2.put(com.ximalaya.ting.android.host.xdcs.a.b.adId, arrayList.get(i).f202a);
            arrayList2.add(jSONObject2);
        }
        jSONObject.put("adList", new JSONArray((Collection) arrayList2));
        return Base64.encodeToString(jSONObject.toString().getBytes(), 2);
    }

    private void a(ch chVar) {
        if (this.f210a.containsKey(chVar.f4554b)) {
            return;
        }
        this.f4557b++;
        cm.m165a("send: " + this.f4557b);
        ck ckVar = new ck(this, this.f211b, this.f212c, chVar);
        this.f210a.put(chVar.f4554b, chVar);
        ckVar.execute(new String[0]);
    }

    private void a(ArrayList<cg> arrayList, String str, int i) {
        try {
            String strA = a(arrayList, str);
            String strA2 = cm.a(strA);
            if (m164a(new ch(i, strA, strA2))) {
                a(new ch(i, strA, strA2));
            }
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private boolean m164a(ch chVar) {
        if (cl.a(this.f207a)) {
            return true;
        }
        b(chVar);
        return false;
    }

    private void b(ch chVar) {
        this.d++;
        cm.m165a("cacheCount: " + this.d);
        this.f208a.a(chVar);
        this.f208a.a();
    }

    public void a(cg cgVar) {
        if (cgVar.f202a <= 0) {
            return;
        }
        ArrayList<cg> arrayList = new ArrayList<>();
        arrayList.add(cgVar);
        a(arrayList, com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_CLICK, cgVar.f4552a);
    }

    @Override // com.xiaomi.push.co
    public void a(Integer num, ch chVar) {
        if (this.f210a.containsKey(chVar.f4554b)) {
            if (num.intValue() != 0) {
                this.c++;
                cm.m165a("faild: " + this.c + " " + chVar.f4554b + "  " + this.f210a.size());
                b(chVar);
            } else {
                this.f206a++;
                cm.m165a("success: " + this.f206a);
            }
            this.f210a.remove(chVar.f4554b);
        }
    }

    public void b(cg cgVar) {
        if (cgVar.f202a <= 0) {
            return;
        }
        ArrayList<cg> arrayList = new ArrayList<>();
        arrayList.add(cgVar);
        a(arrayList, "remove", cgVar.f4552a);
    }

    public void c(cg cgVar) {
        if (cgVar.f202a <= 0) {
            return;
        }
        ArrayList<cg> arrayList = new ArrayList<>();
        arrayList.add(cgVar);
        a(arrayList, "received", cgVar.f4552a);
    }
}
