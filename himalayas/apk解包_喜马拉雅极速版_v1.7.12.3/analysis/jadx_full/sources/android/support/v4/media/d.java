package android.support.v4.media;

import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
class d {
    public static String J(Object obj) {
        return ((MediaDescription) obj).getMediaId();
    }

    public static CharSequence K(Object obj) {
        return ((MediaDescription) obj).getTitle();
    }

    public static CharSequence L(Object obj) {
        return ((MediaDescription) obj).getSubtitle();
    }

    public static CharSequence M(Object obj) {
        return ((MediaDescription) obj).getDescription();
    }

    public static Bitmap N(Object obj) {
        return ((MediaDescription) obj).getIconBitmap();
    }

    public static Uri O(Object obj) {
        return ((MediaDescription) obj).getIconUri();
    }

    public static Bundle D(Object obj) {
        return ((MediaDescription) obj).getExtras();
    }

    public static void a(Object obj, Parcel parcel, int i) {
        ((MediaDescription) obj).writeToParcel(parcel, i);
    }

    public static Object r(Parcel parcel) {
        return MediaDescription.CREATOR.createFromParcel(parcel);
    }

    static class a {
        public static Object newInstance() {
            return new MediaDescription.Builder();
        }

        public static void e(Object obj, String str) {
            ((MediaDescription.Builder) obj).setMediaId(str);
        }

        public static void a(Object obj, CharSequence charSequence) {
            ((MediaDescription.Builder) obj).setTitle(charSequence);
        }

        public static void b(Object obj, CharSequence charSequence) {
            ((MediaDescription.Builder) obj).setSubtitle(charSequence);
        }

        public static void c(Object obj, CharSequence charSequence) {
            ((MediaDescription.Builder) obj).setDescription(charSequence);
        }

        public static void a(Object obj, Bitmap bitmap) {
            ((MediaDescription.Builder) obj).setIconBitmap(bitmap);
        }

        public static void a(Object obj, Uri uri) {
            ((MediaDescription.Builder) obj).setIconUri(uri);
        }

        public static void a(Object obj, Bundle bundle) {
            ((MediaDescription.Builder) obj).setExtras(bundle);
        }

        public static Object P(Object obj) {
            return ((MediaDescription.Builder) obj).build();
        }
    }
}
