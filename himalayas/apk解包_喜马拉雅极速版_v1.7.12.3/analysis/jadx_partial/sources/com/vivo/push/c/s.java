package com.vivo.push.c;

import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.vivo.push.model.InsideNotificationItem;
import com.vivo.push.model.UPSNotificationMessage;
import com.vivo.push.util.NotifyAdapterUtil;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
final class s extends aa {
    s(com.vivo.push.y yVar) {
        super(yVar);
    }

    @Override // com.vivo.push.v
    protected final void a(com.vivo.push.y yVar) {
        com.vivo.push.b.p pVar = (com.vivo.push.b.p) yVar;
        InsideNotificationItem insideNotificationItemF = pVar.f();
        if (insideNotificationItemF == null) {
            com.vivo.push.util.o.d("OnNotificationClickTask", "current notification item is null");
            return;
        }
        UPSNotificationMessage uPSNotificationMessageA = com.vivo.push.util.p.a(insideNotificationItemF);
        boolean zEquals = this.f4386a.getPackageName().equals(pVar.d());
        if (zEquals) {
            NotifyAdapterUtil.cancelNotify(this.f4386a);
        }
        if (zEquals) {
            com.vivo.push.b.y yVar2 = new com.vivo.push.b.y(1030L);
            HashMap<String, String> map = new HashMap<>();
            map.put("type", "2");
            map.put("messageID", String.valueOf(pVar.e()));
            map.put("platform", this.f4386a.getPackageName());
            String strB = com.vivo.push.util.y.b(this.f4386a, this.f4386a.getPackageName());
            if (!TextUtils.isEmpty(strB)) {
                map.put("remoteAppId", strB);
            }
            yVar2.a(map);
            com.vivo.push.p.a().a(yVar2);
            com.vivo.push.util.o.d("OnNotificationClickTask", "notification is clicked by skip type[" + uPSNotificationMessageA.getSkipType() + "]");
            boolean z = true;
            switch (uPSNotificationMessageA.getSkipType()) {
                case 1:
                    new Thread(new x(this, this.f4386a)).start();
                    com.vivo.push.w.b(new t(this, uPSNotificationMessageA));
                    break;
                case 2:
                    String skipContent = uPSNotificationMessageA.getSkipContent();
                    if (!skipContent.startsWith("http://") && !skipContent.startsWith("https://")) {
                        z = false;
                    }
                    if (z) {
                        Uri uri = Uri.parse(skipContent);
                        Intent intent = new Intent("android.intent.action.VIEW", uri);
                        intent.setFlags(268435456);
                        try {
                            this.f4386a.startActivity(intent);
                        } catch (Exception unused) {
                            com.vivo.push.util.o.a("OnNotificationClickTask", "startActivity error : " + uri);
                        }
                    } else {
                        com.vivo.push.util.o.a("OnNotificationClickTask", "url not legal");
                    }
                    com.vivo.push.w.b(new u(this, uPSNotificationMessageA));
                    break;
                case 3:
                    com.vivo.push.w.b(new v(this, uPSNotificationMessageA));
                    break;
                case 4:
                    String skipContent2 = uPSNotificationMessageA.getSkipContent();
                    try {
                        Intent uri2 = Intent.parseUri(skipContent2, 1);
                        String str = uri2.getPackage();
                        if (TextUtils.isEmpty(str) || this.f4386a.getPackageName().equals(str)) {
                            String packageName = uri2.getComponent() == null ? null : uri2.getComponent().getPackageName();
                            if (TextUtils.isEmpty(packageName) || this.f4386a.getPackageName().equals(packageName)) {
                                uri2.setPackage(this.f4386a.getPackageName());
                                uri2.addFlags(268435456);
                                this.f4386a.startActivity(uri2);
                                com.vivo.push.w.b(new w(this, uPSNotificationMessageA));
                            } else {
                                com.vivo.push.util.o.a("OnNotificationClickTask", "open activity component error : local pkgName is " + this.f4386a.getPackageName() + "; but remote pkgName is " + uri2.getPackage());
                            }
                        } else {
                            com.vivo.push.util.o.a("OnNotificationClickTask", "open activity error : local pkgName is " + this.f4386a.getPackageName() + "; but remote pkgName is " + uri2.getPackage());
                        }
                    } catch (Exception e) {
                        com.vivo.push.util.o.a("OnNotificationClickTask", "open activity error : " + skipContent2, e);
                    }
                    break;
                default:
                    com.vivo.push.util.o.a("OnNotificationClickTask", "illegitmacy skip type error : " + uPSNotificationMessageA.getSkipType());
                    break;
            }
            return;
        }
        com.vivo.push.util.o.a("OnNotificationClickTask", "notify is " + uPSNotificationMessageA + " ; isMatch is " + zEquals);
    }
}
