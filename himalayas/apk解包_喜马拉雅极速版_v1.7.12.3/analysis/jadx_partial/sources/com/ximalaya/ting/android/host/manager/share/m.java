package com.ximalaya.ting.android.host.manager.share;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.android.shareservice.base.IShareDstType;
import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes2.dex */
public class m {
    public static com.ximalaya.ting.android.host.model.share.b ciT;

    /* JADX INFO: Access modifiers changed from: private */
    public byte[] H(Activity activity) {
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(activity.getResources(), com.ximalaya.ting.android.host.a.d.host_news_ximalaya);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmapDecodeResource.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    private int jp(String str) {
        return IShareDstType.SHARE_TYPE_WX_FRIEND.equals(str) ? 0 : 1;
    }

    public void b(final com.ximalaya.ting.android.host.model.share.b bVar, final k kVar, final Activity activity, final i.c cVar) {
        if (activity == null || activity.isFinishing()) {
            return;
        }
        if (TextUtils.isEmpty(bVar.picUrl)) {
            a(activity, bVar, H(activity), kVar, cVar);
            return;
        }
        try {
            CommonRequestM.getImageBytesByUrl(bVar.picUrl, new com.ximalaya.ting.android.opensdk.b.c<byte[]>() { // from class: com.ximalaya.ting.android.host.manager.share.m.1
                @Override // com.ximalaya.ting.android.opensdk.b.c
                /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
                public void onSuccess(byte[] bArr) {
                    if (activity.isFinishing()) {
                        return;
                    }
                    m.this.a(activity, bVar, bArr, kVar, cVar);
                }

                @Override // com.ximalaya.ting.android.opensdk.b.c
                public void onError(int i, String str) {
                    if (activity.isFinishing()) {
                        return;
                    }
                    m mVar = m.this;
                    Activity activity2 = activity;
                    mVar.a(activity2, bVar, mVar.H(activity2), kVar, cVar);
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
            a(activity, bVar, H(activity), kVar, cVar);
        }
    }

    public void b(Activity activity, k kVar, i.c cVar) {
        Bitmap bitmapA = kVar.auJ;
        if (bitmapA == null) {
            return;
        }
        if (bitmapA.getByteCount() > 10485760) {
            bitmapA = com.ximalaya.ting.android.framework.g.c.a(bitmapA, 10240.0d);
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmapA.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        com.ximalaya.ting.android.shareservice.d.c cVar2 = new com.ximalaya.ting.android.shareservice.d.c(jp(kVar.ciL), 1);
        cVar2.r(bitmapA);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (byteArray.length > 32768) {
            cVar2.z(com.ximalaya.ting.android.framework.g.c.l(byteArray));
        } else {
            cVar2.z(byteArray);
        }
        ((j) com.ximalaya.ting.android.routeservice.a.arl().x(j.class)).share(kVar.ciL, activity, cVar2, cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Activity activity, com.ximalaya.ting.android.host.model.share.b bVar, byte[] bArr, k kVar, i.c cVar) {
        com.ximalaya.ting.android.shareservice.d.c cVar2;
        if (kVar == null) {
            return;
        }
        if (bArr == null) {
            bArr = H(activity);
        }
        int i = kVar.ciK;
        if (i == 11 && kVar.ciz != null && kVar.ciz.isPaid()) {
            i = 32;
        }
        bVar.shareFrom = i;
        ciT = bVar;
        switch (i) {
            case 11:
            case 15:
            case 21:
            case 32:
            case 37:
            case 53:
                cVar2 = new com.ximalaya.ting.android.shareservice.d.c(jp(kVar.ciL), 0);
                if (bVar.url != null) {
                    cVar2.mx(bVar.url);
                }
                if (bVar.audioUrl != null) {
                    cVar2.mn(bVar.audioUrl);
                } else if (kVar.audioUrl != null) {
                    cVar2.mn(kVar.audioUrl);
                }
                cVar2.setTitle(bVar.title);
                cVar2.setDescription(bVar.content);
                cVar2.setContent(bVar.content);
                break;
            case 12:
            case 13:
            case 14:
            case 16:
            case 18:
            case 19:
            case 20:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 34:
            case 36:
            case 42:
            case 43:
            case 47:
            case 51:
                com.ximalaya.ting.android.shareservice.d.c cVar3 = new com.ximalaya.ting.android.shareservice.d.c(jp(kVar.ciL), 3);
                if (i == 26) {
                    cVar3.setTitle(kVar.ciJ);
                } else {
                    cVar3.setTitle(bVar.title);
                }
                if (i == 20) {
                    cVar3.setDescription(bVar.subtitle);
                } else {
                    cVar3.setDescription(bVar.content);
                    cVar3.setContent(bVar.content);
                }
                if (bVar.url != null) {
                    cVar3.my(bVar.url);
                } else {
                    cVar3.my("http://www.ximalaya.com/");
                }
                cVar2 = cVar3;
                break;
            case 17:
            case 33:
            case 35:
            case 38:
            case 39:
            case 40:
            case 41:
            case 44:
            case 45:
            case 46:
            case 49:
            case 50:
            case 52:
            default:
                cVar2 = new com.ximalaya.ting.android.shareservice.d.c(jp(kVar.ciL), 3);
                cVar2.setTitle(bVar.title);
                cVar2.setDescription(bVar.content);
                if (bVar.url != null) {
                    cVar2.my(bVar.url);
                } else {
                    cVar2.my("http://www.ximalaya.com/");
                }
                break;
            case 48:
                cVar2 = new com.ximalaya.ting.android.shareservice.d.c(jp(kVar.ciL), 5);
                if (!TextUtils.isEmpty(bVar.title)) {
                    cVar2.setTitle(bVar.title);
                }
                if (!TextUtils.isEmpty(bVar.content)) {
                    cVar2.setDescription(bVar.content);
                }
                if (bVar.url != null) {
                    cVar2.my(bVar.url);
                } else {
                    cVar2.my("http://www.ximalaya.com/");
                }
                if (!TextUtils.isEmpty(bVar.miniProgramId)) {
                    cVar2.mz(bVar.miniProgramId);
                }
                if (!TextUtils.isEmpty(bVar.miniProgramPath)) {
                    cVar2.setPath(bVar.miniProgramPath);
                }
                cVar2.mY(bVar.miniProgramType);
                break;
        }
        if (bArr.length > 32768) {
            cVar2.z(com.ximalaya.ting.android.framework.g.c.l(bArr));
        } else {
            cVar2.z(bArr);
        }
        ((j) com.ximalaya.ting.android.routeservice.a.arl().x(j.class)).share(kVar.ciL, activity, cVar2, cVar);
    }
}
