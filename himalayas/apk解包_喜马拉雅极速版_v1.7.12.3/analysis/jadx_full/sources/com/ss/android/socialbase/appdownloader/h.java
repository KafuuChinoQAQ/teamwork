package com.ss.android.socialbase.appdownloader;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.FragmentManager;
import android.content.DialogInterface;
import android.support.v4.app.z;
import android.view.KeyEvent;
import com.ss.android.socialbase.appdownloader.b.k;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f3226a = "h";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static List<k> f3227b = new ArrayList();
    private static com.ss.android.socialbase.appdownloader.view.a ben;
    private static AlertDialog beo;

    public static boolean a() {
        try {
            return z.K(com.ss.android.socialbase.downloader.downloader.b.DQ()).areNotificationsEnabled();
        } catch (Throwable th) {
            th.printStackTrace();
            return true;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static synchronized void a(boolean z) {
        try {
            if (beo != null) {
                beo.cancel();
                beo = null;
            }
            for (k kVar : f3227b) {
                if (kVar != null) {
                    if (z) {
                        kVar.a();
                    } else {
                        kVar.b();
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static synchronized void a(final Activity activity, final k kVar) {
        if (kVar == null) {
            return;
        }
        if (activity != null) {
            try {
                if (!activity.isFinishing()) {
                    int iB = a.C0131a.appdownloader_notification_request_title;
                    if (c.Da().f()) {
                        iB = i.b(com.ss.android.socialbase.downloader.downloader.b.DQ(), "appdownloader_notification_request_title");
                    }
                    int iB2 = a.C0131a.appdownloader_notification_request_message;
                    if (c.Da().f()) {
                        iB2 = i.b(com.ss.android.socialbase.downloader.downloader.b.DQ(), "appdownloader_notification_request_message");
                    }
                    int iB3 = a.C0131a.appdownloader_notification_request_btn_yes;
                    if (c.Da().f()) {
                        iB3 = i.b(com.ss.android.socialbase.downloader.downloader.b.DQ(), "appdownloader_notification_request_btn_yes");
                    }
                    int iB4 = a.C0131a.appdownloader_notification_request_btn_no;
                    if (c.Da().f()) {
                        iB4 = i.b(com.ss.android.socialbase.downloader.downloader.b.DQ(), "appdownloader_notification_request_btn_no");
                    }
                    f3227b.add(kVar);
                    if (beo == null || !beo.isShowing()) {
                        beo = new AlertDialog.Builder(activity).setTitle(iB).setMessage(iB2).setPositiveButton(iB3, new DialogInterface.OnClickListener() { // from class: com.ss.android.socialbase.appdownloader.h.3
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialogInterface, int i) {
                                h.b(activity, kVar);
                                dialogInterface.cancel();
                                AlertDialog unused = h.beo = null;
                            }
                        }).setNegativeButton(iB4, new DialogInterface.OnClickListener() { // from class: com.ss.android.socialbase.appdownloader.h.2
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialogInterface, int i) {
                                h.a(false);
                            }
                        }).setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.ss.android.socialbase.appdownloader.h.1
                            @Override // android.content.DialogInterface.OnKeyListener
                            public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                                if (i != 4) {
                                    return false;
                                }
                                if (keyEvent.getAction() == 1) {
                                    h.a(false);
                                }
                                return true;
                            }
                        }).setCancelable(false).show();
                    }
                    return;
                }
            } catch (Throwable th) {
                th.printStackTrace();
                a(false);
            }
        }
        kVar.b();
    }

    public static void b(Activity activity, k kVar) {
        if (activity != null) {
            try {
                if (!activity.isFinishing()) {
                    FragmentManager fragmentManager = activity.getFragmentManager();
                    ben = (com.ss.android.socialbase.appdownloader.view.a) fragmentManager.findFragmentByTag(f3226a);
                    if (ben == null) {
                        ben = new com.ss.android.socialbase.appdownloader.view.a();
                        fragmentManager.beginTransaction().add(ben, f3226a).commitAllowingStateLoss();
                        try {
                            fragmentManager.executePendingTransactions();
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    }
                    ben.a();
                    return;
                }
            } catch (Throwable th2) {
                try {
                    th2.printStackTrace();
                    kVar.a();
                    return;
                } catch (Throwable th3) {
                    th3.printStackTrace();
                    return;
                }
            }
        }
        kVar.a();
    }
}
