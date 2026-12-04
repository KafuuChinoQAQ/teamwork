package com.cmic.sso.sdk.a;

import android.annotation.SuppressLint;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.cmic.sso.sdk.utils.g;
import com.cmic.sso.sdk.utils.l;
import com.cmic.sso.sdk.utils.v;
import com.ximalaya.ting.android.xmtrace.model.Event;
import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static b f2640a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static long f2641b;
    private C0103b c = null;

    public static class a extends Exception {
        public a(String str) {
            super(str);
        }
    }

    /* JADX INFO: renamed from: com.cmic.sso.sdk.a.b$b, reason: collision with other inner class name */
    public static class C0103b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f2642a = "";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f2643b = "";
        private String c = "";
        private String d = "";
        private String e = "";
        private String f = "";
        private boolean g = false;
        private boolean h = false;
        private int i = -1;
        private int j = -1;
        private int k = -1;
        private int l = -1;
        private String m = "";
        private String n = "";
        private int o = -1;
        private int p = -1;
        private int q = -1;

        public String a() {
            return this.d;
        }

        public String a(int i) {
            if (this.i == i) {
                return this.f2642a;
            }
            return this.j == i ? this.f2643b : "";
        }

        protected void a(String str) {
            if (str != null) {
                this.c = str;
            }
        }

        protected void a(boolean z) {
            this.g = z;
        }

        public String b() {
            return this.e;
        }

        protected void b(int i) {
            this.o = i;
        }

        protected void b(String str) {
            if (str != null) {
                this.d = str;
            }
        }

        protected void b(boolean z) {
            this.h = z;
        }

        public String c() {
            return this.f;
        }

        protected void c(int i) {
            this.i = i;
        }

        protected void c(String str) {
            if (str != null) {
                this.e = str;
            }
        }

        public String d() {
            return this.n;
        }

        protected void d(int i) {
            this.j = i;
        }

        protected void d(String str) {
            if (str != null) {
                this.f = str;
            }
        }

        protected void e(int i) {
            this.k = i;
        }

        protected void e(String str) {
            if (str != null) {
                this.m = str;
            }
        }

        public boolean e() {
            return this.h;
        }

        public int f() {
            return this.o;
        }

        protected void f(int i) {
            this.l = i;
        }

        protected void f(String str) {
            this.n = str;
        }

        public int g() {
            return this.i;
        }

        public String g(int i) {
            if (this.i == i) {
                return this.e;
            }
            return this.j == i ? this.f : "";
        }

        public int h() {
            return this.j;
        }

        public String h(int i) {
            if (this.i == i) {
                return this.c;
            }
            return this.j == i ? this.d : "";
        }

        public int i() {
            if (!TextUtils.isEmpty(this.f) && !TextUtils.isEmpty(this.e)) {
                return 2;
            }
            if (TextUtils.isEmpty(this.m) || TextUtils.isEmpty(this.n)) {
                return (TextUtils.isEmpty(this.e) && TextUtils.isEmpty(this.f) && TextUtils.isEmpty(this.m) && TextUtils.isEmpty(this.n)) ? 0 : 1;
            }
            return 2;
        }

        public String i(int i) {
            if (this.i == i) {
                return this.m;
            }
            return this.j == i ? this.n : "";
        }
    }

    private b() {
    }

    private SubscriptionInfo a(Object obj, String str, Object[] objArr) {
        return (SubscriptionInfo) a(obj, str, objArr, null);
    }

    @SuppressLint({"NewApi"})
    private SubscriptionInfo a(List<SubscriptionInfo> list, int i) {
        SubscriptionInfo subscriptionInfo = list.get(0);
        for (SubscriptionInfo subscriptionInfo2 : list) {
            if (subscriptionInfo2.getSimSlotIndex() == i) {
                subscriptionInfo = subscriptionInfo2;
            }
        }
        return subscriptionInfo;
    }

    public static b a() {
        if (f2640a == null) {
            f2640a = new b();
        }
        return f2640a;
    }

    private Object a(Object obj, String str, Object[] objArr, Class[] clsArr) throws a {
        try {
            Class<?> cls = Class.forName(obj.getClass().getName());
            return (objArr == null || clsArr == null) ? cls.getMethod(str, new Class[0]).invoke(obj, new Object[0]) : cls.getMethod(str, clsArr).invoke(obj, objArr);
        } catch (Exception unused) {
            g.a("UMCTelephonyManagement", str + " 反射出错");
            throw new a(str);
        }
    }

    private String a(TelephonyManager telephonyManager, String str, int i) throws a {
        Object objA = a(telephonyManager, str, new Object[]{Integer.valueOf(i)}, new Class[]{Integer.TYPE});
        if (objA != null) {
            return objA.toString();
        }
        return null;
    }

    private String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        g.b("UMCTelephonyManagement", "operatorChina = " + str);
        if (str.contains("中国移动")) {
            return "46000";
        }
        if (str.contains("中国联通")) {
            return "46001";
        }
        return str.contains("中国电信") ? "46003" : "";
    }

    @SuppressLint({"NewApi", "MissingPermission"})
    private void a(List<SubscriptionInfo> list, TelephonyManager telephonyManager) {
        SubscriptionInfo subscriptionInfoA;
        int size = list != null ? list.size() : 0;
        if (size == 1) {
            subscriptionInfoA = list.get(0);
        } else if (size <= 1) {
            return;
        } else {
            subscriptionInfoA = a(list, 0);
        }
        this.c.c(subscriptionInfoA.getSimSlotIndex());
        this.c.e(subscriptionInfoA.getSubscriptionId());
        try {
            try {
                try {
                    this.c.a(a(telephonyManager, "getDeviceId", subscriptionInfoA.getSimSlotIndex()));
                } catch (a unused) {
                    this.c.a(telephonyManager.getDeviceId());
                }
            } catch (a unused2) {
                this.c.a(a(telephonyManager, "getDeviceIdGemini", subscriptionInfoA.getSimSlotIndex()));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        int simSlotIndex = com.cmic.sso.sdk.a.a.a() == 0 ? subscriptionInfoA.getSimSlotIndex() : subscriptionInfoA.getSubscriptionId();
        try {
            try {
                try {
                    this.c.c(a(telephonyManager, "getSubscriberId", subscriptionInfoA.getSubscriptionId()));
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            } catch (a unused3) {
                this.c.c(a(telephonyManager, "getSubscriberIdGemini", simSlotIndex));
            }
        } catch (a unused4) {
            this.c.c(telephonyManager.getSubscriberId());
        }
        try {
            try {
                this.c.e(a(telephonyManager, "getSimOperator", subscriptionInfoA.getSubscriptionId()));
            } catch (a unused5) {
                this.c.e(telephonyManager.getSimOperator());
            }
        } catch (a unused6) {
            this.c.e(a(telephonyManager, "getSimOperatorGemini", simSlotIndex));
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:42:0x009b  */
    /* JADX WARN: Failed to clean up code after switch over string restore
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v2 int, still in use, count: 3, list:
      (r3v2 int) from 0x0033: IF  (r3v2 int) != (1657594888 int)  -> B:10:0x0035 A[HIDDEN]
      (r3v2 int) from 0x0038: IF  (r3v2 int) != (1657594911 int)  -> B:12:0x003a A[HIDDEN]
      (r3v2 int) from 0x003d: SWITCH (r3v2 int)
     case 1657594885: goto B:18:0x004b
     case 1657594886: goto B:15:0x0041
     default: goto B:42:0x009b A[RegionRef:SW:13]
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
    	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:226)
    	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:215)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.replaceWithMergedSwitch(SwitchOverStringVisitor.java:355)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:111)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:72)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:140)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:47)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:66)
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private String b(String str) {
        byte b2 = 6;
        if (TextUtils.isEmpty(str) && str.length() < 6) {
            return "";
        }
        String strSubstring = str.substring(0, 6);
        g.b("UMCTelephonyManagement", "operatorFlag = " + strSubstring);
        if (iHashCode != 1657594888) {
            if (iHashCode != 1657594911) {
                switch (strSubstring) {
                    case "898600":
                        b2 = 0;
                        break;
                    case "898601":
                        b2 = 4;
                        break;
                    case "898602":
                        b2 = 1;
                        break;
                    case "898603":
                        b2 = 7;
                        break;
                    case "898604":
                        b2 = 2;
                        break;
                    default:
                        switch (strSubstring) {
                            case 1657594885:
                                if (!strSubstring.equals("898606")) {
                                    b2 = -1;
                                } else {
                                    b2 = 5;
                                }
                                break;
                            case 1657594886:
                                if (!strSubstring.equals("898607")) {
                                    b2 = -1;
                                } else {
                                    b2 = 3;
                                }
                                break;
                            default:
                                b2 = -1;
                                break;
                        }
                }
            } else if (strSubstring.equals("898611")) {
                b2 = 8;
            } else {
                b2 = -1;
            }
        } else if (!strSubstring.equals("898609")) {
            b2 = -1;
        }
        switch (b2) {
            case 0:
            case 1:
            case 2:
            case 3:
                return "46000";
            case 4:
            case 5:
            case 6:
                return "46001";
            case 7:
            case 8:
                return "46003";
            default:
                return "";
        }
    }

    /* JADX WARN: Code duplicated, block: B:78:0x0290 A[PHI: r0
      0x0290: PHI (r0v5 android.database.Cursor) = (r0v4 android.database.Cursor), (r0v7 android.database.Cursor) binds: [B:77:0x028e, B:71:0x0285] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private void b(Context context) {
        g.b("UMCTelephonyManagement", "readSimInfoDbStart");
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = context.getContentResolver().query(Uri.parse("content://telephony/siminfo"), new String[]{"_id", "icc_id", "sim_id", "mcc", "mnc", "carrier_name"}, "sim_id>=?", new String[]{com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT}, null);
                if (cursorQuery != null) {
                    while (cursorQuery.moveToNext()) {
                        String string = cursorQuery.getString(cursorQuery.getColumnIndex("icc_id"));
                        int i = cursorQuery.getInt(cursorQuery.getColumnIndex("sim_id"));
                        int i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("_id"));
                        String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("mcc"));
                        String string3 = cursorQuery.getString(cursorQuery.getColumnIndex("mnc"));
                        String string4 = cursorQuery.getString(cursorQuery.getColumnIndex("carrier_name"));
                        if (this.c.o == -1 && this.c.p != -1 && this.c.p == i2) {
                            this.c.o = i;
                            g.b("UMCTelephonyManagement", "通过读取sim db获取数据流量卡的卡槽值：" + i);
                        }
                        if (this.c.o == i) {
                            this.c.p = i2;
                        }
                        if (i == 0) {
                            this.c.f2642a = string;
                            this.c.k = i2;
                            if (this.c.i == -1) {
                                this.c.i = i;
                            }
                            if (TextUtils.isEmpty(this.c.m) && !TextUtils.isEmpty(string4)) {
                                String strA = a(string4);
                                if (!TextUtils.isEmpty(strA)) {
                                    this.c.m = strA;
                                }
                            }
                            if (TextUtils.isEmpty(this.c.m)) {
                                String strB = b(string);
                                if (!TextUtils.isEmpty(strB)) {
                                    this.c.m = strB;
                                }
                            }
                            if (TextUtils.isEmpty(this.c.m) && !TextUtils.isEmpty(string2) && !TextUtils.isEmpty(string3)) {
                                if (string3.length() == 1) {
                                    string3 = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT + string3;
                                }
                                this.c.m = string2 + string3;
                            }
                        } else if (i == 1) {
                            this.c.f2643b = string;
                            this.c.l = i2;
                            if (this.c.j == -1) {
                                this.c.j = i;
                            }
                            if (TextUtils.isEmpty(this.c.n) && !TextUtils.isEmpty(string4)) {
                                String strA2 = a(string4);
                                if (!TextUtils.isEmpty(strA2)) {
                                    this.c.n = strA2;
                                }
                            }
                            if (TextUtils.isEmpty(this.c.n)) {
                                String strB2 = b(string);
                                if (!TextUtils.isEmpty(strB2)) {
                                    this.c.n = strB2;
                                }
                            }
                            if (TextUtils.isEmpty(this.c.n) && !TextUtils.isEmpty(string2) && !TextUtils.isEmpty(string3)) {
                                if (string3.length() == 1) {
                                    string3 = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT + string3;
                                }
                                this.c.n = string2 + string3;
                            }
                        }
                        g.b("UMCTelephonyManagement", "icc_id-->" + string);
                        g.b("UMCTelephonyManagement", "sim_id-->" + i);
                        g.b("UMCTelephonyManagement", "subId或者说是_id->" + i2);
                        g.b("UMCTelephonyManagement", "mcc_string--->" + string3);
                        g.b("UMCTelephonyManagement", "mnc_string--->" + string2);
                        g.b("UMCTelephonyManagement", "carrier_name----->" + string4);
                        g.b("UMCTelephonyManagement", "---------------------------------");
                    }
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (Exception e) {
                e.printStackTrace();
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            }
            g.b("UMCTelephonyManagement", "readSimInfoDbEnd");
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
    }

    private void b(Context context, boolean z) {
        if (Build.VERSION.SDK_INT < 22) {
            this.c.o = -1;
            return;
        }
        SubscriptionManager subscriptionManagerFrom = SubscriptionManager.from(context.getApplicationContext());
        if (subscriptionManagerFrom != null) {
            if (z) {
                try {
                    SubscriptionInfo subscriptionInfoA = a(subscriptionManagerFrom, "getDefaultDataSubscriptionInfo", (Object[]) null);
                    if (subscriptionInfoA != null) {
                        this.c.o = subscriptionInfoA.getSimSlotIndex();
                        g.b("UMCTelephonyManagement", "getDefaultDataSubscriptionInfo适配成功: dataSlotId即sim_id = " + this.c.o);
                        return;
                    }
                } catch (Exception unused) {
                    g.a("UMCTelephonyManagement", "readDefaultDataSubId-->getDefaultDataSubscriptionInfo 反射出错");
                }
            }
            try {
                if (this.c.o == -1 && Build.VERSION.SDK_INT >= 24) {
                    this.c.p = SubscriptionManager.getDefaultDataSubscriptionId();
                    g.b("UMCTelephonyManagement", "android 7.0及以上手机getDefaultDataSubscriptionId适配成功: dataSubId = " + this.c.p);
                    return;
                }
            } catch (Exception unused2) {
                g.a("UMCTelephonyManagement", "android 7.0及以上手机getDefaultDataSubscriptionId适配失败");
            }
            try {
                Method method = subscriptionManagerFrom.getClass().getMethod("getDefaultDataSubId", new Class[0]);
                if (method != null) {
                    this.c.p = ((Integer) method.invoke(subscriptionManagerFrom, new Object[0])).intValue();
                    g.b("UMCTelephonyManagement", "android 7.0以下手机getDefaultDataSubId适配成功: dataSubId = " + this.c.p);
                    return;
                }
            } catch (Exception unused3) {
                g.a("UMCTelephonyManagement", "readDefaultDataSubId-->getDefaultDataSubId 反射出错");
            }
            try {
                Method method2 = subscriptionManagerFrom.getClass().getMethod("getDefaultDataSubscriptionId", new Class[0]);
                if (method2 != null) {
                    this.c.p = ((Integer) method2.invoke(subscriptionManagerFrom, new Object[0])).intValue();
                    g.b("UMCTelephonyManagement", "反射getDefaultDataSubscriptionId适配成功: dataSubId = " + this.c.p);
                }
            } catch (Exception unused4) {
                g.a("UMCTelephonyManagement", "getDefaultDataSubscriptionId-->getDefaultDataSubscriptionId 反射出错");
            }
        }
    }

    @SuppressLint({"NewApi"})
    private void b(List<SubscriptionInfo> list, TelephonyManager telephonyManager) {
        if ((list != null ? list.size() : 0) > 1) {
            try {
                try {
                    this.c.b(a(telephonyManager, "getDeviceId", 1));
                } catch (a unused) {
                    this.c.b(a(telephonyManager, "getDeviceIdGemini", 1));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            SubscriptionInfo subscriptionInfoA = a(list, 1);
            this.c.d(subscriptionInfoA.getSimSlotIndex());
            this.c.f(subscriptionInfoA.getSubscriptionId());
            int subscriptionId = com.cmic.sso.sdk.a.a.a() != 0 ? subscriptionInfoA.getSubscriptionId() : 1;
            try {
                try {
                    this.c.d(a(telephonyManager, "getSubscriberId", subscriptionInfoA.getSubscriptionId()));
                } catch (a unused2) {
                    this.c.d(a(telephonyManager, "getSubscriberIdGemini", subscriptionId));
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            try {
                try {
                    this.c.f(a(telephonyManager, "getSimOperator", subscriptionInfoA.getSubscriptionId()));
                } catch (a unused3) {
                    this.c.f(a(telephonyManager, "getSimOperatorGemini", subscriptionId));
                }
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
    }

    private boolean b(TelephonyManager telephonyManager, String str, int i) throws a {
        Object objA = a(telephonyManager, str, new Object[]{Integer.valueOf(i)}, new Class[]{Integer.TYPE});
        return objA != null && Integer.parseInt(objA.toString()) == 5;
    }

    @SuppressLint({"NewApi"})
    private void c(Context context) {
        TelephonyManager telephonyManager = (TelephonyManager) context.getApplicationContext().getSystemService("phone");
        if (telephonyManager == null) {
            return;
        }
        List<SubscriptionInfo> listE = e(context);
        a(listE, telephonyManager);
        b(listE, telephonyManager);
    }

    private void d(Context context) {
        TelephonyManager telephonyManager = (TelephonyManager) context.getApplicationContext().getSystemService("phone");
        this.c.c(0);
        this.c.d(1);
        this.c.b(-1);
        try {
            try {
                try {
                    this.c.a(a(telephonyManager, "getDeviceId", 0));
                    this.c.b(a(telephonyManager, "getDeviceId", 1));
                } catch (a unused) {
                    this.c.a(telephonyManager.getDeviceId());
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } catch (a unused2) {
            this.c.a(a(telephonyManager, "getDeviceIdGemini", 0));
            this.c.b(a(telephonyManager, "getDeviceIdGemini", 1));
        }
        try {
            try {
                try {
                    this.c.c(a(telephonyManager, "getSubscriberId", 0));
                    this.c.d(a(telephonyManager, "getSubscriberId", 1));
                } catch (a unused3) {
                    this.c.c(telephonyManager.getSubscriberId());
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        } catch (a unused4) {
            this.c.c(a(telephonyManager, "getSubscriberIdGemini", 0));
            this.c.d(a(telephonyManager, "getSubscriberIdGemini", 1));
        }
        try {
            try {
                this.c.a(b(telephonyManager, "getSimState", 0));
                this.c.b(b(telephonyManager, "getSimState", 1));
            } catch (a unused5) {
                this.c.a(b(telephonyManager, "getSimStateGemini", 0));
                this.c.b(b(telephonyManager, "getSimStateGemini", 1));
            }
        } catch (a unused6) {
            this.c.a(telephonyManager.getSimState() == 5);
        }
        try {
            try {
                this.c.e(a(telephonyManager, "getSimOperator", 0));
                this.c.f(a(telephonyManager, "getSimOperator", 1));
            } catch (a unused7) {
                this.c.e(a(telephonyManager, "getSimOperatorGemini", 0));
                this.c.f(a(telephonyManager, "getSimOperatorGemini", 1));
            }
        } catch (a unused8) {
            this.c.e(telephonyManager.getSimOperator());
        }
        if (TextUtils.isEmpty(this.c.b()) && !TextUtils.isEmpty(this.c.c())) {
            C0103b c0103b = this.c;
            c0103b.a(c0103b.a());
            this.c.b("");
            C0103b c0103b2 = this.c;
            c0103b2.c(c0103b2.c());
            this.c.d("");
            C0103b c0103b3 = this.c;
            c0103b3.c(c0103b3.h());
            this.c.d(-1);
            C0103b c0103b4 = this.c;
            c0103b4.a(c0103b4.e());
            this.c.b(false);
            C0103b c0103b5 = this.c;
            c0103b5.e(c0103b5.d());
            this.c.f("");
        } else {
            if (TextUtils.isEmpty(this.c.b()) || !TextUtils.isEmpty(this.c.c())) {
                if (TextUtils.isEmpty(this.c.b()) && TextUtils.isEmpty(this.c.c())) {
                    this.c.a("");
                    this.c.b("");
                    this.c.c(-1);
                    this.c.d(-1);
                    this.c.a(false);
                    this.c.b(false);
                    this.c.b(-1);
                    return;
                }
                return;
            }
            this.c.b("");
            this.c.b(false);
            this.c.d(-1);
        }
        C0103b c0103b6 = this.c;
        c0103b6.b(c0103b6.g());
    }

    @SuppressLint({"NewApi", "MissingPermission"})
    private List<SubscriptionInfo> e(Context context) {
        SubscriptionManager subscriptionManagerFrom = SubscriptionManager.from(context.getApplicationContext());
        if (subscriptionManagerFrom != null) {
            return subscriptionManagerFrom.getActiveSubscriptionInfoList();
        }
        return null;
    }

    private int f(Context context) {
        TelephonyManager telephonyManager;
        if (!l.a(context, "android.permission.READ_PHONE_STATE") || (telephonyManager = (TelephonyManager) context.getApplicationContext().getSystemService("phone")) == null) {
            return -1;
        }
        if (!v.d()) {
            return telephonyManager.getDataNetworkType();
        }
        try {
            int iIntValue = ((Integer) telephonyManager.getClass().getMethod("getDataNetworkType", Integer.TYPE).invoke(telephonyManager, Integer.valueOf(this.c.p))).intValue();
            g.b("UMCTelephonyManagement", "data dataNetworkType ---------" + iIntValue);
            return iIntValue;
        } catch (Exception e) {
            g.a("UMCTelephonyManagement", "data dataNetworkType ----反射出错-----");
            e.printStackTrace();
            return -1;
        }
    }

    public String a(Context context) {
        switch (f(context)) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
            case 16:
                return "1";
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
            case 17:
                return "2";
            case 13:
            case 18:
            case 19:
                return Event.VALUE_TYPE_SOURCE_MODULE;
            default:
                return com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT;
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0063 -> B:33:0x0066). Please report as a decompilation issue!!! */
    public void a(Context context, boolean z) {
        if (System.currentTimeMillis() - f2641b < 5000) {
            return;
        }
        this.c = new C0103b();
        if (v.b(context)) {
            b(context, z);
            if (v.e()) {
                g.b("UMCTelephonyManagement", "华为手机兼容性处理");
                if (this.c.p == 0 || this.c.p == 1) {
                    C0103b c0103b = this.c;
                    c0103b.o = c0103b.p;
                    this.c.p = -1;
                }
            }
            if (z) {
                try {
                    if (v.d()) {
                        if (Build.VERSION.SDK_INT >= 22) {
                            c(context);
                        } else {
                            d(context);
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            try {
                if (Build.VERSION.SDK_INT >= 21) {
                    b(context);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            f2641b = System.currentTimeMillis();
        }
    }

    public C0103b b() {
        C0103b c0103b = this.c;
        return c0103b == null ? new C0103b() : c0103b;
    }
}
