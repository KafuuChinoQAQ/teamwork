package com.ss.android.socialbase.appdownloader;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.ss.android.socialbase.downloader.c.ag;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DownloadReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f3207a = "DownloadReceiver";

    @Override // android.content.BroadcastReceiver
    public void onReceive(final Context context, final Intent intent) {
        if (context == null || intent == null) {
            return;
        }
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            return;
        }
        com.ss.android.socialbase.appdownloader.b.c cVarCX = c.Da().CX();
        if (action.equals("android.intent.action.BOOT_COMPLETED") && (cVarCX == null || cVarCX.a())) {
            if (com.ss.android.socialbase.downloader.e.a.a()) {
                com.ss.android.socialbase.downloader.e.a.a(f3207a, "Received broadcast intent for android.intent.action.BOOT_COMPLETED");
            }
            a(context, action);
        } else if (action.equals("android.intent.action.MEDIA_MOUNTED")) {
            if (com.ss.android.socialbase.downloader.e.a.a()) {
                com.ss.android.socialbase.downloader.e.a.a(f3207a, "Received broadcast intent for android.intent.action.MEDIA_MOUNTED");
            }
            a(context, action);
        } else if (action.equals("android.intent.action.PACKAGE_ADDED") || action.equals("android.intent.action.PACKAGE_REPLACED")) {
            com.ss.android.socialbase.downloader.downloader.b.DE().execute(new Runnable() { // from class: com.ss.android.socialbase.appdownloader.DownloadReceiver.1
                @Override // java.lang.Runnable
                public void run() {
                    Uri data = intent.getData();
                    if (data == null) {
                        return;
                    }
                    String schemeSpecificPart = data.getSchemeSpecificPart();
                    com.ss.android.socialbase.appdownloader.b.d dVarCY = c.Da().CY();
                    if (dVarCY != null) {
                        dVarCY.a(context, schemeSpecificPart);
                    }
                    List<com.ss.android.socialbase.downloader.f.c> listA = com.ss.android.socialbase.downloader.downloader.f.bq(context).a("application/vnd.android.package-archive");
                    if (listA != null) {
                        for (com.ss.android.socialbase.downloader.f.c cVar : listA) {
                            if (cVar != null && b.c(cVar, schemeSpecificPart)) {
                                ag agVarGW = com.ss.android.socialbase.downloader.downloader.f.bq(context).gW(cVar.g());
                                if (agVarGW == null || !com.ss.android.socialbase.downloader.j.d.d(agVarGW.a())) {
                                    return;
                                }
                                agVarGW.a(9, cVar, schemeSpecificPart, "");
                                return;
                            }
                        }
                    }
                }
            });
        }
    }

    private void a(Context context, String str) {
        try {
            Intent intent = new Intent(context, (Class<?>) DownloadHandlerService.class);
            intent.setAction(str);
            context.startService(intent);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
