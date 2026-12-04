package com.sina.weibo.sdk.web.b;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.coloros.mcssdk.mode.CommandMessage;
import com.coloros.mcssdk.mode.Message;
import com.sina.weibo.sdk.api.ImageObject;
import com.sina.weibo.sdk.api.TextObject;
import com.sina.weibo.sdk.api.WebpageObject;
import com.sina.weibo.sdk.api.WeiboMultiMessage;
import com.sina.weibo.sdk.auth.AuthInfo;
import com.sina.weibo.sdk.b.k;
import com.sina.weibo.sdk.net.WeiboParameters;
import com.sina.weibo.sdk.network.IRequestService;
import com.sina.weibo.sdk.network.impl.RequestParam;
import com.sina.weibo.sdk.network.impl.RequestService;
import com.sina.weibo.sdk.network.target.SimpleTarget;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class d extends b {
    private WeiboMultiMessage aYH;
    private String aYI;
    private byte[] aYJ;
    private String aYK;
    private String aYh;
    private String packageName;
    private String token;

    public d() {
    }

    public d(Context context) {
        this.context = context;
    }

    public d(AuthInfo authInfo, com.sina.weibo.sdk.web.b bVar, String str, int i, String str2, String str3, Context context) {
        super(authInfo, bVar, str, i, str2, str3, context);
    }

    @Override // com.sina.weibo.sdk.web.b.b
    public boolean Bg() {
        byte[] bArr = this.aYJ;
        if (bArr == null || bArr.length <= 0) {
            return super.Bg();
        }
        return true;
    }

    @Override // com.sina.weibo.sdk.web.b.b
    public void a(final b.a aVar) {
        super.a(aVar);
        new WeiboParameters(Bi().getAuthInfo().getAppKey());
        String str = new String(this.aYJ);
        IRequestService requestService = RequestService.getInstance();
        RequestParam.Builder builder = new RequestParam.Builder(this.context);
        builder.setShortUrl("http://service.weibo.com/share/mobilesdk_uppic.php");
        builder.addPostParam("img", str);
        builder.addPostParam(CommandMessage.APP_KEY, Bi().getAuthInfo().getAppKey());
        requestService.asyncRequest(builder.build(), new SimpleTarget() { // from class: com.sina.weibo.sdk.web.b.d.1
            @Override // com.sina.weibo.sdk.network.target.SimpleTarget
            public void onSuccess(String str2) {
                com.sina.weibo.sdk.web.a aVarCN = com.sina.weibo.sdk.web.a.cN(str2);
                if (aVarCN != null && aVarCN.getCode() == 1 && !TextUtils.isEmpty(aVarCN.AU())) {
                    d.this.aYh = aVarCN.AU();
                    b.a aVar2 = aVar;
                    if (aVar2 != null) {
                        aVar2.onComplete(d.this.aYh);
                        return;
                    }
                    return;
                }
                b.a aVar3 = aVar;
                if (aVar3 != null) {
                    aVar3.cQ("upload pic fail");
                }
            }

            @Override // com.sina.weibo.sdk.network.target.Target
            public void onFailure(Exception exc) {
                b.a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.cQ("upload pic fail");
                }
            }
        });
    }

    @Override // com.sina.weibo.sdk.web.b.b
    protected void v(Bundle bundle) {
        WeiboMultiMessage weiboMultiMessage = this.aYH;
        if (weiboMultiMessage != null) {
            weiboMultiMessage.toBundle(bundle);
        }
        bundle.putString("token", this.token);
        bundle.putString("packageName", this.packageName);
        bundle.putString("hashKey", this.aYK);
    }

    @Override // com.sina.weibo.sdk.web.b.b
    protected void w(Bundle bundle) {
        this.aYH = new WeiboMultiMessage();
        this.aYH.toObject(bundle);
        this.token = bundle.getString("token");
        this.packageName = bundle.getString("packageName");
        this.aYK = bundle.getString("hashKey");
        Bj();
    }

    @Override // com.sina.weibo.sdk.web.b.b
    public String Bh() {
        String appKey = Bi().getAuthInfo().getAppKey();
        Uri.Builder builderBuildUpon = Uri.parse("http://service.weibo.com/share/mobilesdk.php").buildUpon();
        builderBuildUpon.appendQueryParameter(Message.TITLE, this.aYI);
        builderBuildUpon.appendQueryParameter(com.ximalaya.ting.android.hybridview.e.a.cHK, "0041005000");
        if (!TextUtils.isEmpty(appKey)) {
            builderBuildUpon.appendQueryParameter("source", appKey);
        }
        if (!TextUtils.isEmpty(this.token)) {
            builderBuildUpon.appendQueryParameter("access_token", this.token);
        }
        if (this.context != null) {
            String strJ = k.J(this.context, appKey);
            if (!TextUtils.isEmpty(strJ)) {
                builderBuildUpon.appendQueryParameter("aid", strJ);
            }
        }
        if (!TextUtils.isEmpty(this.packageName)) {
            builderBuildUpon.appendQueryParameter("packagename", this.packageName);
        }
        if (!TextUtils.isEmpty(this.aYK)) {
            builderBuildUpon.appendQueryParameter("key_hash", this.aYK);
        }
        if (!TextUtils.isEmpty(this.aYh)) {
            builderBuildUpon.appendQueryParameter("picinfo", this.aYh);
        }
        builderBuildUpon.appendQueryParameter("luicode", "10000360");
        builderBuildUpon.appendQueryParameter("lfid", "OP_" + appKey);
        return builderBuildUpon.build().toString();
    }

    public void a(WeiboMultiMessage weiboMultiMessage) {
        this.aYH = weiboMultiMessage;
    }

    public void setToken(String str) {
        this.token = str;
    }

    public void cT(String str) {
        this.aYK = str;
    }

    public void setPackageName(String str) {
        this.packageName = str;
    }

    private void Bj() {
        StringBuilder sb = new StringBuilder();
        if (this.aYH.textObject instanceof TextObject) {
            sb.append(this.aYH.textObject.text + " ");
        }
        if (this.aYH.mediaObject != null && (this.aYH.mediaObject instanceof WebpageObject) && !TextUtils.isEmpty(this.aYH.mediaObject.actionUrl)) {
            sb.append(this.aYH.mediaObject.actionUrl);
        }
        if (this.aYH.imageObject instanceof ImageObject) {
            ImageObject imageObject = this.aYH.imageObject;
            d(imageObject.imagePath, imageObject.imageData);
        }
        this.aYI = sb.toString();
    }

    private void d(String str, byte[] bArr) {
        FileInputStream fileInputStream;
        try {
            if (!TextUtils.isEmpty(str)) {
                File file = new File(str);
                if (file.exists() && file.canRead() && file.length() > 0) {
                    byte[] bArr2 = new byte[(int) file.length()];
                    try {
                        fileInputStream = new FileInputStream(file);
                        try {
                            fileInputStream.read(bArr2);
                            this.aYJ = com.sina.weibo.sdk.b.b.h(bArr2);
                            try {
                                fileInputStream.close();
                                return;
                            } catch (Exception unused) {
                                return;
                            }
                        } catch (IOException unused2) {
                            if (fileInputStream != null) {
                                fileInputStream.close();
                            }
                            if (bArr != null) {
                                return;
                            } else {
                                return;
                            }
                        } catch (Throwable th) {
                            th = th;
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (Exception unused3) {
                                }
                            }
                            throw th;
                        }
                    } catch (IOException unused4) {
                        fileInputStream = null;
                    } catch (Throwable th2) {
                        th = th2;
                        fileInputStream = null;
                    }
                }
            }
        } catch (SecurityException | Exception unused5) {
        }
        if (bArr != null || bArr.length <= 0) {
            return;
        }
        this.aYJ = com.sina.weibo.sdk.b.b.h(bArr);
    }
}
