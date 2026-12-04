package android.support.v4.media.session;

import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class PlaybackStateCompat implements Parcelable {
    public static final Parcelable.Creator<PlaybackStateCompat> CREATOR = new Parcelable.Creator<PlaybackStateCompat>() { // from class: android.support.v4.media.session.PlaybackStateCompat.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public PlaybackStateCompat createFromParcel(Parcel parcel) {
            return new PlaybackStateCompat(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: bE, reason: merged with bridge method [inline-methods] */
        public PlaybackStateCompat[] newArray(int i) {
            return new PlaybackStateCompat[i];
        }
    };
    private static final int KEYCODE_MEDIA_PAUSE = 127;
    private static final int KEYCODE_MEDIA_PLAY = 126;
    final long JI;
    final long JJ;
    final float JK;
    final long JL;
    final int JM;
    final CharSequence JN;
    final long JO;
    List<CustomAction> JP;
    final long JQ;
    final int mE;
    final Bundle mExtras;
    private Object mStateObj;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    PlaybackStateCompat(int i, long j, long j2, float f, long j3, int i2, CharSequence charSequence, long j4, List<CustomAction> list, long j5, Bundle bundle) {
        this.mE = i;
        this.JI = j;
        this.JJ = j2;
        this.JK = f;
        this.JL = j3;
        this.JM = i2;
        this.JN = charSequence;
        this.JO = j4;
        this.JP = new ArrayList(list);
        this.JQ = j5;
        this.mExtras = bundle;
    }

    PlaybackStateCompat(Parcel parcel) {
        this.mE = parcel.readInt();
        this.JI = parcel.readLong();
        this.JK = parcel.readFloat();
        this.JO = parcel.readLong();
        this.JJ = parcel.readLong();
        this.JL = parcel.readLong();
        this.JN = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.JP = parcel.createTypedArrayList(CustomAction.CREATOR);
        this.JQ = parcel.readLong();
        this.mExtras = parcel.readBundle();
        this.JM = parcel.readInt();
    }

    public String toString() {
        return "PlaybackState {state=" + this.mE + ", position=" + this.JI + ", buffered position=" + this.JJ + ", speed=" + this.JK + ", updated=" + this.JO + ", actions=" + this.JL + ", error code=" + this.JM + ", error message=" + this.JN + ", custom actions=" + this.JP + ", active item id=" + this.JQ + "}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mE);
        parcel.writeLong(this.JI);
        parcel.writeFloat(this.JK);
        parcel.writeLong(this.JO);
        parcel.writeLong(this.JJ);
        parcel.writeLong(this.JL);
        TextUtils.writeToParcel(this.JN, parcel, i);
        parcel.writeTypedList(this.JP);
        parcel.writeLong(this.JQ);
        parcel.writeBundle(this.mExtras);
        parcel.writeInt(this.JM);
    }

    public static PlaybackStateCompat aa(Object obj) {
        ArrayList arrayList;
        if (obj == null || Build.VERSION.SDK_INT < 21) {
            return null;
        }
        List<Object> listAj = c.aj(obj);
        if (listAj != null) {
            ArrayList arrayList2 = new ArrayList(listAj.size());
            Iterator<Object> it = listAj.iterator();
            while (it.hasNext()) {
                arrayList2.add(CustomAction.ab(it.next()));
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        PlaybackStateCompat playbackStateCompat = new PlaybackStateCompat(c.ac(obj), c.ad(obj), c.ae(obj), c.af(obj), c.ag(obj), 0, c.ah(obj), c.ai(obj), arrayList, c.ak(obj), Build.VERSION.SDK_INT >= 22 ? d.D(obj) : null);
        playbackStateCompat.mStateObj = obj;
        return playbackStateCompat;
    }

    public static final class CustomAction implements Parcelable {
        public static final Parcelable.Creator<CustomAction> CREATOR = new Parcelable.Creator<CustomAction>() { // from class: android.support.v4.media.session.PlaybackStateCompat.CustomAction.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
            public CustomAction createFromParcel(Parcel parcel) {
                return new CustomAction(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: bF, reason: merged with bridge method [inline-methods] */
            public CustomAction[] newArray(int i) {
                return new CustomAction[i];
            }
        };
        private final String mAction;
        private Object mCustomActionObj;
        private final Bundle mExtras;
        private final int mIcon;
        private final CharSequence mName;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        CustomAction(String str, CharSequence charSequence, int i, Bundle bundle) {
            this.mAction = str;
            this.mName = charSequence;
            this.mIcon = i;
            this.mExtras = bundle;
        }

        CustomAction(Parcel parcel) {
            this.mAction = parcel.readString();
            this.mName = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.mIcon = parcel.readInt();
            this.mExtras = parcel.readBundle();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.mAction);
            TextUtils.writeToParcel(this.mName, parcel, i);
            parcel.writeInt(this.mIcon);
            parcel.writeBundle(this.mExtras);
        }

        public static CustomAction ab(Object obj) {
            if (obj == null || Build.VERSION.SDK_INT < 21) {
                return null;
            }
            CustomAction customAction = new CustomAction(c.a.al(obj), c.a.am(obj), c.a.an(obj), c.a.D(obj));
            customAction.mCustomActionObj = obj;
            return customAction;
        }

        public String toString() {
            return "Action:mName='" + ((Object) this.mName) + ", mIcon=" + this.mIcon + ", mExtras=" + this.mExtras;
        }
    }
}
