package com.cmcm.cmgame.report;

import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import com.cmcm.cmgame.utils.ad;
import com.cmcm.cmgame.utils.o;
import com.cmcm.cmgame.utils.v;
import com.sina.weibo.sdk.auth.Oauth2AccessToken;
import java.util.Iterator;
import java.util.List;
import java.util.zip.CRC32;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private JSONArray f2607a;
    private Runnable aFE;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Handler f2608b;

    private a() {
        this.f2607a = null;
        this.f2608b = new Handler(Looper.getMainLooper());
        this.aFE = new Runnable() { // from class: com.cmcm.cmgame.report.a.1
            @Override // java.lang.Runnable
            public void run() {
                a.this.b();
            }
        };
    }

    private static final class b {
        private static final a aPa = new a();
    }

    public static a yt() {
        return b.aPa;
    }

    public void a(String str, List<String> list, String str2, String str3, String str4, int i, int i2) {
        this.f2608b.removeCallbacks(this.aFE);
        JSONObject jSONObjectB = b("view", str, list, str2, str3, str4, i, i2);
        if (this.f2607a == null) {
            this.f2607a = new JSONArray();
        }
        this.f2607a.put(jSONObjectB);
        this.f2608b.postDelayed(this.aFE, 3000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        JSONArray jSONArray = this.f2607a;
        if (jSONArray == null || jSONArray.length() == 0) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("common", c());
            jSONObject.put("items", this.f2607a);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        v.a("https://biglineringest.cmcm.com/di/xyx_sdk/multi_report", jSONObject.toString(), (v.a) null);
        this.f2607a = null;
    }

    public void b(String str, List<String> list, String str2, String str3, String str4, int i, int i2) {
        v.a("https://biglineringest.cmcm.com/di/xyx_sdk/multi_report", a(com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_CLICK, str, list, str2, str3, str4, i, i2).toString(), (v.a) null);
    }

    public void c(String str, List<String> list, String str2, String str3, String str4, int i, int i2) {
        v.a("https://biglineringest.cmcm.com/di/xyx_sdk/multi_report", a("adv_show", str, list, str2, str3, str4, i, i2).toString(), (v.a) null);
    }

    private JSONObject a(String str, String str2, List<String> list, String str3, String str4, String str5, int i, int i2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("common", c());
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(b(str, str2, list, str3, str4, str5, i, i2));
            jSONObject.put("items", jSONArray);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    private JSONObject c() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("appid", com.cmcm.cmgame.utils.m.f());
            jSONObject.put(Oauth2AccessToken.KEY_UID, Long.toString(com.cmcm.cmgame.utils.m.e()));
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            jSONObject.put("ts", jCurrentTimeMillis);
            jSONObject.put("sign", a(jCurrentTimeMillis));
            jSONObject.put("device_id", o.a(com.cmcm.cmgame.utils.m.a()));
            jSONObject.put("platform", "android");
            jSONObject.put("brand", o.a());
            jSONObject.put("ver", com.cmcm.cmgame.a.aLz.getVersion());
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    private JSONObject b(String str, String str2, List<String> list, String str3, String str4, String str5, int i, int i2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("item_id", str2);
            jSONObject.put(com.ximalaya.ting.android.hybridview.e.a.ACTION, str);
            JSONArray jSONArray = new JSONArray();
            if (list != null && !list.isEmpty()) {
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next());
                }
            }
            jSONObject.put("item_groups", jSONArray);
            jSONObject.put("scene", str3);
            jSONObject.put("block_title", str4);
            jSONObject.put("style_ver", str5);
            JSONObject jSONObject2 = new JSONObject();
            if (i > 0) {
                jSONObject2.put("pos_x", i);
            }
            if (i2 > 0) {
                jSONObject2.put("pos_y", i2);
            }
            switch (str) {
                case "view":
                case "adv_show":
                    jSONObject2.put("view", 1);
                    break;
                case "click":
                    jSONObject2.put(com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_CLICK, 1);
                    break;
                default:
                    throw new RuntimeException("不支持该Action.");
            }
            jSONObject.put("metrics", jSONObject2);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    private String a(long j) {
        String str = com.cmcm.cmgame.utils.m.f() + "1947bed4ca49de7a78da684de311751a" + j;
        CRC32 crc32 = new CRC32();
        crc32.update(str.getBytes());
        String strA = ad.a(ad.a(Long.toString(crc32.getValue())));
        if (strA != null) {
            return strA.toLowerCase();
        }
        return null;
    }

    /* JADX INFO: renamed from: com.cmcm.cmgame.report.a$a, reason: collision with other inner class name */
    public static class C0098a implements Parcelable {
        public static final Parcelable.Creator<C0098a> CREATOR = new Parcelable.Creator<C0098a>() { // from class: com.cmcm.cmgame.report.a.a.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
            public C0098a createFromParcel(Parcel parcel) {
                return new C0098a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: fH, reason: merged with bridge method [inline-methods] */
            public C0098a[] newArray(int i) {
                return new C0098a[i];
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f2609a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f2610b;
        public final String c;
        public final int d;
        public final int e;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public C0098a(String str, String str2, String str3, int i, int i2) {
            this.f2609a = str;
            this.f2610b = str2;
            this.c = str3;
            this.d = i;
            this.e = i2;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.f2609a);
            parcel.writeString(this.f2610b);
            parcel.writeString(this.c);
            parcel.writeInt(this.d);
            parcel.writeInt(this.e);
        }

        protected C0098a(Parcel parcel) {
            this.f2609a = parcel.readString();
            this.f2610b = parcel.readString();
            this.c = parcel.readString();
            this.d = parcel.readInt();
            this.e = parcel.readInt();
        }
    }
}
