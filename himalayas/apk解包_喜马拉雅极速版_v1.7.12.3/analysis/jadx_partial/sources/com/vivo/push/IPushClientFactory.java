package com.vivo.push;

import android.content.Intent;

/* JADX INFO: loaded from: classes.dex */
public interface IPushClientFactory {
    com.vivo.push.c.aa createReceiveTask(y yVar);

    y createReceiverCommand(Intent intent);

    v createTask(y yVar);
}
