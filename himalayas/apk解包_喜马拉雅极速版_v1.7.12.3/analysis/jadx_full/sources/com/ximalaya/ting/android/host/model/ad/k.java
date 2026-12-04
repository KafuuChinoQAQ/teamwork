package com.ximalaya.ting.android.host.model.ad;

/* JADX INFO: loaded from: classes2.dex */
public class k extends com.ximalaya.ting.android.opensdk.model.xdcs.a {
    public static final String URLTYPE_SUBPRODUCT = "subProduct";
    public static final String URLTYPE_TRYSUBPRODUCT = "trySubProduct";
    private a props;

    public a getProps() {
        return this.props;
    }

    public void setProps(a aVar) {
        this.props = aVar;
    }

    public static class a {
        private String urlType;

        public String getUrlType() {
            return this.urlType;
        }

        public void setUrlType(String str) {
            this.urlType = str;
        }
    }
}
