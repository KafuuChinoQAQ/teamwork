package com.ximalaya.ting.android.host.model.ad;

/* JADX INFO: loaded from: classes2.dex */
public class p {
    public static String CONTENT_TYPE_ALBUM = "album";
    public static String CONTENT_TYPE_CATEGORY = "category";
    public static String CONTENT_TYPE_LISTEN = "special";
    public static String CONTENT_TYPE_METADATA = "metadata";
    public static String CONTENT_TYPE_SOUND = "track";
    private a content;
    private String iting;
    private String pic;
    private String subTitle;
    private String title;
    private String type;

    public String getType() {
        return this.type;
    }

    public void setType(String str) {
        this.type = str;
    }

    public String getIting() {
        return this.iting;
    }

    public void setIting(String str) {
        this.iting = str;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String getSubTitle() {
        return this.subTitle;
    }

    public void setSubTitle(String str) {
        this.subTitle = str;
    }

    public a getContent() {
        return this.content;
    }

    public void setContent(a aVar) {
        this.content = aVar;
    }

    public String getPic() {
        return this.pic;
    }

    public void setPic(String str) {
        this.pic = str;
    }

    public class a {
        private int categoryId;
        private String metadatas;

        public a() {
        }

        public int getCategoryId() {
            return this.categoryId;
        }

        public void setCategoryId(int i) {
            this.categoryId = i;
        }

        public String getMetadatas() {
            return this.metadatas;
        }

        public void setMetadatas(String str) {
            this.metadatas = str;
        }
    }

    public boolean isSoundType() {
        return CONTENT_TYPE_SOUND.equals(this.type);
    }

    public boolean isAlbumType() {
        return CONTENT_TYPE_ALBUM.equals(this.type);
    }

    public boolean isListenType() {
        return CONTENT_TYPE_LISTEN.equals(this.type) || CONTENT_TYPE_METADATA.equals(this.type) || CONTENT_TYPE_CATEGORY.equals(this.type);
    }
}
