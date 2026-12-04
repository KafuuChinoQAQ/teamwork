package com.xiaomi.push;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import com.tencent.smtt.sdk.TbsMediaPlayer;

/* JADX INFO: loaded from: classes.dex */
public class ds {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile ds f4596a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f266a;

    private ds(Context context) {
        this.f266a = context;
    }

    private int a(int i) {
        return Math.max(60, i);
    }

    public static ds a(Context context) {
        if (f4596a == null) {
            synchronized (ds.class) {
                if (f4596a == null) {
                    f4596a = new ds(context);
                }
            }
        }
        return f4596a;
    }

    private boolean a() {
        if (Build.VERSION.SDK_INT >= 14) {
            try {
                ((Application) (this.f266a instanceof Application ? this.f266a : this.f266a.getApplicationContext())).registerActivityLifecycleCallbacks(new dj(this.f266a, String.valueOf(System.currentTimeMillis() / 1000)));
                return true;
            } catch (Exception e) {
                com.xiaomi.channel.commonutils.logger.b.a(e);
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        ai aiVarA = ai.a(this.f266a);
        com.xiaomi.push.service.ag agVarA = com.xiaomi.push.service.ag.a(this.f266a);
        SharedPreferences sharedPreferences = this.f266a.getSharedPreferences("mipush_extra", 0);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = sharedPreferences.getLong("first_try_ts", jCurrentTimeMillis);
        if (j == jCurrentTimeMillis) {
            sharedPreferences.edit().putLong("first_try_ts", jCurrentTimeMillis).commit();
        }
        if (Math.abs(jCurrentTimeMillis - j) < 172800000) {
            return;
        }
        boolean zA = agVarA.a(hl.ScreenSizeCollectionSwitch.a(), true);
        boolean zA2 = agVarA.a(hl.AndroidVnCollectionSwitch.a(), true);
        boolean zA3 = agVarA.a(hl.AndroidVcCollectionSwitch.a(), true);
        boolean zA4 = agVarA.a(hl.AndroidIdCollectionSwitch.a(), true);
        boolean zA5 = agVarA.a(hl.OperatorSwitch.a(), true);
        if (zA || zA2 || zA3 || zA4 || zA5) {
            int iA = a(agVarA.a(hl.DeviceInfoCollectionFrequency.a(), 1209600));
            aiVarA.a(new dz(this.f266a, iA, zA, zA2, zA3, zA4, zA5), iA, 30);
        }
        boolean zA6 = agVarA.a(hl.MacCollectionSwitch.a(), false);
        boolean zA7 = agVarA.a(hl.IMSICollectionSwitch.a(), false);
        boolean zA8 = agVarA.a(hl.IccidCollectionSwitch.a(), false);
        boolean zA9 = agVarA.a(hl.DeviceIdSwitch.a(), false);
        if (zA6 || zA7 || zA8 || zA9) {
            int iA2 = a(agVarA.a(hl.DeviceBaseInfoCollectionFrequency.a(), 1209600));
            aiVarA.a(new dy(this.f266a, iA2, zA6, zA7, zA8, zA9), iA2, 30);
        }
        if (Build.VERSION.SDK_INT < 21 && agVarA.a(hl.AppActiveListCollectionSwitch.a(), false)) {
            int iA3 = a(agVarA.a(hl.AppActiveListCollectionFrequency.a(), TbsMediaPlayer.TbsMediaPlayerListener.MEDIA_INFO_TIMED_TEXT_ERROR));
            aiVarA.a(new du(this.f266a, iA3), iA3, 30);
        }
        if (agVarA.a(hl.StorageCollectionSwitch.a(), true)) {
            int iA4 = a(agVarA.a(hl.StorageCollectionFrequency.a(), 86400));
            aiVarA.a(new ea(this.f266a, iA4), iA4, 30);
        }
        if (agVarA.a(hl.TopAppCollectionSwitch.a(), false)) {
            int iA5 = a(agVarA.a(hl.TopAppCollectionFrequency.a(), 300));
            aiVarA.a(new eb(this.f266a, iA5), iA5, 30);
        }
        if (agVarA.a(hl.BroadcastActionCollectionSwitch.a(), true)) {
            int iA6 = a(agVarA.a(hl.BroadcastActionCollectionFrequency.a(), TbsMediaPlayer.TbsMediaPlayerListener.MEDIA_INFO_TIMED_TEXT_ERROR));
            aiVarA.a(new dw(this.f266a, iA6), iA6, 30);
        }
        if (agVarA.a(hl.ActivityTSSwitch.a(), false)) {
            a();
        }
        if (agVarA.a(hl.UploadSwitch.a(), true)) {
            aiVarA.a(new ec(this.f266a), a(agVarA.a(hl.UploadFrequency.a(), 86400)), 60);
        }
        if (agVarA.a(hl.BatteryCollectionSwitch.a(), false)) {
            int iA7 = a(agVarA.a(hl.BatteryCollectionFrequency.a(), 3600));
            aiVarA.a(new dv(this.f266a, iA7), iA7, 30);
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m197a() {
        ai.a(this.f266a).a(new dt(this), 30);
    }
}
