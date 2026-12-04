package com.ximalaya.ting.android.host.hybrid.providerSdk.o;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.z;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class o extends com.ximalaya.ting.android.hybridview.e.c {
    com.ximalaya.ting.android.host.view.datepicker.b.j bRK;

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(com.ximalaya.ting.android.hybridview.p pVar, JSONObject jSONObject, final com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        super.a(pVar, jSONObject, aVar, component, str);
        final String strOptString = jSONObject.optString("format");
        String strOptString2 = jSONObject.optString("value");
        if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2)) {
            aVar.b(z.g(-1L, "params error format and value can not be null"));
            return;
        }
        com.ximalaya.ting.android.host.view.datepicker.b.j jVar = this.bRK;
        if (jVar != null && jVar.isShowing()) {
            this.bRK.dismiss();
            this.bRK = null;
        }
        try {
            Date date = new SimpleDateFormat(strOptString).parse(strOptString2);
            if (date == null) {
                date = new Date();
            }
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date);
            this.bRK = new com.ximalaya.ting.android.host.view.datepicker.b.j.a(pVar.getActivityContext(), new com.ximalaya.ting.android.host.view.datepicker.b.j.b() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.o.o.1
                @Override // com.ximalaya.ting.android.host.view.datepicker.b.j.b
                public void a(Date date2, View view) {
                    String str2 = new SimpleDateFormat(strOptString).format(date2);
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("value", str2);
                        aVar.b(z.bp(jSONObject2));
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
            }).a(new boolean[]{false, false, false, true, true, false}).d("年", "月", "日", "时", "分", "秒").eC(false).lv(-12303292).lu(21).a(calendar).v((ViewGroup) null).ls(pVar.getActivityContext().getResources().getColor(com.ximalaya.ting.android.host.a.b.host_orange)).lt(pVar.getActivityContext().getResources().getColor(com.ximalaya.ting.android.host.a.b.host_text_color)).ahq();
            this.bRK.a(new com.ximalaya.ting.android.host.view.datepicker.b.a.InterfaceC0261a() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.o.o.2
                @Override // com.ximalaya.ting.android.host.view.datepicker.b.a.InterfaceC0261a
                public void onCancel() {
                    aVar.b(z.g(-1L, "用户取消"));
                }
            });
            this.bRK.show();
        } catch (ParseException e) {
            e.printStackTrace();
            aVar.b(z.g(-1L, "DateFormat error" + e.getMessage()));
        }
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void b(com.ximalaya.ting.android.hybridview.p pVar) {
        super.b(pVar);
        QD();
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(com.ximalaya.ting.android.hybridview.p pVar) {
        QD();
        super.a(pVar);
    }

    private void QD() {
        com.ximalaya.ting.android.host.view.datepicker.b.j jVar = this.bRK;
        if (jVar != null && jVar.isShowing()) {
            this.bRK.dismiss();
        }
        this.bRK = null;
    }
}
