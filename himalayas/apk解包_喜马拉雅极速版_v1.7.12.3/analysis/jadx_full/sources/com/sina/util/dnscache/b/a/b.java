package com.sina.util.dnscache.b.a;

import com.sina.util.dnscache.c.e;
import com.xiaomi.mipush.sdk.Constants;
import java.net.InetAddress;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class b implements com.sina.util.dnscache.b.d {
    public int FE;
    public String aWe;

    @Override // com.sina.util.dnscache.b.d
    public boolean Au() {
        return true;
    }

    @Override // com.sina.util.dnscache.b.d
    public e cw(String str) {
        try {
            InetAddress[] allByName = InetAddress.getAllByName(str);
            String[] strArr = new String[allByName.length];
            for (int i = 0; i < allByName.length; i++) {
                strArr[i] = allByName[i].getHostAddress();
            }
            if (strArr.length > 0) {
                e eVar = new e();
                eVar.domain = str;
                eVar.aWP = com.sina.util.dnscache.net.networktype.b.a.Az();
                eVar.aWQ = com.sina.util.dnscache.net.networktype.b.Ax().Ay();
                eVar.aWQ.replaceAll("\"", "");
                eVar.aWU = "domain:" + str + ";\nipArray:";
                eVar.aWR = new e.a[0];
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < strArr.length; i2++) {
                    String str2 = strArr[i2];
                    if (com.sina.util.dnscache.net.a.Av().g(str2, str, this.aWe)) {
                        if (i2 == strArr.length - 1) {
                            eVar.aWU += str2;
                        } else {
                            eVar.aWU += str2 + Constants.ACCEPT_TIME_SEPARATOR_SP;
                        }
                        e.a aVar = new e.a();
                        aVar.ip = str2;
                        aVar.aWM = "60";
                        aVar.aWV = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT;
                        arrayList.add(aVar);
                    }
                }
                if (arrayList.size() == 0) {
                    return null;
                }
                eVar.aWR = new e.a[arrayList.size()];
                arrayList.toArray(eVar.aWR);
                return eVar;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override // com.sina.util.dnscache.b.d
    public int getPriority() {
        return this.FE;
    }
}
