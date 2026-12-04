package com.ximalaya.ting.android.host.util.a;

import android.app.Activity;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.support.v4.app.w;
import android.telephony.TelephonyManager;
import android.text.Html;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.PopupWindow;
import com.coloros.mcssdk.PushManager;
import com.google.gson.Gson;
import com.tencent.bugly.Bugly;
import com.tencent.bugly.crashreport.CrashReport;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.sdk.WebView;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.host.MainApplication;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.host.fragment.web.nativeweb.NativeHybridFragment;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.android.host.model.track.TrackM;
import com.ximalaya.ting.android.host.util.p;
import com.ximalaya.ting.android.host.view.other.RichWebView;
import com.ximalaya.ting.android.loginservice.model.BindLoginInfoModel;
import com.ximalaya.ting.android.opensdk.util.m;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class l {
    public static final String TAG;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static final String[] cnp;

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("ToolUtil.java", l.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "showAtLocation", "android.widget.PopupWindow", "android.view.View:int:int:int", "parent:gravity:x:y", "", "void"), 1678);
    }

    static {
        ajc$preClinit();
        TAG = l.class.getSimpleName();
        cnp = new String[]{com.umeng.commonsdk.proguard.e.r, "data1"};
    }

    public static void ZT() {
        Object obj;
        try {
            Field declaredField = Class.forName("android.text.TextLine").getDeclaredField("sCached");
            declaredField.setAccessible(true);
            if (declaredField == null || (obj = declaredField.get(null)) == null) {
                return;
            }
            int length = Array.getLength(obj);
            for (int i = 0; i < length; i++) {
                Array.set(obj, i, null);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void es(Context context) {
        InputMethodManager inputMethodManager;
        if (context == null || (inputMethodManager = (InputMethodManager) context.getSystemService("input_method")) == null) {
            return;
        }
        for (String str : new String[]{"mCurRootView", "mServedView", "mNextServedView", "mLastSrvView"}) {
            try {
                Field declaredField = inputMethodManager.getClass().getDeclaredField(str);
                if (!declaredField.isAccessible()) {
                    declaredField.setAccessible(true);
                }
                Object obj = declaredField.get(inputMethodManager);
                if (obj != null && (obj instanceof View)) {
                    View view = (View) obj;
                    if (view.getContext() != context && (!(view.getContext() instanceof ContextThemeWrapper) || ((ContextThemeWrapper) view.getContext()).getBaseContext() != context)) {
                        return;
                    } else {
                        declaredField.set(inputMethodManager, null);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
    }

    public static String ZU() {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            if (TextUtils.isEmpty((String) cls.getMethod("get", String.class).invoke(cls, "ro.com.ximalaya.ting.lite-yz"))) {
                return null;
            }
            return "yz-huawei-lite";
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static Map<String, String> jL(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArrSplit = str.split("&");
        HashMap map = new HashMap();
        for (String str2 : strArrSplit) {
            String[] strArrSplit2 = str2.split("=");
            String str3 = strArrSplit2.length > 0 ? strArrSplit2[0] : "";
            String str4 = strArrSplit2.length > 1 ? strArrSplit2[1] : "";
            if (!TextUtils.isEmpty(str3)) {
                map.put(str3, str4);
            }
        }
        return map;
    }

    public static String ZV() {
        return getSystemProperty("ro.aliyun.clouduuid", Bugly.SDK_IS_DEV);
    }

    public static String getSystemProperty(String str, String str2) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, str2);
        } catch (Exception e) {
            com.ximalaya.ting.android.xmutil.d.e(e);
            return str2;
        }
    }

    public static String jM(String str) {
        if (str == null || str.length() <= 0 || str.startsWith("http") || str.startsWith("file://")) {
            return str;
        }
        return "file://" + str;
    }

    public static Notification a(Context context, String str, String str2, String str3, PendingIntent pendingIntent) {
        if (TextUtils.isEmpty(str)) {
            str = context.getResources().getString(com.ximalaya.ting.android.host.a.h.host_app_name);
        }
        w.c cVarA = com.ximalaya.ting.android.opensdk.player.b.a.eW(context).k(System.currentTimeMillis()).bl(com.ximalaya.ting.android.host.a.d.notification_icon).h(str2).e(str).f(str3).a(pendingIntent).Q(true).bm(1).a(new w.b().d(str3));
        if (Build.VERSION.SDK_INT >= 16) {
            cVarA.bn(1);
        }
        try {
            Notification notificationBuild = cVarA.build();
            notificationBuild.when = System.currentTimeMillis();
            return notificationBuild;
        } catch (NullPointerException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String ZW() {
        return "Android" + Build.VERSION.SDK_INT;
    }

    public static JSONObject jN(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.optInt("ret", -1) == 0) {
                return jSONObject;
            }
            return null;
        } catch (Exception unused) {
        }
    }

    public static void L(Context context, int i) {
        NotificationManager notificationManager = (NotificationManager) context.getSystemService(PushManager.MESSAGE_TYPE_NOTI);
        if (notificationManager != null) {
            try {
                notificationManager.cancel(i);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static void P(Activity activity) {
        m mVarFr = m.fr(activity);
        if (mVarFr.getBoolean("isCreatedShortcut", false)) {
            return;
        }
        Intent intent = new Intent("com.android.launcher.action.INSTALL_SHORTCUT");
        Intent intent2 = new Intent("android.intent.action.MAIN");
        intent2.setComponent(new ComponentName(activity.getPackageName(), activity.getPackageName() + "." + activity.getClass().getSimpleName()));
        intent2.setClass(activity.getApplicationContext(), activity.getClass());
        intent2.setAction("android.intent.action.MAIN");
        intent2.addCategory("android.intent.category.LAUNCHER");
        intent2.setFlags(2097152);
        intent.putExtra("android.intent.extra.shortcut.INTENT", intent2);
        intent.putExtra("android.intent.extra.shortcut.NAME", activity.getString(com.ximalaya.ting.android.host.a.h.host_app_name));
        intent.putExtra("duplicate", false);
        intent.putExtra("android.intent.extra.shortcut.ICON_RESOURCE", Intent.ShortcutIconResource.fromContext(activity.getApplicationContext(), com.ximalaya.ting.android.host.a.g.ic_launcher));
        activity.sendBroadcast(intent);
        mVarFr.j("isCreatedShortcut", true);
    }

    public static String aC(Context context, String str) {
        try {
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), TbsListener.ErrorCode.DOWNLOAD_INTERRUPT).metaData.getString(str);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static com.ximalaya.ting.android.framework.view.dialog.j aD(Context context, String str) {
        com.ximalaya.ting.android.framework.view.dialog.j jVar = new com.ximalaya.ting.android.framework.view.dialog.j(context);
        jVar.setCanceledOnTouchOutside(false);
        jVar.setMessage(str);
        return jVar;
    }

    public static String i(long j, long j2) {
        if (j == 0) {
            return "已播完";
        }
        if (j == -1 || j2 <= 0 || j < 0) {
            return null;
        }
        double d = j;
        double d2 = j2;
        Double.isNaN(d2);
        Double.isNaN(d);
        int i = (int) ((d / (d2 * 1000.0d)) * 100.0d);
        if (i >= 97) {
            return "已播完";
        }
        if (i < 1) {
            return "已播1%";
        }
        return "已播" + i + "%";
    }

    public static void a(int i, int i2, int i3, boolean z, int i4, List<TrackM> list) {
        int i5;
        int i6;
        TrackM trackM;
        if (list == null || list.isEmpty() || i <= 0 || i > i3) {
            return;
        }
        int i7 = 0;
        if (z) {
            int i8 = i % 20;
            if (i8 != 0) {
                i6 = (i / 20) + 1;
            } else {
                i6 = i / 20;
            }
            if (i2 < i6) {
                i8 = 20;
            } else if (i2 != i6) {
                i8 = 0;
            }
            if (i8 <= 0 || list.size() < i8) {
                return;
            }
            while (i7 < i8) {
                if (!d(list, i7) && (trackM = list.get(i7)) != null) {
                    trackM.setNewTrack(true);
                }
                i7++;
            }
            return;
        }
        int i9 = i3 % 20;
        if (i9 >= i) {
            i5 = 1;
        } else {
            int i10 = i - i9;
            if (i10 % 20 != 0) {
                i5 = (i10 / 20) + 2;
            } else {
                i5 = (i10 / 20) + 1;
            }
        }
        if (i5 == 1) {
            if (i2 == i4) {
                for (int i11 = i9 - 1; i11 >= i9 - i; i11--) {
                    if (!d(list, i11)) {
                        list.get(i11).setNewTrack(true);
                    }
                }
                return;
            }
            return;
        }
        int i12 = (i4 - i5) + 1;
        if (i2 == i12) {
            int i13 = (i - i9) % 20;
            for (int i14 = 19; i14 >= 20 - i13; i14--) {
                if (!d(list, i14) && i14 >= 0 && i14 < list.size()) {
                    list.get(i14).setNewTrack(true);
                }
            }
            return;
        }
        if (i2 == i4) {
            while (i7 < i9) {
                if (!d(list, i7)) {
                    list.get(i7).setNewTrack(true);
                }
                i7++;
            }
            return;
        }
        if (i2 > i12) {
            while (i7 < 20) {
                if (!d(list, i7) && i7 >= 0 && i7 < list.size()) {
                    list.get(i7).setNewTrack(true);
                }
                i7++;
            }
        }
    }

    private static boolean d(List list, int i) {
        return list == null || list.size() == 0 || i < 0 || i >= list.size();
    }

    public static String ZX() {
        String str = Build.MANUFACTURER;
        return TextUtils.isEmpty(str) ? "" : str;
    }

    public static String ZY() {
        return jO("ro.miui.ui.version.name");
    }

    public static String jO(String str) throws Throwable {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop " + str).getInputStream()), WXMediaMessage.DESCRIPTION_LENGTH_LIMIT);
            try {
                String line = bufferedReader.readLine();
                bufferedReader.close();
                try {
                    bufferedReader.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
                return line;
            } catch (IOException unused) {
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                }
                return null;
            } catch (Throwable th) {
                th = th;
                bufferedReader2 = bufferedReader;
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (IOException e3) {
                        e3.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (IOException unused2) {
            bufferedReader = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static String jP(String str) {
        String[] strArrSplit;
        if (TextUtils.isEmpty(str) || (strArrSplit = str.split("\\/")) == null || strArrSplit.length <= 3) {
            return null;
        }
        StringBuilder sb = null;
        for (int i = 0; i < 3; i++) {
            if (sb == null) {
                sb = new StringBuilder();
                sb.append(strArrSplit[i]);
            } else {
                sb.append("/");
                sb.append(strArrSplit[i]);
            }
        }
        if (sb != null) {
            return sb.toString();
        }
        return null;
    }

    public static String ZZ() {
        ArrayList<String> arrayListJK = p.ZA().JK();
        if (arrayListJK == null || arrayListJK.size() <= 0) {
            return "";
        }
        return (arrayListJK.size() == 1 || p.ZA().JP() == null || !p.ZA().JP().contains(jP(arrayListJK.get(1)))) ? "存储位置1" : "存储位置2";
    }

    public static Html.ImageGetter et(final Context context) {
        return new Html.ImageGetter() { // from class: com.ximalaya.ting.android.host.util.a.l.1
            @Override // android.text.Html.ImageGetter
            public Drawable getDrawable(String str) {
                Drawable drawableK = android.support.v4.content.a.k(BaseApplication.getMainActivity() != null ? BaseApplication.getMainActivity() : context, Integer.parseInt(str));
                if (drawableK != null) {
                    drawableK.setBounds(0, 0, drawableK.getIntrinsicWidth(), drawableK.getIntrinsicHeight());
                }
                return drawableK;
            }
        };
    }

    public static Spanned d(Context context, String str, int i) {
        if (TextUtils.isEmpty(str) || context == null) {
            return null;
        }
        if (i > 0) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("<img src=\"" + i + "\">  ");
            stringBuffer.append(str);
            return Html.fromHtml(stringBuffer.toString(), et(context), null);
        }
        return new SpannedString(str);
    }

    public static SpannableString a(Context context, String str, List<Integer> list, int i) {
        if (TextUtils.isEmpty(str) || context == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        if (c(list)) {
            return new SpannableString(str);
        }
        for (int i2 = 0; i2 < Math.min(i, list.size()); i2++) {
            sb.append(" ");
        }
        sb.append(str);
        SpannableString spannableString = new SpannableString(sb.toString());
        for (int i3 = 0; i3 < list.size() && i > 0; i3++) {
            Drawable drawableK = android.support.v4.content.a.k(context, list.get(i3) == null ? 0 : list.get(i3).intValue());
            drawableK.setBounds(0, 0, drawableK.getIntrinsicWidth(), drawableK.getIntrinsicHeight());
            spannableString.setSpan(new com.ximalaya.ting.android.host.util.e.a(drawableK), 0, 1, 1);
        }
        return spannableString;
    }

    public static SpannableString a(Context context, String str, List<Integer> list, int i, int i2) {
        if (TextUtils.isEmpty(str) || context == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        if (c(list)) {
            return new SpannableString(str);
        }
        for (int i3 = 0; i3 < Math.min(i, list.size()); i3++) {
            sb.append(" ");
        }
        sb.append(str);
        SpannableString spannableString = new SpannableString(sb.toString());
        for (int i4 = 0; i4 < list.size() && i > 0; i4++) {
            Drawable drawableK = android.support.v4.content.a.k(context, list.get(i4) == null ? 0 : list.get(i4).intValue());
            if (drawableK != null) {
                int intrinsicWidth = drawableK.getIntrinsicWidth();
                int intrinsicHeight = drawableK.getIntrinsicHeight();
                if (intrinsicHeight > i2) {
                    intrinsicWidth = (intrinsicWidth * i2) / intrinsicHeight;
                    intrinsicHeight = i2;
                }
                drawableK.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
                spannableString.setSpan(new com.ximalaya.ting.android.host.util.e.a(drawableK), 0, 1, 1);
            }
        }
        return spannableString;
    }

    public static void a(ViewTreeObserver viewTreeObserver, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        int i = Build.VERSION.SDK_INT;
        if (viewTreeObserver != null) {
            if (Build.VERSION.SDK_INT >= 16) {
                viewTreeObserver.removeOnGlobalLayoutListener(onGlobalLayoutListener);
            } else {
                viewTreeObserver.removeGlobalOnLayoutListener(onGlobalLayoutListener);
            }
        }
    }

    public static com.ximalaya.ting.android.host.model.b.g jQ(String str) {
        try {
            if (com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT.equals(new JSONObject(str).get("ret").toString())) {
                return (com.ximalaya.ting.android.host.model.b.g) new Gson().fromJson(str, com.ximalaya.ting.android.host.model.b.g.class);
            }
            return null;
        } catch (Exception e) {
            com.ximalaya.ting.android.xmutil.d.log("解析json异常：" + com.ximalaya.ting.android.xmutil.d.getLineInfo());
            CrashReport.postCatchedException(e);
            return null;
        }
    }

    public static BindLoginInfoModel aaa() {
        if (MainApplication.getMyApplicationContext() == null) {
            return null;
        }
        String string = m.fr(MainApplication.getMyApplicationContext()).getString("TINGMAIN_KEY_BINDPHONE_JSON_NEW");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        BindLoginInfoModel bindLoginInfoModel = (BindLoginInfoModel) new Gson().fromJson(string, BindLoginInfoModel.class);
        if (bindLoginInfoModel == null || System.currentTimeMillis() - bindLoginInfoModel.getCurTimeStamp() <= 180000) {
            return bindLoginInfoModel;
        }
        return null;
    }

    public static void aab() {
        m.fr(MainApplication.getMyApplicationContext()).jW("TINGMAIN_KEY_BINDPHONE_JSON_NEW");
    }

    public static String aac() {
        return UUID.randomUUID().toString();
    }

    public static void a(BaseFragment2 baseFragment2, String str, View view) {
        a(baseFragment2, str, (Bundle) null, view);
    }

    public static void a(BaseFragment2 baseFragment2, String str, Bundle bundle, View view) {
        if (baseFragment2 == null || TextUtils.isEmpty(str)) {
            return;
        }
        if (str.startsWith("iting://") || str.startsWith("uting://")) {
            try {
                com.ximalaya.ting.android.host.manager.bundleframework.route.a.i.UU().UF().a(baseFragment2.eY(), Uri.parse(str));
                return;
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        if (str.startsWith("http") || str.startsWith("https")) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("extra_url", str);
            if (bundle != null) {
                bundle2.putAll(bundle);
            }
            baseFragment2.a(NativeHybridFragment.H(bundle2), view, 0, 0);
            return;
        }
        if (str.startsWith(WebView.SCHEME_TEL) || str.startsWith(WebView.SCHEME_MAILTO) || str.startsWith("sms:")) {
            try {
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(Uri.parse(str));
                baseFragment2.startActivity(intent);
            } catch (ActivityNotFoundException e2) {
                e2.printStackTrace();
            }
        }
    }

    public static File jR(String str) {
        File cacheDir;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (Environment.getExternalStorageState().equals("mounted")) {
            cacheDir = new File(Environment.getExternalStorageDirectory() + "/ting/images");
        } else {
            cacheDir = MainApplication.getTopActivity() != null ? MainApplication.getTopActivity().getCacheDir() : null;
        }
        if (cacheDir == null) {
            return null;
        }
        if (!cacheDir.exists()) {
            cacheDir.mkdirs();
        } else if (cacheDir.isFile()) {
            cacheDir.deleteOnExit();
            cacheDir.mkdirs();
        }
        File file = new File(cacheDir, str);
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return file;
    }

    public static boolean cs(Context context) {
        return com.ximalaya.ting.android.framework.g.b.cs(context);
    }

    public static <T> boolean c(Collection<T> collection) {
        return collection == null || collection.isEmpty();
    }

    public static <T> boolean J(Map map) {
        return map == null || map.isEmpty();
    }

    public static boolean b(Context context, Intent intent, boolean z) {
        if (context == null || intent == null) {
            com.ximalaya.ting.android.xmutil.d.e("Warning", "Class: TooUtil.checkIntentAndStartActivity() context not null and intent not null");
            return false;
        }
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        } else if (((Activity) context).isFinishing()) {
            return false;
        }
        try {
            if (intent.resolveActivity(context.getPackageManager()) != null) {
                context.startActivity(intent);
                if (!(context instanceof Activity) || !z) {
                    return true;
                }
                ((Activity) context).overridePendingTransition(com.ximalaya.ting.android.host.a.C0195a.host_slide_in_bottom, com.ximalaya.ting.android.host.a.C0195a.host_slide_out_bottom);
                return true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public static boolean j(Context context, Intent intent) {
        return b(context, intent, false);
    }

    public static void a(RichWebView richWebView, Context context, String str, RichWebView.e eVar) {
        if (richWebView == null) {
            return;
        }
        if (context == null || str == null) {
            richWebView.setData("暂无内容", eVar);
            return;
        }
        richWebView.setHorizontalScrollBarEnabled(false);
        richWebView.setVerticalScrollBarEnabled(false);
        richWebView.setData(str, eVar);
    }

    public static void b(PopupWindow popupWindow, View view, int i, int i2, int i3) {
        try {
            try {
                org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, (Object) null, (Object) popupWindow, new Object[]{view, org.a.b.a.b.pc(i), org.a.b.a.b.pc(i2), org.a.b.a.b.pc(i3)});
                try {
                    popupWindow.showAtLocation(view, i, i2, i3);
                } finally {
                    PluginAgent.aspectOf().afterShowAtLocation(aVarA);
                }
            } catch (WindowManager.BadTokenException | NullPointerException unused) {
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static String addTsToUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        if (str.endsWith("/")) {
            return str + "ts-" + System.currentTimeMillis();
        }
        return str + "/ts-" + System.currentTimeMillis();
    }

    public static Map<String, String> K(Map<String, String> map) {
        if (map == null) {
            map = new HashMap<>();
        }
        map.put("xt", System.currentTimeMillis() + "");
        return map;
    }

    /* JADX WARN: Code duplicated, block: B:79:0x01d0  */
    public static void a(final BaseFragment2 baseFragment2, final String str) {
        String str2;
        if (TextUtils.isEmpty(str) || baseFragment2 == null) {
            return;
        }
        if (str.startsWith("iting://") || str.startsWith("uting://")) {
            try {
                com.ximalaya.ting.android.host.manager.bundleframework.route.a.i.UU().UF().a(baseFragment2.eY(), Uri.parse(str));
                return;
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        Uri uri = Uri.parse(str);
        String strTrim = uri.getHost() == null ? null : uri.getHost().trim();
        String strTrim2 = uri.getPath() == null ? null : uri.getPath().trim();
        List<String> pathSegments = uri.getPathSegments();
        String strTrim3 = uri.getScheme() == null ? null : uri.getScheme().trim();
        if (TextUtils.isEmpty(strTrim)) {
            return;
        }
        if ("http".equals(strTrim3) || "https".equals(strTrim3)) {
            if (strTrim.equals("m.ximalaya.com")) {
                if (TextUtils.isEmpty(strTrim2)) {
                    str2 = null;
                } else if (strTrim2.startsWith("/zhubo")) {
                    if (pathSegments == null || pathSegments.size() != 2) {
                        str2 = null;
                    } else {
                        str2 = "iting://open?msg_type=12&uid=" + pathSegments.get(1);
                    }
                } else if (strTrim2.equals("/explore/subject_detail")) {
                    String queryParameter = uri.getQueryParameter("id");
                    String queryParameter2 = uri.getQueryParameter("content_type");
                    if (TextUtils.isEmpty(queryParameter) || TextUtils.isEmpty(queryParameter2)) {
                        str2 = null;
                    } else {
                        str2 = "iting://open?msg_type=36&id=" + queryParameter + "&content_type=" + queryParameter2;
                    }
                } else if (strTrim2.equals("/sharechart_v2")) {
                    if (TextUtils.isEmpty(uri.getQueryParameter("subCategoryId"))) {
                        String queryParameter3 = uri.getQueryParameter("rankingListId");
                        str2 = "iting://open?msg_type=38&type=" + uri.getQueryParameter("contentType") + "&rankingListId=" + queryParameter3;
                    } else {
                        str2 = null;
                    }
                } else if (pathSegments == null || pathSegments.size() != 3) {
                    str2 = null;
                } else {
                    String str3 = pathSegments.get(1);
                    if ("album".equals(str3)) {
                        str2 = "iting://open?msg_type=13&album_id=" + pathSegments.get(2);
                    } else if ("sound".equals(str3)) {
                        str2 = "iting://open?msg_type=11&track_id=" + pathSegments.get(2);
                    } else {
                        str2 = null;
                    }
                }
            } else if (!strTrim.equals("liveroom.ximalaya.com") || TextUtils.isEmpty(strTrim2)) {
                str2 = null;
            } else if (strTrim2.startsWith("/xlive")) {
                if (pathSegments == null || pathSegments.size() != 2) {
                    str2 = null;
                } else {
                    str2 = "iting://open?msg_type=40&live_type=1&live_id=" + pathSegments.get(1);
                }
            } else if (strTrim2.startsWith("/live") && pathSegments != null && pathSegments.size() == 2) {
                str2 = "iting://open?msg_type=40&live_type=0&live_id=" + pathSegments.get(1);
            } else {
                str2 = null;
            }
            if (TextUtils.isEmpty(str2)) {
                HashMap map = new HashMap();
                map.put("tinyUrl", str);
                CommonRequestM.getTransferQRCode(map, new com.ximalaya.ting.android.opensdk.b.c<String>() { // from class: com.ximalaya.ting.android.host.util.a.l.2
                    @Override // com.ximalaya.ting.android.opensdk.b.c
                    public void onSuccess(String str4) {
                        l.a(baseFragment2, str4, null);
                    }

                    @Override // com.ximalaya.ting.android.opensdk.b.c
                    public void onError(int i, String str4) {
                        l.a(baseFragment2, str, null);
                    }
                });
                return;
            }
            a(baseFragment2, str2, null);
        }
    }

    public static Object a(Map<String, String> map, Class<?> cls) throws Exception {
        if (map == null) {
            return null;
        }
        Object objNewInstance = cls.newInstance();
        for (Field field : objNewInstance.getClass().getDeclaredFields()) {
            int modifiers = field.getModifiers();
            if (!Modifier.isStatic(modifiers) && !Modifier.isFinal(modifiers)) {
                field.setAccessible(true);
                field.set(objNewInstance, map.get(field.getName()));
            }
        }
        return objNewInstance;
    }

    public static boolean Q(Activity activity) {
        if (activity == null || activity.isFinishing()) {
            return false;
        }
        return Build.VERSION.SDK_INT < 17 || !activity.isDestroyed();
    }

    public static boolean h(Activity activity, String str) {
        if (activity == null || TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean eu(Context context) {
        TelephonyManager telephonyManager;
        if (context == null || (telephonyManager = (TelephonyManager) context.getSystemService("phone")) == null) {
            return false;
        }
        switch (telephonyManager.getSimState()) {
            case 0:
            case 1:
                return false;
            default:
                return true;
        }
    }
}
