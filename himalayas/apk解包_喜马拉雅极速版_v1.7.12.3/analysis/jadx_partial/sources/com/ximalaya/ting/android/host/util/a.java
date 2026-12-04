package com.ximalaya.ting.android.host.util;

import com.ximalaya.ting.android.host.model.album.AlbumM;

/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.util.a$a, reason: collision with other inner class name */
    private enum EnumC0256a {
        NONE(0, -1),
        VIP_TAG(16, com.ximalaya.ting.android.host.a.d.host_album_vip_free_87_48);

        private int clP;
        private int clQ;

        EnumC0256a(int i, int i2) {
            this.clP = i;
            this.clQ = i2;
        }

        EnumC0256a a(EnumC0256a enumC0256a) {
            return kO(enumC0256a.clP | this.clP);
        }

        private EnumC0256a kO(int i) {
            for (EnumC0256a enumC0256a : values()) {
                if (enumC0256a.clP == i) {
                    return enumC0256a;
                }
            }
            return NONE;
        }

        public int Zj() {
            return this.clQ;
        }
    }

    public static int e(AlbumM albumM) {
        if (albumM == null) {
            return -1;
        }
        boolean z = true;
        if (albumM.getVipFreeType() != 1 && !albumM.isVipFree()) {
            z = false;
        }
        return l(z, albumM.isPaid());
    }

    public static int l(boolean z, boolean z2) {
        EnumC0256a enumC0256aA = EnumC0256a.NONE;
        if (z) {
            enumC0256aA = enumC0256aA.a(EnumC0256a.VIP_TAG);
        }
        if (enumC0256aA != null) {
            return enumC0256aA.Zj();
        }
        return -1;
    }
}
