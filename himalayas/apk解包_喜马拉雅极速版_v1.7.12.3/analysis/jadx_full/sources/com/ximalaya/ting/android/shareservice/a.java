package com.ximalaya.ting.android.shareservice;

import android.app.Activity;
import com.ximalaya.ting.android.shareservice.base.IShareDstType;
import com.ximalaya.ting.android.shareservice.base.IShareResultCallBack;
import com.ximalaya.ting.android.shareservice.base.ShareFailMsg;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements IShareDstType {
    private IShareResultCallBack cXo;
    protected d cXp;
    private String enName;
    private int iconResId;
    private int index;
    private String title;

    protected abstract void T(Activity activity);

    public a(IShareDstType.IShareTypeEnum iShareTypeEnum) {
        this(iShareTypeEnum.getTitle(), iShareTypeEnum.getIndex(), iShareTypeEnum.getIconResId(), iShareTypeEnum.getEnName());
    }

    public a(String str, int i, int i2, String str2) {
        this.cXo = null;
        this.title = str;
        this.index = i;
        this.iconResId = i2;
        this.enName = str2;
    }

    @Override // com.ximalaya.ting.android.shareservice.base.IShareDstType
    public void shareSuccess() {
        IShareResultCallBack iShareResultCallBack = this.cXo;
        if (iShareResultCallBack != null) {
            iShareResultCallBack.onShareSuccess();
        }
    }

    @Override // com.ximalaya.ting.android.shareservice.base.IShareDstType
    public void shareFail(ShareFailMsg shareFailMsg) {
        IShareResultCallBack iShareResultCallBack = this.cXo;
        if (iShareResultCallBack != null) {
            iShareResultCallBack.onShareFail(shareFailMsg);
        }
    }

    @Override // com.ximalaya.ting.android.shareservice.base.IShareDstType
    public void doShareAction(Activity activity, d dVar, IShareResultCallBack iShareResultCallBack) {
        if (activity == null || activity.isFinishing()) {
            shareFail(new ShareFailMsg(6, "无效的参数！"));
            return;
        }
        this.cXp = dVar;
        this.cXo = iShareResultCallBack;
        T(activity);
    }

    @Override // com.ximalaya.ting.android.shareservice.base.IShareDstType
    public void releaseData() {
        this.cXo = null;
        this.cXp = null;
    }

    public int hashCode() {
        String str = this.enName;
        if (str == null) {
            return 0;
        }
        return 629 + str.hashCode();
    }

    public boolean equals(Object obj) {
        return obj != null && (obj instanceof a) && this.enName.equals(((a) obj).enName);
    }

    public String getTitle() {
        return this.title;
    }

    public int getIndex() {
        return this.index;
    }

    public int getIconResId() {
        return this.iconResId;
    }

    public String getEnName() {
        return this.enName;
    }
}
