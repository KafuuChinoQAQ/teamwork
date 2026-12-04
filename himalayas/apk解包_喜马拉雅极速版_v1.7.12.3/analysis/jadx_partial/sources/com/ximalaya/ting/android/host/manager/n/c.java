package com.ximalaya.ting.android.host.manager.n;

import android.content.Context;
import android.text.TextUtils;
import java.util.Calendar;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    private static c cdI;
    private Context mContext;

    public static c dH(Context context) {
        if (cdI == null) {
            cdI = new c(context);
        }
        return cdI;
    }

    private c(Context context) {
        this.mContext = context.getApplicationContext();
    }

    public void WL() {
        com.ximalaya.ting.android.host.contentProvider.a.ai(this.mContext, "update_order_status");
    }

    public void WM() {
        Calendar calendar = Calendar.getInstance();
        com.ximalaya.ting.android.host.contentProvider.a.a(this.mContext, String.class, "update_order_status", "" + calendar.get(1) + (calendar.get(2) + 1) + calendar.get(5));
    }

    public void WN() {
        com.ximalaya.ting.android.host.contentProvider.a.ai(this.mContext, "token");
        com.ximalaya.ting.android.host.contentProvider.a.ai(this.mContext, "partyId");
    }

    public void hP(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.ximalaya.ting.android.host.contentProvider.a.a(this.mContext, String.class, "proxy_server", str);
    }

    public void WO() {
        com.ximalaya.ting.android.host.contentProvider.a.ai(this.mContext, "phone_imsi");
    }

    public void WP() {
        com.ximalaya.ting.android.host.contentProvider.a.ai(this.mContext, "phone_number");
    }

    public void hQ(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.ximalaya.ting.android.host.contentProvider.a.a(this.mContext, String.class, "phone_imsi", str);
    }

    public void hR(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.ximalaya.ting.android.host.contentProvider.a.a(this.mContext, String.class, "phone_number", str);
    }

    public void hS(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.ximalaya.ting.android.host.contentProvider.a.a(this.mContext, String.class, "token", str);
    }

    public void hT(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.ximalaya.ting.android.host.contentProvider.a.a(this.mContext, String.class, "partyId", str);
    }

    public void kv(int i) {
        com.ximalaya.ting.android.host.contentProvider.a.a(this.mContext, Integer.class, "choose_mobile_type", Integer.valueOf(i));
    }

    public void WQ() {
        com.ximalaya.ting.android.host.contentProvider.a.ai(this.mContext, "choose_mobile_type");
    }

    public void WR() {
        com.ximalaya.ting.android.host.contentProvider.a.ai(this.mContext, "order_status");
    }

    public void kw(int i) {
        com.ximalaya.ting.android.host.contentProvider.a.a(this.mContext, Integer.class, "order_status", Integer.valueOf(i));
    }

    public int WS() {
        Integer num = (Integer) com.ximalaya.ting.android.host.contentProvider.a.b(this.mContext, Integer.class, "choose_mobile_type", 3);
        if (num != null) {
            return num.intValue();
        }
        return 3;
    }

    public String WT() {
        return (String) com.ximalaya.ting.android.host.contentProvider.a.b(this.mContext, String.class, "token", null);
    }

    public String WU() {
        return (String) com.ximalaya.ting.android.host.contentProvider.a.b(this.mContext, String.class, "partyId", null);
    }

    public String WV() {
        return (String) com.ximalaya.ting.android.host.contentProvider.a.b(this.mContext, String.class, "phone_number", null);
    }

    public int WW() {
        Integer num = (Integer) com.ximalaya.ting.android.host.contentProvider.a.b(this.mContext, Integer.class, "order_status", -1);
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    public String WX() {
        return (String) com.ximalaya.ting.android.host.contentProvider.a.b(this.mContext, String.class, "phone_imsi", null);
    }

    public String WY() {
        return (String) com.ximalaya.ting.android.host.contentProvider.a.b(this.mContext, String.class, "update_order_status", null);
    }

    public String WZ() {
        return (String) com.ximalaya.ting.android.host.contentProvider.a.b(this.mContext, String.class, "proxy_server", null);
    }

    public int A(int i, String str) {
        Integer num = (Integer) com.ximalaya.ting.android.host.contentProvider.a.b(this.mContext, Integer.class, i + str, -1);
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    public void b(int i, String str, boolean z) {
        com.ximalaya.ting.android.host.contentProvider.a.a(this.mContext, Integer.class, i + str, Integer.valueOf(z ? 1 : 0));
    }

    public void hU(String str) {
        com.ximalaya.ting.android.host.contentProvider.a.a(this.mContext, String.class, "listen_card_imsi", str);
    }

    public String Xa() {
        return (String) com.ximalaya.ting.android.host.contentProvider.a.b(this.mContext, String.class, "listen_card_imsi", null);
    }

    public void kx(int i) {
        com.ximalaya.ting.android.host.contentProvider.a.a(this.mContext, Integer.class, "remaining_flow", Integer.valueOf(i));
    }

    public int getRemaining() {
        return ((Integer) com.ximalaya.ting.android.host.contentProvider.a.b(this.mContext, Integer.class, "remaining_flow", -1)).intValue();
    }

    public void Xb() {
        com.ximalaya.ting.android.host.contentProvider.a.ai(this.mContext, "remaining_flow");
    }
}
