package com.ximalaya.ting.android.host.util;

import android.text.TextUtils;
import android.util.Log;
import com.ximalaya.ting.android.framework.BaseApplication;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Calendar;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public class l {
    public static String Zw() throws Throwable {
        StringBuilder sbAx = ax("https://ip.cn/", null);
        if (TextUtils.isEmpty(sbAx)) {
            return null;
        }
        Matcher matcher = Pattern.compile("<code>.*</code>").matcher(sbAx);
        if (matcher.find()) {
            return matcher.group();
        }
        return null;
    }

    public static String Zx() throws Throwable {
        String string;
        if (BaseApplication.getMyApplicationContext() != null) {
            string = com.ximalaya.ting.android.opensdk.util.m.fr(BaseApplication.getMyApplicationContext()).getString("KEY_IP_138_IFRAME_URL");
            if (TextUtils.isEmpty(string)) {
                string = Zy();
                com.ximalaya.ting.android.opensdk.util.m.fr(BaseApplication.getMyApplicationContext()).av("KEY_IP_138_IFRAME_URL", string);
            }
        } else {
            string = null;
        }
        if (TextUtils.isEmpty(string)) {
            string = "http://" + Calendar.getInstance().get(1) + ".ip138.com/ic.asp";
        }
        StringBuilder sbAx = ax(string, "gb2312");
        if (TextUtils.isEmpty(sbAx)) {
            return null;
        }
        Matcher matcher = Pattern.compile("<center>.*</center>").matcher(sbAx);
        if (matcher.find()) {
            return matcher.group();
        }
        return null;
    }

    private static String Zy() throws Throwable {
        StringBuilder sbAx = ax("http://www.ip138.com/", null);
        if (TextUtils.isEmpty(sbAx)) {
            return null;
        }
        Matcher matcher = Pattern.compile("<iframe(.*?)src=\"(.*?)\"(.*)</iframe>").matcher(sbAx);
        if (matcher.find()) {
            return matcher.group(2);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private static StringBuilder ax(String str, String str2) throws Throwable {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2;
        String str3;
        StringBuilder sb;
        ?? r1 = 0;
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                httpURLConnection.setConnectTimeout(3000);
                httpURLConnection.setReadTimeout(3000);
                httpURLConnection.connect();
                Log.d("NetworkUtil", "NetworkUtil -> getHttpRequestResponseMsg, requestUrl: " + str + ", responseCode: " + httpURLConnection.getResponseCode() + ", responseMessage" + httpURLConnection.getResponseMessage());
                BufferedReader bufferedReader3 = !TextUtils.isEmpty(str2) ? new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream(), (String) str2)) : new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                try {
                    StringBuilder sb2 = new StringBuilder();
                    while (true) {
                        String line = bufferedReader3.readLine();
                        if (line != null) {
                            sb2.append(line);
                        } else {
                            try {
                                break;
                            } catch (IOException e) {
                                com.ximalaya.ting.android.xmutil.d.e("NetworkUtil", "NetworkUtil -> getHttpRequestResponseMsg cause: " + e.getCause() + ", message: " + e.getMessage());
                            }
                        }
                    }
                    bufferedReader3.close();
                    return sb2;
                } catch (MalformedURLException e2) {
                    bufferedReader2 = bufferedReader3;
                    e = e2;
                    com.ximalaya.ting.android.xmutil.d.e("NetworkUtil", "NetworkUtil -> getHttpRequestResponseMsg cause: " + e.getCause() + ", message: " + e.getMessage());
                    str2 = bufferedReader2;
                    if (bufferedReader2 != null) {
                        try {
                            bufferedReader2.close();
                            str2 = bufferedReader2;
                        } catch (IOException e3) {
                            e = e3;
                            str3 = "NetworkUtil";
                            sb = new StringBuilder();
                            sb.append("NetworkUtil -> getHttpRequestResponseMsg cause: ");
                            sb.append(e.getCause());
                            sb.append(", message: ");
                            sb.append(e.getMessage());
                            com.ximalaya.ting.android.xmutil.d.e(str3, sb.toString());
                            return null;
                        }
                    }
                    return null;
                } catch (IOException e4) {
                    bufferedReader = bufferedReader3;
                    e = e4;
                    com.ximalaya.ting.android.xmutil.d.e("NetworkUtil", "NetworkUtil -> getHttpRequestResponseMsg cause: " + e.getCause() + ", message: " + e.getMessage());
                    str2 = bufferedReader;
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                            str2 = bufferedReader;
                        } catch (IOException e5) {
                            e = e5;
                            str3 = "NetworkUtil";
                            sb = new StringBuilder();
                            sb.append("NetworkUtil -> getHttpRequestResponseMsg cause: ");
                            sb.append(e.getCause());
                            sb.append(", message: ");
                            sb.append(e.getMessage());
                            com.ximalaya.ting.android.xmutil.d.e(str3, sb.toString());
                            return null;
                        }
                    }
                    return null;
                } catch (Throwable th) {
                    r1 = bufferedReader3;
                    th = th;
                }
            } catch (MalformedURLException e6) {
                e = e6;
                bufferedReader2 = null;
            } catch (IOException e7) {
                e = e7;
                bufferedReader = null;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            r1 = str2;
        }
        if (r1 != 0) {
            try {
                r1.close();
            } catch (IOException e8) {
                com.ximalaya.ting.android.xmutil.d.e("NetworkUtil", "NetworkUtil -> getHttpRequestResponseMsg cause: " + e8.getCause() + ", message: " + e8.getMessage());
            }
        }
        throw th;
    }
}
