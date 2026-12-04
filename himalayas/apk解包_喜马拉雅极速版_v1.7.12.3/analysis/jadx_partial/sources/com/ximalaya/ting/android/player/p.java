package com.ximalaya.ting.android.player;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Log;
import com.ximalaya.ting.android.loginservice.ILoginResultCode;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import okhttp3.aa;
import okhttp3.ac;

/* JADX INFO: loaded from: classes2.dex */
public class p {
    private static okhttp3.x aXl = null;
    private static String cUO = "";

    public static boolean fv(Context context) {
        if (context == null) {
            return false;
        }
        NetworkInfo activeNetworkInfo = null;
        try {
            activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    public static boolean aqB() {
        String property = System.getProperty("os.arch");
        Log.i("os.arch", property + "000");
        if (property == null || !property.contains("86")) {
            return false;
        }
        Log.i("os.arch", property + "111");
        return true;
    }

    public static boolean md(String str) {
        return str == null || !str.startsWith("http://");
    }

    public static HttpURLConnection e(String str, String str2, Map<String, String> map) throws IOException {
        return b(str, -1, str2, map);
    }

    public static okhttp3.x a(String str, int i, Map<String, String> map) {
        okhttp3.x xVarA = (t.cVj == null || t.cVj.cXd == null) ? null : t.cVj.cXd.a(str, Q(map), i);
        if (xVarA != null) {
            return xVarA;
        }
        if (aXl == null) {
            aXl = new okhttp3.x();
        }
        return aXl;
    }

    public static HttpURLConnection b(String str, int i, String str2, Map<String, String> map) throws Throwable {
        URL url = new URL(str);
        HttpURLConnection httpURLConnectionA = (t.cVj == null || t.cVj.cXd == null) ? null : t.cVj.cXd.a(str, str2, Q(map), i);
        if (httpURLConnectionA == null) {
            m.f("getHttpURLConnection", "openConnection Url:" + url);
            httpURLConnectionA = (HttpURLConnection) url.openConnection();
            httpURLConnectionA.setConnectTimeout(ILoginResultCode.ACCOUNT_FROZE);
            httpURLConnectionA.setReadTimeout(ILoginResultCode.ACCOUNT_FROZE);
            httpURLConnectionA.setUseCaches(true);
            httpURLConnectionA.setRequestMethod(str2);
            if (t.cVi != null) {
                httpURLConnectionA.setRequestProperty("User-Agent", t.cVi);
            }
            if (t.cVk != null && t.cVk.size() > 0) {
                for (Map.Entry<String, String> entry : t.cVk.entrySet()) {
                    if (entry != null) {
                        httpURLConnectionA.setRequestProperty(entry.getKey(), entry.getValue());
                    }
                }
            }
            if (map != null) {
                for (Map.Entry<String, String> entry2 : map.entrySet()) {
                    if (entry2 != null) {
                        httpURLConnectionA.setRequestProperty(entry2.getKey(), entry2.getValue());
                    }
                }
            }
        }
        return httpURLConnectionA;
    }

    private static com.ximalaya.ting.android.player.model.a Q(Map<String, String> map) {
        com.ximalaya.ting.android.player.model.a aVar = new com.ximalaya.ting.android.player.model.a();
        aVar.cKi = ILoginResultCode.ACCOUNT_FROZE;
        aVar.cKj = ILoginResultCode.ACCOUNT_FROZE;
        aVar.useCache = true;
        aVar.cKl = new HashMap();
        if (t.cVi != null) {
            aVar.cKl.put("User-Agent", t.cVi);
        }
        if (t.cVk != null) {
            aVar.cKl.putAll(t.cVk);
        }
        if (map != null) {
            aVar.cKl.putAll(map);
        }
        return aVar;
    }

    public static String aqC() {
        if (!TextUtils.isEmpty(cUO)) {
            return cUO;
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/cpuinfo"), 8192);
            String[] strArrSplit = bufferedReader.readLine().split("\\s+");
            for (int i = 2; i < strArrSplit.length; i++) {
                cUO += strArrSplit[i] + " ";
            }
            bufferedReader.close();
        } catch (IOException unused) {
        }
        return cUO;
    }

    public static void me(String str) {
        File file = new File(v.cVx);
        if (!file.isDirectory() || TextUtils.isEmpty(str)) {
            return;
        }
        String str2 = str + ".chunk";
        new File(file, str2).delete();
        new File(file, str + ".index").delete();
    }

    public static void mf(String str) {
        String str2;
        File file = new File(v.cVx);
        if (file.isDirectory()) {
            String str3 = null;
            if (TextUtils.isEmpty(str)) {
                str2 = null;
            } else {
                String strMa = n.ma(str);
                str3 = strMa + ".chunk";
                str2 = strMa + ".index";
            }
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    if (file2 != null && ((str3 == null || !str3.equalsIgnoreCase(file2.getName())) && ((str2 == null || !str2.equalsIgnoreCase(file2.getName())) && (str2 == null || !str2.endsWith(v.cVy))))) {
                        file2.delete();
                    }
                }
            }
        }
        o.aqz().mc(str);
    }

