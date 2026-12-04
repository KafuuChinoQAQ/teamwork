package com.ximalaya.ting.android.host;

import android.os.Handler;
import android.os.Message;
import com.ximalaya.ting.android.xmutil.d;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public class b {
    private static boolean bCO = false;
    private static int bCP = 134;

    public static void LG() {
        if (bCO) {
            return;
        }
        bCO = true;
        try {
            try {
                bCP = ((Integer) Class.forName("android.app.ActivityThread$H").getDeclaredField("SCHEDULE_CRASH").get(null)).intValue();
                d.i("RemoteExceptionHack", "get mScheduleCrashMsgWhat success");
            } catch (Exception e) {
                d.i("RemoteExceptionHack", "get mScheduleCrashMsgWhat failed");
                e.printStackTrace();
            }
            Handler.Callback callback = new Handler.Callback() { // from class: com.ximalaya.ting.android.host.b.1
                @Override // android.os.Handler.Callback
                public boolean handleMessage(Message message) {
                    d.i("RemoteExceptionHack", message.toString());
                    return message.what == b.bCP;
                }
            };
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Field declaredField = cls.getDeclaredField("mH");
            declaredField.setAccessible(true);
            Handler handler = (Handler) declaredField.get(cls.getDeclaredMethod("currentActivityThread", new Class[0]).invoke(null, new Object[0]));
            Field declaredField2 = Handler.class.getDeclaredField("mCallback");
            declaredField2.setAccessible(true);
            declaredField2.set(handler, callback);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
