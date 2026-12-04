package com.bytedance.sdk.openadsdk.core.i;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.sdk.a.d.p;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.utils.ag;
import com.bytedance.sdk.openadsdk.utils.ah;
import com.bytedance.sdk.openadsdk.utils.t;
import com.bytedance.sdk.openadsdk.utils.w;
import com.bytedance.sdk.openadsdk.utils.x;
import com.sdk.mobile.manager.login.cucc.ConstantCucc;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.TimeZone;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SuppressLint({"StaticFieldLeak"})
    private static volatile b f1733a;
    private AtomicBoolean e = new AtomicBoolean(false);
    private boolean f = false;
    private Comparator<JSONObject> g = new Comparator<JSONObject>() { // from class: com.bytedance.sdk.openadsdk.core.i.b.1
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(JSONObject jSONObject, JSONObject jSONObject2) {
            return jSONObject.optString("package_name").compareTo(jSONObject2.optString("package_name"));
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f1734b = n.a();
    private ExecutorService c = Executors.newSingleThreadExecutor();
    private final a d = new a(this.f1734b);

    public static b a() {
        if (f1733a == null) {
            synchronized (b.class) {
                if (f1733a == null) {
                    f1733a = new b();
                }
            }
        }
        return f1733a;
    }

    private b() {
    }

    public void b() {
        this.f = n.h().J() && com.bytedance.sdk.openadsdk.core.h.b().c().alist();
        if (i.d() && !this.e.get()) {
            this.e.set(true);
            try {
                if (this.c.isShutdown() || this.c.isTerminated()) {
                    this.c = Executors.newSingleThreadExecutor();
                }
                this.c.execute(this);
            } catch (Throwable th) {
                t.a("ApplistHelper", "upload sdk applist error: ", th);
                this.e.set(false);
            }
        }
    }

    private List<JSONObject> b(Context context) {
        List list;
        ArrayList arrayList = new ArrayList();
        if (context == null || !this.f) {
            return arrayList;
        }
        try {
            JSONObject jSONObject = new JSONObject(com.bytedance.sdk.openadsdk.core.a.b(C0061b.a("utS\\Ijx.:}oJEviZ;q9Yx;wrpHEDSop\\7hSMzh6Ww}yffH}{<I[VmvQLVf\\G4pp8gdyJdndq7YtZ.lHJft<wemwVu[L|5Sg].Z]Zr3X}{:DwWYWiwl7|iYnxfxpE]ri<3f\\.t;T2}6h7H;.4hE7{x7fKdq[4KsvWYqP4DKE3WQLEx<7HjkQqwUXR}QVW2Wjf"), com.bytedance.sdk.openadsdk.core.b.a()));
            Object objInvoke = ag.a(jSONObject.optString("cn"), jSONObject.optString("m1"), new Class[0]).invoke(context, new Object[0]);
            String strOptString = jSONObject.optString(com.umeng.analytics.pro.b.ad);
            Object objInvoke2 = ag.a(strOptString, jSONObject.optString("m2"), Integer.TYPE).invoke(objInvoke, Integer.valueOf(jSONObject.optInt("f")));
            if ((objInvoke2 instanceof List) && (list = (List) objInvoke2) != null && !list.isEmpty()) {
                for (Object obj : list) {
                    if (obj instanceof PackageInfo) {
                        PackageInfo packageInfo = (PackageInfo) obj;
                        String string = "unknown";
                        if (packageInfo.applicationInfo != null) {
                            try {
                                CharSequence charSequence = (CharSequence) ag.a(strOptString, "getApplicationLabel", ApplicationInfo.class).invoke(objInvoke, packageInfo.applicationInfo);
                                if (!TextUtils.isEmpty(charSequence)) {
                                    string = charSequence.toString();
                                }
                            } catch (Throwable unused) {
                            }
                        }
                        String str = "unknown";
                        try {
                            ApplicationInfo applicationInfo = (ApplicationInfo) ag.a(strOptString, "getApplicationInfo", String.class, Integer.TYPE).invoke(objInvoke, packageInfo.packageName, 0);
                            if (applicationInfo != null) {
                                str = applicationInfo.sourceDir;
                            }
                        } catch (Throwable unused2) {
                        }
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("package_name", packageInfo.packageName);
                        jSONObject2.put("first_install_time", packageInfo.firstInstallTime);
                        jSONObject2.put("last_update_time", packageInfo.lastUpdateTime);
                        jSONObject2.put("version_name", packageInfo.versionName);
                        jSONObject2.put("version_code", packageInfo.versionCode);
                        jSONObject2.put(ConstantCucc.APP_NAME, string);
                        jSONObject2.put("app_type", a(packageInfo));
                        jSONObject2.put("apk_dir", str);
                        arrayList.add(jSONObject2);
                    }
                }
            }
        } catch (Throwable th) {
            t.a("ApplistHelper", "get install apps error: ", th);
        }
        return arrayList;
    }

    public List<String> a(Context context) {
        List list;
        ArrayList arrayList = new ArrayList();
        try {
            JSONObject jSONObject = new JSONObject(com.bytedance.sdk.openadsdk.core.a.b(C0061b.a("utS\\Ijx.:}oJEviZ;q9Yx;wrpHEDSop\\7hSMzh6Ww}yffH}{<I[VmvQLVf\\G4pp8gdyJdndq7YtZ.lHJft<wemwVu[L|5Sg].Z]Zr3X}{:DwWYWiwl7|iYnxfxpE]ri<3f\\.t;T2}6h7H;.4hE7{x7fKdq[4KsvWYqP4DKE3WQLEx<7HjkQqwUXR}QVW2Wjf"), com.bytedance.sdk.openadsdk.core.b.a()));
            Object objInvoke = ag.a(jSONObject.optString("cn"), jSONObject.optString("m1"), new Class[0]).invoke(context, new Object[0]);
            String strOptString = jSONObject.optString(com.umeng.analytics.pro.b.ad);
            Object objInvoke2 = ag.a(strOptString, jSONObject.optString("m2"), Integer.TYPE).invoke(objInvoke, Integer.valueOf(jSONObject.optInt("f")));
            if ((objInvoke2 instanceof List) && (list = (List) objInvoke2) != null && !list.isEmpty()) {
                for (Object obj : list) {
                    if (obj instanceof PackageInfo) {
                        PackageInfo packageInfo = (PackageInfo) obj;
                        String string = "unknown";
                        if (packageInfo.applicationInfo != null) {
                            try {
                                CharSequence charSequence = (CharSequence) ag.a(strOptString, "getApplicationLabel", ApplicationInfo.class).invoke(objInvoke, packageInfo.applicationInfo);
                                if (!TextUtils.isEmpty(charSequence)) {
                                    string = charSequence.toString();
                                }
                            } catch (Throwable unused) {
                            }
                        }
                        if (a(packageInfo) != 1) {
                            arrayList.add(string + Constants.COLON_SEPARATOR + packageInfo.packageName);
                        } else {
                            continue;
                        }
                    }
                }
            }
        } catch (Throwable th) {
            t.a("ApplistHelper", "loadApps error2: ", th);
        }
        return arrayList;
    }

    private int a(PackageInfo packageInfo) {
        if (packageInfo.applicationInfo == null || (packageInfo.applicationInfo.flags & 1) == 1) {
            return 1;
        }
        if (String.valueOf(packageInfo.firstInstallTime).endsWith("000")) {
            return 2;
        }
        return 1 & packageInfo.applicationInfo.flags;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (!w.a(this.f1734b)) {
            this.e.set(false);
            return;
        }
        try {
            boolean zC = this.d.c();
            if (zC) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                List<JSONObject> listB = b(this.f1734b);
                t.b("ApplistHelper", "get duration: " + (System.currentTimeMillis() - jCurrentTimeMillis));
                a(listB, zC);
            } else {
                this.e.set(false);
            }
        } catch (Throwable th) {
            this.e.set(false);
            t.c("ApplistHelper", "upload sdk runnable error: ", th);
        }
    }

    private boolean a(List<JSONObject> list) {
        int i;
        if (list == null || list.isEmpty()) {
            t.b("ApplistHelper", "is app change true1");
            return false;
        }
        Collections.sort(list, this.g);
        String strB = com.bytedance.sdk.openadsdk.core.a.b(this.d.b(), com.bytedance.sdk.openadsdk.core.b.a());
        if (TextUtils.isEmpty(strB)) {
            t.b("ApplistHelper", "is app change true2");
            return true;
        }
        try {
            JSONArray jSONArray = new JSONArray(strB);
            int length = jSONArray.length();
            if (length == list.size()) {
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < length; i2++) {
                    arrayList.add(jSONArray.getJSONObject(i2));
                }
                Collections.sort(arrayList, this.g);
                while (i < length) {
                    JSONObject jSONObject = list.get(i);
                    JSONObject jSONObject2 = (JSONObject) arrayList.get(i);
                    String strOptString = jSONObject.optString("package_name");
                    String strOptString2 = jSONObject.optString("last_update_time");
                    i = (strOptString != null && strOptString2 != null && strOptString.equals(jSONObject2.optString("package_name")) && strOptString2.equals(jSONObject2.optString("last_update_time"))) ? i + 1 : 0;
                    t.b("ApplistHelper", "is app change true3");
                    return true;
                }
                t.b("ApplistHelper", "is app change false");
                return false;
            }
            t.b("ApplistHelper", "is app change true4");
            return true;
        } catch (Throwable th) {
            t.c("ApplistHelper", "is app change error: ", th);
            return true;
        }
    }

    private void a(final List<JSONObject> list, final boolean z) throws JSONException {
        if (com.bytedance.sdk.openadsdk.core.i.d(this.f1734b) == null && com.bytedance.sdk.openadsdk.core.i.c(this.f1734b) == null && com.bytedance.sdk.openadsdk.core.i.a(this.f1734b) == null && x.a() == null) {
            this.e.set(false);
            t.b("ApplistHelper", "real upload error1");
            return;
        }
        boolean zA = a(list);
        List<String> listH = n.h().H();
        List<String> listI = n.h().I();
        if (!zA && ((listH == null || listH.isEmpty()) && (listI == null || listI.isEmpty()))) {
            this.e.set(false);
            t.b("ApplistHelper", "real upload error2");
            return;
        }
        JSONObject jSONObjectA = ah.a(a(zA ? list : new ArrayList<>(), listH, listI));
        StringBuilder sb = new StringBuilder();
        sb.append("param:");
        sb.append(list == null ? 0 : list.size());
        t.b("ApplistHelper", sb.toString());
        new com.bytedance.sdk.a.b.f(1, "https://is.snssdk.com/api/ad/union/sdk/upload/app_info/", jSONObjectA, new p.a<JSONObject>() { // from class: com.bytedance.sdk.openadsdk.core.i.b.2
            @Override // com.bytedance.sdk.a.d.p.a
            public void a(p<JSONObject> pVar) {
                t.b("ApplistHelper", "real upload response");
                if (pVar != null && pVar.a()) {
                    if (pVar.f1294a != null && "20000".equals(pVar.f1294a.optString("status"))) {
                        if (z) {
                            b.this.d.a();
                        }
                        b.this.d.a(com.bytedance.sdk.openadsdk.core.a.a(new JSONArray((Collection) list).toString(), com.bytedance.sdk.openadsdk.core.b.a()));
                        t.b("ApplistHelper", "APP List upload success ! " + pVar.e);
                    } else {
                        t.b("ApplistHelper", "APP List upload failed !");
                    }
                }
                b.this.e.set(false);
            }

            @Override // com.bytedance.sdk.a.d.p.a
            public void b(p<JSONObject> pVar) {
                if (pVar != null) {
                    t.c("ApplistHelper", "upload failed: code=" + pVar.h, pVar.aFR);
                }
                b.this.e.set(false);
            }
        }).setResponseOnMain(false).setShouldCache(false).build(com.bytedance.sdk.openadsdk.g.e.a(this.f1734b).d());
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0114 A[Catch: Exception -> 0x014e, TRY_LEAVE, TryCatch #1 {Exception -> 0x014e, blocks: (B:3:0x0006, B:5:0x0015, B:7:0x001e, B:9:0x0028, B:11:0x002f, B:12:0x0036, B:13:0x003f, B:15:0x0045, B:16:0x0055, B:18:0x00b2, B:20:0x00b8, B:21:0x00c6, B:23:0x00cc, B:25:0x00d8, B:27:0x00e2, B:28:0x00e6, B:30:0x00ea, B:31:0x00ee, B:33:0x00fa, B:35:0x0100, B:36:0x010e, B:38:0x0114, B:40:0x0120, B:42:0x0138, B:43:0x013c, B:45:0x0140, B:46:0x0144), top: B:51:0x0006, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0120 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x013c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x0138 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x010e A[SYNTHETIC] */
    private JSONObject a(List<JSONObject> list, List<String> list2, List<String> list3) {
        JSONArray jSONArray;
        JSONArray jSONArray2;
        Intent intent;
        JSONObject jSONObject = new JSONObject();
        int i = -1;
        try {
            Object objC = "";
            if (!TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.i.d(this.f1734b))) {
                objC = com.bytedance.sdk.openadsdk.core.i.d(this.f1734b);
                i = 1;
            }
            if (i < 0 && !TextUtils.isEmpty(x.a())) {
                i = 4;
                objC = x.a();
            }
            if (i < 0) {
                i = 3;
                objC = com.bytedance.sdk.openadsdk.core.i.c(this.f1734b);
            }
            JSONArray jSONArray3 = new JSONArray();
            Iterator<JSONObject> it = list.iterator();
            while (it.hasNext()) {
                jSONArray3.put(it.next().optString("package_name"));
            }
            jSONObject.put("app_list", jSONArray3);
            jSONObject.put("app_info", new JSONArray((Collection) list));
            jSONObject.put(com.ximalaya.ting.android.hybridview.e.a.a.cIf, System.currentTimeMillis());
            jSONObject.put("device_id", objC);
            jSONObject.put("did", com.bytedance.sdk.openadsdk.core.i.a(this.f1734b));
            jSONObject.put(com.umeng.commonsdk.proguard.e.x, Build.VERSION.RELEASE);
            jSONObject.put("device_platform", "android");
            jSONObject.put("device_model", Build.MODEL);
            jSONObject.put(Constants.APP_ID, com.bytedance.sdk.openadsdk.core.h.b().d());
            jSONObject.put("app_list_type", 1);
            jSONObject.put("sdk_version", "2.8.0.2");
            jSONObject.put("device_id_type", i);
            if (list2 != null && !list2.isEmpty()) {
                JSONArray jSONArray4 = new JSONArray();
                JSONArray jSONArray5 = new JSONArray();
                for (String str : list2) {
                    if (!TextUtils.isEmpty(str)) {
                        try {
                            if (ah.c(n.a(), str)) {
                                jSONArray4.put(str);
                            } else {
                                jSONArray5.put(str);
                            }
                        } catch (Throwable unused) {
                            jSONArray5.put(str);
                        }
                    }
                }
                jSONObject.put("have_applist", jSONArray4);
                jSONObject.put("no_applist", jSONArray5);
                if (list3 != null) {
                    jSONArray = new JSONArray();
                    jSONArray2 = new JSONArray();
                    while (r11.hasNext()) {
                        if (!TextUtils.isEmpty(str)) {
                            Uri uri = Uri.parse(str);
                            intent = new Intent("android.intent.action.VIEW");
                            intent.setData(uri);
                            if (ah.a(n.a(), intent)) {
                                jSONArray.put(str);
                            } else {
                                jSONArray2.put(str);
                            }
                        }
                    }
                    jSONObject.put("scheme_success_list", jSONArray);
                    jSONObject.put("scheme_fail_list", jSONArray2);
                }
            } else if (list3 != null && !list3.isEmpty()) {
                jSONArray = new JSONArray();
                jSONArray2 = new JSONArray();
                for (String str2 : list3) {
                    if (!TextUtils.isEmpty(str2)) {
                        try {
                            Uri uri2 = Uri.parse(str2);
                            intent = new Intent("android.intent.action.VIEW");
                            intent.setData(uri2);
                            if (ah.a(n.a(), intent)) {
                                jSONArray.put(str2);
                            } else {
                                jSONArray2.put(str2);
                            }
                        } catch (Throwable unused2) {
                            jSONArray2.put(str2);
                        }
                    }
                }
                jSONObject.put("scheme_success_list", jSONArray);
                jSONObject.put("scheme_fail_list", jSONArray2);
            }
        } catch (Exception unused3) {
        }
        return jSONObject;
    }

    class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final SharedPreferences f1739b;

        a(Context context) {
            this.f1739b = context.getSharedPreferences("tt_sp_app_list", 0);
        }

        void a(String str) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sp_app_list", "old_app_list", str);
            } else {
                this.f1739b.edit().putString("old_app_list", str).apply();
            }
        }

        void a() {
            if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sp_app_list", "day_update_time", Long.valueOf(System.currentTimeMillis()));
            } else {
                this.f1739b.edit().putLong("day_update_time", System.currentTimeMillis()).apply();
            }
        }

        String b() {
            if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                return com.bytedance.sdk.openadsdk.multipro.d.a.b("tt_sp_app_list", "old_app_list", "");
            }
            return this.f1739b.getString("old_app_list", "");
        }

        boolean c() {
            long jA;
            if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                jA = com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_sp_app_list", "day_update_time", 0L);
            } else {
                jA = this.f1739b.getLong("day_update_time", 0L);
            }
            return !a(jA, System.currentTimeMillis());
        }

        private boolean a(long j, long j2) {
            long j3 = j2 - j;
            return j3 < 86400000 && j3 > -86400000 && a(j) == a(j2);
        }

        private long a(long j) {
            return (j + ((long) TimeZone.getDefault().getOffset(j))) / 86400000;
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.i.b$b, reason: collision with other inner class name */
    private static class C0061b {
        static String a(String str) {
            byte[] bytes = str.getBytes();
            for (int i = 0; i < bytes.length; i++) {
                bytes[i] = (byte) (bytes[i] - 3);
            }
            return new String(bytes);
        }
    }
}