    public static boolean KA() {
        return "mounted".equals(Environment.getExternalStorageState()) && Environment.getExternalStorageDirectory().canWrite();
    }

    public static final long alu() {
        if (KA()) {
            return 0 + y(new File(v.cVx));
        }
        return 0L;
    }

    public static long y(File file) {
        long length;
        long j = 0;
        if (file == null || !file.exists()) {
            return 0L;
        }
        if (!file.isDirectory()) {
            return file.length();
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            String str = null;
            if (!file.exists()) {
                str = file + " does not exist";
            } else if (!file.isDirectory()) {
                str = file + " is not a directory";
            }
            return str != null ? 0L : 0L;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isDirectory()) {
                length = y(file2);
            } else {
                length = file2.length();
            }
            j += length;
        }
        return j;
    }

    public static ac a(String[] strArr, String str, int i, boolean z, String str2) throws Throwable {
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            map.put("RANGE", str);
        }
        if (i == 0) {
            map.put("Accept-Encoding", "identity");
        }
        if (i == 0) {
            map.put("retryType", "downloadDataForPlay");
        } else {
            map.put("retryType", "commonRequestForPlay");
        }
        m.logToSd("PlayerUtil.getResponse = url = [" + Arrays.toString(strArr) + "], rangeStr = [" + str + "], httpRequestType = [" + i + "], isRetryForCharge = [" + z + "], method = [" + str2 + "]");
        okhttp3.x xVarA = a(strArr[0], i, map);
        aa.a aVar = new aa.a();
        for (Map.Entry entry : map.entrySet()) {
            aVar.bA((String) entry.getKey(), (String) entry.getValue());
        }
        aVar.ox(strArr[0]);
        if ("GET".equals(str2)) {
            aVar.aDz();
        } else if ("HEAD".equals(str2)) {
            aVar.aDA();
        }
        m.logToSd("PlayerUtil.getResponse = 1 ");
        ac acVarACb = xVarA.g(aVar.aDB()).aCb();
        m.logToSd("PlayerUtil.getResponse = 2 ");
        if (t.cPn != null && acVarACb.aDD() == 403 && !z) {
            String strLq = t.cPn.lq(strArr[0]);
            m.logToSd("PlayerUtil.getResponse = 3 updateUrl " + strLq);
            if (TextUtils.isEmpty(strLq)) {
                return acVarACb;
            }
            strArr[0] = strLq;
            ac acVarA = a(strArr, str, i, true, "GET");
            m.logToSd("PlayerUtil.getResponse = 5");
            return acVarA;
        }
        m.logToSd("PlayerUtil.getResponse = 4");
        return acVarACb;
    }

    public static File fD(String str) {
        File file = new File(str);
        if (!file.exists()) {
            try {
                File parentFile = file.getParentFile();
                if (parentFile != null && !parentFile.exists()) {
                    parentFile.mkdirs();
                }
                file.createNewFile();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return file;
    }

    public static void T(String str, String str2) throws Throwable {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        fD(str2);
        BufferedWriter bufferedWriter = null;
        try {
            try {
                try {
                    BufferedWriter bufferedWriter2 = new BufferedWriter(new FileWriter(str2));
                    try {
                        bufferedWriter2.write(str);
                        bufferedWriter2.close();
                    } catch (Exception e) {
                        e = e;
                        bufferedWriter = bufferedWriter2;
                        e.printStackTrace();
                        if (bufferedWriter == null) {
                        } else {
                            bufferedWriter.close();
                        }
                    } catch (Throwable th) {
                        th = th;
                        bufferedWriter = bufferedWriter2;
                        if (bufferedWriter != null) {
                            try {
                                bufferedWriter.close();
                            } catch (IOException e2) {
                                e2.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (Exception e3) {
                    e = e3;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e4) {
            e4.printStackTrace();
        }
    }

    public static String fE(String str) throws Throwable {
        BufferedReader bufferedReader;
        if (TextUtils.isEmpty(str) || !new File(str).exists()) {
            return null;
        }
        try {
            bufferedReader = new BufferedReader(new FileReader(str));
            try {
                try {
                    StringBuffer stringBuffer = new StringBuffer();
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        stringBuffer.append(line);
                        th = th;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e) {
                                e.printStackTrace();
                            }
                        }
                        throw th;
                    }
                    String string = stringBuffer.toString();
                    try {
                        bufferedReader.close();
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                    return string;
                } catch (Exception e3) {
                    e = e3;
                    e.printStackTrace();
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException e4) {
                            e4.printStackTrace();
                        }
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e5) {
            e = e5;
            bufferedReader = null;
        } catch (Throwable th2) {
            th = th2;
            bufferedReader = null;
        }
    }
}
