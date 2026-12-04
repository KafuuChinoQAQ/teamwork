package com.vivo.push;

import android.content.Intent;
import com.coloros.mcssdk.mode.CommandMessage;
import com.vivo.push.c.ah;

/* JADX INFO: loaded from: classes.dex */
public final class o implements IPushClientFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ah f4338a = new ah();

    @Override // com.vivo.push.IPushClientFactory
    public final y createReceiverCommand(Intent intent) {
        y uVar;
        int intExtra = intent.getIntExtra(CommandMessage.COMMAND, -1);
        if (intExtra < 0) {
            intExtra = intent.getIntExtra("method", -1);
        }
        if (intExtra != 20) {
            switch (intExtra) {
                case 1:
                case 2:
                    uVar = new com.vivo.push.b.t(intExtra);
                    break;
                case 3:
                    uVar = new com.vivo.push.b.o();
                    break;
                case 4:
                    uVar = new com.vivo.push.b.q();
                    break;
                case 5:
                    uVar = new com.vivo.push.b.p();
                    break;
                case 6:
                    uVar = new com.vivo.push.b.r();
                    break;
                case 7:
                    uVar = new com.vivo.push.b.n();
                    break;
                case 8:
                    uVar = new com.vivo.push.b.m();
                    break;
                case 9:
                    uVar = new com.vivo.push.b.l();
                    break;
                case 10:
                case 11:
                    uVar = new com.vivo.push.b.j(intExtra);
                    break;
                case 12:
                    uVar = new com.vivo.push.b.k();
                    break;
                default:
                    uVar = null;
                    break;
            }
        } else {
            uVar = new com.vivo.push.b.u();
        }
        if (uVar != null) {
            a aVarA = a.a(intent);
            if (aVarA == null) {
                com.vivo.push.util.o.b("PushCommand", "bundleWapper is null");
            } else {
                uVar.b(aVarA);
            }
        }
        return uVar;
    }

    @Override // com.vivo.push.IPushClientFactory
    public final v createTask(y yVar) {
        return ah.a(yVar);
    }

    @Override // com.vivo.push.IPushClientFactory
    public final com.vivo.push.c.aa createReceiveTask(y yVar) {
        return ah.b(yVar);
    }
}
