package com.bytedance.sdk.openadsdk.multipro.c;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.c.f;
import com.bytedance.sdk.openadsdk.c.g;
import com.bytedance.sdk.openadsdk.c.l;
import com.bytedance.sdk.openadsdk.c.o;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.multipro.e;
import com.bytedance.sdk.openadsdk.utils.t;
import com.bytedance.sdk.openadsdk.utils.w;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class a implements com.bytedance.sdk.openadsdk.multipro.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f2270a;

    @Override // com.bytedance.sdk.openadsdk.multipro.a
    public int a(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.a
    public int a(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.a
    public Cursor a(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.a
    public Uri a(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.a
    public String a() {
        return "t_event_ad_event";
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.a
    public void b() {
    }

    private static ContentResolver e() {
        try {
            if (n.a() != null) {
                return n.a().getContentResolver();
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void c() {
        if (n.a() == null) {
            return;
        }
        try {
            ContentResolver contentResolverE = e();
            if (contentResolverE != null) {
                contentResolverE.getType(Uri.parse(f() + "adEventStart"));
            }
        } catch (Throwable unused) {
        }
    }

    public static void a(boolean z) {
        if (n.a() == null) {
            return;
        }
        try {
            ContentResolver contentResolverE = e();
            if (contentResolverE != null) {
                contentResolverE.getType(Uri.parse(f() + "logStatusStart" + ("?isRealTime=" + String.valueOf(z))));
            }
        } catch (Throwable unused) {
        }
    }

    public static void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        t.b("AdEventProviderImpl", "dispatch event");
        try {
            ContentResolver contentResolverE = e();
            if (contentResolverE != null) {
                contentResolverE.getType(Uri.parse(f() + "adEventDispatch?event=" + com.bytedance.sdk.openadsdk.multipro.c.a(str)));
            }
        } catch (Throwable th) {
            t.e("AdEventProviderImpl", "dispatch event Throwable:" + th.toString());
        }
    }

    public static void a(String str, List<String> list, boolean z) {
        if (TextUtils.isEmpty(str) || list == null || list.isEmpty()) {
            return;
        }
        try {
            StringBuilder sb = new StringBuilder();
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                sb.append(com.bytedance.sdk.openadsdk.multipro.c.a(it.next()));
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            String str2 = "?did=" + String.valueOf(str) + "&track=" + String.valueOf(com.bytedance.sdk.openadsdk.multipro.c.a(sb.toString())) + "&replace=" + String.valueOf(z);
            ContentResolver contentResolverE = e();
            if (contentResolverE != null) {
                contentResolverE.getType(Uri.parse(f() + "trackUrl" + str2));
            }
        } catch (Throwable unused) {
        }
    }

    public static void b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            ContentResolver contentResolverE = e();
            if (contentResolverE != null) {
                contentResolverE.getType(Uri.parse(f() + "trackFailed?did=" + String.valueOf(str)));
            }
        } catch (Throwable unused) {
        }
    }

    public static void d() {
        try {
            ContentResolver contentResolverE = e();
            if (contentResolverE != null) {
                contentResolverE.getType(Uri.parse(f() + "logStatusInit"));
            }
        } catch (Throwable unused) {
        }
    }

    public static void c(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            ContentResolver contentResolverE = e();
            if (contentResolverE != null) {
                contentResolverE.getType(Uri.parse(f() + "logStatusUpload?event=" + com.bytedance.sdk.openadsdk.multipro.c.a(str)));
            }
        } catch (Throwable unused) {
        }
    }

    public static void a(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            ContentResolver contentResolverE = e();
            if (contentResolverE != null) {
                contentResolverE.getType(Uri.parse(f() + "logStatusDispatch" + ("?event=" + com.bytedance.sdk.openadsdk.multipro.c.a(str) + "&isRealTime=" + String.valueOf(z))));
            }
        } catch (Throwable unused) {
        }
    }

    private static String f() {
        return e.f2281b + "/t_event_ad_event/";
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.a
    public void a(Context context) {
        this.f2270a = context;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.a
    public String a(Uri uri) {
        String str = uri.getPath().split("/")[2];
        if ("adEventStart".equals(str)) {
            t.b("AdEventProviderImpl", "====ad event function will be start====");
            b.a().a();
        } else if ("logStatusStart".equals(str)) {
            t.b("AdEventProviderImpl", "====log stats function will be start====");
            if (Boolean.valueOf(uri.getQueryParameter("isRealTime")).booleanValue()) {
                b.c().a();
            } else {
                b.b().a();
            }
        } else if ("adEventDispatch".equals(str)) {
            t.b("AdEventProviderImpl", "dispatch FUN_AD_EVENT_DISPATCH");
            com.bytedance.sdk.openadsdk.c.a aVarA = com.bytedance.sdk.openadsdk.c.a.a(com.bytedance.sdk.openadsdk.multipro.c.b(uri.getQueryParameter(com.ximalaya.ting.android.host.xdcs.a.b.APP_NAME_EVENT)));
            if (aVarA != null) {
                b.a().a(aVarA);
            }
        } else if ("logStatusDispatch".equals(str)) {
            Boolean boolValueOf = Boolean.valueOf(uri.getQueryParameter("isRealTime"));
            com.bytedance.sdk.openadsdk.f.b.c.a aVarA2 = com.bytedance.sdk.openadsdk.f.b.c.a.a(com.bytedance.sdk.openadsdk.multipro.c.b(uri.getQueryParameter(com.ximalaya.ting.android.host.xdcs.a.b.APP_NAME_EVENT)));
            if (aVarA2 == null) {
                return null;
            }
            if (boolValueOf.booleanValue()) {
                b.c().a(aVarA2);
            } else {
                b.b().a(aVarA2);
            }
        } else if ("trackUrl".equals(str)) {
            try {
                String queryParameter = uri.getQueryParameter("did");
                boolean zBooleanValue = Boolean.valueOf(uri.getQueryParameter("replace")).booleanValue();
                String[] strArrSplit = com.bytedance.sdk.openadsdk.multipro.c.b(uri.getQueryParameter("track")).split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                if (strArrSplit.length > 0) {
                    ArrayList arrayList = new ArrayList();
                    for (String str2 : strArrSplit) {
                        String strB = com.bytedance.sdk.openadsdk.multipro.c.b(str2);
                        if (!TextUtils.isEmpty(strB)) {
                            arrayList.add(strB);
                        }
                    }
                    d.a().a(queryParameter, arrayList, zBooleanValue);
                }
            } catch (Throwable unused) {
            }
        } else if ("trackFailed".equals(str)) {
            String queryParameter2 = uri.getQueryParameter("did");
            d.a().a(queryParameter2);
            t.b("AdEventProviderImpl", "track failed: " + String.valueOf(queryParameter2));
        } else if ("logStatusInit".equals(str)) {
            c.a().a();
        } else if ("logStatusUpload".equals(str)) {
            String strB2 = com.bytedance.sdk.openadsdk.multipro.c.b(uri.getQueryParameter(com.ximalaya.ting.android.host.xdcs.a.b.APP_NAME_EVENT));
            if (!TextUtils.isEmpty(strB2)) {
                c.a().a(C0076a.b(strB2));
            }
        }
        return null;
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static volatile com.bytedance.sdk.openadsdk.c.b<com.bytedance.sdk.openadsdk.c.a> f2272a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static volatile com.bytedance.sdk.openadsdk.c.b<com.bytedance.sdk.openadsdk.f.b.c.a> f2273b;
        private static volatile com.bytedance.sdk.openadsdk.c.b<com.bytedance.sdk.openadsdk.f.b.c.a> c;

        static com.bytedance.sdk.openadsdk.c.b<com.bytedance.sdk.openadsdk.c.a> a() {
            if (f2272a == null) {
                synchronized (n.class) {
                    if (f2272a == null) {
                        f2272a = new com.bytedance.sdk.openadsdk.c.b<>(new f(n.a()), n.f(), g.b.a(), d());
                    }
                }
            }
            return f2272a;
        }

        public static com.bytedance.sdk.openadsdk.c.b<com.bytedance.sdk.openadsdk.f.b.c.a> b() {
            if (c == null) {
                synchronized (n.class) {
                    if (c == null) {
                        c = a("ttad_bk_batch_stats", "AdStatsEventBatchThread", false);
                    }
                }
            }
            return c;
        }

        public static com.bytedance.sdk.openadsdk.c.b<com.bytedance.sdk.openadsdk.f.b.c.a> c() {
            if (f2273b == null) {
                synchronized (n.class) {
                    if (f2273b == null) {
                        f2273b = a("ttad_bk_stats", "AdStatsEventThread", true);
                    }
                }
            }
            return f2273b;
        }

        public static com.bytedance.sdk.openadsdk.c.b<com.bytedance.sdk.openadsdk.f.b.c.a> a(String str, String str2, boolean z) {
            g.b bVarB;
            com.bytedance.sdk.openadsdk.c.e lVar;
            if (z) {
                lVar = new com.bytedance.sdk.openadsdk.c.n(n.a());
                bVarB = g.b.a();
            } else {
                bVarB = g.b.b();
                lVar = new l(n.a());
            }
            g.a aVarD = d();
            return new com.bytedance.sdk.openadsdk.c.b<>(lVar, null, bVarB, aVarD, new o(str, str2, lVar, null, bVarB, aVarD));
        }

        private static g.a d() {
            return new g.a() { // from class: com.bytedance.sdk.openadsdk.multipro.c.a.b.1
                @Override // com.bytedance.sdk.openadsdk.c.g.a
                public boolean a() {
                    return w.a(n.a());
                }
            };
        }
    }

    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static volatile com.bytedance.sdk.openadsdk.i.a f2275a;

        public static com.bytedance.sdk.openadsdk.i.a a() {
            if (f2275a == null) {
                synchronized (com.bytedance.sdk.openadsdk.i.a.class) {
                    if (f2275a == null) {
                        f2275a = new com.bytedance.sdk.openadsdk.i.b(n.a(), new com.bytedance.sdk.openadsdk.i.g(n.a()));
                    }
                }
            }
            return f2275a;
        }
    }

    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static volatile com.bytedance.sdk.openadsdk.f.b.c f2274a;

        public static com.bytedance.sdk.openadsdk.f.b.c a() {
            if (f2274a == null) {
                synchronized (com.bytedance.sdk.openadsdk.f.b.c.class) {
                    if (f2274a == null) {
                        f2274a = new com.bytedance.sdk.openadsdk.f.b.c();
                    }
                }
            }
            return f2274a;
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.multipro.c.a$a, reason: collision with other inner class name */
    private static class C0076a implements com.bytedance.sdk.openadsdk.f.a.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        JSONObject f2271a;

        /* JADX INFO: Access modifiers changed from: private */
        public static C0076a b(String str) {
            return new C0076a(str);
        }

        private C0076a(String str) {
            try {
                this.f2271a = new JSONObject(str);
            } catch (Throwable unused) {
            }
        }

        @Override // com.bytedance.sdk.openadsdk.f.a.b
        public JSONObject a() {
            return this.f2271a;
        }
    }
}
