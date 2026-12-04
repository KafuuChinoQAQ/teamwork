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
import com.tencent.open.a.f;
import com.tencent.open.d.g;
import com.tencent.open.d.i;
import com.tencent.tauth.d;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b extends com.tencent.connect.common.a {
    private static final /* synthetic */ org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    public String bjG;
    private boolean c;
    private boolean d;
    private boolean e;
    private boolean f;

    static {
        ajc$preClinit();
    }

    private static /* synthetic */ void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("ProGuard", b.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.tencent.open.TDialog", "", "", "", "void"), 336);
    }

    public b(Context context, com.tencent.connect.b.b bVar) {
        super(bVar);
        this.bjG = "";
        this.c = true;
        this.d = false;
        this.e = false;
        this.f = false;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public void d(final Activity activity, final Bundle bundle, final com.tencent.tauth.b bVar) {
        f.c("openSDK_LOG.QzoneShare", "shareToQzone() -- start");
        if (bundle == null) {
            bVar.a(new d(-6, "传入参数不可以为空", null));
            f.e("openSDK_LOG.QzoneShare", "shareToQzone() params is null");
            com.tencent.open.b.d.FV().a(1, "SHARE_CHECK_SDK", "1000", this.bjs.getAppId(), String.valueOf(4), Long.valueOf(SystemClock.elapsedRealtime()), 0, 1, "传入参数不可以为空");
            return;
        }
        String string = bundle.getString(Message.TITLE);
        String string2 = bundle.getString("summary");
        String string3 = bundle.getString("targetUrl");
        ArrayList<String> stringArrayList = bundle.getStringArrayList("imageUrl");
        String strA = i.a(activity);
        if (strA == null) {
            strA = bundle.getString("appName");
        } else if (strA.length() > 20) {
            strA = strA.substring(0, 20) + "...";
        }
        int i = bundle.getInt("req_type");
        if (i == 1) {
            this.bjG = "1";
        } else {
            switch (i) {
                case 5:
                    this.bjG = "2";
                    break;
                case 6:
                    this.bjG = "4";
                    break;
                default:
                    this.bjG = "1";
                    break;
            }
        }
        if (i == 1) {
            this.c = true;
            this.d = false;
            this.e = true;
            this.f = false;
        } else {
            switch (i) {
                case 5:
                    bVar.a(new d(-5, "请选择支持的分享类型", null));
                    f.e("openSDK_LOG.QzoneShare", "shareToQzone() error--end请选择支持的分享类型");
                    com.tencent.open.b.d.FV().a(1, "SHARE_CHECK_SDK", "1000", this.bjs.getAppId(), String.valueOf(4), Long.valueOf(SystemClock.elapsedRealtime()), 0, 1, "shareToQzone() 请选择支持的分享类型");
                    return;
                case 6:
                    if (i.O(activity, "5.0.0")) {
                        bVar.a(new d(-15, "手Q版本过低，应用分享只支持手Q5.0及其以上版本", null));
                        f.e("openSDK_LOG.QzoneShare", "-->shareToQzone, app share is not support below qq5.0.");
                        com.tencent.open.b.d.FV().a(1, "SHARE_CHECK_SDK", "1000", this.bjs.getAppId(), String.valueOf(4), Long.valueOf(SystemClock.elapsedRealtime()), 0, 1, "shareToQzone, app share is not support below qq5.0.");
                        return;
                    }
                    string3 = String.format("http://fusion.qq.com/cgi-bin/qzapps/unified_jump?appid=%1$s&from=%2$s&isOpenAppID=1", this.bjs.getAppId(), "mqq");
                    bundle.putString("targetUrl", string3);
                    break;
                default:
                    if (i.e(string) && i.e(string2)) {
                        if (stringArrayList != null && stringArrayList.size() != 0) {
                            this.c = false;
                        } else {
                            string = "来自" + strA + "的分享";
                            this.c = true;
                        }
                    } else {
                        this.c = true;
                    }
                    this.d = false;
                    this.e = true;
                    this.f = false;
                    break;
            }
        }
        if (!i.b() && i.O(activity, "4.5.0")) {
            bVar.a(new d(-6, "分享图片失败，检测不到SD卡!", null));
            f.e("openSDK_LOG.QzoneShare", "shareToQzone() sdcard is null--end");
            com.tencent.open.b.d.FV().a(1, "SHARE_CHECK_SDK", "1000", this.bjs.getAppId(), String.valueOf(4), Long.valueOf(SystemClock.elapsedRealtime()), 0, 1, "分享图片失败，检测不到SD卡!");
            return;
        }
        if (this.c) {
            if (TextUtils.isEmpty(string3)) {
                bVar.a(new d(-5, "targetUrl为必填项，请补充后分享", null));
                f.e("openSDK_LOG.QzoneShare", "shareToQzone() targetUrl null error--end");
                com.tencent.open.b.d.FV().a(1, "SHARE_CHECK_SDK", "1000", this.bjs.getAppId(), String.valueOf(4), Long.valueOf(SystemClock.elapsedRealtime()), 0, 1, "targetUrl为必填项，请补充后分享");
                return;
            } else if (!i.ex(string3)) {
                bVar.a(new d(-5, "targetUrl有误", null));
                f.e("openSDK_LOG.QzoneShare", "shareToQzone() targetUrl error--end");
                com.tencent.open.b.d.FV().a(1, "SHARE_CHECK_SDK", "1000", this.bjs.getAppId(), String.valueOf(4), Long.valueOf(SystemClock.elapsedRealtime()), 0, 1, "targetUrl有误");
                return;
            }
        }
        if (this.d) {
            bundle.putString(Message.TITLE, "");
            bundle.putString("summary", "");
        } else if (this.e && i.e(string)) {
            bVar.a(new d(-6, "title不能为空!", null));
            f.e("openSDK_LOG.QzoneShare", "shareToQzone() title is null--end");
            com.tencent.open.b.d.FV().a(1, "SHARE_CHECK_SDK", "1000", this.bjs.getAppId(), String.valueOf(4), Long.valueOf(SystemClock.elapsedRealtime()), 0, 1, "shareToQzone() title is null");
            return;
        } else {
            if (!i.e(string) && string.length() > 200) {
                bundle.putString(Message.TITLE, i.b(string, 200, null, null));
            }
            if (!i.e(string2) && string2.length() > 600) {
                bundle.putString("summary", i.b(string2, 600, null, null));
            }
        }
        if (!TextUtils.isEmpty(strA)) {
            bundle.putString("appName", strA);
        }
        if (stringArrayList == null || (stringArrayList != null && stringArrayList.size() == 0)) {
            if (this.f) {
                bVar.a(new d(-6, "纯图分享，imageUrl 不能为空", null));
                f.e("openSDK_LOG.QzoneShare", "shareToQzone() imageUrl is null -- end");
                com.tencent.open.b.d.FV().a(1, "SHARE_CHECK_SDK", "1000", this.bjs.getAppId(), String.valueOf(4), Long.valueOf(SystemClock.elapsedRealtime()), 0, 1, "shareToQzone() imageUrl is null");
                return;
            }
        } else {
            int i2 = 0;
            while (i2 < stringArrayList.size()) {
                String str = stringArrayList.get(i2);
                if (!i.ex(str) && !i.ey(str)) {
                    stringArrayList.remove(i2);
                    i2--;
                }
                i2++;
            }
            if (stringArrayList.size() == 0) {
                bVar.a(new d(-6, "非法的图片地址!", null));
                f.e("openSDK_LOG.QzoneShare", "shareToQzone() MSG_PARAM_IMAGE_URL_FORMAT_ERROR--end");
                com.tencent.open.b.d.FV().a(1, "SHARE_CHECK_SDK", "1000", this.bjs.getAppId(), String.valueOf(4), Long.valueOf(SystemClock.elapsedRealtime()), 0, 1, "shareToQzone() 非法的图片地址!");
                return;
            }
            bundle.putStringArrayList("imageUrl", stringArrayList);
        }
        if (!i.O(activity, "4.6.0")) {
            f.c("openSDK_LOG.QzoneShare", "shareToQzone() qqver greater than 4.6.0");
            c.a(activity, stringArrayList, new com.tencent.open.d.c() { // from class: com.tencent.connect.c.b.1
                @Override // com.tencent.open.d.c
                public void a(int i3, String str2) {
                    bVar.a(new d(-6, "非法的图片地址!", null));
                }

                @Override // com.tencent.open.d.c
                public void a(int i3, ArrayList<String> arrayList) {
                    if (i3 == 0) {
                        bundle.putStringArrayList("imageUrl", arrayList);
                    }
                    b.this.b(activity, bundle, bVar);
                }
            });
        } else if (g.c(activity, "4.2.0") >= 0 && g.c(activity, "4.6.0") < 0) {
            f.d("openSDK_LOG.QzoneShare", "shareToQzone() qqver between 4.2.0 and 4.6.0, will use qqshare");
            a aVar = new a(activity, this.bjs);
            if (stringArrayList != null && stringArrayList.size() > 0) {
                String str2 = stringArrayList.get(0);
                if (i == 5 && !i.ey(str2)) {
                    bVar.a(new d(-6, "手Q版本过低，纯图分享不支持网路图片", null));
                    f.e("openSDK_LOG.QzoneShare", "shareToQzone()手Q版本过低，纯图分享不支持网路图片");
                    com.tencent.open.b.d.FV().a(1, "SHARE_CHECK_SDK", "1000", this.bjs.getAppId(), String.valueOf(4), Long.valueOf(SystemClock.elapsedRealtime()), 0, 1, "shareToQzone()手Q版本过低，纯图分享不支持网路图片");
                    return;
                }
                bundle.putString("imageLocalUrl", str2);
            }
            if (!i.O(activity, "4.5.0")) {
                bundle.putInt("cflag", 1);
            }
            aVar.a(activity, bundle, bVar);
        } else {
            f.d("openSDK_LOG.QzoneShare", "shareToQzone() qqver below 4.2.0, will show download dialog");
            com.tencent.open.a aVar2 = new com.tencent.open.a(activity, "", a(""), null, this.bjs);
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, aVar2);
            try {
                aVar2.show();
                PluginAgent.aspectOf().afterDialogShow(aVarA);
            } catch (Throwable th) {
                PluginAgent.aspectOf().afterDialogShow(aVarA);
                throw th;
            }
        }
        f.c("openSDK_LOG.QzoneShare", "shareToQzone() --end");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Activity activity, Bundle bundle, com.tencent.tauth.b bVar) {
        f.c("openSDK_LOG.QzoneShare", "doshareToQzone() --start");
        StringBuffer stringBuffer = new StringBuffer("mqqapi://share/to_qzone?src_type=app&version=1&file_type=news");
        ArrayList<String> stringArrayList = bundle.getStringArrayList("imageUrl");
        String string = bundle.getString(Message.TITLE);
        String string2 = bundle.getString("summary");
        String string3 = bundle.getString("targetUrl");
        String string4 = bundle.getString("audio_url");
        int i = bundle.getInt("req_type", 1);
        String string5 = bundle.getString("appName");
        int i2 = bundle.getInt("cflag", 0);
        String string6 = bundle.getString("share_qq_ext_str");
        String string7 = "";
        try {
            Bundle bundle2 = bundle.getBundle("extMap");
            if (bundle2 != null) {
                Set<String> setKeySet = bundle2.keySet();
                JSONObject jSONObject = new JSONObject();
                for (String str : setKeySet) {
                    jSONObject.put(str, bundle2.get(str));
                }
                if (setKeySet.size() > 0) {
                    string7 = jSONObject.toString();
                }
            }
        } catch (Exception e) {
            f.b("openSDK_LOG.QzoneShare", "ShareToQzone()  --error parse extmap", e);
        }
        String appId = this.bjs.getAppId();
        String openId = this.bjs.getOpenId();
        f.a("openSDK_LOG.QzoneShare", "openId:" + openId);
        if (stringArrayList != null) {
            StringBuffer stringBuffer2 = new StringBuffer();
            int size = stringArrayList.size() <= 9 ? stringArrayList.size() : 9;
            int i3 = 0;
            while (i3 < size) {
                ArrayList<String> arrayList = stringArrayList;
                stringBuffer2.append(URLEncoder.encode(stringArrayList.get(i3)));
                if (i3 != size - 1) {
                    stringBuffer2.append(";");
                }
                i3++;
                stringArrayList = arrayList;
            }
            stringBuffer.append("&image_url=" + Base64.encodeToString(i.i(stringBuffer2.toString()), 2));
        }
        if (!TextUtils.isEmpty(string)) {
            stringBuffer.append("&title=" + Base64.encodeToString(i.i(string), 2));
        }
        if (!TextUtils.isEmpty(string2)) {
            stringBuffer.append("&description=" + Base64.encodeToString(i.i(string2), 2));
        }
        if (!TextUtils.isEmpty(appId)) {
            stringBuffer.append("&share_id=" + appId);
        }
        if (!TextUtils.isEmpty(string3)) {
            stringBuffer.append("&url=" + Base64.encodeToString(i.i(string3), 2));
        }
        if (!TextUtils.isEmpty(string5)) {
            stringBuffer.append("&app_name=" + Base64.encodeToString(i.i(string5), 2));
        }
        if (!i.e(openId)) {
            stringBuffer.append("&open_id=" + Base64.encodeToString(i.i(openId), 2));
        }
        if (!i.e(string4)) {
            stringBuffer.append("&audioUrl=" + Base64.encodeToString(i.i(string4), 2));
        }
        stringBuffer.append("&req_type=" + Base64.encodeToString(i.i(String.valueOf(i)), 2));
        if (!i.e(string6)) {
            stringBuffer.append("&share_qq_ext_str=" + Base64.encodeToString(i.i(string6), 2));
        }
        if (!TextUtils.isEmpty(string7)) {
            stringBuffer.append("&share_qzone_ext_str=" + Base64.encodeToString(i.i(string7), 2));
        }
        stringBuffer.append("&cflag=" + Base64.encodeToString(i.i(String.valueOf(i2)), 2));
        f.a("openSDK_LOG.QzoneShare", "doshareToQzone, url: " + stringBuffer.toString());
        com.tencent.connect.a.a.a(com.tencent.open.d.d.a(), this.bjs, "requireApi", "shareToNativeQQ");
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(stringBuffer.toString()));
        intent.putExtra("pkg_name", activity.getPackageName());
        if (i.O(activity, "4.6.0")) {
            if (a(intent)) {
                com.tencent.connect.common.b.FN().a(11104, bVar);
                a(activity, intent, 11104);
            }
            f.c("openSDK_LOG.QzoneShare", "doShareToQzone() -- QQ Version is < 4.6.0");
        } else {
            f.c("openSDK_LOG.QzoneShare", "doShareToQzone() -- QQ Version is > 4.6.0");
            if (com.tencent.connect.common.b.FN().a("shareToQzone", bVar) != null) {
                f.c("openSDK_LOG.QzoneShare", "doShareToQzone() -- do listener onCancel()");
            }
            if (a(intent)) {
                a(activity, 10104, intent, false);
            }
        }
        if (a(intent)) {
            com.tencent.open.b.d.FV().a(this.bjs.getOpenId(), this.bjs.getAppId(), "ANDROIDQQ.SHARETOQZ.XX", "11", Event.VALUE_TYPE_SOURCE_MODULE, com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT, this.bjG, com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT, "1", com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
            com.tencent.open.b.d.FV().a(0, "SHARE_CHECK_SDK", "1000", this.bjs.getAppId(), String.valueOf(4), Long.valueOf(SystemClock.elapsedRealtime()), 0, 1, "");
        } else {
            com.tencent.open.b.d.FV().a(this.bjs.getOpenId(), this.bjs.getAppId(), "ANDROIDQQ.SHARETOQZ.XX", "11", Event.VALUE_TYPE_SOURCE_MODULE, "1", this.bjG, com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT, "1", com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
            com.tencent.open.b.d.FV().a(1, "SHARE_CHECK_SDK", "1000", this.bjs.getAppId(), String.valueOf(4), Long.valueOf(SystemClock.elapsedRealtime()), 0, 1, "hasActivityForIntent fail");
        }
        f.c("openSDK_LOG", "doShareToQzone() --end");
    }
}
