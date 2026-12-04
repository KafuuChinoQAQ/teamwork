package com.coloros.mcssdk.a;

import android.content.Context;
import android.content.Intent;
import com.coloros.mcssdk.PushManager;
import com.coloros.mcssdk.mode.Message;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class c implements d {
    public static List<Message> a(Context context, Intent intent) {
        Message messageA;
        if (intent == null) {
            return null;
        }
        int i = Message.MESSAGE_BASE;
        try {
            i = Integer.parseInt(com.coloros.mcssdk.c.b.a(intent.getStringExtra("type")));
        } catch (Exception e) {
            com.coloros.mcssdk.c.d.b("MessageParser--getMessageByIntent--Exception:" + e.getMessage());
        }
        com.coloros.mcssdk.c.d.a("MessageParser--getMessageByIntent--type:" + i);
        ArrayList arrayList = new ArrayList();
        for (d dVar : PushManager.getInstance().getParsers()) {
            if (dVar != null && (messageA = dVar.a(context, i, intent)) != null) {
                arrayList.add(messageA);
            }
        }
        return arrayList;
    }

    public abstract Message a(Intent intent);
}
