package sdk.meizu.auth.callback;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import sdk.meizu.auth.IAuthCallback;
import sdk.meizu.auth.OAuthError;
import sdk.meizu.auth.OAuthToken;

/* JADX INFO: loaded from: classes2.dex */
public class AuthResponse implements Parcelable {
    public static final Parcelable.Creator<AuthResponse> CREATOR = new Parcelable.Creator<AuthResponse>() { // from class: sdk.meizu.auth.callback.AuthResponse.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: al, reason: merged with bridge method [inline-methods] */
        public AuthResponse createFromParcel(Parcel parcel) {
            return new AuthResponse(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: pr, reason: merged with bridge method [inline-methods] */
        public AuthResponse[] newArray(int i) {
            return new AuthResponse[i];
        }
    };
    private static final String PARAM_RESPONSE = "auth_response";
    private static final String TAG = "AuthResponse";
    private IAuthCallback mAuthCallback;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    private AuthResponse(Parcel parcel) {
        this.mAuthCallback = IAuthCallback.Stub.L(parcel.readStrongBinder());
    }

    public void pg(String str) {
        try {
            this.mAuthCallback.pg(str);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void a(OAuthToken oAuthToken) {
        try {
            this.mAuthCallback.a(oAuthToken);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void a(OAuthError oAuthError) {
        try {
            this.mAuthCallback.a(oAuthError);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeStrongBinder(this.mAuthCallback.asBinder());
    }

    public static AuthResponse u(Intent intent) {
        return (AuthResponse) intent.getParcelableExtra(PARAM_RESPONSE);
    }
}
