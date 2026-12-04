package com.ximalaya.ting.android.shareservice.base;

import android.app.Activity;
import com.ximalaya.ting.android.shareservice.b;
import com.ximalaya.ting.android.shareservice.d;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public interface IShareDstType extends Serializable {
    public static final String SHARE_TYPE_QQ = "qq";
    public static final String SHARE_TYPE_QZONE = "qzone";
    public static final String SHARE_TYPE_SINA_WB = "tSina";
    public static final String SHARE_TYPE_WX_CIRCLE = "weixinGroup";
    public static final String SHARE_TYPE_WX_FRIEND = "weixin";

    public interface IShareTypeEnum {
        String getEnName();

        int getIconResId();

        int getIndex();

        String getTitle();
    }

    void doShareAction(Activity activity, d dVar, IShareResultCallBack iShareResultCallBack);

    void releaseData();

    void shareFail(ShareFailMsg shareFailMsg);

    void shareSuccess();

    public enum CommonShareType implements IShareTypeEnum {
        TYPE_WX_CIRCLE(b.a.share_sv_main_share_weixin_circle, "微信朋友圈", 1, IShareDstType.SHARE_TYPE_WX_CIRCLE),
        TYPE_WX(b.a.share_sv_main_share_weixin, "微信好友", 2, IShareDstType.SHARE_TYPE_WX_FRIEND),
        TYPE_SINA_WB(b.a.share_sv_main_share_weibo, "新浪微博", 3, IShareDstType.SHARE_TYPE_SINA_WB),
        TYPE_QQ(b.a.share_sv_main_share_qq_friend, "QQ好友", 4, IShareDstType.SHARE_TYPE_QQ),
        TYPE_QZONE(b.a.share_sv_main_share_qq_zone, "QQ空间", 5, IShareDstType.SHARE_TYPE_QZONE);

        public String enName;
        public int iconResId;
        public int index;
        public String title;

        CommonShareType(int i, String str, int i2, String str2) {
            this.iconResId = i;
            this.title = str;
            this.index = i2;
            this.enName = str2;
        }

        @Override // com.ximalaya.ting.android.shareservice.base.IShareDstType.IShareTypeEnum
        public int getIconResId() {
            return this.iconResId;
        }

        @Override // com.ximalaya.ting.android.shareservice.base.IShareDstType.IShareTypeEnum
        public String getTitle() {
            return this.title;
        }

        @Override // com.ximalaya.ting.android.shareservice.base.IShareDstType.IShareTypeEnum
        public int getIndex() {
            return this.index;
        }

        @Override // com.ximalaya.ting.android.shareservice.base.IShareDstType.IShareTypeEnum
        public String getEnName() {
            return this.enName;
        }

        public void setIconResId(int i) {
            this.iconResId = i;
        }

        public void setTitle(String str) {
            this.title = str;
        }

        public void setIndex(int i) {
            this.index = i;
        }

        public void setEnName(String str) {
            this.enName = str;
        }
    }
}
