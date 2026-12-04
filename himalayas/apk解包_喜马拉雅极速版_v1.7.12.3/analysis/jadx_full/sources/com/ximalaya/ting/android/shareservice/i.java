package com.ximalaya.ting.android.shareservice;

import android.app.Activity;
import com.tencent.mm.opensdk.modelmsg.SendMessageToWX;
import com.tencent.mm.opensdk.modelmsg.WXImageObject;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.modelmsg.WXMiniProgramObject;
import com.tencent.mm.opensdk.modelmsg.WXMusicObject;
import com.tencent.mm.opensdk.modelmsg.WXWebpageObject;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;
import com.ximalaya.ting.android.shareservice.base.IShareDstType;
import com.ximalaya.ting.android.shareservice.base.ShareFailMsg;

/* JADX INFO: loaded from: classes2.dex */
public class i extends a {
    public i(IShareDstType.IShareTypeEnum iShareTypeEnum) {
        super(iShareTypeEnum);
    }

    @Override // com.ximalaya.ting.android.shareservice.a
    public void T(Activity activity) {
        boolean zIsWXAppInstalled;
        d.c cVar = (d.c) this.cXp;
        WXMediaMessage.IMediaObject iMediaObjectA = a(cVar);
        if (iMediaObjectA == null) {
            shareFail(new ShareFailMsg(6, "暂时不支持此类型的分享！"));
            return;
        }
        final IWXAPI iwxapiCreateWXAPI = WXAPIFactory.createWXAPI(activity.getApplicationContext(), com.ximalaya.ting.android.wxcallback.wxsharelogin.a.WEIXIN_APP_ID, false);
        iwxapiCreateWXAPI.registerApp(com.ximalaya.ting.android.wxcallback.wxsharelogin.a.WEIXIN_APP_ID);
        try {
            zIsWXAppInstalled = iwxapiCreateWXAPI.isWXAppInstalled();
        } catch (Exception e) {
            e.printStackTrace();
            zIsWXAppInstalled = true;
        }
        if (!zIsWXAppInstalled) {
            shareFail(new ShareFailMsg(6, "请安装微信"));
            return;
        }
        WXMediaMessage wXMediaMessage = new WXMediaMessage();
        wXMediaMessage.mediaObject = iMediaObjectA;
        wXMediaMessage.title = cVar.getTitle();
        wXMediaMessage.thumbData = cVar.arz();
        wXMediaMessage.description = cVar.getDescription();
        SendMessageToWX.Req req = new SendMessageToWX.Req();
        req.message = wXMediaMessage;
        if (cVar.arC() == 0) {
            req.scene = 0;
            req.transaction = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT;
        } else {
            req.scene = 1;
            req.transaction = "1";
        }
        com.ximalaya.ting.android.wxcallback.wxsharelogin.c.arR().a(new com.ximalaya.ting.android.wxcallback.wxsharelogin.e(req.transaction) { // from class: com.ximalaya.ting.android.shareservice.i.1
            @Override // com.ximalaya.ting.android.wxcallback.wxsharelogin.b
            public void a(boolean z, String str, int i) {
                ShareFailMsg shareFailMsg;
                if (z) {
                    i.this.shareSuccess();
                    return;
                }
                try {
                    if (!iwxapiCreateWXAPI.isWXAppSupportAPI()) {
                        i.this.shareFail(new ShareFailMsg(6, "微信版本过低"));
                        return;
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                if (i == -2) {
                    shareFailMsg = new ShareFailMsg(2, "分享取消");
                } else {
                    if (str == null) {
                        str = "分享失败，请稍后尝试！";
                    }
                    shareFailMsg = new ShareFailMsg(6, str);
                }
                i.this.shareFail(shareFailMsg);
            }
        });
        if (iwxapiCreateWXAPI.sendReq(req)) {
            return;
        }
        shareFail(new ShareFailMsg(6, "分享失败，请稍后尝试！"));
    }

    private WXMediaMessage.IMediaObject a(d.c cVar) {
        if (cVar.arA() == 0) {
            WXMusicObject wXMusicObject = new WXMusicObject();
            wXMusicObject.musicUrl = cVar.arE();
            wXMusicObject.musicDataUrl = cVar.aqY();
            return wXMusicObject;
        }
        if (cVar.arA() == 3) {
            WXWebpageObject wXWebpageObject = new WXWebpageObject();
            wXWebpageObject.webpageUrl = cVar.arF();
            return wXWebpageObject;
        }
        if (cVar.arA() == 1) {
            return new WXImageObject(cVar.arG());
        }
        if (cVar.arA() != 5) {
            return null;
        }
        WXMiniProgramObject wXMiniProgramObject = new WXMiniProgramObject();
        wXMiniProgramObject.webpageUrl = cVar.arF();
        wXMiniProgramObject.userName = cVar.getUserName();
        wXMiniProgramObject.path = cVar.getPath();
        wXMiniProgramObject.miniprogramType = cVar.arH();
        return wXMiniProgramObject;
    }
}
