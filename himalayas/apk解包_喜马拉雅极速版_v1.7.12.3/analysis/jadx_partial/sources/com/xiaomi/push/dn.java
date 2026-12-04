package com.xiaomi.push;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;

/* JADX INFO: loaded from: classes.dex */
final class dn implements dr {
    dn() {
    }

    private void a(Context context, String str, String str2) {
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            if (ag.a(context, String.valueOf(12), 1L)) {
                ho hoVar = new ho();
                hoVar.a(str + Constants.COLON_SEPARATOR + str2);
                hoVar.a(System.currentTimeMillis());
                hoVar.a(hi.BroadcastAction);
                dx.a(context, hoVar);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Context context, Intent intent) {
        int iA;
        try {
            String dataString = intent.getDataString();
            if (TextUtils.isEmpty(dataString)) {
                return;
            }
            String[] strArrSplit = dataString.split(Constants.COLON_SEPARATOR);
            if (strArrSplit.length >= 2 && !TextUtils.isEmpty(strArrSplit[1])) {
                String str = strArrSplit[1];
                long jCurrentTimeMillis = System.currentTimeMillis();
                boolean zA = com.xiaomi.push.service.ag.a(context).a(hl.BroadcastActionCollectionSwitch.a(), true);
                if (TextUtils.equals("android.intent.action.PACKAGE_RESTARTED", intent.getAction())) {
                    if (ag.a(context, String.valueOf(12), 1L) && zA) {
                        if (TextUtils.isEmpty(dw.f4598a)) {
                            dw.f4598a += dq.f265a + Constants.COLON_SEPARATOR;
                        }
                        dw.f4598a += str + "(" + jCurrentTimeMillis + ")" + Constants.ACCEPT_TIME_SEPARATOR_SP;
                        return;
                    }
                    return;
                }
                if (TextUtils.equals("android.intent.action.PACKAGE_CHANGED", intent.getAction())) {
                    if (ag.a(context, String.valueOf(12), 1L) && zA) {
                        if (TextUtils.isEmpty(dw.f4599b)) {
                            dw.f4599b += dq.f4595b + Constants.COLON_SEPARATOR;
                        }
                        dw.f4599b += str + "(" + jCurrentTimeMillis + ")" + Constants.ACCEPT_TIME_SEPARATOR_SP;
                        return;
                    }
                    return;
                }
                if (TextUtils.equals("android.intent.action.PACKAGE_ADDED", intent.getAction())) {
                    if (intent.getExtras().getBoolean("android.intent.extra.REPLACING") || !zA) {
                        return;
                    } else {
                        iA = hi.BroadcastActionAdded.a();
                    }
                } else if (TextUtils.equals("android.intent.action.PACKAGE_REMOVED", intent.getAction())) {
                    if (intent.getExtras().getBoolean("android.intent.extra.REPLACING") || !zA) {
                        return;
                    } else {
                        iA = hi.BroadcastActionRemoved.a();
                    }
                } else if (TextUtils.equals("android.intent.action.PACKAGE_REPLACED", intent.getAction())) {
                    if (!zA) {
                        return;
                    } else {
                        iA = hi.BroadcastActionReplaced.a();
                    }
                } else if (!TextUtils.equals("android.intent.action.PACKAGE_DATA_CLEARED", intent.getAction()) || !zA) {
                    return;
                } else {
                    iA = hi.BroadcastActionDataCleared.a();
                }
                a(context, String.valueOf(iA), str);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.xiaomi.push.dr
    public void a(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        ai.a(context).a(new Cdo(this, context, intent));
    }
}
