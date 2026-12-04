package com.bytedance.tea.crash.a;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.tea.crash.g.j;
import com.bytedance.tea.crash.g.m;
import com.bytedance.tea.crash.h;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Iterator;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static volatile boolean f2357a = true;
    private final SharedPreferences aEi;
    private a aGd;
    private d aGe;
    private final Context d;
    private volatile long e;
    private volatile boolean f = false;

    public c(Context context) {
        if (context == null || !(context instanceof Application)) {
            throw new IllegalArgumentException("context must not be null or not application");
        }
        this.d = context;
        this.aEi = this.d.getSharedPreferences("anr_monitor_table", 0);
        this.e = this.aEi.getLong("trace_anr_happen_time", 0L);
        g.a(100, 100);
    }

    public void a() {
        if (this.f) {
            return;
        }
        if (Build.VERSION.SDK_INT < 21) {
            this.aGd = new a(this, "/data/anr/", 8);
            this.aGd.startWatching();
        } else {
            this.aGe = new d(this);
        }
        this.f = true;
    }

    boolean a(int i, String str, int i2) {
        JSONObject jSONObjectA;
        JSONObject jSONObjectD;
        JSONArray jSONArrayB = g.b();
        long jUptimeMillis = SystemClock.uptimeMillis();
        JSONObject jSONObjectA2 = g.a(jUptimeMillis);
        JSONArray jSONArrayG = g.g(100, jUptimeMillis);
        try {
            jSONObjectA = e.a(f2357a);
        } catch (JSONException e) {
            e.printStackTrace();
            jSONObjectA = null;
        }
        String strA = e.a(this.d, i2);
        if (TextUtils.isEmpty(strA)) {
            return false;
        }
        if (i != 200 || (jSONObjectD = d(str, Process.myPid(), this.d.getPackageName())) == null || jSONObjectD.length() <= 0) {
            jSONObjectD = jSONObjectA;
        }
        if (jSONObjectD != null && jSONObjectD.length() > 0) {
            try {
                jSONObjectD.put("pid", Process.myPid());
                jSONObjectD.put("package", this.d.getPackageName());
                jSONObjectD.put("is_remote_process", 0);
                com.bytedance.tea.crash.c.a aVar = new com.bytedance.tea.crash.c.a(new JSONObject());
                aVar.a("data", jSONObjectD.toString());
                aVar.a("is_anr", 1);
                aVar.a(com.ximalaya.ting.android.hybridview.e.a.a.cIf, Long.valueOf(System.currentTimeMillis()));
                aVar.a("event_type", "anr");
                aVar.a("history_message", jSONArrayB);
                aVar.a("current_message", jSONObjectA2);
                aVar.a("pending_messages", jSONArrayG);
                aVar.a("anr_time", Long.valueOf(System.currentTimeMillis()));
                aVar.a("crash_time", Long.valueOf(System.currentTimeMillis()));
                aVar.a("anr_info", strA);
                aVar.a("all_thread_stacks", m.aY(null));
                com.bytedance.tea.crash.c.a aVarA = com.bytedance.tea.crash.e.a.e.vo().a(com.bytedance.tea.crash.c.ANR, aVar);
                com.bytedance.tea.crash.g.d.a(this.d, com.bytedance.tea.crash.c.ANR.a(), (String) null);
                com.bytedance.tea.crash.upload.a.vA().b(aVarA.a());
                a(strA);
            } catch (Throwable th) {
                j.h(th);
            }
        }
        return true;
    }

    private static void a(String str) {
        Iterator<com.bytedance.tea.crash.e> it = h.vw().c().iterator();
        while (it.hasNext()) {
            it.next().a(com.bytedance.tea.crash.c.ANR, str, null);
        }
    }

    public JSONObject d(String str, int i, String str2) throws Throwable {
        BufferedReader bufferedReader;
        int i2;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        File file = new File(str);
        if (!file.exists() || !file.canRead()) {
            return null;
        }
        try {
            bufferedReader = new BufferedReader(new FileReader(file));
            try {
                try {
                    Pattern patternCompile = Pattern.compile("-{5}\\spid\\s\\d+\\sat\\s\\d+-\\d+-\\d+\\s\\d{2}:\\d{2}:\\d{2}\\s-{5}");
                    Pattern patternCompile2 = Pattern.compile("-{5}\\send\\s\\d+\\s-{5}");
                    Pattern patternCompile3 = Pattern.compile("Cmd\\sline:\\s(\\S+)");
                    Pattern patternCompile4 = Pattern.compile("\".+\"\\s(daemon\\s){0,1}prio=\\d+\\stid=\\d+\\s.*");
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);
                    boolean z = false;
                    Object[] objArrA = a(bufferedReader, patternCompile);
                    if (objArrA == null) {
                        com.bytedance.tea.crash.g.f.a(bufferedReader);
                        return null;
                    }
                    long j = Long.parseLong(objArrA[1].toString().split("\\s")[2]);
                    long time = simpleDateFormat.parse(objArrA[1].toString().split("\\s")[4] + " " + objArrA[1].toString().split("\\s")[5]).getTime();
                    Object[] objArrA2 = a(bufferedReader, patternCompile3);
                    if (objArrA2 == null) {
                        com.bytedance.tea.crash.g.f.a(bufferedReader);
                        return null;
                    }
                    String str3 = objArrA2[1].toString().split("\\s")[2];
                    if (j == i && str3.equalsIgnoreCase(str2)) {
                        if (this.e != 0 && Math.abs(this.e - time) < 20000) {
                            com.bytedance.tea.crash.g.f.a(bufferedReader);
                            return null;
                        }
                        this.e = time;
                        if (this.aEi != null) {
                            this.aEi.edit().putLong("trace_anr_happen_time", this.e).apply();
                        }
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("anrTime", time);
                        while (true) {
                            Object[] objArrA3 = a(bufferedReader, patternCompile2, patternCompile4);
                            if (objArrA3 != null && objArrA3[0] == patternCompile4) {
                                Matcher matcher = Pattern.compile("\".+\"").matcher(objArrA3[1].toString());
                                String strSubstring = matcher.find() ? matcher.group().substring(1, matcher.group().length() - 1) : "";
                                Matcher matcher2 = Pattern.compile("tid=\\d+").matcher(objArrA3[1].toString());
                                if (matcher2.find()) {
                                    String strGroup = matcher2.group();
                                    i2 = Integer.parseInt(strGroup.substring(strGroup.indexOf("=") + 1));
                                } else {
                                    i2 = -1;
                                }
                                String strA = a(bufferedReader);
                                if (i2 != -1 && !TextUtils.isEmpty(strSubstring) && !TextUtils.isEmpty(strA) && strSubstring.equalsIgnoreCase("main")) {
                                    jSONObject.put("mainStackFromTrace", strA);
                                    z = true;
                                    break;
                                }
                            } else {
                                break;
                            }
                        }
                        if (!z) {
                            com.bytedance.tea.crash.g.f.a(bufferedReader);
                            return null;
                        }
                        jSONObject.put("thread_number", 1);
                        com.bytedance.tea.crash.g.f.a(bufferedReader);
                        return jSONObject;
                    }
                    com.bytedance.tea.crash.g.f.a(bufferedReader);
                    return null;
                } catch (Exception e) {
                    e = e;
                    e.printStackTrace();
                    com.bytedance.tea.crash.g.f.a(bufferedReader);
                    return null;
                }
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e2) {
            e = e2;
            bufferedReader = null;
        } catch (Throwable th2) {
            th = th2;
            bufferedReader = null;
        }
        th = th;
        com.bytedance.tea.crash.g.f.a(bufferedReader);
        throw th;
    }

    private Object[] a(BufferedReader bufferedReader, Pattern... patternArr) throws IOException {
        if (bufferedReader == null || patternArr == null || patternArr.length <= 0) {
            return null;
        }
        while (true) {
            try {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                for (Pattern pattern : patternArr) {
                    if (pattern.matcher(line).matches()) {
                        return new Object[]{pattern, line};
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    private String a(BufferedReader bufferedReader) throws IOException {
        if (bufferedReader == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null || line.trim().length() <= 0) {
                break;
            }
            sb.append(line);
            sb.append("\n");
        }
        return sb.toString();
    }
}
