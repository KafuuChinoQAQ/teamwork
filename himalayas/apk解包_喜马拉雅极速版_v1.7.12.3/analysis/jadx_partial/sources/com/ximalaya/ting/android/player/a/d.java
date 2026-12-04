package com.ximalaya.ting.android.player.a;

import android.text.TextUtils;
import com.ximalaya.ting.android.opensdk.model.xdcs.CdnConfigModel;
import com.ximalaya.ting.android.player.m;
import com.ximalaya.ting.android.player.p;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.InetAddress;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class d {
    private static CdnConfigModel cWF;
    private static HttpURLConnection cWG;
    private static OutputStream cWH;
    private static InputStream cWI;

    public static void b(CdnConfigModel cdnConfigModel) {
        cWF = cdnConfigModel;
    }

    public static CdnConfigModel arh() {
        return cWF;
    }

    public static void a(a aVar, CdnConfigModel cdnConfigModel) {
        HttpURLConnection httpURLConnection;
        if (aVar == null || cdnConfigModel == null) {
            return;
        }
        try {
            c cVar = new c();
            cVar.setType("CDN");
            cVar.setProps(aVar);
            cVar.setTs(System.currentTimeMillis());
            ArrayList arrayList = new ArrayList();
            arrayList.add(cVar);
            String strAF = aF(arrayList);
            String doMain = cdnConfigModel.getDoMain();
            String path = cdnConfigModel.getPath();
            StringBuffer stringBuffer = new StringBuffer();
            HashMap<String, String> map = cdnConfigModel.getMap();
            if (map != null) {
                for (String str : map.keySet()) {
                    stringBuffer.append(str);
                    stringBuffer.append("=");
                    stringBuffer.append(map.get(str));
                    stringBuffer.append(";");
                }
            }
            HashMap map2 = new HashMap();
            map2.put("Cookie", stringBuffer.toString() + "domain=" + doMain + ";path=" + path);
            map2.put("User-Agent", cdnConfigModel.getUserAgent());
            map2.put("Content-Length", String.valueOf(strAF.length()));
            map2.put("Content-Type", "application/json");
            cWG = p.e(TextUtils.isEmpty(cdnConfigModel.getCdnUrl()) ? "http://xdcs-collector.ximalaya.com/api/v1/cdnAndroid" : cdnConfigModel.getCdnUrl(), "POST", map2);
            cWG.connect();
            cWH = cWG.getOutputStream();
            cWH.write(strAF.getBytes("utf-8"));
            cWH.flush();
            cWH.close();
            int responseCode = cWG.getResponseCode();
            m.log("post to xdcs url: " + cWG.getURL());
            System.out.println("post to xdcs Response Code : " + responseCode);
            cWI = cWG.getInputStream();
            if (cWI != null) {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(cWI));
                StringBuffer stringBuffer2 = new StringBuffer();
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    } else {
                        stringBuffer2.append(line);
                    }
                }
                m.log(stringBuffer2.toString());
            }
            OutputStream outputStream = cWH;
            if (outputStream != null) {
                try {
                    outputStream.close();
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
            InputStream inputStream = cWI;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            }
            httpURLConnection = cWG;
            if (httpURLConnection == null) {
                return;
            }
        } catch (Exception e) {
            e.printStackTrace();
            OutputStream outputStream2 = cWH;
            if (outputStream2 != null) {
                try {
                    outputStream2.close();
                } catch (Throwable th3) {
                    th3.printStackTrace();
                }
            }
            InputStream inputStream2 = cWI;
            if (inputStream2 != null) {
                try {
                    inputStream2.close();
                } catch (Throwable th4) {
                    th4.printStackTrace();
                }
            }
            httpURLConnection = cWG;
            if (httpURLConnection == null) {
                return;
            }
        } finally {
            OutputStream outputStream3 = cWH;
            if (outputStream3 != null) {
                try {
                    outputStream3.close();
                } catch (Throwable th5) {
                    th5.printStackTrace();
                }
            }
            InputStream inputStream3 = cWI;
            if (inputStream3 != null) {
                try {
                    inputStream3.close();
                } catch (Throwable th6) {
                    th6.printStackTrace();
                }
            }
            HttpURLConnection httpURLConnection2 = cWG;
            if (httpURLConnection2 != null) {
                httpURLConnection2.disconnect();
                cWG = null;
            }
        }
        httpURLConnection.disconnect();
    }

    public static String aF(List<c> list) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        for (c cVar : list) {
            if (cVar != null) {
                JSONObject jSONObject2 = new JSONObject();
                if (!TextUtils.isEmpty(cVar.getViewId())) {
                    jSONObject2.put("viewId", cVar.getViewId());
                }
                if (!TextUtils.isEmpty(cVar.getParentSpanId())) {
                    jSONObject2.put("parentSpanId", cVar.getParentSpanId());
                }
                if (!TextUtils.isEmpty(cVar.getSpanId())) {
                    jSONObject2.put("viewId", cVar.getSpanId());
                }
                if (!TextUtils.isEmpty(cVar.getTraceId())) {
                    jSONObject2.put("viewId", cVar.getTraceId());
                }
                if (cVar.getTs() >= 0) {
                    jSONObject2.put("ts", cVar.getTs());
                }
                if (cVar.getSeqId() >= 0) {
                    jSONObject2.put("seqId", cVar.getSeqId());
                }
                if (!TextUtils.isEmpty(cVar.getType())) {
                    jSONObject2.put("type", cVar.getType());
                }
                if (cVar.getProps() != null) {
                    a props = cVar.getProps();
                    JSONObject jSONObject3 = new JSONObject();
                    if (!TextUtils.isEmpty(props.aqY())) {
                        jSONObject3.put("audioUrl", props.aqY());
                    }
                    if (!TextUtils.isEmpty(props.aqZ())) {
                        jSONObject3.put("cdnIP", props.aqZ());
                    }
                    if (TextUtils.isEmpty(props.arb())) {
                        jSONObject3.put("downloadSpeed", "0.0");
                    } else {
                        jSONObject3.put("downloadSpeed", props.arb() + "");
                    }
                    if (!TextUtils.isEmpty(props.ard())) {
                        jSONObject3.put(com.ximalaya.ting.android.host.xdcs.a.b.ERROR_TYPE, props.ard());
                    }
                    if (!TextUtils.isEmpty(props.arc())) {
                        jSONObject3.put("exceptionReason", props.arc());
                    }
                    if (!TextUtils.isEmpty(props.are())) {
                        jSONObject3.put("statusCode", props.are());
                    }
                    if (!TextUtils.isEmpty(props.getType())) {
                        jSONObject3.put("type", props.getType());
                    }
                    if (!TextUtils.isEmpty(props.arf())) {
                        jSONObject3.put("viaInfo", props.arf());
                    }
                    if (props.getAudioBytes() > 0) {
                        jSONObject3.put("audioBytes", props.getAudioBytes() + "");
                    } else {
                        jSONObject3.put("audioBytes", 0);
                    }
                    if (props.arg() >= 0.0f) {
                        jSONObject3.put("connectedTime", props.arg() + "");
                    }
                    if (props.getTimestamp() >= 0) {
                        jSONObject3.put(com.ximalaya.ting.android.hybridview.e.a.a.cIf, props.getTimestamp());
                    }
                    if (props.getRange() != null) {
                        jSONObject3.put("range", props.getRange());
                    }
                    if (props.aqX() != null) {
                        jSONObject3.put("fileSize", props.aqX());
                    }
                    if (!TextUtils.isEmpty(props.aqU())) {
                        jSONObject3.put("downloaded", props.aqU());
                    } else {
                        jSONObject3.put("downloaded", "");
                    }
                    if (!TextUtils.isEmpty(props.aqV())) {
                        jSONObject3.put("downloadTime", props.aqV());
                    } else {
                        jSONObject3.put("downloadTime", "");
                    }
                    if (!TextUtils.isEmpty(props.aqW())) {
                        jSONObject3.put("downloadResult", props.aqW());
                    } else {
                        jSONObject3.put("downloadResult", "failed");
                    }
                    if (!TextUtils.isEmpty(props.getCdnDomain())) {
                        jSONObject3.put("cdnDomain", props.getCdnDomain());
                    }
                    jSONObject3.put("timeout", props.ara());
                    jSONObject2.put("props", jSONObject3);
                }
                jSONArray.put(jSONObject2);
            }
        }
        jSONObject.put(com.umeng.analytics.pro.b.ao, jSONArray);
        return jSONObject.toString();
    }

    public static String co(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return InetAddress.getByName(cl(str)).getHostAddress();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String r(Throwable th) {
        StackTraceElement stackTraceElement = th.getStackTrace()[0];
        if (stackTraceElement != null) {
            if (!TextUtils.isEmpty(th.getMessage())) {
                return th.getMessage();
            }
            return "null  located at:" + stackTraceElement.toString();
        }
        return th.getMessage();
    }

    private static String cl(String str) {
        if (str == null || str.trim().equals("")) {
            return "";
        }
        Matcher matcher = Pattern.compile("(?<=//|)((\\w)+\\.)+\\w+").matcher(str);
        return matcher.find() ? matcher.group() : "";
    }

    public static float a(float f, boolean z) {
        String str;
        if (f <= 0.0f) {
            return 0.0f;
        }
        if (z) {
            str = new DecimalFormat(".0").format(f);
        } else {
            if (f < 0.1d) {
                return 0.001f;
            }
            str = new DecimalFormat(".000").format(f / 1000.0f);
        }
        try {
            return Float.valueOf(str).floatValue();
        } catch (Exception unused) {
            return f;
        }
    }

    public static void bd(String str, String str2) {
        Method declaredMethod;
        try {
            Class<?> cls = Class.forName("com.ximalaya.ting.android.framework.c.o");
            if (cls == null || (declaredMethod = cls.getDeclaredMethod("statErrorToXDCS", String.class, String.class)) == null) {
                return;
            }
            declaredMethod.invoke(null, str, str2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
