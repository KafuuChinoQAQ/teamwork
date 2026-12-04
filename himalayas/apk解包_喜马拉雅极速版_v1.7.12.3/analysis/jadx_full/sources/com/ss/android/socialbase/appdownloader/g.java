package com.ss.android.socialbase.appdownloader;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.ss.android.socialbase.appdownloader.view.DownloadSizeLimitActivity;
import com.ss.android.socialbase.downloader.c.ag;
import com.ss.android.socialbase.downloader.c.p;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class g extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f3223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f3224b;
    private com.ss.android.socialbase.downloader.notification.a bel;
    private String c;
    private String d;
    private String e;
    private String f;

    public g(Context context, int i, String str, String str2, String str3, String str4) {
        if (context != null) {
            this.f3223a = context.getApplicationContext();
        } else {
            this.f3223a = com.ss.android.socialbase.downloader.downloader.b.DQ();
        }
        this.f3224b = i;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = str4;
    }

    public g(com.ss.android.socialbase.downloader.notification.a aVar) {
        this.f3223a = com.ss.android.socialbase.downloader.downloader.b.DQ();
        this.bel = aVar;
    }

    @Override // com.ss.android.socialbase.downloader.c.p
    public com.ss.android.socialbase.downloader.notification.a Dp() {
        Context context;
        if (this.bel == null && (context = this.f3223a) != null) {
            return new d(context, this.f3224b, this.c, this.d, this.e, this.f);
        }
        return this.bel;
    }

    @Override // com.ss.android.socialbase.downloader.c.p, com.ss.android.socialbase.downloader.c.l, com.ss.android.socialbase.downloader.c.ac
    public void a(com.ss.android.socialbase.downloader.f.c cVar) {
        if (cVar == null || b.c(cVar.y())) {
            return;
        }
        super.a(cVar);
    }

    @Override // com.ss.android.socialbase.downloader.c.p, com.ss.android.socialbase.downloader.c.l, com.ss.android.socialbase.downloader.c.ac
    public void b(com.ss.android.socialbase.downloader.f.c cVar) {
        if (cVar == null || b.c(cVar.y())) {
            return;
        }
        super.b(cVar);
    }

    @Override // com.ss.android.socialbase.downloader.c.p, com.ss.android.socialbase.downloader.c.l, com.ss.android.socialbase.downloader.c.ac
    public void i(com.ss.android.socialbase.downloader.f.c cVar) {
        if (cVar == null || b.c(cVar.y())) {
            return;
        }
        super.i(cVar);
    }

    @Override // com.ss.android.socialbase.downloader.c.p, com.ss.android.socialbase.downloader.c.l, com.ss.android.socialbase.downloader.c.ac
    public void h(com.ss.android.socialbase.downloader.f.c cVar) {
        if (cVar == null || b.c(cVar.y())) {
            return;
        }
        super.h(cVar);
    }

    @Override // com.ss.android.socialbase.downloader.c.p, com.ss.android.socialbase.downloader.c.l, com.ss.android.socialbase.downloader.c.ac
    public void j(final com.ss.android.socialbase.downloader.f.c cVar) {
        if (cVar == null || this.f3223a == null) {
            return;
        }
        if (cVar.EG() && !b.c(cVar.y())) {
            super.j(cVar);
        }
        if ((!cVar.u() || cVar.v()) && !b.b(cVar.y()) && !TextUtils.isEmpty(cVar.EH()) && cVar.EH().equals("application/vnd.android.package-archive")) {
            final int iD = b.d(this.f3223a, cVar.g(), false);
            com.ss.android.socialbase.downloader.downloader.b.DE().execute(new Runnable() { // from class: com.ss.android.socialbase.appdownloader.g.1
                @Override // java.lang.Runnable
                public void run() {
                    com.ss.android.socialbase.appdownloader.b.d dVarCY = c.Da().CY();
                    ag agVarGW = com.ss.android.socialbase.downloader.downloader.f.bq(g.this.f3223a).gW(cVar.g());
                    if (dVarCY == null && agVarGW == null) {
                        return;
                    }
                    File file = new File(cVar.k(), cVar.h());
                    if (file.exists()) {
                        try {
                            PackageInfo packageArchiveInfo = g.this.f3223a.getPackageManager().getPackageArchiveInfo(file.getAbsolutePath(), b.a());
                            if (packageArchiveInfo != null) {
                                String strZ = (iD == 1 || TextUtils.isEmpty(cVar.z())) ? packageArchiveInfo.packageName : cVar.z();
                                if (dVarCY != null) {
                                    dVarCY.a(cVar.g(), 1, strZ, -3, cVar.ET());
                                }
                                if (agVarGW != null) {
                                    agVarGW.a(1, cVar, strZ, "");
                                }
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }
            });
        }
    }

    @Override // com.ss.android.socialbase.downloader.c.p, com.ss.android.socialbase.downloader.c.l, com.ss.android.socialbase.downloader.c.ac
    public void a(com.ss.android.socialbase.downloader.f.c cVar, com.ss.android.socialbase.downloader.d.a aVar) {
        if (cVar == null || this.f3223a == null || !cVar.EG() || b.c(cVar.y())) {
            return;
        }
        super.a(cVar, aVar);
        if (aVar != null) {
            if (aVar.a() == 1013 || aVar.a() == 1024) {
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.putExtra("extra_click_download_ids", cVar.g());
                intent.setClassName(this.f3223a.getPackageName(), DownloadSizeLimitActivity.class.getName());
                intent.setFlags(268435456);
                this.f3223a.startActivity(intent);
            }
        }
    }
}
