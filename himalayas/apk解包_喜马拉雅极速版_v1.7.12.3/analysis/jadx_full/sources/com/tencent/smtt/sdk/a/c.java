package com.tencent.smtt.sdk.a;

import MTT.ThirdAppInfoNew;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.tencent.smtt.sdk.TbsDownloadConfig;
import com.tencent.smtt.sdk.TbsDownloadUpload;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.sdk.TbsLogReport;
import com.tencent.smtt.utils.TbsLog;
import com.tencent.smtt.utils.o;
import com.tencent.smtt.utils.v;
import com.ximalaya.ting.android.loginservice.ILoginResultCode;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
final class c extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ThirdAppInfoNew f3682a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Context f3683b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    c(String str, ThirdAppInfoNew thirdAppInfoNew, Context context) {
        super(str);
        this.f3682a = thirdAppInfoNew;
        this.f3683b = context;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        String str;
        this.f3682a.sCpu = com.tencent.smtt.utils.b.a();
        if (Build.VERSION.SDK_INT < 8) {
            return;
        }
        JSONObject jSONObjectC = null;
        if (b.f3681a == null) {
            try {
                b.f3681a = "65dRa93L".getBytes("utf-8");
            } catch (UnsupportedEncodingException unused) {
                b.f3681a = null;
                TbsLog.e("sdkreport", "Post failed -- get POST_DATA_KEY failed!");
            }
        }
        if (b.f3681a == null) {
            TbsLog.e("sdkreport", "Post failed -- POST_DATA_KEY is null!");
            return;
        }
        String string = TbsDownloadConfig.getInstance(this.f3683b).mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_DESkEY_TOKEN, "");
        String strSubstring = "";
        String strSubstring2 = "";
        if (!TextUtils.isEmpty(string)) {
            strSubstring = string.substring(0, string.indexOf("&"));
            strSubstring2 = string.substring(string.indexOf("&") + 1, string.length());
        }
        boolean z = TextUtils.isEmpty(strSubstring) || strSubstring.length() != 96 || TextUtils.isEmpty(strSubstring2) || strSubstring2.length() != 24;
        try {
            v vVarA = v.a();
            if (z) {
                str = vVarA.b() + o.a().b();
            } else {
                str = vVarA.f() + strSubstring;
            }
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setConnectTimeout(ILoginResultCode.ACCOUNT_FROZE);
            if (Build.VERSION.SDK_INT > 13) {
                httpURLConnection.setRequestProperty("Connection", "close");
            }
            try {
                jSONObjectC = b.c(this.f3682a, this.f3683b);
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (jSONObjectC == null) {
                TbsLog.e("sdkreport", "post -- jsonData is null!");
                return;
            }
            try {
                byte[] bytes = jSONObjectC.toString().getBytes("utf-8");
                byte[] bArrA = z ? o.a().a(bytes) : o.a(bytes, strSubstring2);
                httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
                httpURLConnection.setRequestProperty("Content-Length", String.valueOf(bArrA.length));
                try {
                    OutputStream outputStream = httpURLConnection.getOutputStream();
                    outputStream.write(bArrA);
                    outputStream.flush();
                    if (httpURLConnection.getResponseCode() == 200) {
                        TbsLog.i("sdkreport", "Post successful!");
                        TbsLog.i("sdkreport", "SIGNATURE is " + jSONObjectC.getString("SIGNATURE"));
                        b.b(this.f3683b, b.b(httpURLConnection, strSubstring2, z));
                        new TbsDownloadUpload(this.f3683b).clearUploadCode();
                        return;
                    }
                    TbsLog.e("sdkreport", "Post failed -- not 200 code is " + httpURLConnection.getResponseCode());
                    TbsLogReport.TbsLogInfo tbsLogInfo = TbsLogReport.getInstance(this.f3683b).tbsLogInfo();
                    tbsLogInfo.setErrorCode(TbsListener.ErrorCode.PV_UPLOAD_ERROR);
                    tbsLogInfo.setFailDetail("" + httpURLConnection.getResponseCode());
                    TbsLogReport.getInstance(this.f3683b).eventReport(TbsLogReport.EventType.TYPE_DOWNLOAD, tbsLogInfo);
                } catch (Throwable th) {
                    TbsLog.e("sdkreport", "Post failed -- exceptions:" + th.getMessage());
                    TbsLogReport.TbsLogInfo tbsLogInfo2 = TbsLogReport.getInstance(this.f3683b).tbsLogInfo();
                    tbsLogInfo2.setErrorCode(TbsListener.ErrorCode.PV_UPLOAD_ERROR);
                    tbsLogInfo2.setFailDetail(th);
                    TbsLogReport.getInstance(this.f3683b).eventReport(TbsLogReport.EventType.TYPE_DOWNLOAD, tbsLogInfo2);
                }
            } catch (Throwable unused2) {
            }
        } catch (IOException e2) {
            TbsLog.e("sdkreport", "Post failed -- IOException:" + e2);
        } catch (AssertionError e3) {
            TbsLog.e("sdkreport", "Post failed -- AssertionError:" + e3);
        } catch (NoClassDefFoundError e4) {
            TbsLog.e("sdkreport", "Post failed -- NoClassDefFoundError:" + e4);
        }
    }
}
