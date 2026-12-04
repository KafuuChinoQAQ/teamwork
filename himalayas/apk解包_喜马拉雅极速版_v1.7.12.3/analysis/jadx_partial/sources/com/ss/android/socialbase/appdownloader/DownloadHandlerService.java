package com.ss.android.socialbase.appdownloader;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.os.IBinder;
import android.text.TextUtils;
import android.widget.Toast;
import com.ss.android.socialbase.appdownloader.view.DownloadTaskDeleteActivity;
import com.ss.android.socialbase.downloader.c.ag;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class DownloadHandlerService extends Service {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f3206a = "DownloadHandlerService";

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        com.ss.android.socialbase.downloader.downloader.b.a(this);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        super.onStartCommand(intent, i, i2);
        if (com.ss.android.socialbase.downloader.e.a.a()) {
            com.ss.android.socialbase.downloader.e.a.b(f3206a, "onStartCommand");
        }
        a(intent);
        stopSelf();
        return 2;
    }

    private boolean a(Intent intent) {
        com.ss.android.socialbase.downloader.f.c cVarGV;
        int iQ;
        if (intent == null) {
            return false;
        }
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            return false;
        }
        com.ss.android.socialbase.appdownloader.b.d dVarCY = c.Da().CY();
        int intExtra = intent.getIntExtra("extra_click_download_ids", 0);
        int intExtra2 = intent.getIntExtra("extra_click_download_type", 0);
        ag agVarGW = com.ss.android.socialbase.downloader.downloader.f.bq(this).gW(intExtra);
        if (action.equals("android.ss.intent.action.DOWNLOAD_OPEN") || action.equals("android.ss.intent.action.DOWNLOAD_DELETE") || action.equals("android.ss.intent.action.DOWNLOAD_HIDE")) {
            a(this, intent);
            if (action.equals("android.ss.intent.action.DOWNLOAD_DELETE") && (cVarGV = com.ss.android.socialbase.downloader.downloader.f.bq(this).gV(intExtra)) != null) {
                cVarGV.I();
                if (dVarCY != null) {
                    dVarCY.a(intExtra, 7, "", cVarGV.q(), cVarGV.ET());
                }
                if (agVarGW != null) {
                    agVarGW.a(7, cVarGV, "", "");
                }
            }
        } else if (action.equals("android.ss.intent.action.DOWNLOAD_CLICK")) {
            com.ss.android.socialbase.downloader.f.c cVarGV2 = com.ss.android.socialbase.downloader.downloader.f.bq(this).gV(intExtra);
            if (cVarGV2 == null || (iQ = cVarGV2.q()) == 0) {
                return false;
            }
            if (intExtra2 == 1 || intExtra2 == 4) {
                if (com.ss.android.socialbase.downloader.a.f.b(iQ)) {
                    com.ss.android.socialbase.downloader.downloader.f.bq(this).a(intExtra);
                    if (dVarCY != null) {
                        dVarCY.a(intExtra, 5, "", cVarGV2.q(), cVarGV2.ET());
                    }
                    if (agVarGW != null) {
                        agVarGW.a(5, cVarGV2, "", "");
                    }
                } else if (iQ == -3) {
                    b.d(this, intExtra, true);
                    a(dVarCY, cVarGV2);
                }
            } else if (intExtra2 == 2) {
                if (iQ == -3) {
                    b.d(this, intExtra, true);
                    a(dVarCY, cVarGV2);
                } else {
                    com.ss.android.socialbase.downloader.downloader.f.bq(this).c(intExtra);
                    if (dVarCY != null) {
                        dVarCY.a(intExtra, 6, "", cVarGV2.q(), cVarGV2.ET());
                    }
                    if (agVarGW != null) {
                        agVarGW.a(6, cVarGV2, "", "");
                    }
                }
            } else if (intExtra2 != 3) {
                a(cVarGV2, dVarCY, agVarGW);
            } else if (iQ == -1 || iQ == -4) {
                com.ss.android.socialbase.downloader.downloader.f.bq(this).e(intExtra);
            } else if (iQ == -3) {
                b.d(this, intExtra, true);
                a(dVarCY, cVarGV2);
            }
            if (cVarGV2.EX()) {
                com.ss.android.socialbase.downloader.notification.b.FL().a(intExtra);
                com.ss.android.socialbase.downloader.notification.b.FL().f(intExtra);
            }
        } else if (action.equals("android.intent.action.BOOT_COMPLETED") || action.equals("android.intent.action.MEDIA_MOUNTED")) {
            com.ss.android.socialbase.downloader.downloader.b.DE().execute(new Runnable() { // from class: com.ss.android.socialbase.appdownloader.DownloadHandlerService.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add("application/vnd.android.package-archive");
                        arrayList.add("mime_type_plugin");
                        com.ss.android.socialbase.downloader.downloader.f.bq(com.ss.android.socialbase.downloader.downloader.b.DQ()).a(arrayList);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
            return true;
        }
        return false;
    }

    private void a(final com.ss.android.socialbase.appdownloader.b.d dVar, final com.ss.android.socialbase.downloader.f.c cVar) {
        if (cVar == null) {
            return;
        }
        final ag agVarGW = com.ss.android.socialbase.downloader.downloader.f.bq(this).gW(cVar.g());
        if (dVar == null && agVarGW == null) {
            return;
        }
        com.ss.android.socialbase.downloader.downloader.b.DE().execute(new Runnable() { // from class: com.ss.android.socialbase.appdownloader.DownloadHandlerService.2
            @Override // java.lang.Runnable
            public void run() {
                PackageInfo packageArchiveInfo;
                try {
                    File file = new File(cVar.k(), cVar.h());
                    if (file.exists()) {
                        try {
                            Context contextDQ = com.ss.android.socialbase.downloader.downloader.b.DQ();
                            String str = (contextDQ == null || (packageArchiveInfo = contextDQ.getPackageManager().getPackageArchiveInfo(file.getAbsolutePath(), b.a())) == null) ? "" : packageArchiveInfo.packageName;
                            if (dVar != null) {
                                dVar.a(cVar.g(), 3, str, -3, cVar.ET());
                            }
                            if (agVarGW != null) {
                                agVarGW.a(3, cVar, str, "");
                                return;
                            }
                            return;
                        } catch (Exception e) {
                            e.printStackTrace();
                            return;
                        }
                        e.printStackTrace();
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        });
    }

    private void a(Context context, Intent intent) {
        com.ss.android.socialbase.downloader.f.c cVarGV;
        String action = intent.getAction();
        try {
            boolean zC = false;
            int intExtra = intent.getIntExtra("extra_click_download_ids", 0);
            if ("android.ss.intent.action.DOWNLOAD_DELETE".equals(action)) {
                com.ss.android.socialbase.downloader.c.c cVarGP = com.ss.android.socialbase.downloader.downloader.c.DR().gP(intExtra);
                if (cVarGP != null) {
                    try {
                        com.ss.android.socialbase.downloader.f.c cVarGV2 = com.ss.android.socialbase.downloader.downloader.f.bq(context).gV(intExtra);
                        if (cVarGV2 != null) {
                            zC = cVarGP.c(cVarGV2);
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
                if (zC) {
                    return;
                }
                Intent intent2 = new Intent(context, (Class<?>) DownloadTaskDeleteActivity.class);
                intent2.putExtra("extra_click_download_ids", intExtra);
                intent2.addFlags(268435456);
                context.startActivity(intent2);
                com.ss.android.socialbase.downloader.notification.b.FL().a(intExtra);
                return;
            }
            if ("android.ss.intent.action.DOWNLOAD_OPEN".equals(action)) {
                a(context, intExtra);
                com.ss.android.socialbase.appdownloader.b.d dVarCY = c.Da().CY();
                ag agVarGW = com.ss.android.socialbase.downloader.downloader.f.bq(this).gW(intExtra);
                if ((dVarCY != null || agVarGW != null) && (cVarGV = com.ss.android.socialbase.downloader.downloader.f.bq(this).gV(intExtra)) != null) {
                    a(dVarCY, cVarGV);
                }
                com.ss.android.socialbase.downloader.notification.b.FL().a(intExtra);
                return;
            }
            if ("android.ss.intent.action.DOWNLOAD_HIDE".equals(action)) {
                com.ss.android.socialbase.downloader.notification.b.FL().a(intExtra);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void a(Context context, int i) {
        boolean zD;
        com.ss.android.socialbase.downloader.c.c cVarGP = com.ss.android.socialbase.downloader.downloader.c.DR().gP(i);
        if (cVarGP != null) {
            try {
                com.ss.android.socialbase.downloader.f.c cVarGV = com.ss.android.socialbase.downloader.downloader.f.bq(context).gV(i);
                zD = cVarGV != null ? cVarGP.d(cVarGV) : false;
            } catch (Throwable th) {
                th.printStackTrace();
                zD = false;
            }
        } else {
            zD = false;
        }
        if (!zD && b.d(context, i, true) == 0) {
            Toast.makeText(context, "Open Fail!", 0).show();
        }
    }

    private void a(com.ss.android.socialbase.downloader.f.c cVar, com.ss.android.socialbase.appdownloader.b.d dVar, ag agVar) {
        int iG = cVar.g();
        switch (cVar.q()) {
            case -4:
            case -1:
                com.ss.android.socialbase.downloader.downloader.f.bq(this).e(iG);
                break;
            case -3:
                b.d(this, iG, true);
                a(dVar, cVar);
                break;
            case -2:
                com.ss.android.socialbase.downloader.downloader.f.bq(this).c(iG);
                if (dVar != null) {
                    dVar.a(iG, 6, "", cVar.q(), cVar.ET());
                }
                if (agVar != null) {
                    agVar.a(6, cVar, "", "");
                }
                break;
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                com.ss.android.socialbase.downloader.downloader.f.bq(this).a(iG);
                if (dVar != null) {
                    dVar.a(iG, 5, "", cVar.q(), cVar.ET());
                }
                if (agVar != null) {
                    agVar.a(5, cVar, "", "");
                }
                break;
        }
    }
}
