package com.xiaomi.push.service;

import android.text.TextUtils;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.xiaomi.push.Cif;
import com.xiaomi.push.hg;
import com.xiaomi.push.hk;
import com.xiaomi.push.ht;
import com.xiaomi.push.ic;
import com.xiaomi.push.iq;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class j extends XMPushService.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ i f4931a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ String f936a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ List f937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f4932b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    j(i iVar, int i, String str, List list, String str2) {
        super(i);
        this.f4931a = iVar;
        this.f936a = str;
        this.f937a = list;
        this.f4932b = str2;
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    public String a() {
        return "Send tiny data.";
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    /* JADX INFO: renamed from: a */
    public void mo320a() {
        String strA = this.f4931a.a(this.f936a);
        ArrayList<Cif> arrayListA = be.a(this.f937a, this.f936a, strA, WXMediaMessage.THUMB_LENGTH_LIMIT);
        com.xiaomi.channel.commonutils.logger.b.m17a("TinyData LongConnUploader.upload pack notifications " + arrayListA.toString() + "  ts:" + System.currentTimeMillis());
        if (arrayListA == null) {
            com.xiaomi.channel.commonutils.logger.b.d("TinyData LongConnUploader.upload Get a null XmPushActionNotification list when TinyDataHelper.pack() in XMPushService.");
            return;
        }
        for (Cif cif : arrayListA) {
            cif.a("uploadWay", "longXMPushService");
            ic icVarA = w.a(this.f936a, strA, cif, hg.Notification);
            if (!TextUtils.isEmpty(this.f4932b) && !TextUtils.equals(this.f936a, this.f4932b)) {
                if (icVarA.m428a() == null) {
                    ht htVar = new ht();
                    htVar.a("-1");
                    icVarA.a(htVar);
                }
                icVarA.m428a().b("ext_traffic_source_pkg", this.f4932b);
            }
            this.f4931a.f4930a.a(this.f936a, iq.a(icVarA), true);
        }
        Iterator it = this.f937a.iterator();
        while (it.hasNext()) {
            com.xiaomi.channel.commonutils.logger.b.m17a("TinyData LongConnUploader.upload uploaded by com.xiaomi.push.service.TinyDataUploader.  item" + ((hk) it.next()).d() + "  ts:" + System.currentTimeMillis());
        }
    }
}
