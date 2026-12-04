package sdk.meizu.auth.callback;

import android.os.Parcel;
import android.os.Parcelable;
import sdk.meizu.auth.IAccountLoginCallback;

/* JADX INFO: loaded from: classes2.dex */
public class AccountLoginResponse implements Parcelable {
    public static final Parcelable.Creator<AccountLoginResponse> CREATOR = new Parcelable.Creator<AccountLoginResponse>() { // from class: sdk.meizu.auth.callback.AccountLoginResponse.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: ak, reason: merged with bridge method [inline-methods] */
        public AccountLoginResponse createFromParcel(Parcel parcel) {
            return new AccountLoginResponse(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: pq, reason: merged with bridge method [inline-methods] */
        public AccountLoginResponse[] newArray(int i) {
            return new AccountLoginResponse[i];
        }
    };
    private static final String PARAM_RESPONSE = "account_login_response";
    private static final String TAG = "AccountLoginResponse";
    private IAccountLoginCallback mAccountLoginCallback;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    private AccountLoginResponse(Parcel parcel) {
        this.mAccountLoginCallback = IAccountLoginCallback.Stub.K(parcel.readStrongBinder());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeStrongBinder(this.mAccountLoginCallback.asBinder());
    }
}
