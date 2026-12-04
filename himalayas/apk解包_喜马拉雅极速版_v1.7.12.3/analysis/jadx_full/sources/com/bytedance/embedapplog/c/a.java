package com.bytedance.embedapplog.c;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import com.bytedance.embedapplog.AppLog;
import com.bytedance.embedapplog.util.UriConfig;
import com.bytedance.embedapplog.util.h;
import com.coloros.mcssdk.mode.Message;
import com.umeng.commonsdk.proguard.e;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.TimeZone;
import java.util.zip.GZIPInputStream;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static JSONObject f1218a;
    private static final String[] d = {"GET", "POST"};
    private static final String[] e = {"aid", "app_version", "tt_data", "device_id"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final String[] f1219b = {"aid", "version_code", "ab_client", "ab_version", "ab_feature", "ab_group", "iid", "device_platform"};
    public static final String[] c = {"tt_data", "device_platform"};
    private static UriConfig aEj = UriConfig.creatUriConfig(0);

    private static String a(String str) {
        if (TextUtils.isEmpty(str) || !AppLog.getEncryptAndCompress()) {
            return str;
        }
        Uri uri = Uri.parse(str);
        String query = uri.getQuery();
        ArrayList<Pair> arrayList = new ArrayList();
        for (String str2 : e) {
            String queryParameter = uri.getQueryParameter(str2);
            if (!TextUtils.isEmpty(queryParameter)) {
                arrayList.add(new Pair(str2, queryParameter));
            }
        }
        Uri.Builder builderBuildUpon = uri.buildUpon();
        builderBuildUpon.clearQuery();
        for (Pair pair : arrayList) {
            builderBuildUpon.appendQueryParameter((String) pair.first, (String) pair.second);
        }
        builderBuildUpon.appendQueryParameter("tt_info", new String(Base64.encode(AppLog.toEncryptByte(query), 8)));
        return builderBuildUpon.build().toString();
    }

    public static String c(String str, String[] strArr) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        Uri uri = Uri.parse(str);
        HashMap map = new HashMap(strArr.length);
        for (String str2 : strArr) {
            String queryParameter = uri.getQueryParameter(str2);
            if (!TextUtils.isEmpty(queryParameter)) {
                map.put(str2, queryParameter);
            }
        }
        Uri.Builder builderBuildUpon = uri.buildUpon();
        builderBuildUpon.clearQuery();
        for (String str3 : map.keySet()) {
            builderBuildUpon.appendQueryParameter(str3, (String) map.get(str3));
        }
        return builderBuildUpon.build().toString();
    }

    /* JADX WARN: Code duplicated, block: B:111:0x0216 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:0x020f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:0x01c3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:0x01ed A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:126:0x01e6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:128:0x01bc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:149:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x01f5  */
    /* JADX WARN: Instruction removed from duplicated block: B:96:0x01f5, please report this as an issue */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static String a(int i, String str, HashMap<String, String> map, byte[] bArr) throws Throwable {
        BufferedReader bufferedReader;
        DataOutputStream dataOutputStream;
        BufferedReader bufferedReader2;
        String str2;
        String string;
        String string2;
        DataOutputStream dataOutputStream2 = null;
        if (h.f1236b) {
            h.a("http: " + str, null);
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    if (!TextUtils.isEmpty(entry.getKey()) && !TextUtils.isEmpty(entry.getValue())) {
                        h.a("http headers key:" + entry.getKey() + " value:" + entry.getValue(), null);
                    }
                }
            }
            if (bArr != null) {
                h.a("http data length:" + bArr.length, null);
            }
        }
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            if (i == 0) {
                httpURLConnection.setDoOutput(false);
            } else if (i == 1) {
                httpURLConnection.setDoOutput(true);
            } else {
                h.a(null);
            }
            httpURLConnection.setRequestMethod(d[i]);
            if (map != null && !map.isEmpty()) {
                for (Map.Entry<String, String> entry2 : map.entrySet()) {
                    if (!TextUtils.isEmpty(entry2.getKey()) && !TextUtils.isEmpty(entry2.getValue())) {
                        httpURLConnection.addRequestProperty(entry2.getKey(), entry2.getValue());
                    } else {
                        h.a(null);
                    }
                }
            }
            httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
            if (bArr == null || bArr.length <= 0) {
                dataOutputStream = null;
            } else {
                dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
                try {
                    try {
                        dataOutputStream.write(bArr);
                        dataOutputStream.flush();
                        dataOutputStream.close();
                    } catch (Throwable th) {
                        dataOutputStream2 = dataOutputStream;
                        th = th;
                        bufferedReader = null;
                        if (dataOutputStream2 != null) {
                            try {
                                dataOutputStream2.close();
                            } catch (IOException unused) {
                            }
                        }
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                                throw th;
                            } catch (IOException unused2) {
                                throw th;
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    bufferedReader2 = null;
                    str2 = null;
                    dataOutputStream = dataOutputStream;
                    th = th2;
                }
            }
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode == 200) {
                if (httpURLConnection.getContentLength() < 10240) {
                    InputStream inputStream = httpURLConnection.getInputStream();
                    if ("gzip".equalsIgnoreCase(httpURLConnection.getContentEncoding())) {
                        bufferedReader = new BufferedReader(new InputStreamReader(new GZIPInputStream(inputStream)));
                    } else {
                        bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                    }
                    try {
                        try {
                            StringBuilder sb = new StringBuilder(inputStream.available());
                            try {
                                while (true) {
                                    String line = bufferedReader.readLine();
                                    if (line == null) {
                                        break;
                                    }
                                    sb.append(line);
                                    sb.append("\n");
                                    bufferedReader2 = bufferedReader;
                                    try {
                                        h.a(th);
                                        if (dataOutputStream != null) {
                                            try {
                                                dataOutputStream.close();
                                            } catch (IOException unused3) {
                                            }
                                        }
                                        if (bufferedReader2 != null) {
                                            try {
                                                bufferedReader2.close();
                                            } catch (IOException unused4) {
                                            }
                                        }
                                        string = str2;
                                        if (h.f1236b) {
                                            h.a("http response: " + string, null);
                                        }
                                        return string;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        dataOutputStream2 = dataOutputStream;
                                        bufferedReader = bufferedReader2;
                                        if (dataOutputStream2 != null) {
                                            dataOutputStream2.close();
                                        }
                                        if (bufferedReader != null) {
                                            bufferedReader.close();
                                            throw th;
                                        }
                                        throw th;
                                    }
                                }
                                JSONObject jSONObject = new JSONObject(string2);
                                jSONObject.put("http_code", 200);
                                string = jSONObject.toString();
                            } catch (Throwable th4) {
                                th = th4;
                                str2 = string2;
                                bufferedReader2 = bufferedReader;
                                h.a(th);
                                if (dataOutputStream != null) {
                                    dataOutputStream.close();
                                }
                                if (bufferedReader2 != null) {
                                    bufferedReader2.close();
                                }
                                string = str2;
                            }
                            string2 = sb.toString();
                        } catch (Throwable th5) {
                            str2 = null;
                            th = th5;
                        }
                    } catch (Throwable th6) {
                        dataOutputStream2 = dataOutputStream;
                        th = th6;
                        if (dataOutputStream2 != null) {
                            dataOutputStream2.close();
                        }
                        if (bufferedReader != null) {
                            bufferedReader.close();
                            throw th;
                        }
                        throw th;
                    }
                } else {
                    h.a(null);
                    bufferedReader = null;
                    string = null;
                }
                if (dataOutputStream != null) {
                    try {
                        dataOutputStream.close();
                    } catch (IOException unused5) {
                    }
                }
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException unused6) {
                    }
                }
                if (h.f1236b) {
                    h.a("http response: " + string, null);
                }
                return string;
            }
            String string3 = new JSONObject().put("http_code", responseCode).toString();
            try {
                new RuntimeException("HttpCode:" + responseCode).printStackTrace();
                string = string3;
                bufferedReader = null;
                if (dataOutputStream != null) {
                    dataOutputStream.close();
                }
                if (bufferedReader != null) {
                    bufferedReader.close();
                }
            } catch (Throwable th7) {
                str2 = string3;
                dataOutputStream = dataOutputStream;
                th = th7;
                bufferedReader2 = null;
                h.a(th);
                if (dataOutputStream != null) {
                    dataOutputStream.close();
                }
                if (bufferedReader2 != null) {
                    bufferedReader2.close();
                }
                string = str2;
            }
            if (h.f1236b) {
                h.a("http response: " + string, null);
            }
            return string;
        } catch (Throwable th8) {
            th = th8;
            bufferedReader = null;
        }
    }

    public static void a(int i) {
        aEj = UriConfig.creatUriConfig(i);
    }

    public static UriConfig uL() {
        return aEj;
    }

    public static JSONObject e(String str, JSONObject jSONObject) throws Throwable {
        HashMap map = new HashMap(2);
        if (AppLog.getEncryptAndCompress()) {
            map.put("Content-Type", "application/octet-stream;tt-data=a");
        } else {
            map.put("Content-Type", "application/json; charset=utf-8");
        }
        String strA = a(1, a(str), map, AppLog.toEncryptByte(jSONObject.toString()));
        if (strA == null) {
            return null;
        }
        try {
            return new JSONObject(strA);
        } catch (JSONException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static boolean f(String str, JSONObject jSONObject) throws Throwable {
        StringBuilder sb = new StringBuilder(str);
        float rawOffset = (TimeZone.getDefault().getRawOffset() * 1.0f) / 3600000.0f;
        if (rawOffset < -12.0f) {
            rawOffset = -12.0f;
        }
        if (rawOffset > 12.0f) {
            rawOffset = 12.0f;
        }
        a(sb, e.L, rawOffset + "");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("sim_serial_number");
        if (jSONArrayOptJSONArray != null) {
            try {
                String strOptString = ((JSONObject) jSONArrayOptJSONArray.get(0)).optString("sim_serial_number");
                for (int i = 1; i < jSONArrayOptJSONArray.length(); i++) {
                    strOptString = strOptString + Constants.ACCEPT_TIME_SEPARATOR_SP + ((JSONObject) jSONArrayOptJSONArray.get(i)).optString("sim_serial_number");
                }
                a(sb, "sim_serial_number", strOptString);
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
        String strA = a(sb.toString());
        JSONObject jSONObject2 = null;
        String strA2 = a(0, strA, null, null);
        if (strA2 != null) {
            try {
                jSONObject2 = new JSONObject(strA2);
            } catch (JSONException e3) {
                e3.printStackTrace();
            }
        }
        return jSONObject2 != null && "success".equals(jSONObject2.optString(Message.MESSAGE, ""));
    }

    protected static void a(StringBuilder sb, String str, String str2) {
        if (sb == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        if (sb.toString().indexOf(63) < 0) {
            sb.append("?");
        } else {
            sb.append("&");
        }
        sb.append(str);
        sb.append("=");
        sb.append(Uri.encode(str2));
    }

    public static int a(String[] strArr, byte[] bArr, com.bytedance.embedapplog.b.h hVar) throws Throwable {
        JSONObject jSONObject;
        int iOptInt;
        HashMap map = new HashMap(2);
        if (AppLog.getEncryptAndCompress()) {
            map.put("Content-Type", "application/octet-stream;tt-data=a");
        } else {
            map.put("Content-Type", "application/json; charset=utf-8");
        }
        String strA = null;
        for (String str : strArr) {
            strA = a(1, str, map, bArr);
            if (!TextUtils.isEmpty(strA)) {
                break;
            }
        }
        try {
            if (TextUtils.isEmpty(strA)) {
                jSONObject = null;
                iOptInt = 0;
            } else {
                jSONObject = new JSONObject(strA);
                try {
                    iOptInt = jSONObject.optInt("http_code");
                    if (iOptInt == 200) {
                        if ("ss_app_log".equals(jSONObject.optString("magic_tag"))) {
                            iOptInt = "success".equals(jSONObject.optString(Message.MESSAGE)) ? 200 : Integer.valueOf("101").intValue();
                        } else {
                            iOptInt = Integer.valueOf("102").intValue();
                        }
                    }
                } catch (JSONException e2) {
                    e = e2;
                    h.a(e);
                    iOptInt = 0;
                }
            }
        } catch (JSONException e3) {
            e = e3;
            jSONObject = null;
        }
        if (iOptInt == 200) {
            try {
                long jOptLong = jSONObject.optLong("server_time");
                if (jOptLong > 0) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("server_time", jOptLong);
                    jSONObject2.put("local_time", System.currentTimeMillis() / 1000);
                    f1218a = jSONObject2;
                }
            } catch (Exception e4) {
                h.a(e4);
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("blacklist");
            if (jSONObjectOptJSONObject != null) {
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("v1");
                int length = jSONArrayOptJSONArray != null ? jSONArrayOptJSONArray.length() : 0;
                HashSet<String> hashSet = new HashSet<>(length);
                for (int i = 0; i < length; i++) {
                    String strOptString = jSONArrayOptJSONArray.optString(i, null);
                    if (!TextUtils.isEmpty(strOptString)) {
                        hashSet.add(strOptString);
                    }
                }
                JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("v3");
                int length2 = jSONArrayOptJSONArray2 != null ? jSONArrayOptJSONArray2.length() : 0;
                HashSet<String> hashSet2 = new HashSet<>(length2);
                for (int i2 = 0; i2 < length2; i2++) {
                    String strOptString2 = jSONArrayOptJSONArray2.optString(i2, null);
                    if (!TextUtils.isEmpty(strOptString2)) {
                        hashSet2.add(strOptString2);
                    }
                }
                hVar.a(hashSet, hashSet2);
            }
        }
        return iOptInt;
    }

    public static JSONObject g(String str, JSONObject jSONObject) throws Throwable {
        JSONObject jSONObject2;
        String strA = a(1, str, null, jSONObject.toString().getBytes());
        if (strA != null) {
            try {
                jSONObject2 = new JSONObject(strA);
            } catch (JSONException e2) {
                e2.printStackTrace();
                jSONObject2 = null;
            }
        } else {
            jSONObject2 = null;
        }
        if (jSONObject2 != null && "ss_app_log".equals(jSONObject2.optString("magic_tag", ""))) {
            return jSONObject2.optJSONObject("config");
        }
        return null;
    }

    public static JSONObject h(String str, JSONObject jSONObject) throws Throwable {
        JSONObject jSONObject2;
        String strA = a(1, str, null, jSONObject.toString().getBytes());
        if (strA != null) {
            try {
                jSONObject2 = new JSONObject(strA);
            } catch (JSONException e2) {
                e2.printStackTrace();
                jSONObject2 = null;
            }
        } else {
            jSONObject2 = null;
        }
        if (jSONObject2 != null && "success".equals(jSONObject2.optString(Message.MESSAGE, ""))) {
            return jSONObject2.optJSONObject("data");
        }
        return null;
    }
}
