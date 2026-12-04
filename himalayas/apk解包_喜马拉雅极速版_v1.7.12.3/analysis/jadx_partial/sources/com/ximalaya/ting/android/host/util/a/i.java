package com.ximalaya.ting.android.host.util.a;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.ximalaya.ting.android.host.MainApplication;
import com.ximalaya.ting.android.host.util.r;
import com.ximalaya.ting.android.opensdk.player.service.XmPlayerService;
import com.ximalaya.ting.android.opensdk.util.m;
import com.ximalaya.ting.android.shareservice.base.IShareDstType;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class i {
    public static int cnk = 8;

    public static void a(Context context, boolean z, int i) {
    }

    public static void d(Context context, String str, boolean z) {
        m.fr(context).j(str, z);
    }

    public static boolean aB(Context context, String str) {
        return m.fr(context).getBoolean(str, true);
    }

    public static void er(Context context) {
        final int i;
        int i2 = cnk;
        if (i2 == 1 || i2 == 2 || i2 == 9) {
            int i3 = cnk;
            if (i3 != 9) {
                switch (i3) {
                    case 1:
                        if (!aB(context, "P_SUICHETING_FIRST_USED") || !jI("随车听")) {
                            return;
                        }
                        d(context, "P_SUICHETING_FIRST_USED", false);
                        i = 4;
                        break;
                    case 2:
                        if (!aB(context, "P_QSUICHETING_FIRST_USED") || !jI("随车听Q版")) {
                            return;
                        }
                        d(context, "P_QSUICHETING_FIRST_USED", false);
                        i = 5;
                        break;
                    default:
                        return;
                }
            } else {
                if (!aB(context, "P_MSUICHETING_FIRST_USED") || !jI("随车听金属版")) {
                    return;
                }
                d(context, "P_MSUICHETING_FIRST_USED", false);
                i = 6;
            }
            if (MainApplication.isTopActivityAvaliable()) {
                new com.ximalaya.ting.android.framework.view.dialog.a(MainApplication.getTopActivity()).D("分享到朋友圈，帮朋友解脱堵车烦恼！").fM("随车听").fO("不帮").a("立即帮", new com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a() { // from class: com.ximalaya.ting.android.host.util.a.i.1
                    @Override // com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a
                    public void Li() {
                        com.ximalaya.ting.android.host.model.share.b bVarKV = i.kV(i);
                        if (bVarKV == null) {
                            return;
                        }
                        com.ximalaya.ting.android.framework.c.h.bZ(MainApplication.getMyApplicationContext()).a(bVarKV.picUrl, (com.ximalaya.ting.android.framework.c.h.e) null, new com.ximalaya.ting.android.framework.c.h.a() { // from class: com.ximalaya.ting.android.host.util.a.i.1.1
                            @Override // com.ximalaya.ting.android.framework.c.h.a
                            public void e(String str, Bitmap bitmap) {
                                r.a(MainApplication.getTopActivity(), IShareDstType.SHARE_TYPE_WX_CIRCLE, bitmap, 33);
                            }
                        });
                    }
                }).cY(false).Ld();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.ximalaya.ting.android.host.model.share.b kV(int i) {
        List list;
        List list2;
        List list3;
        com.ximalaya.ting.android.host.model.share.b bVar = new com.ximalaya.ting.android.host.model.share.b();
        switch (i) {
            case 4:
                bVar.ret = -1;
                String string = m.fr(XmPlayerService.anZ()).getString("p_ximalaya_device_app_config");
                if (TextUtils.isEmpty(string)) {
                    return null;
                }
                try {
                    list = (List) new Gson().fromJson(string, new com.google.gson.c.a<List<com.ximalaya.ting.android.host.model.i.c>>() { // from class: com.ximalaya.ting.android.host.util.a.i.2
                    }.getType());
                    break;
                } catch (Exception e) {
                    e.printStackTrace();
                    list = null;
                }
                if (list != null) {
                    for (int i2 = 0; i2 < list.size(); i2++) {
                        com.ximalaya.ting.android.host.model.i.c cVar = (com.ximalaya.ting.android.host.model.i.c) list.get(i2);
                        if (cVar.title != null && cVar.title.equals("随车听")) {
                            bVar.picUrl = cVar.logo;
                            bVar.ret = 0;
                            bVar.msg = cVar.subtitle;
                            bVar.url = cVar.url;
                            bVar.title = cVar.title;
                            bVar.content = cVar.subtitle;
                        }
                    }
                }
                return bVar;
            case 5:
                bVar.ret = -1;
                bVar.ret = -1;
                String string2 = m.fr(XmPlayerService.anZ()).getString("p_ximalaya_device_app_config");
                if (TextUtils.isEmpty(string2)) {
                    return null;
                }
                try {
                    list2 = (List) new Gson().fromJson(string2, new com.google.gson.c.a<List<com.ximalaya.ting.android.host.model.i.c>>() { // from class: com.ximalaya.ting.android.host.util.a.i.3
                    }.getType());
                    break;
                } catch (Exception e2) {
                    e2.printStackTrace();
                    list2 = null;
                }
                if (list2 != null) {
                    for (int i3 = 0; i3 < list2.size(); i3++) {
                        com.ximalaya.ting.android.host.model.i.c cVar2 = (com.ximalaya.ting.android.host.model.i.c) list2.get(i3);
                        if (cVar2.title != null && cVar2.title.equals("随车听Q版")) {
                            bVar.picUrl = cVar2.logo;
                            bVar.ret = 0;
                            bVar.msg = cVar2.subtitle;
                            bVar.url = cVar2.url;
                            bVar.title = cVar2.title;
                            bVar.content = cVar2.subtitle;
                        }
                    }
                }
                return bVar;
            case 6:
                bVar.ret = -1;
                bVar.ret = -1;
                String string3 = m.fr(XmPlayerService.anZ()).getString("p_ximalaya_device_app_config");
                if (TextUtils.isEmpty(string3)) {
                    return null;
                }
                try {
                    list3 = (List) new Gson().fromJson(string3, new com.google.gson.c.a<List<com.ximalaya.ting.android.host.model.i.c>>() { // from class: com.ximalaya.ting.android.host.util.a.i.4
                    }.getType());
                    break;
                } catch (Exception e3) {
                    e3.printStackTrace();
                    list3 = null;
                }
                if (list3 != null) {
                    for (int i4 = 0; i4 < list3.size(); i4++) {
                        com.ximalaya.ting.android.host.model.i.c cVar3 = (com.ximalaya.ting.android.host.model.i.c) list3.get(i4);
                        if (cVar3.title != null && cVar3.title.equals("随车听金属版")) {
                            bVar.picUrl = cVar3.logo;
                            bVar.ret = 0;
                            bVar.msg = cVar3.subtitle;
                            bVar.url = cVar3.url;
                            bVar.title = cVar3.title;
                            bVar.content = cVar3.subtitle;
                        }
                    }
                }
                return bVar;
            default:
                return null;
        }
    }

    public static boolean jI(String str) {
        List list;
        String string = m.fr(XmPlayerService.anZ()).getString("p_ximalaya_device_app_config");
        if (TextUtils.isEmpty(string)) {
            return false;
        }
        try {
            list = (List) new Gson().fromJson(string, new com.google.gson.c.a<List<com.ximalaya.ting.android.host.model.i.c>>() { // from class: com.ximalaya.ting.android.host.util.a.i.5
            }.getType());
        } catch (Exception e) {
            e.printStackTrace();
            list = null;
        }
        if (list != null) {
            for (int i = 0; i < list.size(); i++) {
                if (((com.ximalaya.ting.android.host.model.i.c) list.get(i)).title.endsWith(str)) {
                    return true;
                }
            }
        }
        return false;
    }
}
