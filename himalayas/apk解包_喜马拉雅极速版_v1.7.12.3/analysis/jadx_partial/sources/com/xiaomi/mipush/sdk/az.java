package com.xiaomi.mipush.sdk;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
class az extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ay f4438a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    az(ay ayVar, Looper looper) {
        super(looper);
        this.f4438a = ayVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.os.Handler
    public void dispatchMessage(Message message) {
        ay ayVar;
        bd bdVar;
        HashMap<String, String> mapA;
        ay ayVar2;
        bd bdVar2;
        if (message.what != 19) {
            return;
        }
        String str = (String) message.obj;
        int i = message.arg1;
        synchronized (ao.class) {
            if (ao.a(this.f4438a.f68a).m33a(str)) {
                if (ao.a(this.f4438a.f68a).a(str) < 10) {
                    if (bd.DISABLE_PUSH.ordinal() == i && "syncing".equals(ao.a(this.f4438a.f68a).a(bd.DISABLE_PUSH))) {
                        ayVar2 = this.f4438a;
                        bdVar2 = bd.DISABLE_PUSH;
                    } else {
                        if (bd.ENABLE_PUSH.ordinal() == i && "syncing".equals(ao.a(this.f4438a.f68a).a(bd.ENABLE_PUSH))) {
                            ayVar2 = this.f4438a;
                            bdVar2 = bd.ENABLE_PUSH;
                        } else {
                            if (bd.UPLOAD_HUAWEI_TOKEN.ordinal() == i && "syncing".equals(ao.a(this.f4438a.f68a).a(bd.UPLOAD_HUAWEI_TOKEN))) {
                                ayVar = this.f4438a;
                                bdVar = bd.UPLOAD_HUAWEI_TOKEN;
                                mapA = j.a(this.f4438a.f68a, f.ASSEMBLE_PUSH_HUAWEI);
                            } else if (bd.UPLOAD_FCM_TOKEN.ordinal() == i && "syncing".equals(ao.a(this.f4438a.f68a).a(bd.UPLOAD_FCM_TOKEN))) {
                                ayVar = this.f4438a;
                                bdVar = bd.UPLOAD_FCM_TOKEN;
                                mapA = j.a(this.f4438a.f68a, f.ASSEMBLE_PUSH_FCM);
                            } else if (bd.UPLOAD_COS_TOKEN.ordinal() == i && "syncing".equals(ao.a(this.f4438a.f68a).a(bd.UPLOAD_COS_TOKEN))) {
                                ayVar = this.f4438a;
                                bdVar = bd.UPLOAD_COS_TOKEN;
                                mapA = j.a(this.f4438a.f68a, f.ASSEMBLE_PUSH_COS);
                            } else if (bd.UPLOAD_FTOS_TOKEN.ordinal() == i && "syncing".equals(ao.a(this.f4438a.f68a).a(bd.UPLOAD_FTOS_TOKEN))) {
                                ayVar = this.f4438a;
                                bdVar = bd.UPLOAD_FTOS_TOKEN;
                                mapA = j.a(this.f4438a.f68a, f.ASSEMBLE_PUSH_FTOS);
                            }
                            ayVar.a(str, bdVar, false, (HashMap<String, String>) mapA);
                        }
                        ao.a(this.f4438a.f68a).b(str);
                    }
                    ayVar2.a(str, bdVar2, true, (HashMap<String, String>) null);
                    ao.a(this.f4438a.f68a).b(str);
                } else {
                    ao.a(this.f4438a.f68a).c(str);
                }
            }
        }
    }
}
