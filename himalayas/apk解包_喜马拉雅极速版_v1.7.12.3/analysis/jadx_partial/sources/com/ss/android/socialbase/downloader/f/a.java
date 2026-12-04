package com.ss.android.socialbase.downloader.f;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.ss.android.socialbase.downloader.c.ab;
import com.ss.android.socialbase.downloader.c.ad;
import com.ss.android.socialbase.downloader.c.g;
import com.ss.android.socialbase.downloader.c.h;
import com.ss.android.socialbase.downloader.c.i;
import com.ss.android.socialbase.downloader.c.j;
import com.ss.android.socialbase.downloader.c.n;
import com.ss.android.socialbase.downloader.c.s;
import com.ss.android.socialbase.downloader.c.y;

/* JADX INFO: loaded from: classes.dex */
public interface a extends IInterface {
    c Ed() throws RemoteException;

    com.ss.android.socialbase.downloader.c.e Ee() throws RemoteException;

    y Ef() throws RemoteException;

    ab Eg() throws RemoteException;

    h Eh() throws RemoteException;

    com.ss.android.socialbase.downloader.c.f Ei() throws RemoteException;

    s Ej() throws RemoteException;

    ad Ek() throws RemoteException;

    n El() throws RemoteException;

    j Em() throws RemoteException;

    g En() throws RemoteException;

    int a(int i) throws RemoteException;

    i bj(int i, int i2) throws RemoteException;

    i hn(int i) throws RemoteException;

    /* JADX INFO: renamed from: com.ss.android.socialbase.downloader.f.a$a, reason: collision with other inner class name */
    public static abstract class AbstractBinderC0148a extends Binder implements a {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public AbstractBinderC0148a() {
            attachInterface(this, "com.ss.android.socialbase.downloader.model.DownloadAidlTask");
        }

        public static a v(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof a)) {
                return (a) iInterfaceQueryLocalInterface;
            }
            return new C0149a(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1598968902) {
                parcel2.writeString("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                return true;
            }
            switch (i) {
                case 1:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    c cVarEd = Ed();
                    parcel2.writeNoException();
                    if (cVarEd != null) {
                        parcel2.writeInt(1);
                        cVarEd.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 2:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    com.ss.android.socialbase.downloader.c.e eVarEe = Ee();
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(eVarEe != null ? eVarEe.asBinder() : null);
                    return true;
                case 3:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    int iA = a(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iA);
                    return true;
                case 4:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    i iVarBj = bj(parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(iVarBj != null ? iVarBj.asBinder() : null);
                    return true;
                case 5:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    i iVarHn = hn(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(iVarHn != null ? iVarHn.asBinder() : null);
                    return true;
                case 6:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    y yVarEf = Ef();
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(yVarEf != null ? yVarEf.asBinder() : null);
                    return true;
                case 7:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    ab abVarEg = Eg();
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(abVarEg != null ? abVarEg.asBinder() : null);
                    return true;
                case 8:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    h hVarEh = Eh();
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(hVarEh != null ? hVarEh.asBinder() : null);
                    return true;
                case 9:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    com.ss.android.socialbase.downloader.c.f fVarEi = Ei();
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(fVarEi != null ? fVarEi.asBinder() : null);
                    return true;
                case 10:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    s sVarEj = Ej();
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(sVarEj != null ? sVarEj.asBinder() : null);
                    return true;
                case 11:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    ad adVarEk = Ek();
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(adVarEk != null ? adVarEk.asBinder() : null);
                    return true;
                case 12:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    n nVarEl = El();
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(nVarEl != null ? nVarEl.asBinder() : null);
                    return true;
                case 13:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    j jVarEm = Em();
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(jVarEm != null ? jVarEm.asBinder() : null);
                    return true;
                case 14:
                    parcel.enforceInterface("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    g gVarEn = En();
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(gVarEn != null ? gVarEn.asBinder() : null);
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        /* JADX INFO: renamed from: com.ss.android.socialbase.downloader.f.a$a$a, reason: collision with other inner class name */
        private static class C0149a implements a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private IBinder f3287a;

            C0149a(IBinder iBinder) {
                this.f3287a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f3287a;
            }

            @Override // com.ss.android.socialbase.downloader.f.a
            public c Ed() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    this.f3287a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? c.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.f.a
            public com.ss.android.socialbase.downloader.c.e Ee() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    this.f3287a.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return com.ss.android.socialbase.downloader.c.e.a.i(parcelObtain2.readStrongBinder());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.f.a
            public int a(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    parcelObtain.writeInt(i);
                    this.f3287a.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.f.a
            public i bj(int i, int i2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    this.f3287a.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return i.a.m(parcelObtain2.readStrongBinder());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.f.a
            public i hn(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    parcelObtain.writeInt(i);
                    this.f3287a.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return i.a.m(parcelObtain2.readStrongBinder());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.f.a
            public y Ef() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    this.f3287a.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return y.a.s(parcelObtain2.readStrongBinder());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.f.a
            public ab Eg() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    this.f3287a.transact(7, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return ab.a.f(parcelObtain2.readStrongBinder());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.f.a
            public h Eh() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    this.f3287a.transact(8, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return h.a.l(parcelObtain2.readStrongBinder());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.f.a
            public com.ss.android.socialbase.downloader.c.f Ei() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    this.f3287a.transact(9, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return com.ss.android.socialbase.downloader.c.f.a.j(parcelObtain2.readStrongBinder());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.f.a
            public s Ej() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    this.f3287a.transact(10, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return s.a.r(parcelObtain2.readStrongBinder());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.f.a
            public ad Ek() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    this.f3287a.transact(11, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return ad.a.g(parcelObtain2.readStrongBinder());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.f.a
            public n El() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    this.f3287a.transact(12, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return n.a.p(parcelObtain2.readStrongBinder());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.f.a
            public j Em() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    this.f3287a.transact(13, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return j.a.n(parcelObtain2.readStrongBinder());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.ss.android.socialbase.downloader.f.a
            public g En() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.ss.android.socialbase.downloader.model.DownloadAidlTask");
                    this.f3287a.transact(14, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return g.a.k(parcelObtain2.readStrongBinder());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }
    }
}
