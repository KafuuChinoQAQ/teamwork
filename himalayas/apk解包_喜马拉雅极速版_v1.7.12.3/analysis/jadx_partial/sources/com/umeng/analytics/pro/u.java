package com.umeng.analytics.pro;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class u {
    private static volatile u c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private s f3974a = new t();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f3975b;
    private List<a> d;
    private String e;

    public interface a {
        void a(String str, long j, long j2);

        void a(String str, String str2, long j, long j2);
    }

    private u() {
    }

    public static u a() {
        if (c == null) {
            synchronized (u.class) {
                if (c == null) {
                    c = new u();
                }
            }
        }
        return c;
    }

    public void a(long j) {
        this.f3974a.a(j);
    }

    public long b() {
        return this.f3974a.a();
    }

    public String a(Context context) {
        Context appContext = UMGlobalContext.getAppContext(context);
        if (appContext == null) {
            return "";
        }
        String string = "";
        try {
            synchronized (u.class) {
                string = PreferenceWrapper.getDefault(appContext).getString(q.d, "");
            }
        } catch (Exception unused) {
        }
        return string;
    }

    public synchronized String b(Context context) {
        Context appContext = UMGlobalContext.getAppContext(context);
        if (appContext == null) {
            return "";
        }
        this.f3975b = d(appContext);
        if (e(appContext)) {
            try {
                this.f3975b = f(appContext);
            } catch (Exception unused) {
            }
        }
        return this.f3975b;
    }

    public String c(Context context) {
        Context appContext = UMGlobalContext.getAppContext(context);
        if (appContext == null) {
            return "";
        }
        try {
            this.f3975b = f(appContext);
        } catch (Exception unused) {
        }
        return this.f3975b;
    }

    public String d(Context context) {
        if (TextUtils.isEmpty(this.f3975b)) {
            try {
                this.f3975b = PreferenceWrapper.getDefault(context).getString(q.c, null);
            } catch (Exception unused) {
            }
        }
        return this.f3975b;
    }

    public String a(Context context, long j) {
        if (TextUtils.isEmpty(this.e)) {
            String str = "SUB" + j;
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(String.format("%0" + (32 - str.length()) + com.umeng.commonsdk.proguard.e.am, 0));
            this.e = sb.toString();
        }
        return this.e;
    }

    public boolean e(Context context) {
        if (TextUtils.isEmpty(this.f3975b)) {
            this.f3975b = d(context);
        }
        return TextUtils.isEmpty(this.f3975b) || j(context) || g(context);
    }

    private String f(Context context) {
        try {
            SharedPreferences.Editor editorEdit = PreferenceWrapper.getDefault(context).edit();
            editorEdit.putString(q.d, d(context));
            editorEdit.commit();
        } catch (Exception unused) {
        }
        long jH = h(context);
        long jI = i(context);
        String str = this.f3975b;
        a(jI, jH, str, false);
        this.f3975b = this.f3974a.a(context);
        a(jI, jH, str, true);
        this.f3974a.a(context, this.f3975b);
        return this.f3975b;
    }

    private boolean g(Context context) {
        return !TextUtils.isEmpty(this.f3975b) && g.a(context).a(this.f3975b) > 0;
    }

    private long a(Context context, String str) {
        long j;
        try {
            j = PreferenceWrapper.getDefault(context).getLong(str, 0L);
        } catch (Exception unused) {
            j = 0;
        }
        return j <= 0 ? System.currentTimeMillis() : j;
    }

    private long h(Context context) {
        return a(context, q.f);
    }

    private long i(Context context) {
        return a(context, q.f3968a);
    }

    private void a(long j, long j2, String str, boolean z) {
        List<a> list = this.d;
        if (list != null) {
            for (a aVar : list) {
                if (z) {
                    try {
                        aVar.a(str, this.f3975b, j, j2);
                    } catch (Exception unused) {
                    }
                } else {
                    aVar.a(this.f3975b, j, j2);
                }
            }
        }
    }

    private boolean j(Context context) {
        try {
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(UMGlobalContext.getAppContext(context));
            long j = sharedPreferences.getLong(q.e, 0L);
            long j2 = sharedPreferences.getLong(q.f, 0L);
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> interval of last session is: " + (j2 - j));
            return this.f3974a.a(j, j2);
        } catch (Exception unused) {
            return false;
        }
    }

    public void a(a aVar) {
        if (aVar == null) {
            return;
        }
        if (this.d == null) {
            this.d = new ArrayList();
        }
        if (this.d.contains(aVar)) {
            return;
        }
        this.d.add(aVar);
    }

    public void b(a aVar) {
        List<a> list;
        if (aVar == null || (list = this.d) == null || list.size() == 0) {
            return;
        }
        this.d.remove(aVar);
    }
}
