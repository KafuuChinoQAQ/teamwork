package android.support.v4.media;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class MediaDescriptionCompat implements Parcelable {
    public static final Parcelable.Creator<MediaDescriptionCompat> CREATOR = new Parcelable.Creator<MediaDescriptionCompat>() { // from class: android.support.v4.media.MediaDescriptionCompat.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public MediaDescriptionCompat createFromParcel(Parcel parcel) {
            if (Build.VERSION.SDK_INT < 21) {
                return new MediaDescriptionCompat(parcel);
            }
            return MediaDescriptionCompat.I(d.r(parcel));
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: bs, reason: merged with bridge method [inline-methods] */
        public MediaDescriptionCompat[] newArray(int i) {
            return new MediaDescriptionCompat[i];
        }
    };
    private final CharSequence mDescription;
    private Object mDescriptionObj;
    private final Bundle mExtras;
    private final Bitmap mIcon;
    private final Uri mIconUri;
    private final String mMediaId;
    private final Uri mMediaUri;
    private final CharSequence mSubtitle;
    private final CharSequence mTitle;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    MediaDescriptionCompat(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.mMediaId = str;
        this.mTitle = charSequence;
        this.mSubtitle = charSequence2;
        this.mDescription = charSequence3;
        this.mIcon = bitmap;
        this.mIconUri = uri;
        this.mExtras = bundle;
        this.mMediaUri = uri2;
    }

    MediaDescriptionCompat(Parcel parcel) {
        this.mMediaId = parcel.readString();
        this.mTitle = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.mSubtitle = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.mDescription = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.mIcon = (Bitmap) parcel.readParcelable(null);
        this.mIconUri = (Uri) parcel.readParcelable(null);
        this.mExtras = parcel.readBundle();
        this.mMediaUri = (Uri) parcel.readParcelable(null);
    }

    public String getMediaId() {
        return this.mMediaId;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (Build.VERSION.SDK_INT < 21) {
            parcel.writeString(this.mMediaId);
            TextUtils.writeToParcel(this.mTitle, parcel, i);
            TextUtils.writeToParcel(this.mSubtitle, parcel, i);
            TextUtils.writeToParcel(this.mDescription, parcel, i);
            parcel.writeParcelable(this.mIcon, i);
            parcel.writeParcelable(this.mIconUri, i);
            parcel.writeBundle(this.mExtras);
            parcel.writeParcelable(this.mMediaUri, i);
            return;
        }
        d.a(gO(), parcel, i);
    }

    public String toString() {
        return ((Object) this.mTitle) + ", " + ((Object) this.mSubtitle) + ", " + ((Object) this.mDescription);
    }

    public Object gO() {
        if (this.mDescriptionObj != null || Build.VERSION.SDK_INT < 21) {
            return this.mDescriptionObj;
        }
        Object objNewInstance = d.a.newInstance();
        d.a.e(objNewInstance, this.mMediaId);
        d.a.a(objNewInstance, this.mTitle);
        d.a.b(objNewInstance, this.mSubtitle);
        d.a.c(objNewInstance, this.mDescription);
        d.a.a(objNewInstance, this.mIcon);
        d.a.a(objNewInstance, this.mIconUri);
        Bundle bundle = this.mExtras;
        if (Build.VERSION.SDK_INT < 23 && this.mMediaUri != null) {
            if (bundle == null) {
                bundle = new Bundle();
                bundle.putBoolean("android.support.v4.media.description.NULL_BUNDLE_FLAG", true);
            }
            bundle.putParcelable("android.support.v4.media.description.MEDIA_URI", this.mMediaUri);
        }
        d.a.a(objNewInstance, bundle);
        if (Build.VERSION.SDK_INT >= 23) {
            e.a.b(objNewInstance, this.mMediaUri);
        }
        this.mDescriptionObj = d.a.P(objNewInstance);
        return this.mDescriptionObj;
    }

    public static MediaDescriptionCompat I(Object obj) {
        Bundle bundle = null;
        if (obj == null || Build.VERSION.SDK_INT < 21) {
            return null;
        }
        a aVar = new a();
        aVar.ag(d.J(obj));
        aVar.l(d.K(obj));
        aVar.m(d.L(obj));
        aVar.n(d.M(obj));
        aVar.e(d.N(obj));
        aVar.f(d.O(obj));
        Bundle bundleD = d.D(obj);
        Uri uri = bundleD == null ? null : (Uri) bundleD.getParcelable("android.support.v4.media.description.MEDIA_URI");
        if (uri == null) {
            bundle = bundleD;
        } else if (!bundleD.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") || bundleD.size() != 2) {
            bundleD.remove("android.support.v4.media.description.MEDIA_URI");
            bundleD.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
            bundle = bundleD;
        }
        aVar.p(bundle);
        if (uri != null) {
            aVar.g(uri);
        } else if (Build.VERSION.SDK_INT >= 23) {
            aVar.g(e.Q(obj));
        }
        MediaDescriptionCompat mediaDescriptionCompatGP = aVar.gP();
        mediaDescriptionCompatGP.mDescriptionObj = obj;
        return mediaDescriptionCompatGP;
    }

    public static final class a {
        private CharSequence mDescription;
        private Bundle mExtras;
        private Bitmap mIcon;
        private Uri mIconUri;
        private String mMediaId;
        private Uri mMediaUri;
        private CharSequence mSubtitle;
        private CharSequence mTitle;

        public a ag(String str) {
            this.mMediaId = str;
            return this;
        }

        public a l(CharSequence charSequence) {
            this.mTitle = charSequence;
            return this;
        }

        public a m(CharSequence charSequence) {
            this.mSubtitle = charSequence;
            return this;
        }

        public a n(CharSequence charSequence) {
            this.mDescription = charSequence;
            return this;
        }

        public a e(Bitmap bitmap) {
            this.mIcon = bitmap;
            return this;
        }

        public a f(Uri uri) {
            this.mIconUri = uri;
            return this;
        }

        public a p(Bundle bundle) {
            this.mExtras = bundle;
            return this;
        }

        public a g(Uri uri) {
            this.mMediaUri = uri;
            return this;
        }

        public MediaDescriptionCompat gP() {
            return new MediaDescriptionCompat(this.mMediaId, this.mTitle, this.mSubtitle, this.mDescription, this.mIcon, this.mIconUri, this.mExtras, this.mMediaUri);
        }
    }
}
