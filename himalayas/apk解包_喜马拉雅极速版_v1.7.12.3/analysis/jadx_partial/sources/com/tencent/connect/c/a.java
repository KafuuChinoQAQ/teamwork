package com.tencent.connect.c;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import com.coloros.mcssdk.mode.Message;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.open.a.f;
import com.tencent.open.d.i;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.tauth.d;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class a extends com.tencent.connect.common.a {
    private static final /* synthetic */ org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    public String bjC;

    static {
        ajc$preClinit();
    }

    private static /* synthetic */ void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("ProGuard", a.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.tencent.open.TDialog", "", "", "", "void"), TbsListener.ErrorCode.DEXOPT_EXCEPTION);
    }

    public a(Context context, com.tencent.connect.b.b bVar) {
        super(bVar);
        this.bjC = "";
    }

    public void a(Activity activity, Bundle bundle, com.tencent.tauth.b bVar) {
        f.c("openSDK_LOG.QQShare", "shareToQQ() -- start.");
        String string = bundle.getString("imageUrl");
        String string2 = bundle.getString(Message.TITLE);
        String string3 = bundle.getString("summary");
        String string4 = bundle.getString("targetUrl");
        String string5 = bundle.getString("imageLocalUrl");
        int i = bundle.getInt("req_type", 1);
        f.c("openSDK_LOG.QQShare", "shareToQQ -- type: " + i);
        switch (i) {
            case 1:
                this.bjC = "1";
                break;
            case 2:
                this.bjC = Event.VALUE_TYPE_SOURCE_MODULE;
                break;
            case 5:
                this.bjC = "2";
                break;
            case 6:
                this.bjC = "4";
                break;
        }
        if (i == 6) {
            if (i.T(activity, "5.0.0")) {
                bVar.a(new d(-15, "手Q版本过低，应用分享只支持手Q5.0及其以上版本", null));
                f.e("openSDK_LOG.QQShare", "shareToQQ, app share is not support below qq5.0.");
                com.tencent.open.b.d.FV().a(1, "SHARE_CHECK_SDK", "1000", this.bjs.getAppId(), String.valueOf(0), Long.valueOf(SystemClock.elapsedRealtime()), 0, 1, "shareToQQ, app share is not support below qq5.0.");
                return;
            }
            string4 = String.format("http://fusion.qq.com/cgi-bin/qzapps/unified_jump?appid=%1$s&from=%2$s&isOpenAppID=1", this.bjs.getAppId(), "mqq");
            bundle.putString("targetUrl", string4);
        }
        if (!i.b() && i.T(activity, "4.5.0")) {
            bVar.a(new d(-6, "分享图片失败，检测不到SD卡!", null));
            f.e("openSDK_LOG.QQShare", "shareToQQ sdcard is null--end");
            com.tencent.open.b.d.FV().a(1, "SHARE_CHECK_SDK", "1000", this.bjs.getAppId(), String.valueOf(0), Long.valueOf(SystemClock.elapsedRealtime()), 0, 1, "shareToQQ sdcard is null");
            return;
        }
        if (i == 5) {
            if (i.T(activity, "4.3.0")) {
                bVar.a(new d(-6, "低版本手Q不支持该项功能!", null));
                f.e("openSDK_LOG.QQShare", "shareToQQ, version below 4.3 is not support.");
                com.tencent.open.b.d.FV().a(1, "SHARE_CHECK_SDK", "1000", this.bjs.getAppId(), String.valueOf(0), Long.valueOf(SystemClock.elapsedRealtime()), 0, 1, "shareToQQ, version below 4.3 is not support.");
                return;
            } else if (!i.ey(string5)) {
                bVar.a(new d(-6, "非法的图片地址!", null));
                f.e("openSDK_LOG.QQShare", "shareToQQ -- error: 非法的图片地址!");
                com.tencent.open.b.d.FV().a(1, "SHARE_CHECK_SDK", "1000", this.bjs.getAppId(), String.valueOf(0), Long.valueOf(SystemClock.elapsedRealtime()), 0, 1, "非法的图片地址!");
                return;
            }
        }
        if (i != 5) {
            if (TextUtils.isEmpty(string4) || (!string4.startsWith("http://") && !string4.startsWith("https://"))) {
                bVar.a(new d(-6, "传入参数有误!", null));
                f.e("openSDK_LOG.QQShare", "shareToQQ, targetUrl is empty or illegal..");
                com.tencent.open.b.d.FV().a(1, "SHARE_CHECK_SDK", "1000", this.bjs.getAppId(), String.valueOf(0), Long.valueOf(SystemClock.elapsedRealtime()), 0, 1, "shareToQQ, targetUrl is empty or illegal..");
                return;
            } else if (TextUtils.isEmpty(string2)) {
                bVar.a(new d(-6, "title不能为空!", null));
                f.e("openSDK_LOG.QQShare", "shareToQQ, title is empty.");
                com.tencent.open.b.d.FV().a(1, "SHARE_CHECK_SDK", "1000", this.bjs.getAppId(), String.valueOf(0), Long.valueOf(SystemClock.elapsedRealtime()), 0, 1, "shareToQQ, title is empty.");
                return;
            }
        }
        if (!TextUtils.isEmpty(string) && !string.startsWith("http://") && !string.startsWith("https://") && !new File(string).exists()) {
            bVar.a(new d(-6, "非法的图片地址!", null));
            f.e("openSDK_LOG.QQShare", "shareToQQ, image url is emprty or illegal.");
            com.tencent.open.b.d.FV().a(1, "SHARE_CHECK_SDK", "1000", this.bjs.getAppId(), String.valueOf(0), Long.valueOf(SystemClock.elapsedRealtime()), 0, 1, "shareToQQ, image url is emprty or illegal.");
            return;
        }
        if (!TextUtils.isEmpty(string2) && string2.length() > 128) {
            bundle.putString(Message.TITLE, i.b(string2, TbsListener.ErrorCode.DOWNLOAD_INTERRUPT, null, null));
        }
        if (!TextUtils.isEmpty(string3) && string3.length() > 512) {
            bundle.putString("summary", i.b(string3, WXMediaMessage.TITLE_LENGTH_LIMIT, null, null));
        }
        if (i.a(activity, bundle.getInt("cflag", 0) == 1)) {
            f.c("openSDK_LOG.QQShare", "shareToQQ, support share");
            b(activity, bundle, bVar);
        } else {
            try {
                f.d("openSDK_LOG.QQShare", "shareToQQ, don't support share, will show download dialog");
                com.tencent.open.a aVar = new com.tencent.open.a(activity, "", a(""), null, this.bjs);
                org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, aVar);
                try {
                    aVar.show();
                    PluginAgent.aspectOf().afterDialogShow(aVarA);
                } catch (Throwable th) {
                    PluginAgent.aspectOf().afterDialogShow(aVarA);
                    throw th;
                }
            } catch (RuntimeException e) {
                f.b("openSDK_LOG.QQShare", " shareToQQ, TDialog.show not in main thread", e);
                e.printStackTrace();
                bVar.a(new d(-6, "没有在主线程调用！", null));
            }
        }
        f.c("openSDK_LOG.QQShare", "shareToQQ() -- end.");
    }

    private void b(final Activity activity, final Bundle bundle, final com.tencent.tauth.b bVar) {
        f.c("openSDK_LOG.QQShare", "shareToMobileQQ() -- start.");
        String string = bundle.getString("imageUrl");
        final String string2 = bundle.getString(Message.TITLE);
        final String string3 = bundle.getString("summary");
        f.a("openSDK_LOG.QQShare", "shareToMobileQQ -- imageUrl: " + string);
        if (!TextUtils.isEmpty(string)) {
            if (i.ex(string)) {
                if (TextUtils.isEmpty(string2) && TextUtils.isEmpty(string3)) {
                    if (bVar != null) {
                        bVar.a(new d(-6, "分享图片失败，检测不到SD卡!", null));
                        f.e("openSDK_LOG.QQShare", "分享图片失败，检测不到SD卡!");
                    }
                    com.tencent.open.b.d.FV().a(1, "SHARE_CHECK_SDK", "1000", this.bjs.getAppId(), String.valueOf(0), Long.valueOf(SystemClock.elapsedRealtime()), 0, 1, "分享图片失败，检测不到SD卡!");
                    return;
                }
                if (!i.T(activity, "4.3.0")) {
                    c(activity, bundle, bVar);
                } else {
                    new com.tencent.open.d.b(activity).a(string, new com.tencent.open.d.c() { // from class: com.tencent.connect.c.a.1
                        @Override // com.tencent.open.d.c
                        public void a(int i, ArrayList<String> arrayList) {
                        }

                        @Override // com.tencent.open.d.c
                        public void a(int i, String str) {
                            if (i == 0) {
                                bundle.putString("imageLocalUrl", str);
                            } else if (TextUtils.isEmpty(string2) && TextUtils.isEmpty(string3)) {
                                com.tencent.tauth.b bVar2 = bVar;
                                if (bVar2 != null) {
                                    bVar2.a(new d(-6, "获取分享图片失败!", null));
                                    f.e("openSDK_LOG.QQShare", "shareToMobileQQ -- error: 获取分享图片失败!");
                                }
                                com.tencent.open.b.d.FV().a(1, "SHARE_CHECK_SDK", "1000", a.this.bjs.getAppId(), String.valueOf(0), Long.valueOf(SystemClock.elapsedRealtime()), 0, 1, "获取分享图片失败!");
                                return;
                            }
                            a.this.c(activity, bundle, bVar);
                        }
                    });
                }
            } else {
                bundle.putString("imageUrl", null);
                if (i.T(activity, "4.3.0")) {
                    f.b("openSDK_LOG.QQShare", "shareToMobileQQ -- QQ Version is < 4.3.0 ");
                    c(activity, bundle, bVar);
                } else {
                    f.b("openSDK_LOG.QQShare", "shareToMobileQQ -- QQ Version is > 4.3.0 ");
                    c.a(activity, string, new com.tencent.open.d.c() { // from class: com.tencent.connect.c.a.2
                        @Override // com.tencent.open.d.c
                        public void a(int i, ArrayList<String> arrayList) {
                        }

                        @Override // com.tencent.open.d.c
                        public void a(int i, String str) {
                            if (i == 0) {
                                bundle.putString("imageLocalUrl", str);
                            } else if (TextUtils.isEmpty(string2) && TextUtils.isEmpty(string3)) {
                                com.tencent.tauth.b bVar2 = bVar;
                                if (bVar2 != null) {
                                    bVar2.a(new d(-6, "获取分享图片失败!", null));
                                    f.e("openSDK_LOG.QQShare", "shareToMobileQQ -- error: 获取分享图片失败!");
                                }
                                com.tencent.open.b.d.FV().a(1, "SHARE_CHECK_SDK", "1000", a.this.bjs.getAppId(), String.valueOf(0), Long.valueOf(SystemClock.elapsedRealtime()), 0, 1, "获取分享图片失败!");
                                return;
                            }
                            a.this.c(activity, bundle, bVar);
                        }
                    });
                }
            }
        } else {
            c(activity, bundle, bVar);
        }
        f.c("openSDK_LOG.QQShare", "shareToMobileQQ() -- end");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(Activity activity, Bundle bundle, com.tencent.tauth.b bVar) {
        int i;
        f.c("openSDK_LOG.QQShare", "doShareToQQ() -- start");
        StringBuffer stringBuffer = new StringBuffer("mqqapi://share/to_fri?src_type=app&version=1&file_type=news");
        String string = bundle.getString("imageUrl");
        String string2 = bundle.getString(Message.TITLE);
        String string3 = bundle.getString("summary");
        String string4 = bundle.getString("targetUrl");
        String string5 = bundle.getString("audio_url");
        int i2 = bundle.getInt("req_type", 1);
        String string6 = bundle.getString("share_to_qq_ark_info");
        int i3 = bundle.getInt("cflag", 0);
        String string7 = bundle.getString("share_qq_ext_str");
        String strA = i.a(activity);
        String string8 = strA == null ? bundle.getString("appName") : strA;
        String string9 = bundle.getString("imageLocalUrl");
        String appId = this.bjs.getAppId();
        String openId = this.bjs.getOpenId();
        f.a("openSDK_LOG.QQShare", "doShareToQQ -- openid: " + openId);
        if (!TextUtils.isEmpty(string)) {
            stringBuffer.append("&image_url=" + Base64.encodeToString(i.i(string), 2));
        }
        if (!TextUtils.isEmpty(string9)) {
            stringBuffer.append("&file_data=" + Base64.encodeToString(i.i(string9), 2));
        }
        if (!TextUtils.isEmpty(string2)) {
            stringBuffer.append("&title=" + Base64.encodeToString(i.i(string2), 2));
        }
        if (!TextUtils.isEmpty(string3)) {
            stringBuffer.append("&description=" + Base64.encodeToString(i.i(string3), 2));
        }
        if (!TextUtils.isEmpty(appId)) {
            stringBuffer.append("&share_id=" + appId);
        }
        if (!TextUtils.isEmpty(string4)) {
            stringBuffer.append("&url=" + Base64.encodeToString(i.i(string4), 2));
        }
        if (!TextUtils.isEmpty(string8)) {
            if (string8.length() > 20) {
                string8 = string8.substring(0, 20) + "...";
            }
            stringBuffer.append("&app_name=" + Base64.encodeToString(i.i(string8), 2));
        }
        if (!TextUtils.isEmpty(openId)) {
            stringBuffer.append("&open_id=" + Base64.encodeToString(i.i(openId), 2));
        }
        if (!TextUtils.isEmpty(string5)) {
            stringBuffer.append("&audioUrl=" + Base64.encodeToString(i.i(string5), 2));
        }
        stringBuffer.append("&req_type=" + Base64.encodeToString(i.i(String.valueOf(i2)), 2));
        if (!TextUtils.isEmpty(string6)) {
            stringBuffer.append("&share_to_qq_ark_info=" + Base64.encodeToString(i.i(string6), 2));
        }
        if (!TextUtils.isEmpty(string7)) {
            stringBuffer.append("&share_qq_ext_str=" + Base64.encodeToString(i.i(string7), 2));
        }
        stringBuffer.append("&cflag=" + Base64.encodeToString(i.i(String.valueOf(i3)), 2));
        f.a("openSDK_LOG.QQShare", "doShareToQQ -- url: " + stringBuffer.toString());
        com.tencent.connect.a.a.a(com.tencent.open.d.d.a(), this.bjs, "requireApi", "shareToNativeQQ");
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(stringBuffer.toString()));
        intent.putExtra("pkg_name", activity.getPackageName());
        if (i.T(activity, "4.6.0")) {
            f.c("openSDK_LOG.QQShare", "doShareToQQ, qqver below 4.6.");
            if (a(intent)) {
                com.tencent.connect.common.b.FN().a(11103, bVar);
                a(activity, intent, 11103);
                i = 1;
            } else {
                i = 1;
            }
        } else {
            f.c("openSDK_LOG.QQShare", "doShareToQQ, qqver greater than 4.6.");
            if (com.tencent.connect.common.b.FN().a("shareToQQ", bVar) != null) {
                f.c("openSDK_LOG.QQShare", "doShareToQQ, last listener is not null, cancel it.");
            }
            if (a(intent)) {
                i = 1;
                a(activity, 10103, intent, true);
            } else {
                i = 1;
            }
        }
        String str = i3 == i ? "11" : "10";
        if (a(intent)) {
            com.tencent.open.b.d.FV().a(this.bjs.getOpenId(), this.bjs.getAppId(), "ANDROIDQQ.SHARETOQQ.XX", str, Event.VALUE_TYPE_SOURCE_MODULE, com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT, this.bjC, com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT, "1", com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
            com.tencent.open.b.d.FV().a(0, "SHARE_CHECK_SDK", "1000", this.bjs.getAppId(), String.valueOf(0), Long.valueOf(SystemClock.elapsedRealtime()), 0, 1, "");
        } else {
            com.tencent.open.b.d.FV().a(this.bjs.getOpenId(), this.bjs.getAppId(), "ANDROIDQQ.SHARETOQQ.XX", str, Event.VALUE_TYPE_SOURCE_MODULE, "1", this.bjC, com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT, "1", com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
            com.tencent.open.b.d.FV().a(1, "SHARE_CHECK_SDK", "1000", this.bjs.getAppId(), String.valueOf(0), Long.valueOf(SystemClock.elapsedRealtime()), 0, 1, "hasActivityForIntent fail");
        }
        f.c("openSDK_LOG.QQShare", "doShareToQQ() --end");
    }
}
