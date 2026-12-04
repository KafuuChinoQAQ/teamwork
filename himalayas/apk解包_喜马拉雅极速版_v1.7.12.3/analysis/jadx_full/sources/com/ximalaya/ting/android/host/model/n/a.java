package com.ximalaya.ting.android.host.model.n;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class a extends com.ximalaya.ting.android.host.model.e.a {
    public static final int TYPE_COMMENT = 1;
    public static final int TYPE_GROUP_NOTICE = 4;
    public static final int TYPE_GROUP_TOPIC = 5;
    public static final int TYPE_TINGYOU = 2;
    public static final int TYPE_WENDA = 3;
    public List<C0251a> previewMsgs;

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.model.n.a$a, reason: collision with other inner class name */
    public static class C0251a {
        public String itingUrl;
        public String msgContent;
        public String msgLogo;
        public String msgTitle;
        public int msgType;
        public long timeline;
        public int unreadCount;
    }
}
