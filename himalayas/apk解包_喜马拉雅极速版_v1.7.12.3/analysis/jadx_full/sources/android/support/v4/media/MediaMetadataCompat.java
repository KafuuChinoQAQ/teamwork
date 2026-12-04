package android.support.v4.media;

import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class MediaMetadataCompat implements Parcelable {
    public static final Parcelable.Creator<MediaMetadataCompat> CREATOR;
    static final android.support.v4.f.a<String, Integer> Jc = new android.support.v4.f.a<>();
    private static final String[] PREFERRED_BITMAP_ORDER;
    private static final String[] PREFERRED_DESCRIPTION_ORDER;
    private static final String[] PREFERRED_URI_ORDER;
    private static final String TAG = "MediaMetadata";
    final Bundle Jd;
    private MediaDescriptionCompat mDescription;
    private Object mMetadataObj;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    static {
        Jc.put("android.media.metadata.TITLE", 1);
        Jc.put("android.media.metadata.ARTIST", 1);
        Jc.put("android.media.metadata.DURATION", 0);
        Jc.put("android.media.metadata.ALBUM", 1);
        Jc.put("android.media.metadata.AUTHOR", 1);
        Jc.put("android.media.metadata.WRITER", 1);
        Jc.put("android.media.metadata.COMPOSER", 1);
        Jc.put("android.media.metadata.COMPILATION", 1);
        Jc.put("android.media.metadata.DATE", 1);
        Jc.put("android.media.metadata.YEAR", 0);
        Jc.put("android.media.metadata.GENRE", 1);
        Jc.put("android.media.metadata.TRACK_NUMBER", 0);
        Jc.put("android.media.metadata.NUM_TRACKS", 0);
        Jc.put("android.media.metadata.DISC_NUMBER", 0);
        Jc.put("android.media.metadata.ALBUM_ARTIST", 1);
        Jc.put("android.media.metadata.ART", 2);
        Jc.put("android.media.metadata.ART_URI", 1);
        Jc.put("android.media.metadata.ALBUM_ART", 2);
        Jc.put("android.media.metadata.ALBUM_ART_URI", 1);
        Jc.put("android.media.metadata.USER_RATING", 3);
        Jc.put("android.media.metadata.RATING", 3);
        Jc.put("android.media.metadata.DISPLAY_TITLE", 1);
        Jc.put("android.media.metadata.DISPLAY_SUBTITLE", 1);
        Jc.put("android.media.metadata.DISPLAY_DESCRIPTION", 1);
        Jc.put("android.media.metadata.DISPLAY_ICON", 2);
        Jc.put("android.media.metadata.DISPLAY_ICON_URI", 1);
        Jc.put("android.media.metadata.MEDIA_ID", 1);
        Jc.put("android.media.metadata.BT_FOLDER_TYPE", 0);
        Jc.put("android.media.metadata.MEDIA_URI", 1);
        Jc.put("android.media.metadata.ADVERTISEMENT", 0);
        Jc.put("android.media.metadata.DOWNLOAD_STATUS", 0);
        PREFERRED_DESCRIPTION_ORDER = new String[]{"android.media.metadata.TITLE", "android.media.metadata.ARTIST", "android.media.metadata.ALBUM", "android.media.metadata.ALBUM_ARTIST", "android.media.metadata.WRITER", "android.media.metadata.AUTHOR", "android.media.metadata.COMPOSER"};
        PREFERRED_BITMAP_ORDER = new String[]{"android.media.metadata.DISPLAY_ICON", "android.media.metadata.ART", "android.media.metadata.ALBUM_ART"};
        PREFERRED_URI_ORDER = new String[]{"android.media.metadata.DISPLAY_ICON_URI", "android.media.metadata.ART_URI", "android.media.metadata.ALBUM_ART_URI"};
        CREATOR = new Parcelable.Creator<MediaMetadataCompat>() { // from class: android.support.v4.media.MediaMetadataCompat.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
            public MediaMetadataCompat createFromParcel(Parcel parcel) {
                return new MediaMetadataCompat(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: bt, reason: merged with bridge method [inline-methods] */
            public MediaMetadataCompat[] newArray(int i) {
                return new MediaMetadataCompat[i];
            }
        };
    }

    MediaMetadataCompat(Parcel parcel) {
        this.Jd = parcel.readBundle();
        this.Jd.setClassLoader(MediaMetadataCompat.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeBundle(this.Jd);
    }

    public static MediaMetadataCompat R(Object obj) {
        if (obj == null || Build.VERSION.SDK_INT < 21) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        f.a(obj, parcelObtain, 0);
        parcelObtain.setDataPosition(0);
        MediaMetadataCompat mediaMetadataCompatCreateFromParcel = CREATOR.createFromParcel(parcelObtain);
        parcelObtain.recycle();
        mediaMetadataCompatCreateFromParcel.mMetadataObj = obj;
        return mediaMetadataCompatCreateFromParcel;
    }
}
