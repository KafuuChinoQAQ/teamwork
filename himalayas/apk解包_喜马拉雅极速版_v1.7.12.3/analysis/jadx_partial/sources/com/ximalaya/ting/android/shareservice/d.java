package com.ximalaya.ting.android.shareservice;

import android.graphics.Bitmap;
import android.os.Bundle;
import com.ximalaya.ting.android.shareservice.base.ISDKShareLifeCycleListener;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public class d implements Serializable {
    private int cXA;
    private byte[] cXB;
    private ISDKShareLifeCycleListener cXC;
    private String content;
    private String description;
    private String shareUrl;
    private byte[] thumbData;
    private String title;

    public String getShareUrl() {
        return this.shareUrl;
    }

    public void setShareUrl(String str) {
        this.shareUrl = str;
    }

    public byte[] ary() {
        return this.cXB;
    }

    public void y(byte[] bArr) {
        this.cXB = bArr;
    }

    public byte[] arz() {
        return this.thumbData;
    }

    public void z(byte[] bArr) {
        this.thumbData = bArr;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String getContent() {
        return this.content;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public String getDescription() {
        return this.description;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public int arA() {
        return this.cXA;
    }

    public void mX(int i) {
        this.cXA = i;
    }

    public ISDKShareLifeCycleListener arB() {
        return this.cXC;
    }

    public void a(ISDKShareLifeCycleListener iSDKShareLifeCycleListener) {
        this.cXC = iSDKShareLifeCycleListener;
    }

    public static class c extends d {
        private String audioUrl;
        private int cXD;
        private Bitmap cXF;
        private int miniprogramType;
        private String musicUrl;
        private String path;
        private String userName;
        private String webpageUrl;

        public c(int i, int i2) {
            this.cXD = i;
            mX(i2);
        }

        public int arC() {
            return this.cXD;
        }

        public String aqY() {
            return this.audioUrl;
        }

        public void mn(String str) {
            this.audioUrl = str;
        }

        public String arE() {
            return this.musicUrl;
        }

        public void mx(String str) {
            this.musicUrl = str;
        }

        public String arF() {
            return this.webpageUrl;
        }

        public void my(String str) {
            this.webpageUrl = str;
        }

        public Bitmap arG() {
            return this.cXF;
        }

        public void r(Bitmap bitmap) {
            this.cXF = bitmap;
        }

        public String getUserName() {
            return this.userName;
        }

        public void mz(String str) {
            this.userName = str;
        }

        public String getPath() {
            return this.path;
        }

        public void setPath(String str) {
            this.path = str;
        }

        public int arH() {
            return this.miniprogramType;
        }

        public void mY(int i) {
            this.miniprogramType = i;
        }
    }

    public static class a extends d {
        private Bundle bundle;
        private int cXD;

        public a(int i) {
            this.cXD = i;
        }

        public int arC() {
            return this.cXD;
        }

        public Bundle getBundle() {
            return this.bundle;
        }

        public void setBundle(Bundle bundle) {
            this.bundle = bundle;
        }
    }

    public static class b extends d implements Serializable {
        private String cXE;

        public String arD() {
            return this.cXE;
        }

        public void mw(String str) {
            this.cXE = str;
        }
    }
}
