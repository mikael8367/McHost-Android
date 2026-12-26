package com.google.android.gms.internal.play_billing;

import android.app.PendingIntent;
import android.os.BadParcelableException;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class h extends Binder implements IInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18002a;

    public static void m0(Parcel parcel) {
        int i4 = i.f18006a;
        int iDataAvail = parcel.dataAvail();
        if (iDataAvail > 0) {
            throw new BadParcelableException(l.c.e(iDataAvail, "Parcel data not fully consumed, unread size: "));
        }
    }

    public static void u0(Parcel parcel) {
        int i4 = r9.a.f31513a;
        int iDataAvail = parcel.dataAvail();
        if (iDataAvail > 0) {
            throw new BadParcelableException(s.f0.m(iDataAvail, "Parcel data not fully consumed, unread size: ", new StringBuilder(String.valueOf(iDataAvail).length() + 45)));
        }
    }

    public abstract boolean B0(int i4, Parcel parcel, Parcel parcel2);

    public abstract boolean E0(int i4, Parcel parcel, Parcel parcel2);

    public boolean J0(int i4, Parcel parcel, Parcel parcel2) {
        return false;
    }

    public abstract boolean Z(int i4, Parcel parcel, Parcel parcel2);

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        int i4 = this.f18002a;
        return this;
    }

    public abstract boolean g1(Parcel parcel, int i4);

    public abstract boolean i0(Parcel parcel, int i4);

    @Override // android.os.Binder
    public final boolean onTransact(int i4, Parcel parcel, Parcel parcel2, int i10) throws RemoteException {
        boolean zOnTransact;
        boolean zOnTransact2 = false;
        boolean zOnTransact3 = false;
        switch (this.f18002a) {
            case 0:
                if (i4 > 16777215) {
                    zOnTransact2 = super.onTransact(i4, parcel, parcel2, i10);
                } else {
                    parcel.enforceInterface(getInterfaceDescriptor());
                }
                if (zOnTransact2) {
                    return true;
                }
                return Z(i4, parcel, parcel2);
            case 1:
                if (i4 > 16777215) {
                    if (!super.onTransact(i4, parcel, parcel2, i10)) {
                    }
                    return true;
                }
                parcel.enforceInterface(getInterfaceDescriptor());
                fa.f fVar = (fa.f) this;
                if (i4 != 2) {
                    return false;
                }
                Parcelable.Creator creator = Bundle.CREATOR;
                int i11 = ga.a.f22171a;
                Bundle bundle = (Bundle) (parcel.readInt() == 0 ? null : (Parcelable) creator.createFromParcel(parcel));
                int iDataAvail = parcel.dataAvail();
                if (iDataAvail > 0) {
                    throw new BadParcelableException(l.c.e(iDataAvail, "Parcel data not fully consumed, unread size: "));
                }
                ga.h hVar = fVar.f21704d.f21706a;
                if (hVar != null) {
                    TaskCompletionSource taskCompletionSource = fVar.f21703c;
                    synchronized (hVar.f22186f) {
                        hVar.f22185e.remove(taskCompletionSource);
                        break;
                    }
                    hVar.a().post(new ga.g(hVar, zOnTransact2 ? 1 : 0));
                }
                fVar.f21702b.c("onGetLaunchReviewFlowInfo", new Object[0]);
                fVar.f21703c.trySetResult(new fa.b((PendingIntent) bundle.get("confirmation_intent"), bundle.getBoolean("is_review_no_op")));
                return true;
            case 2:
                if (i4 <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i4, parcel, parcel2, i10)) {
                    return true;
                }
                return E0(i4, parcel, parcel2);
            case 3:
                if (i4 > 16777215) {
                    zOnTransact3 = super.onTransact(i4, parcel, parcel2, i10);
                } else {
                    parcel.enforceInterface(getInterfaceDescriptor());
                }
                if (zOnTransact3) {
                    return true;
                }
                return i0(parcel, i4);
            case 4:
                if (i4 <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i4, parcel, parcel2, i10)) {
                    return true;
                }
                return B0(i4, parcel, parcel2);
            case 5:
                if (i4 <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i4, parcel, parcel2, i10)) {
                    return true;
                }
                return J0(i4, parcel, parcel2);
            case 6:
                if (i4 > 16777215) {
                    zOnTransact = super.onTransact(i4, parcel, parcel2, i10);
                } else {
                    parcel.enforceInterface(getInterfaceDescriptor());
                    zOnTransact = false;
                }
                if (!zOnTransact) {
                    i9.f fVar2 = (i9.f) this;
                    switch (i4) {
                        case 1:
                            Status status = (Status) r9.a.a(parcel, Status.CREATOR);
                            h9.m mVar = (h9.m) r9.a.a(parcel, h9.m.CREATOR);
                            u0(parcel);
                            fVar2.U(status, mVar);
                            break;
                        case 2:
                            Status status2 = (Status) r9.a.a(parcel, Status.CREATOR);
                            u0(parcel);
                            kotlin.jvm.internal.m.f(status2, "status");
                            throw new UnsupportedOperationException();
                        case 3:
                            Status status3 = (Status) r9.a.a(parcel, Status.CREATOR);
                            u0(parcel);
                            kotlin.jvm.internal.m.f(status3, "status");
                            throw new UnsupportedOperationException();
                        case 4:
                            Status status4 = (Status) r9.a.a(parcel, Status.CREATOR);
                            u0(parcel);
                            kotlin.jvm.internal.m.f(status4, "status");
                            throw new UnsupportedOperationException();
                        case 5:
                            Status status5 = (Status) r9.a.a(parcel, Status.CREATOR);
                            u0(parcel);
                            kotlin.jvm.internal.m.f(status5, "status");
                            throw new UnsupportedOperationException();
                        case 6:
                            Status status6 = (Status) r9.a.a(parcel, Status.CREATOR);
                            u0(parcel);
                            kotlin.jvm.internal.m.f(status6, "status");
                            throw new UnsupportedOperationException();
                        case 7:
                            Status status7 = (Status) r9.a.a(parcel, Status.CREATOR);
                            h9.f fVar3 = (h9.f) r9.a.a(parcel, h9.f.CREATOR);
                            u0(parcel);
                            fVar2.U0(status7, fVar3);
                            break;
                        case 8:
                            Status status8 = (Status) r9.a.a(parcel, Status.CREATOR);
                            u0(parcel);
                            kotlin.jvm.internal.m.f(status8, "status");
                            throw new UnsupportedOperationException();
                        case 9:
                            Status status9 = (Status) r9.a.a(parcel, Status.CREATOR);
                            h9.c cVar = (h9.c) r9.a.a(parcel, h9.c.CREATOR);
                            u0(parcel);
                            fVar2.W3(status9, cVar);
                            break;
                        case 10:
                            Status status10 = (Status) r9.a.a(parcel, Status.CREATOR);
                            h9.r rVar = (h9.r) r9.a.a(parcel, h9.r.CREATOR);
                            u0(parcel);
                            fVar2.r0(status10, rVar);
                            break;
                        case 11:
                            Status status11 = (Status) r9.a.a(parcel, Status.CREATOR);
                            u0(parcel);
                            kotlin.jvm.internal.m.f(status11, "status");
                            throw new UnsupportedOperationException();
                        case 12:
                            Status status12 = (Status) r9.a.a(parcel, Status.CREATOR);
                            u0(parcel);
                            kotlin.jvm.internal.m.f(status12, "status");
                            throw new UnsupportedOperationException();
                        case 13:
                            Status status13 = (Status) r9.a.a(parcel, Status.CREATOR);
                            u0(parcel);
                            kotlin.jvm.internal.m.f(status13, "status");
                            throw new UnsupportedOperationException();
                        case 14:
                            Status status14 = (Status) r9.a.a(parcel, Status.CREATOR);
                            u0(parcel);
                            kotlin.jvm.internal.m.f(status14, "status");
                            throw new UnsupportedOperationException();
                        case 15:
                            Status status15 = (Status) r9.a.a(parcel, Status.CREATOR);
                            u0(parcel);
                            kotlin.jvm.internal.m.f(status15, "status");
                            throw new UnsupportedOperationException();
                        default:
                            return false;
                    }
                }
                return true;
            default:
                if (i4 <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i4, parcel, parcel2, i10)) {
                    return true;
                }
                return g1(parcel, i4);
        }
    }

    public h(String str, int i4) {
        this.f18002a = i4;
        switch (i4) {
            case 2:
                attachInterface(this, str);
                break;
            case 3:
                attachInterface(this, str);
                break;
            case 4:
                attachInterface(this, str);
                break;
            case 5:
                attachInterface(this, str);
                break;
            case 6:
            default:
                attachInterface(this, str);
                break;
            case 7:
                attachInterface(this, str);
                break;
        }
    }
}
