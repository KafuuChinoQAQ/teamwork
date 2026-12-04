package com.ximalaya.ting.android.host.model.e;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    public static final int SUCCESS = 0;
    private String msg;
    private int ret = -1;

    public int getRet() {
        return this.ret;
    }

    public void setRet(int i) {
        this.ret = i;
    }

    public String getMsg() {
        return this.msg;
    }

    public void setMsg(String str) {
        this.msg = str;
    }

    public String toString() {
        return "BaseModel [ret=" + this.ret + ", msg=" + this.msg + "]";
    }
}
