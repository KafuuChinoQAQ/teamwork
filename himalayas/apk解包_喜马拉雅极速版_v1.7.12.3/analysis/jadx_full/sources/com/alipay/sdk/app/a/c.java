package com.alipay.sdk.app.a;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
public class c {
    private String ae;
    private String af;
    private String ag;
    private String ah;
    private String ai;
    private String aj;
    private String ak;
    private String al;
    private String am = "";
    private String an;

    public c(Context context) {
        context = context != null ? context.getApplicationContext() : context;
        this.ae = b();
        this.ag = a(context);
        this.ah = c();
        this.ai = d();
        this.aj = b(context);
        this.ak = Constants.ACCEPT_TIME_SEPARATOR_SERVER;
        this.al = Constants.ACCEPT_TIME_SEPARATOR_SERVER;
        this.an = Constants.ACCEPT_TIME_SEPARATOR_SERVER;
    }

    public boolean a() {
        return TextUtils.isEmpty(this.am);
    }

    public void a(String str, String str2, Throwable th) {
        a(str, str2, a(th));
    }

    public void a(String str, String str2, Throwable th, String str3) {
        a(str, str2, a(th), str3);
    }

    public void a(String str, String str2, String str3, String str4) {
        String str5 = "";
        if (!TextUtils.isEmpty(this.am)) {
            str5 = "^";
        }
        this.am += (str5 + String.format("%s,%s,%s,%s", str, str2, b(str3), str4));
    }

    public void a(String str, String str2, String str3) {
        a(str, str2, str3, Constants.ACCEPT_TIME_SEPARATOR_SERVER);
    }

    private String b(String str) {
        return TextUtils.isEmpty(str) ? "" : str.replace("[", "【").replace("]", "】").replace("(", "（").replace(")", "）").replace(Constants.ACCEPT_TIME_SEPARATOR_SP, "，").replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "=").replace("^", Constants.WAVE_SEPARATOR);
    }

    private String a(Throwable th) {
        if (th == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        try {
            stringBuffer.append(th.getClass().getName());
            stringBuffer.append(Constants.COLON_SEPARATOR);
            stringBuffer.append(th.getMessage());
            stringBuffer.append(" 》 ");
            StackTraceElement[] stackTrace = th.getStackTrace();
            if (stackTrace != null) {
                for (StackTraceElement stackTraceElement : stackTrace) {
                    stringBuffer.append(stackTraceElement.toString() + " 》 ");
                }
            }
        } catch (Throwable unused) {
        }
        return stringBuffer.toString();
    }

    public String a(String str) {
        if (a()) {
            return "";
        }
        this.af = c(str);
        return String.format("[(%s),(%s),(%s),(%s),(%s),(%s),(%s),(%s),(%s),(%s)]", this.ae, this.af, this.ag, this.ah, this.ai, this.aj, this.ak, this.al, this.am, this.an);
    }

    @SuppressLint({"SimpleDateFormat"})
    private String b() {
        return String.format("123456789,%s", new SimpleDateFormat("yyyy-MM-dd-HH:mm:ss").format(new Date()));
    }

    private String c(String str) {
        String strReplace;
        String[] strArrSplit = str.split("&");
        String str2 = null;
        if (strArrSplit != null) {
            strReplace = null;
            String strReplace2 = null;
            for (String str3 : strArrSplit) {
                String[] strArrSplit2 = str3.split("=");
                if (strArrSplit2 != null && strArrSplit2.length == 2) {
                    if (strArrSplit2[0].equalsIgnoreCase("partner")) {
                        strArrSplit2[1].replace("\"", "");
                    } else if (strArrSplit2[0].equalsIgnoreCase("out_trade_no")) {
                        strReplace = strArrSplit2[1].replace("\"", "");
                    } else if (strArrSplit2[0].equalsIgnoreCase("trade_no")) {
                        strReplace2 = strArrSplit2[1].replace("\"", "");
                    }
                }
            }
            str2 = strReplace2;
        } else {
            strReplace = null;
        }
        String strB = b(str2);
        String strB2 = b(strReplace);
        return String.format("%s,%s,-,%s,-,-,-", strB, strB2, b(strB2));
    }

    private String a(Context context) {
        String packageName = Constants.ACCEPT_TIME_SEPARATOR_SERVER;
        String str = Constants.ACCEPT_TIME_SEPARATOR_SERVER;
        if (context != null) {
            try {
                Context applicationContext = context.getApplicationContext();
                packageName = applicationContext.getPackageName();
                str = applicationContext.getPackageManager().getPackageInfo(packageName, 0).versionName;
            } catch (Throwable unused) {
            }
        }
        return String.format("%s,%s,-,-,-", packageName, str);
    }

    private String c() {
        return String.format("android,3,%s,%s,com.alipay.mcpay,5.0,-,-,-", b("15.6.4"), b("h.a.3.6.4"));
    }

    private String d() {
        return String.format("%s,%s,-,-,-", b(com.alipay.sdk.h.b.ag(com.alipay.sdk.g.b.uh().b()).a()), b(com.alipay.sdk.g.b.uh().e()));
    }

    private String b(Context context) {
        return String.format("%s,%s,%s,%s,%s,%s,%s,%s,%s,-", b(com.alipay.sdk.i.b.d(context)), "android", b(Build.VERSION.RELEASE), b(Build.MODEL), Constants.ACCEPT_TIME_SEPARATOR_SERVER, b(com.alipay.sdk.i.b.ah(context).a()), b(com.alipay.sdk.i.b.ai(context).b()), "gw", b(com.alipay.sdk.i.b.ah(context).b()));
    }
}
