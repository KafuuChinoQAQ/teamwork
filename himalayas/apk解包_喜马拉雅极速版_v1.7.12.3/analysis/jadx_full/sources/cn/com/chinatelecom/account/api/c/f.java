package cn.com.chinatelecom.account.api.c;

import android.content.Context;
import android.text.TextUtils;
import cn.com.chinatelecom.account.api.CtAuth;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f1023a = "f";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f1024b;
    private static Map<String, e> c = new HashMap();
    private static List<e> d = new ArrayList();
    private static e e = null;

    public static synchronized e a(String str) {
        e eVar;
        try {
            eVar = c.containsKey(str) ? c.get(str) : null;
            if (eVar == null) {
                eVar = new e(str);
                c.put(str, eVar);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            return new e(str);
        }
        return eVar;
    }

    public static void a(Context context, String str) {
        cn.com.chinatelecom.account.a.c.a(context, str);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static synchronized void a(String str, String str2, String str3) {
        try {
            if (c.containsKey(str)) {
                c.get(str).g(str3);
                return;
            }
            if (d.size() > 0) {
                for (e eVar : d) {
                    if (eVar.a() != null && eVar.a().equals(str)) {
                        JSONObject jSONObject = new JSONObject(str2);
                        jSONObject.remove("data");
                        eVar.g(jSONObject.toString());
                        eVar.g(str3);
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(Context context) {
        if (context == null) {
            return;
        }
        try {
            ArrayList arrayList = new ArrayList();
            synchronized (f.class) {
                if (e != null) {
                    arrayList.add(e.toString());
                    e = null;
                }
                Iterator<e> it = d.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().toString());
                }
                f1024b = 0;
                d.clear();
            }
            if (arrayList.isEmpty()) {
                return;
            }
            cn.com.chinatelecom.account.a.c.a(context, arrayList);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static synchronized void b(String str) {
        try {
            if (c.containsKey(str)) {
                e = c.get(str);
                e.b();
                c.remove(str);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void b(String str, String str2, String str3) {
        String strOptString = "";
        int i = -1;
        try {
            if (!TextUtils.isEmpty(str2)) {
                JSONObject jSONObject = new JSONObject(str2);
                i = jSONObject.getInt("result");
                strOptString = jSONObject.optString("msg");
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (i == 0) {
            a(str).a(i).e(strOptString);
        } else {
            a(str).a(i).e(strOptString).d(str3);
        }
    }

    public static void c(String str) {
        try {
            synchronized (f.class) {
                if (c.containsKey(str)) {
                    e eVar = c.get(str);
                    eVar.b();
                    d.add(eVar);
                    c.remove(str);
                }
                if (f1024b != 1 && !d.isEmpty()) {
                    f1024b = 1;
                    new Timer().schedule(new TimerTask() { // from class: cn.com.chinatelecom.account.api.c.f.1
                        @Override // java.util.TimerTask, java.lang.Runnable
                        public void run() {
                            f.b(CtAuth.mContext);
                        }
                    }, 8000L);
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
