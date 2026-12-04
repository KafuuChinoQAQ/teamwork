package sdk.meizu.auth;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public interface IAuthCallback extends IInterface {
    void a(OAuthError oAuthError) throws RemoteException;

    void a(OAuthToken oAuthToken) throws RemoteException;

    void pg(String str) throws RemoteException;

    public static abstract class Stub extends Binder implements IAuthCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, "sdk.meizu.auth.IAuthCallback");
        }

        public static IAuthCallback L(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("sdk.meizu.auth.IAuthCallback");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IAuthCallback)) {
                return (IAuthCallback) iInterfaceQueryLocalInterface;
            }
            return new a(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1598968902) {
                parcel2.writeString("sdk.meizu.auth.IAuthCallback");
                return true;
            }
            switch (i) {
                case 1:
                    parcel.enforceInterface("sdk.meizu.auth.IAuthCallback");
                    a(parcel.readInt() != 0 ? OAuthError.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 2:
                    parcel.enforceInterface("sdk.meizu.auth.IAuthCallback");
                    pg(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 3:
                    parcel.enforceInterface("sdk.meizu.auth.IAuthCallback");
                    a(parcel.readInt() != 0 ? OAuthToken.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        private static class a implements IAuthCallback {
            private IBinder mRemote;

            a(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // sdk.meizu.auth.IAuthCallback
            public void a(OAuthError oAuthError) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("sdk.meizu.auth.IAuthCallback");
                    if (oAuthError != null) {
                        parcelObtain.writeInt(1);
                        oAuthError.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // sdk.meizu.auth.IAuthCallback
            public void pg(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("sdk.meizu.auth.IAuthCallback");
                    parcelObtain.writeString(str);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // sdk.meizu.auth.IAuthCallback
            public void a(OAuthToken oAuthToken) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("sdk.meizu.auth.IAuthCallback");
                    if (oAuthToken != null) {
                        parcelObtain.writeInt(1);
                        oAuthToken.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }
    }
}
