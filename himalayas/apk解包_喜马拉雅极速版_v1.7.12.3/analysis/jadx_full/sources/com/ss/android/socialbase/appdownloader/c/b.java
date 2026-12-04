package com.ss.android.socialbase.appdownloader.c;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.ss.android.socialbase.appdownloader.e;
import com.ss.android.socialbase.downloader.downloader.m;
import com.ss.android.socialbase.downloader.f.c;
import com.ss.android.socialbase.downloader.j.d;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b implements m {
    @Override // com.ss.android.socialbase.downloader.downloader.m
    public List<String> a() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("application/vnd.android.package-archive");
        return arrayList;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.m
    public void a(final List<c> list) {
        if (d.e()) {
            com.ss.android.socialbase.downloader.downloader.b.DE().execute(new Runnable() { // from class: com.ss.android.socialbase.appdownloader.c.b.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        b.this.b(list);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
        } else {
            b(list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(List<c> list) {
        Context contextDQ;
        a aVar;
        if (list == null || list.isEmpty() || (contextDQ = com.ss.android.socialbase.downloader.downloader.b.DQ()) == null) {
            return;
        }
        SharedPreferences sharedPreferences = contextDQ.getSharedPreferences("sp_appdownloader", 0);
        for (c cVar : list) {
            if (cVar != null && cVar.Y()) {
                String string = sharedPreferences.getString(Long.toString(cVar.g()), "");
                if (!TextUtils.isEmpty(string)) {
                    aVar = dS(string);
                } else {
                    aVar = new a(cVar.g());
                }
                int iW = cVar.w();
                if (iW == -5 && !cVar.Fe()) {
                    boolean z = System.currentTimeMillis() - aVar.f3216b > com.ss.android.socialbase.appdownloader.c.Da().g() && aVar.c < com.ss.android.socialbase.appdownloader.c.Da().i();
                    if (z) {
                        a(cVar, z);
                        a(sharedPreferences, aVar);
                    }
                } else if (iW == -3 && cVar.Fe() && !com.ss.android.socialbase.appdownloader.b.a(contextDQ, cVar.k(), cVar.h())) {
                    if (System.currentTimeMillis() - aVar.d > com.ss.android.socialbase.appdownloader.c.Da().h() && aVar.e < com.ss.android.socialbase.appdownloader.c.Da().j()) {
                        com.ss.android.socialbase.downloader.notification.a aVarHH = com.ss.android.socialbase.downloader.notification.b.FL().hH(cVar.g());
                        if (aVarHH == null) {
                            com.ss.android.socialbase.appdownloader.d dVar = new com.ss.android.socialbase.appdownloader.d(contextDQ, cVar.g(), cVar.i(), cVar.k(), cVar.h(), cVar.y());
                            com.ss.android.socialbase.downloader.notification.b.FL().a(dVar);
                            aVarHH = dVar;
                        } else {
                            aVarHH.a(cVar);
                        }
                        aVarHH.b(cVar.ED());
                        aVarHH.a(cVar.ED());
                        aVarHH.a(cVar.q(), null, false);
                        b(sharedPreferences, aVar);
                    }
                }
            }
        }
    }

    private void a(SharedPreferences sharedPreferences, a aVar) {
        if (aVar == null) {
            return;
        }
        try {
            aVar.f3216b = System.currentTimeMillis();
            aVar.c++;
            sharedPreferences.edit().putString(Integer.toString(aVar.f3215a), aVar.a()).commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void b(SharedPreferences sharedPreferences, a aVar) {
        if (aVar == null) {
            return;
        }
        try {
            aVar.d = System.currentTimeMillis();
            aVar.e++;
            sharedPreferences.edit().putString(Integer.toString(aVar.f3215a), aVar.a()).commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void a(c cVar, boolean z) {
        com.ss.android.socialbase.appdownloader.c.Da().a(new e(com.ss.android.socialbase.downloader.downloader.b.DQ(), cVar.j()).dT(cVar.i()).dU(cVar.h()).dV(cVar.k()).bO(cVar.Y()).bQ(cVar.x()).dW(cVar.y()).dX(cVar.EH()).B(cVar.Eu()).bS(true).gA(cVar.Fc()).gB(cVar.Fb()).bT(z).bR(cVar.EI()).dY(cVar.z()).dZ(cVar.A()).bV(cVar.o()).bW(cVar.J()).bY(cVar.Ex()).a(cVar.Et()).ca(cVar.EB()).bZ(cVar.Ey()).bU(cVar.EJ()));
    }

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f3215a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f3216b;
        int c;
        long d;
        int e;

        public a(int i) {
            this.f3215a = i;
        }

        public String a() {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", this.f3215a);
                jSONObject.put("last_time_failed_resume", this.f3216b);
                jSONObject.put("show_count_failed_resume", this.c);
                jSONObject.put("last_time_uninstall_resume", this.d);
                jSONObject.put("show_coun_uninstall_resume", this.e);
                return jSONObject.toString();
            } catch (Exception e) {
                e.printStackTrace();
                return "";
            }
        }
    }

    public a dS(String str) {
        int iOptInt;
        a aVar = null;
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.opt("id") == null || (iOptInt = jSONObject.optInt("id")) == 0) {
                return null;
            }
            a aVar2 = new a(iOptInt);
            try {
                if (jSONObject.opt("last_time_failed_resume") != null) {
                    aVar2.f3216b = jSONObject.optLong("last_time_failed_resume");
                }
                if (jSONObject.opt("show_count_failed_resume") != null) {
                    aVar2.c = jSONObject.optInt("show_count_failed_resume");
                }
                if (jSONObject.opt("last_time_uninstall_resume") != null) {
                    aVar2.d = jSONObject.optLong("last_time_uninstall_resume");
                }
                if (jSONObject.opt("show_coun_uninstall_resume") != null) {
                    aVar2.e = jSONObject.optInt("show_coun_uninstall_resume");
                }
                return aVar2;
            } catch (Exception e) {
                e = e;
                aVar = aVar2;
            }
        } catch (Exception e2) {
            e = e2;
        }
        e.printStackTrace();
        return aVar;
    }
}
