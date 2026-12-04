package com.ss.android.socialbase.appdownloader;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Build;
import android.support.v4.app.w;
import android.text.TextUtils;
import android.widget.RemoteViews;
import com.ximalaya.ting.android.firework.model.FireworkData;

/* JADX INFO: loaded from: classes.dex */
public class d extends com.ss.android.socialbase.downloader.notification.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f3217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Resources f3218b;
    private String c;
    private String d;
    private String e;
    private long f;

    public d(Context context, int i, String str, String str2, String str3, String str4) {
        super(i, str);
        this.f = 0L;
        this.d = str2;
        this.c = str3;
        this.e = str4;
        this.f3217a = context.getApplicationContext();
        this.f3218b = this.f3217a.getResources();
    }

    @Override // com.ss.android.socialbase.downloader.notification.a
    public void a(com.ss.android.socialbase.downloader.f.c cVar) {
        super.a(cVar);
        this.d = cVar.k();
        this.c = cVar.h();
        this.e = cVar.y();
    }

    @Override // com.ss.android.socialbase.downloader.notification.a
    protected void a(com.ss.android.socialbase.downloader.d.a aVar, boolean z) {
        if (this.f3217a == null) {
            return;
        }
        try {
            if (!f.a() || e() != 4) {
                d(b(aVar, z));
            } else if (System.currentTimeMillis() - this.f > 500) {
                this.f = System.currentTimeMillis();
                d(b(aVar, z));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private Notification b(com.ss.android.socialbase.downloader.d.a aVar, boolean z) {
        w.c cVar;
        int iA;
        int i;
        String string;
        RemoteViews remoteViews;
        int iB;
        int iB2;
        int iB3;
        String strK = c.Da().k();
        if (Build.VERSION.SDK_INT < 26) {
            cVar = new w.c(this.f3217a);
        } else {
            if (TextUtils.isEmpty(strK)) {
                strK = b.c(this.f3217a);
            }
            try {
                if (c.Da().Db() != null) {
                    cVar = c.Da().Db().R(this.f3217a, strK);
                } else {
                    cVar = new w.c(this.f3217a, strK);
                }
            } catch (NoSuchMethodError unused) {
                cVar = new w.c(this.f3217a);
            }
        }
        cVar.k(f());
        int iE = e();
        int iA2 = b.a(iE);
        if (iA2 == 0) {
            return null;
        }
        int iA3 = a();
        if (iA2 == 1 || iA2 == 4) {
            iA = i.a(this.f3217a, "stat_sys_download", "android");
        } else if (iA2 == 2) {
            iA = i.a(this.f3217a, "stat_sys_warning", "android");
        } else {
            iA = iA2 == 3 ? i.a(this.f3217a, "stat_sys_download_done", "android") : 0;
        }
        if (iA != 0) {
            cVar.bl(iA);
        }
        if (iA2 == 1 || iA2 == 4 || iA2 == 2) {
            Intent intent = new Intent(this.f3217a, (Class<?>) DownloadHandlerService.class);
            intent.setAction("android.ss.intent.action.DOWNLOAD_DELETE");
            intent.putExtra("extra_click_download_ids", iA3);
            intent.putExtra("extra_click_download_type", iA2);
            cVar.a(PendingIntent.getService(this.f3217a, iA3, intent, 134217728));
            cVar.P(iA2 == 1 || iA2 == 4);
            cVar.Q(false);
        } else if (iA2 == 3) {
            cVar.P(false);
            cVar.Q(true);
            String str = (iE == -1 || iE == -4) ? "android.ss.intent.action.DOWNLOAD_DELETE" : "android.ss.intent.action.DOWNLOAD_OPEN";
            Intent intent2 = new Intent(this.f3217a, (Class<?>) DownloadHandlerService.class);
            intent2.setAction(str);
            intent2.putExtra("extra_click_download_ids", iA3);
            intent2.putExtra("extra_click_download_type", iA2);
            cVar.a(PendingIntent.getService(this.f3217a, iA3, intent2, 134217728));
            Intent intent3 = new Intent(this.f3217a, (Class<?>) DownloadHandlerService.class);
            intent3.setAction("android.ss.intent.action.DOWNLOAD_HIDE");
            intent3.putExtra("extra_click_download_ids", iA3);
            intent3.putExtra("extra_click_download_type", iA2);
            cVar.b(PendingIntent.getService(this.f3217a, iA3, intent3, 134217728));
        }
        long jB = b();
        long jC = c();
        if ((iA2 == 1 || iA2 == 4) && jC > 0) {
            i = (int) ((jB * 100) / jC);
            int iB4 = i.b(this.f3217a, "appdownloader_download_percent");
            string = iB4 != 0 ? this.f3218b.getString(iB4, Integer.valueOf(i)) : null;
        } else {
            i = 0;
            string = null;
        }
        String strD = d();
        if (TextUtils.isEmpty(strD) && (iB3 = i.b(this.f3217a, "appdownloader_download_unknown_title")) != 0) {
            strD = this.f3218b.getString(iB3);
        }
        if (Build.VERSION.SDK_INT <= 8) {
            cVar.e(strD);
            cVar.f(string);
            if (iA2 == 1 || iA2 == 4) {
                remoteViews = null;
                cVar.g(null);
                cVar.b(100, i, false);
            } else {
                if (iA2 == 2) {
                    int iB5 = i.b(this.f3217a, "appdownloader_notification_paused_in_background");
                    if (iB5 != 0) {
                        cVar.f(this.f3218b.getString(iB5));
                    }
                } else if (iA2 == 3) {
                    if (e() == -1 || e() == -4) {
                        if (aVar != null && aVar.a() == 1006) {
                            int iB6 = i.b(this.f3217a, "appdownloader_notification_download_space_failed");
                            if (iB6 != 0) {
                                cVar.f(this.f3218b.getString(iB6));
                            }
                            remoteViews = null;
                        } else {
                            int iB7 = i.b(this.f3217a, "appdownloader_notification_download_failed");
                            if (iB7 != 0) {
                                cVar.f(this.f3218b.getString(iB7));
                            }
                            remoteViews = null;
                        }
                    } else if (e() == -3) {
                        com.ss.android.socialbase.downloader.f.c cVarGV = com.ss.android.socialbase.downloader.downloader.f.bq(com.ss.android.socialbase.downloader.downloader.b.DQ()).gV(iA3);
                        if (cVarGV != null && !TextUtils.isEmpty(cVarGV.EH()) && cVarGV.EH().equals("application/vnd.android.package-archive")) {
                            if (b.a(this.f3217a, this.d, this.c)) {
                                int iB8 = i.b(this.f3217a, "appdownloader_notification_download_complete_open");
                                if (iB8 != 0) {
                                    cVar.f(this.f3218b.getString(iB8));
                                }
                            } else {
                                int iB9 = i.b(this.f3217a, "appdownloader_notification_download_complete_with_install");
                                if (iB9 != 0) {
                                    cVar.f(this.f3218b.getString(iB9));
                                }
                            }
                        } else {
                            int iB10 = i.b(this.f3217a, "appdownloader_notification_download_complete_without_install");
                            if (com.ss.android.socialbase.downloader.downloader.c.DR().gP(iA3) != null) {
                                iB10 = i.b(this.f3217a, "appdownloader_notification_download_complete_open");
                            }
                            if (iB10 != 0) {
                                cVar.f(this.f3218b.getString(iB10));
                            }
                        }
                        remoteViews = null;
                    } else {
                        remoteViews = null;
                    }
                }
                remoteViews = null;
            }
        } else {
            int iA4 = i.a(this.f3217a, "appdownloader_notification_layout");
            if (iA4 == 0) {
                return null;
            }
            remoteViews = new RemoteViews(this.f3217a.getPackageName(), iA4);
            if (Build.VERSION.SDK_INT > 20) {
                try {
                    if (b.b(this.f3217a)) {
                        int iD = i.d(this.f3217a, "appdownloader_root");
                        int iE2 = i.e(this.f3217a, "appdownloader_notification_material_background_color");
                        if (iD != 0 && iE2 != 0) {
                            remoteViews.setInt(iD, "setBackgroundColor", this.f3217a.getResources().getColor(iE2));
                        }
                    }
                } catch (Throwable unused2) {
                }
            }
            Intent intent4 = new Intent(this.f3217a, (Class<?>) DownloadHandlerService.class);
            intent4.setAction("android.ss.intent.action.DOWNLOAD_CLICK");
            intent4.putExtra("notification_name", d());
            intent4.putExtra("extra_click_download_ids", iA3);
            intent4.putExtra("extra_click_download_type", iA2);
            int iD2 = i.d(this.f3217a, "appdownloader_action");
            if (iD2 != 0) {
                remoteViews.setOnClickPendingIntent(iD2, PendingIntent.getService(this.f3217a, iA3, intent4, 134217728));
            }
            int iD3 = i.d(this.f3217a, "appdownloader_desc");
            if (iD3 != 0) {
                remoteViews.setTextViewText(iD3, strD);
            }
            int iD4 = i.d(this.f3217a, "appdownloader_download_progress");
            if (iD4 != 0) {
                remoteViews.setProgressBar(iD4, 100, i, z);
            }
            int iD5 = i.d(this.f3217a, "appdownloader_icon");
            if (iD5 != 0) {
                remoteViews.setImageViewResource(iD5, iA);
            }
            String str2 = "";
            String string2 = "";
            String string3 = "";
            if (iA2 == 1 || iA2 == 4) {
                str2 = b.a(b()) + "/" + b.a(c());
                if (iA2 == 1) {
                    iB = i.b(this.f3217a, "appdownloader_notification_downloading");
                } else {
                    iB = i.b(this.f3217a, "appdownloader_notification_prepare");
                }
                string2 = iB != 0 ? this.f3217a.getResources().getString(iB) : "";
                int iB11 = i.b(this.f3217a, "appdownloader_notification_download_pause");
                string3 = iB11 != 0 ? this.f3217a.getResources().getString(iB11) : "";
                int iD6 = i.d(this.f3217a, "appdownloader_download_progress");
                if (iD6 != 0) {
                    remoteViews.setViewVisibility(iD6, 0);
                }
                int iD7 = i.d(this.f3217a, "appdownloader_download_success");
                if (iD7 != 0) {
                    remoteViews.setViewVisibility(iD7, 8);
                }
                int iD8 = i.d(this.f3217a, "appdownloader_download_text");
                if (iD8 != 0) {
                    remoteViews.setViewVisibility(iD8, 0);
                }
                int iD9 = i.d(this.f3217a, "appdownloader_action");
                if (iD9 != 0) {
                    if (Build.VERSION.SDK_INT < 11 || b.a(this.e)) {
                        remoteViews.setViewVisibility(iD9, 8);
                    } else {
                        remoteViews.setViewVisibility(iD9, 0);
                    }
                }
            } else if (iA2 == 2) {
                str2 = b.a(b()) + "/" + b.a(c());
                int iB12 = i.b(this.f3217a, "appdownloader_notification_download_pause");
                string2 = iB12 != 0 ? this.f3217a.getResources().getString(iB12) : "";
                int iB13 = i.b(this.f3217a, "appdownloader_notification_download_resume");
                string3 = iB13 != 0 ? this.f3217a.getResources().getString(iB13) : "";
                int iD10 = i.d(this.f3217a, "appdownloader_download_progress");
                if (iD10 != 0) {
                    remoteViews.setViewVisibility(iD10, 8);
                }
                int iD11 = i.d(this.f3217a, "appdownloader_download_success");
                if (iD11 != 0) {
                    remoteViews.setViewVisibility(iD11, 8);
                }
                int iD12 = i.d(this.f3217a, "appdownloader_download_text");
                if (iD12 != 0) {
                    remoteViews.setViewVisibility(iD12, 0);
                }
                int iD13 = i.d(this.f3217a, "appdownloader_action");
                if (iD13 != 0) {
                    if (Build.VERSION.SDK_INT < 11 || b.a(this.e)) {
                        remoteViews.setViewVisibility(iD13, 8);
                    } else {
                        remoteViews.setViewVisibility(iD13, 0);
                    }
                }
            } else if (iA2 == 3) {
                if (e() == -1 || e() == -4) {
                    int iD14 = i.d(this.f3217a, "appdownloader_download_success_size");
                    if (iD14 != 0) {
                        remoteViews.setViewVisibility(iD14, 8);
                    }
                    if (aVar != null && aVar.a() == 1006) {
                        int iB14 = i.b(this.f3217a, "appdownloader_notification_download_space_failed");
                        if (iB14 != 0) {
                            string2 = this.f3217a.getResources().getString(iB14);
                        }
                    } else {
                        int iB15 = i.b(this.f3217a, "appdownloader_notification_download_failed");
                        if (iB15 != 0) {
                            string2 = this.f3217a.getResources().getString(iB15);
                        }
                    }
                    int iB16 = i.b(this.f3217a, "appdownloader_notification_download_restart");
                    string3 = iB16 != 0 ? this.f3217a.getResources().getString(iB16) : "";
                    str2 = "";
                } else if (e() == -3) {
                    String strA = b.a(c());
                    com.ss.android.socialbase.downloader.f.c cVarGV2 = com.ss.android.socialbase.downloader.downloader.f.bq(com.ss.android.socialbase.downloader.downloader.b.DQ()).gV(iA3);
                    if (cVarGV2 != null && !TextUtils.isEmpty(cVarGV2.EH()) && cVarGV2.EH().equals("application/vnd.android.package-archive")) {
                        if (b.a(this.f3217a, this.d, this.c)) {
                            iB2 = i.b(this.f3217a, "appdownloader_notification_download_complete_open");
                        } else {
                            iB2 = i.b(this.f3217a, "appdownloader_notification_download_complete_with_install");
                            if (iB2 != 0) {
                                cVar.f(this.f3218b.getString(iB2));
                            }
                        }
                    } else {
                        iB2 = i.b(this.f3217a, "appdownloader_notification_download_complete_without_install");
                        if (com.ss.android.socialbase.downloader.downloader.c.DR().gP(iA3) != null) {
                            iB2 = i.b(this.f3217a, "appdownloader_notification_download_complete_open");
                        }
                    }
                    string2 = iB2 != 0 ? this.f3217a.getResources().getString(iB2) : "";
                    int iB17 = i.b(this.f3217a, "appdownloader_notification_download_install");
                    if (iB17 != 0) {
                        string3 = this.f3217a.getResources().getString(iB17);
                        str2 = strA;
                    } else {
                        str2 = strA;
                    }
                }
                int iD15 = i.d(this.f3217a, "appdownloader_download_progress");
                if (iD15 != 0) {
                    remoteViews.setViewVisibility(iD15, 8);
                }
                int iD16 = i.d(this.f3217a, "appdownloader_download_success");
                if (iD16 != 0) {
                    remoteViews.setViewVisibility(iD16, 0);
                }
                int iD17 = i.d(this.f3217a, "appdownloader_download_text");
                if (iD17 != 0) {
                    remoteViews.setViewVisibility(iD17, 8);
                }
                int iD18 = i.d(this.f3217a, "appdownloader_action");
                if (iD18 != 0) {
                    remoteViews.setViewVisibility(iD18, 8);
                }
            }
            int iD19 = i.d(this.f3217a, "appdownloader_download_size");
            if (iD19 != 0) {
                remoteViews.setTextViewText(iD19, str2);
            }
            int iD20 = i.d(this.f3217a, "appdownloader_download_status");
            if (iD20 != 0) {
                remoteViews.setTextViewText(iD20, string2);
            }
            int iD21 = i.d(this.f3217a, "appdownloader_download_success_size");
            if (iD21 != 0) {
                remoteViews.setTextViewText(iD21, str2);
            }
            int iD22 = i.d(this.f3217a, "appdownloader_download_success_status");
            if (iD22 != 0) {
                remoteViews.setTextViewText(iD22, string2);
            }
            int iD23 = i.d(this.f3217a, "appdownloader_action");
            if (iD23 != 0) {
                remoteViews.setTextViewText(iD23, string3);
            }
        }
        Notification notificationBuild = cVar.build();
        notificationBuild.flags |= 2;
        if (Build.VERSION.SDK_INT > 8 && remoteViews != null) {
            notificationBuild.contentView = remoteViews;
        }
        return notificationBuild;
    }

    private CharSequence a(Resources resources, long j) {
        if (j >= 3600000) {
            int i = (int) ((j + FireworkData.GLOBAL_INTERVAL) / 3600000);
            int iB = i.b(this.f3217a, "appdownloader_duration_hours");
            return iB != 0 ? resources.getString(iB, Integer.valueOf(i)) : "";
        }
        if (j >= 60000) {
            int i2 = (int) ((j + com.umeng.commonsdk.proguard.c.d) / 60000);
            int iB2 = i.b(this.f3217a, "appdownloader_duration_minutes");
            return iB2 != 0 ? resources.getString(iB2, Integer.valueOf(i2)) : "";
        }
        int i3 = (int) ((j + 500) / 1000);
        int iB3 = i.b(this.f3217a, "appdownloader_duration_seconds");
        return iB3 != 0 ? resources.getString(iB3, Integer.valueOf(i3)) : "";
    }
}
