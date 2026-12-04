package com.cmcm.cmgame;

import android.app.Application;
import android.content.ContentValues;

/* JADX INFO: loaded from: classes.dex */
class r {
    public static void a(Application application) {
        com.cm.base.infoc.a.a(false);
        ContentValues contentValuesC = c(application);
        com.cm.base.infoc.c.b bVar = new com.cm.base.infoc.c.b(application);
        com.cm.base.infoc.a.a("https://helpgamemoneysdk1.ksmobile.com");
        com.cm.base.infoc.a.a(application.getResources().openRawResource(l.f.kfmt));
        com.cm.base.infoc.a.a(application, "gamemoneysdk_public", contentValuesC, 394, bVar);
    }

    private static ContentValues c(Application application) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("xaid", com.cmcm.cmgame.utils.o.a(application));
        contentValues.put("ver", Integer.valueOf(com.cmcm.cmgame.utils.i.a(application)));
        contentValues.put("cn", com.cmcm.cmgame.utils.m.f());
        contentValues.put("mcc", (Integer) 0);
        contentValues.put("mnc", (Integer) 0);
        contentValues.put("brand", com.cmcm.cmgame.utils.o.a());
        contentValues.put("model", com.cmcm.cmgame.utils.o.b());
        contentValues.put("api_level", Integer.valueOf(com.cmcm.cmgame.utils.o.c()));
        com.cmcm.cmgame.utils.o.a aVarYL = com.cmcm.cmgame.utils.o.yL();
        String strA = aVarYL.a();
        if (strA == null) {
            contentValues.put("rom", "");
        } else {
            contentValues.put("rom", strA);
        }
        String strB = aVarYL.b();
        if (strB == null) {
            contentValues.put("rom_ver", strA);
        } else {
            contentValues.put("rom_ver", strB);
        }
        contentValues.put("iid", com.cmcm.cmgame.utils.m.d());
        contentValues.put("cube_ver", a.aLz.getVersion());
        contentValues.put("accountid", (Integer) 0);
        contentValues.put("uptime", (Integer) 1000);
        try {
            contentValues.put("imei", "");
            contentValues.put("mac", "");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return contentValues;
    }
}
