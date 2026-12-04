package com.ximalaya.ting.android.host.model.m;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public class b implements Serializable {
    private static final long serialVersionUID = -7188270558443739436L;
    private String imageId;
    private boolean isSelected = false;
    private String path;
    private String thumbPath;

    public String getImageId() {
        return this.imageId;
    }

    public void setImageId(String str) {
        this.imageId = str;
    }

    public String getPath() {
        return this.path;
    }

    public void setPath(String str) {
        this.path = str;
    }

    public boolean isSelected() {
        return this.isSelected;
    }

    public void setSelected(boolean z) {
        this.isSelected = z;
    }

    public String getThumbPath() {
        return this.thumbPath;
    }

    public void setThumbPath(String str) {
        this.thumbPath = str;
    }

    public int hashCode() {
        String str = this.imageId;
        int iHashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
        String str2 = this.path;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.thumbPath;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        String str = this.imageId;
        if (str == null) {
            if (bVar.imageId != null) {
                return false;
            }
        } else if (!str.equals(bVar.imageId)) {
            return false;
        }
        String str2 = this.path;
        if (str2 == null) {
            if (bVar.path != null) {
                return false;
            }
        } else if (!str2.equals(bVar.path)) {
            return false;
        }
        String str3 = this.thumbPath;
        if (str3 == null) {
            if (bVar.thumbPath != null) {
                return false;
            }
        } else if (!str3.equals(bVar.thumbPath)) {
            return false;
        }
        return true;
    }
}
