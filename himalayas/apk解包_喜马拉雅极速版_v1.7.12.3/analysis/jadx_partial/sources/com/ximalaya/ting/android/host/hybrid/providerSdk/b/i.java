package com.ximalaya.ting.android.host.hybrid.providerSdk.b;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.ximalaya.ting.android.host.MainApplication;
import com.ximalaya.ting.android.host.fragment.web.nativeweb.NativeHybridFragment;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class i extends com.ximalaya.ting.android.hybridview.e.c {
    @Override // com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar, JSONObject jSONObject, com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        super.a(pVar, jSONObject, aVar, component, str);
        String strOptString = jSONObject.optString("type");
        long jOptLong = jSONObject.optLong(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID);
        long jOptLong2 = jSONObject.optLong("activityId");
        long jOptLong3 = jSONObject.optLong(com.ximalaya.ting.android.host.xdcs.a.b.COUPON_ID);
        boolean zOptBoolean = jSONObject.optBoolean("isVip");
        if (TextUtils.equals("shoppingItem", strOptString)) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            String strOptString2 = jSONObjectOptJSONObject.optString("itemID");
            String strOptString3 = jSONObjectOptJSONObject.optString("itemName");
            Intent intent = new Intent("productFromH5");
            Bundle bundle = new Bundle();
            bundle.putString("itemID", strOptString2);
            bundle.putString("itemName", strOptString3);
            intent.putExtra("shoppingItem", bundle);
            android.support.v4.content.c.N(MainApplication.getMyApplicationContext()).f(intent);
        } else if (TextUtils.equals("vipClubBoughtSuccess", strOptString)) {
            Intent intent2 = new Intent("type_vip_club_bought");
            intent2.putExtra("community_id", jSONObject.optJSONObject("data").optLong("communityId"));
            android.support.v4.content.c.N(MainApplication.getMyApplicationContext()).f(intent2);
        }
        if (pVar.getAttachFragment() instanceof NativeHybridFragment) {
            com.ximalaya.ting.android.host.b.n nVarOu = ((NativeHybridFragment) pVar.getAttachFragment()).Ou();
            if (nVarOu != null) {
                if (TextUtils.equals("couponOfAlbum", strOptString)) {
                    nVarOu.j(true, strOptString, Long.valueOf(jOptLong), Long.valueOf(jOptLong3));
                } else if (TextUtils.equals("inviteQuora", strOptString)) {
                    nVarOu.j(strOptString);
                } else {
                    nVarOu.j(true, strOptString, Long.valueOf(jOptLong2));
                }
            }
            if (jSONObject != null && jSONObject.has("isVip") && com.ximalaya.ting.android.host.manager.a.c.SH().SL() != null) {
                com.ximalaya.ting.android.host.manager.a.c.SH().SL().setVip(zOptBoolean);
            }
            aVar.b(z.ajq());
        }
    }
}
