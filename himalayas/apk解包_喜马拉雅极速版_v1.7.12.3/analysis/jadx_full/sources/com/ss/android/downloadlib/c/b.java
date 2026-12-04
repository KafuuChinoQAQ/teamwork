package com.ss.android.downloadlib.c;

import android.content.Context;
import android.os.AsyncTask;
import android.text.TextUtils;
import com.coloros.mcssdk.PushManager;
import com.ss.android.downloadlib.a.j;
import com.ss.android.downloadlib.a.k;
import com.ss.android.downloadlib.d.h;
import com.ss.android.socialbase.appdownloader.b.d;
import com.ss.android.socialbase.downloader.downloader.f;
import java.io.File;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f3193a;

    public b(Context context) {
        this.f3193a = context.getApplicationContext();
    }

    @Override // com.ss.android.socialbase.appdownloader.b.d
    public void a(final Context context, final String str) {
        com.ss.android.downloadlib.d.b.a(new AsyncTask<Void, Void, com.ss.android.socialbase.downloader.f.c>() { // from class: com.ss.android.downloadlib.c.b.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public com.ss.android.socialbase.downloader.f.c doInBackground(Void... voidArr) {
                List<com.ss.android.socialbase.downloader.f.c> listA;
                if (context == null || TextUtils.isEmpty(str) || (listA = f.bq(b.this.f3193a).a("application/vnd.android.package-archive")) == null || listA.isEmpty()) {
                    return null;
                }
                for (com.ss.android.socialbase.downloader.f.c cVar : listA) {
                    if (cVar != null && c(cVar, str)) {
                        b.this.a(cVar.g(), 4, str, -3, cVar.ET());
                        com.ss.android.socialbase.downloader.notification.b.FL().a(cVar.g());
                        com.ss.android.downloadlib.f.CT().b(cVar, str);
                        if (!TextUtils.isEmpty(cVar.z()) && !str.equals(cVar.z())) {
                            b.this.a(cVar.g(), str, cVar.z());
                        }
                        b(cVar);
                        com.ss.android.downloadlib.a.d.b.b(cVar);
                        return cVar;
                    }
                }
                return null;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onPostExecute(com.ss.android.socialbase.downloader.f.c cVar) {
                super.onPostExecute(cVar);
                if (cVar == null) {
                    com.ss.android.downloadlib.f.CT().b(null, str);
                } else {
                    com.ss.android.downloadlib.a.b.Cv().a(str);
                }
            }

            private boolean c(com.ss.android.socialbase.downloader.f.c cVar, String str2) {
                if (str2.equals(cVar.z())) {
                    return true;
                }
                if (!TextUtils.isEmpty(cVar.h())) {
                    if (h.a(context, cVar.k() + File.separator + cVar.h(), str2)) {
                        return true;
                    }
                }
                com.ss.android.downloadlib.a.c.b bVarN = com.ss.android.downloadlib.d.c.n(cVar);
                return bVarN != null && a.CR().b(Long.valueOf(bVarN.a()), str);
            }

            private void b(com.ss.android.socialbase.downloader.f.c cVar) {
                com.ss.android.downloadlib.a.c.b bVarN = com.ss.android.downloadlib.d.c.n(cVar);
                if (bVarN == null) {
                    return;
                }
                a.CR().c(Long.valueOf(bVarN.a()));
            }
        }, new Void[0]);
        b(context, str);
    }

    @Override // com.ss.android.socialbase.appdownloader.b.d
    public void a(int i, int i2, String str, int i3, long j) {
        Context context = this.f3193a;
        if (context == null) {
        }
        try {
            com.ss.android.socialbase.downloader.f.c cVarGV = f.bq(context).gV(i);
            if (cVarGV != null && cVarGV.q() != 0) {
                com.ss.android.downloadlib.a.c.b bVarN = com.ss.android.downloadlib.d.c.n(cVarGV);
                switch (i2) {
                    case 1:
                        if (bVarN.a() > 0) {
                            com.ss.android.downloadlib.a.a(cVarGV, bVarN.a());
                            com.ss.android.downloadlib.a.Cs().b(bVarN.a(), str);
                            com.ss.android.downloadlib.a.Cs().a(cVarGV.k() + File.separator + cVarGV.h(), bVarN.a());
                            a.CR().a(Long.valueOf(bVarN.a()), str);
                            if (!TextUtils.isEmpty(bVarN.c())) {
                                if (bVarN.d()) {
                                    com.ss.android.downloadlib.a.a.a.Cu().a(cVarGV.g(), bVarN.a(), bVarN.b(), str, cVarGV.i(), bVarN.c(), cVarGV.n());
                                }
                                com.ss.android.downloadlib.a.b.Cv().a(cVarGV.g(), bVarN.a(), bVarN.b(), str, cVarGV.i(), bVarN.c(), cVarGV.n());
                                com.ss.android.downloadlib.a.e.a.a(cVarGV, bVarN.a(), bVarN.c(), str);
                            }
                        }
                        com.ss.android.downloadlib.f.CT().a(cVarGV, str);
                        break;
                    case 2:
                        if (bVarN.a() > 0) {
                            j.a("download_notificaion", "click_open", true, bVarN.a(), bVarN.c(), bVarN.b(), 1, false);
                        }
                        break;
                    case 3:
                        if (bVarN.a() > 0) {
                            j.a("download_notificaion", "click_install", true, bVarN.a(), bVarN.c(), bVarN.b(), 1, false);
                            com.ss.android.downloadlib.a.Cs().a(bVarN, "download_notificaion", "install_window_show");
                        }
                        break;
                    case 4:
                        com.ss.android.downloadlib.a.a.Ct().a(str, bVarN.a());
                        com.ss.android.downloadlib.a.a.Ct().a(context, str);
                        com.ss.android.downloadlib.a.a.a.Cu().b(str);
                        break;
                    case 5:
                        if (bVarN.a() > 0) {
                            j.a("download_notificaion", "click_pause", true, bVarN.a(), bVarN.c(), bVarN.b(), 1, false);
                        }
                        break;
                    case 6:
                        if (bVarN.a() > 0) {
                            j.a("download_notificaion", "click_continue", true, bVarN.a(), bVarN.c(), bVarN.b(), 1, false);
                        }
                        break;
                    case 7:
                        if (bVarN.a() > 0) {
                            j.a("download_notificaion", "click_item", true, bVarN.a(), bVarN.c(), bVarN.b(), 1, false);
                        }
                        break;
                    default:
                        break;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.ss.android.socialbase.appdownloader.b.d
    public boolean a(int i, boolean z) {
        if (k.CN() != null) {
            return k.CN().a(z);
        }
        return false;
    }

    @Override // com.ss.android.socialbase.appdownloader.b.d
    public void a(com.ss.android.socialbase.downloader.f.c cVar) {
        if (cVar == null) {
            return;
        }
        com.ss.android.downloadlib.f.CT().a(cVar);
        try {
            String strY = cVar.y();
            com.ss.android.downloadlib.a.Cs().a(TextUtils.isEmpty(strY) ? 0L : h.d(new JSONObject(strY), "extra"), PushManager.MCS_SUPPORT_VERSION, (String) null, cVar.ET(), cVar);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.ss.android.socialbase.appdownloader.b.d
    public void a(int i, int i2, String str, String str2, String str3) {
        com.ss.android.socialbase.downloader.f.c cVarGV;
        Context context = this.f3193a;
        if (context == null || (cVarGV = f.bq(context).gV(i)) == null || cVarGV.q() != -3) {
            return;
        }
        long jM = j.m(cVarGV);
        if (jM > 0) {
            com.ss.android.downloadlib.a.Cs().a(jM, 1);
        }
        com.ss.android.downloadlib.a.d.Cy().a(this.f3193a, cVarGV);
    }

    @Override // com.ss.android.socialbase.appdownloader.b.d
    public boolean a() {
        return com.ss.android.downloadlib.a.d.Cy().b();
    }

    private void b(Context context, String str) {
        com.ss.android.downloadlib.a.a.Ct().a(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, String str, String str2) {
        Context context = this.f3193a;
        if (context == null) {
            return;
        }
        try {
            com.ss.android.socialbase.downloader.f.c cVarGV = f.bq(context).gV(i);
            if (cVarGV != null && cVarGV.q() != 0) {
                com.ss.android.downloadlib.a.c.b bVarN = com.ss.android.downloadlib.d.c.n(cVarGV);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("package_name", str);
                jSONObject.put("input_package_name", str2);
                j.a(k.m(), "deeplink_installed_package_name_match_fail", true, bVarN.a(), bVarN.c(), bVarN.b(), jSONObject, 2, false);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
