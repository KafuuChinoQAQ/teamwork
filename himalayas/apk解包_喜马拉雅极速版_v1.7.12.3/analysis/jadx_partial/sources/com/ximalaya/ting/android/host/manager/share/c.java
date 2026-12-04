package com.ximalaya.ting.android.host.manager.share;

import com.tencent.smtt.sdk.TbsVideoCacheTask;
import com.ximalaya.ting.android.shareservice.base.IShareDstType;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    public static final int cht = com.ximalaya.ting.android.host.a.d.ic_launcher;
    public static final int chu = com.ximalaya.ting.android.host.a.d.ic_launcher;
    public static final int chv = com.ximalaya.ting.android.host.a.d.ic_launcher;
    public static final int chw = com.ximalaya.ting.android.host.a.d.ic_launcher;
    public static final int chx = com.ximalaya.ting.android.host.a.d.ic_launcher;
    public static final int chy = com.ximalaya.ting.android.host.a.d.ic_launcher;
    public static final int chz = com.ximalaya.ting.android.host.a.d.ic_launcher;
    public static final int chA = com.ximalaya.ting.android.host.a.d.ic_launcher;
    public static final int chB = com.ximalaya.ting.android.host.a.d.ic_launcher;
    public static final int chC = com.ximalaya.ting.android.host.a.d.ic_launcher;
    public static final int chD = com.ximalaya.ting.android.host.a.d.ic_launcher;

    public enum a implements IShareDstType.IShareTypeEnum {
        TYPE_XM_GROUP(c.cht, "群组", 6, "xmGroup"),
        TYPE_TING_CIRCLE(c.chu, "我的动态", 7, "tingZone"),
        TYPE_QR(c.chv, "生成海报", 11, "qrcode"),
        TYPE_LINK(c.chw, "复制链接", 9, TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL),
        TYPE_DINGDING(c.chx, "钉钉", 5, "dingTalk"),
        TYPE_COMMUNITY(c.chy, "圈子", 10, "community"),
        TYPE_ADD_TO_DESKTOP(c.chB, "添加到桌面", 12, "add_to_desktop"),
        TYPE_MORE(c.chA, "更多", 13, "more"),
        TYPE_WEIKE_QR(c.chz, "邀请卡", -1, "weike_qrcode"),
        TYPE_DOWNLOAD(c.chC, "下载视频", 14, "download"),
        TYPE_SAVE_LOCAL(c.chD, "保存到本地", 15, "save_to_local");

        public String enName;
        public int iconResId;
        public int index;
        public String title;

        a(int i, String str, int i2, String str2) {
            this.iconResId = i;
            this.title = str;
            this.index = i2;
            this.enName = str2;
        }

        @Override // com.ximalaya.ting.android.shareservice.base.IShareDstType.IShareTypeEnum
        public int getIndex() {
            return this.index;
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
        public String getEnName() {
            return this.enName;
        }
    }
}
