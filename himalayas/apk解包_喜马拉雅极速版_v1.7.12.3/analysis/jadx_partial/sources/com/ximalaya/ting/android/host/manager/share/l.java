package com.ximalaya.ting.android.host.manager.share;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;

/* JADX INFO: loaded from: classes2.dex */
public class l {
    /* JADX INFO: Access modifiers changed from: private */
    public byte[] G(Activity activity) {
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(activity.getResources(), com.ximalaya.ting.android.host.a.d.host_news_ximalaya);
        if (bitmapDecodeResource.getByteCount() > 1048576) {
            return com.ximalaya.ting.android.framework.g.c.n(com.ximalaya.ting.android.framework.g.c.a(bitmapDecodeResource, 1024.0d));
        }
        return com.ximalaya.ting.android.framework.g.c.n(bitmapDecodeResource);
    }

    public void a(Activity activity, com.ximalaya.ting.android.host.model.share.b bVar, k kVar, i.c cVar) {
        String strReplace;
        byte[] bArrN;
        com.ximalaya.ting.android.shareservice.d.b bVar2 = new com.ximalaya.ting.android.shareservice.d.b();
        if (kVar.auJ != null) {
            if (kVar.ciK == 33 || kVar.ciK == 45) {
                if (kVar.auJ.getByteCount() > 1048576) {
                    bArrN = com.ximalaya.ting.android.framework.g.c.n(com.ximalaya.ting.android.framework.g.c.a(kVar.auJ, 1024.0d));
                } else {
                    bArrN = com.ximalaya.ting.android.framework.g.c.n(kVar.auJ);
                }
                bVar2.y(bArrN);
                bVar2.mX(1);
                a(activity, kVar, bVar2, cVar);
                return;
            }
            return;
        }
        bVar2.mX(3);
        if (!TextUtils.isEmpty(bVar.content) && !TextUtils.isEmpty(bVar.url) && bVar.content.contains(bVar.url) && com.ximalaya.ting.android.host.util.a.h.ar(activity, "com.sina.weibo")) {
            strReplace = bVar.content.replace(bVar.url, "");
        } else {
            strReplace = bVar.content;
        }
        if ("VideoDubAudition".equals(kVar.ciP)) {
            if (!TextUtils.isEmpty(bVar.url)) {
                strReplace = strReplace + bVar.url;
            } else {
                bVar2.setShareUrl("http://www.ximalaya.com/");
            }
            bVar2.setContent(strReplace);
        } else {
            bVar2.setContent(strReplace);
            if (bVar.url == null) {
                bVar2.setShareUrl("http://www.ximalaya.com/");
            } else {
                bVar2.setShareUrl(bVar.url);
            }
        }
        bVar2.mw(bVar.content);
        if (TextUtils.isEmpty(bVar.picUrl)) {
            bVar2.z(G(activity));
            a(activity, kVar, bVar2, cVar);
        } else {
            a(activity, bVar, kVar, bVar2, cVar);
        }
    }

    public void a(Activity activity, k kVar, i.c cVar) {
        byte[] bArrN;
        com.ximalaya.ting.android.shareservice.d.b bVar = new com.ximalaya.ting.android.shareservice.d.b();
        if (kVar.auJ != null) {
            if (kVar.ciK == 33 || kVar.ciK == 45) {
                if (kVar.auJ.getByteCount() > 1048576) {
                    bArrN = com.ximalaya.ting.android.framework.g.c.n(com.ximalaya.ting.android.framework.g.c.a(kVar.auJ, 1024.0d));
                } else {
                    bArrN = com.ximalaya.ting.android.framework.g.c.n(kVar.auJ);
                }
                bVar.y(bArrN);
                bVar.mX(1);
                a(activity, kVar, bVar, cVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Activity activity, k kVar, com.ximalaya.ting.android.shareservice.d.b bVar, i.c cVar) {
        ((j) com.ximalaya.ting.android.routeservice.a.arl().x(j.class)).share(kVar.ciL, activity, bVar, cVar);
    }

    private void a(final Activity activity, com.ximalaya.ting.android.host.model.share.b bVar, final k kVar, final com.ximalaya.ting.android.shareservice.d.b bVar2, final i.c cVar) {
        try {
            CommonRequestM.getImageBytesByUrl(bVar.picUrl, new com.ximalaya.ting.android.opensdk.b.c<byte[]>() { // from class: com.ximalaya.ting.android.host.manager.share.l.1
                @Override // com.ximalaya.ting.android.opensdk.b.c
                /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
                public void onSuccess(byte[] bArr) {
                    if (bArr == null) {
                        bVar2.z(l.this.G(activity));
                    } else if (bArr.length > 32768) {
                        bVar2.z(com.ximalaya.ting.android.framework.g.c.l(bArr));
                    } else {
                        bVar2.z(bArr);
                    }
                    l.this.a(activity, kVar, bVar2, cVar);
                }

                @Override // com.ximalaya.ting.android.opensdk.b.c
                public void onError(int i, String str) {
                    bVar2.z(l.this.G(activity));
                    l.this.a(activity, kVar, bVar2, cVar);
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
            bVar2.z(G(activity));
            a(activity, kVar, bVar2, cVar);
        }
    }
}
