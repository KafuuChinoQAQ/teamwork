package com.ss.android.downloadlib.a.a;

import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import com.ss.android.a.a.a.i;
import com.ss.android.downloadlib.a.j;
import com.ss.android.downloadlib.a.k;
import com.ss.android.downloadlib.d.d;
import com.ss.android.downloadlib.d.g;
import com.ss.android.downloadlib.d.h;
import com.ss.android.socialbase.downloader.downloader.f;
import com.ss.android.socialbase.downloader.f.c;
import java.io.File;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f3158a = "a";
    private static a bcr;
    private String e;
    private boolean d = false;
    private b bcu = new b();
    private CopyOnWriteArrayList<com.ss.android.downloadlib.a.c.a> bcs = this.bcu.A("sp_ad_install_back_dialog", "key_uninstalled_list");
    private CopyOnWriteArrayList<com.ss.android.downloadlib.a.c.a> bct = this.bcu.A("sp_name_installed_app", "key_installed_list");

    /* JADX INFO: renamed from: com.ss.android.downloadlib.a.a.a$a, reason: collision with other inner class name */
    public interface InterfaceC0126a {
        void a();
    }

    private a() {
    }

    public static a Cu() {
        if (bcr == null) {
            bcr = new a();
        }
        return bcr;
    }

    public boolean a(Context context, boolean z, InterfaceC0126a interfaceC0126a) {
        g.a(f3158a, "tryShowInstallDialog canBackRefresh:" + z, null);
        boolean z2 = false;
        if (this.d) {
            return false;
        }
        c cVarBl = bl(context);
        if (cVarBl == null && this.bcs.isEmpty()) {
            return false;
        }
        if (cVarBl != null && this.bcs.isEmpty()) {
            a(context, new com.ss.android.downloadlib.a.c.a(cVarBl.g(), 0L, 0L, cVarBl.z(), cVarBl.i(), null, cVarBl.n()), z, interfaceC0126a);
            return true;
        }
        long jLastModified = cVarBl != null ? new File(cVarBl.n()).lastModified() : 0L;
        CopyOnWriteArrayList<com.ss.android.downloadlib.a.c.a> copyOnWriteArrayList = this.bcs;
        ListIterator<com.ss.android.downloadlib.a.c.a> listIterator = copyOnWriteArrayList.listIterator(copyOnWriteArrayList.size());
        while (listIterator.hasPrevious()) {
            com.ss.android.downloadlib.a.c.a aVarPrevious = listIterator.previous();
            if (aVarPrevious == null || !h.b(context, aVarPrevious.d)) {
                if (h.a(aVarPrevious.g)) {
                    if (new File(aVarPrevious.g).lastModified() >= jLastModified) {
                        a(context, aVarPrevious, z, interfaceC0126a);
                    } else {
                        a(context, new com.ss.android.downloadlib.a.c.a(cVarBl.g(), 0L, 0L, cVarBl.z(), cVarBl.i(), null, cVarBl.n()), z, interfaceC0126a);
                    }
                    z2 = true;
                    break;
                }
            }
        }
        g.a(f3158a, "tryShowInstallDialog isShow:" + z2, null);
        return z2;
    }

    public void a(Context context, com.ss.android.downloadlib.a.c.a aVar, boolean z, InterfaceC0126a interfaceC0126a) {
        this.bcs.clear();
        a(context, aVar, interfaceC0126a, z);
        this.d = true;
        com.ss.android.downloadlib.g.bp(context).c();
        this.bcu.a("sp_ad_install_back_dialog", "key_uninstalled_list", this.bcs);
        g.a(f3158a, "tryShowInstallDialog isShow:true", null);
    }

    public c bl(Context context) {
        long jB = com.ss.android.downloadlib.g.bp(context).b();
        c cVar = null;
        if (k.h().optInt("enable_miniapp_dialog", 0) == 0) {
            return null;
        }
        List<c> listA = f.bq(context).a("application/vnd.android.package-archive");
        if (listA != null && !listA.isEmpty()) {
            long j = 0;
            for (c cVar2 : listA) {
                if (cVar2 == null || !h.b(context, cVar2.z())) {
                    if (h.a(cVar2.n())) {
                        long jLastModified = new File(cVar2.n()).lastModified();
                        if (jLastModified >= jB && cVar2.y() != null) {
                            try {
                                if (new JSONObject(cVar2.y()).has("isMiniApp") && (j == 0 || jLastModified > j)) {
                                    cVar = cVar2;
                                    j = jLastModified;
                                }
                            } catch (JSONException e) {
                                e.printStackTrace();
                            }
                        }
                    }
                }
            }
        }
        return cVar;
    }

    public void a(long j, long j2, long j3, String str, String str2, String str3, String str4) {
        for (int i = 0; i < this.bcs.size(); i++) {
            com.ss.android.downloadlib.a.c.a aVar = this.bcs.get(i);
            if (aVar != null && aVar.f3166b == j2) {
                this.bcs.set(i, new com.ss.android.downloadlib.a.c.a(j, j2, j3, str, str2, str3, str4));
                this.bcu.a("sp_ad_install_back_dialog", "key_uninstalled_list", this.bcs);
                return;
            }
        }
        this.bcs.add(new com.ss.android.downloadlib.a.c.a(j, j2, j3, str, str2, str3, str4));
        this.bcu.a("sp_ad_install_back_dialog", "key_uninstalled_list", this.bcs);
    }

    private void a(final Context context, final com.ss.android.downloadlib.a.c.a aVar, final InterfaceC0126a interfaceC0126a, boolean z) {
        g.a(f3158a, "showBackInstallDialog appName:" + aVar.e + ",pkg:" + aVar.d, null);
        com.ss.android.b.a.b.a aVarU = d.U(aVar.f3166b);
        JSONObject jSONObjectH = aVarU != null ? aVarU.h() : null;
        i iVarCH = k.CH();
        com.ss.android.a.a.c.c.a aVarDf = new com.ss.android.a.a.c.c.a(context).df(z ? "应用安装确认" : "退出确认");
        Object[] objArr = new Object[1];
        objArr[0] = TextUtils.isEmpty(aVar.e) ? "刚刚下载的应用" : aVar.e;
        final JSONObject jSONObject = jSONObjectH;
        if (iVarCH.b(aVarDf.dg(String.format("%1$s下载完成，是否立即安装？", objArr)).dh("立即安装").di(z ? "暂不安装" : String.format("退出%1$s", context.getResources().getString(context.getApplicationContext().getApplicationInfo().labelRes))).bw(false).F(h.a(context, aVar.g)).a(new com.ss.android.a.a.c.c.b() { // from class: com.ss.android.downloadlib.a.a.a.1
            @Override // com.ss.android.a.a.c.c.b
            public void a(DialogInterface dialogInterface) {
                j.a("exit_warn", "click_install", true, aVar.f3166b, aVar.f, aVar.c, jSONObject, 1, false);
                com.ss.android.downloadlib.a.Cs().a(new com.ss.android.downloadlib.a.c.b.a().S(aVar.f3166b).T(aVar.c).dO(aVar.f).Cx(), "exit_warn", "click_install");
                com.ss.android.socialbase.appdownloader.c.a(context, (int) aVar.f3165a);
                dialogInterface.dismiss();
            }

            @Override // com.ss.android.a.a.c.c.b
            public void b(DialogInterface dialogInterface) {
                j.a("exit_warn", "click_exit", true, aVar.f3166b, aVar.f, aVar.c, jSONObject, 1, false);
                InterfaceC0126a interfaceC0126a2 = interfaceC0126a;
                if (interfaceC0126a2 != null) {
                    interfaceC0126a2.a();
                }
                a.this.b("");
                dialogInterface.dismiss();
            }

            @Override // com.ss.android.a.a.c.c.b
            public void c(DialogInterface dialogInterface) {
                a.this.b("");
            }
        }).gs(1).Cm()) != null) {
            j.a("exit_warn", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, true, aVar.f3166b, aVar.f, aVar.c, jSONObjectH, 1, false);
            this.e = aVar.d;
        }
    }

    public boolean a(String str) {
        return TextUtils.equals(this.e, str);
    }

    public void b(String str) {
        if (TextUtils.isEmpty(str)) {
            this.e = "";
        } else if (TextUtils.equals(this.e, str)) {
            this.e = "";
        }
    }

    public void a(com.ss.android.downloadlib.a.c.a aVar) {
        if (aVar == null) {
            return;
        }
        for (int i = 0; i < this.bct.size(); i++) {
            com.ss.android.downloadlib.a.c.a aVar2 = this.bct.get(i);
            if (aVar2 != null && aVar2.f3166b == aVar.f3166b) {
                return;
            }
        }
        this.bct.add(aVar);
        this.bcu.a("sp_name_installed_app", "key_installed_list", this.bct);
    }
}
