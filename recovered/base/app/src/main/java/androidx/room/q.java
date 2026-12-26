package androidx.room;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q extends Binder implements f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f1726b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MultiInstanceInvalidationService f1727a;

    public q(MultiInstanceInvalidationService multiInstanceInvalidationService) {
        this.f1727a = multiInstanceInvalidationService;
        attachInterface(this, f.f1606h);
    }

    @Override // androidx.room.f
    public final void M3(int i4, String[] tables) {
        kotlin.jvm.internal.m.f(tables, "tables");
        MultiInstanceInvalidationService multiInstanceInvalidationService = this.f1727a;
        synchronized (multiInstanceInvalidationService.f1535c) {
            String str = (String) multiInstanceInvalidationService.f1534b.get(Integer.valueOf(i4));
            if (str == null) {
                Log.w("ROOM", "Remote invalidation client ID not registered");
                return;
            }
            int iBeginBroadcast = multiInstanceInvalidationService.f1535c.beginBroadcast();
            for (int i10 = 0; i10 < iBeginBroadcast; i10++) {
                try {
                    Object broadcastCookie = multiInstanceInvalidationService.f1535c.getBroadcastCookie(i10);
                    kotlin.jvm.internal.m.d(broadcastCookie, "null cannot be cast to non-null type kotlin.Int");
                    Integer num = (Integer) broadcastCookie;
                    int iIntValue = num.intValue();
                    String str2 = (String) multiInstanceInvalidationService.f1534b.get(num);
                    if (i4 != iIntValue && str.equals(str2)) {
                        try {
                            ((d) multiInstanceInvalidationService.f1535c.getBroadcastItem(i10)).w0(tables);
                        } catch (RemoteException e10) {
                            Log.w("ROOM", "Error invoking a remote callback", e10);
                        }
                    }
                } catch (Throwable th2) {
                    multiInstanceInvalidationService.f1535c.finishBroadcast();
                    throw th2;
                }
            }
            multiInstanceInvalidationService.f1535c.finishBroadcast();
        }
    }

    @Override // androidx.room.f
    public final int R0(d callback, String str) {
        kotlin.jvm.internal.m.f(callback, "callback");
        int i4 = 0;
        if (str == null) {
            return 0;
        }
        MultiInstanceInvalidationService multiInstanceInvalidationService = this.f1727a;
        synchronized (multiInstanceInvalidationService.f1535c) {
            try {
                int i10 = multiInstanceInvalidationService.f1533a + 1;
                multiInstanceInvalidationService.f1533a = i10;
                if (multiInstanceInvalidationService.f1535c.register(callback, Integer.valueOf(i10))) {
                    multiInstanceInvalidationService.f1534b.put(Integer.valueOf(i10), str);
                    i4 = i10;
                } else {
                    multiInstanceInvalidationService.f1533a--;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return i4;
    }

    @Override // androidx.room.f
    public final void a4(d callback, int i4) {
        kotlin.jvm.internal.m.f(callback, "callback");
        MultiInstanceInvalidationService multiInstanceInvalidationService = this.f1727a;
        synchronized (multiInstanceInvalidationService.f1535c) {
            multiInstanceInvalidationService.f1535c.unregister(callback);
        }
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i4, Parcel parcel, Parcel parcel2, int i10) {
        String str = f.f1606h;
        if (i4 >= 1 && i4 <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i4 == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        d dVar = null;
        d dVar2 = null;
        if (i4 == 1) {
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder != null) {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface(d.f1579g);
                if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof d)) {
                    c cVar = new c();
                    cVar.f1576a = strongBinder;
                    dVar = cVar;
                } else {
                    dVar = (d) iInterfaceQueryLocalInterface;
                }
            }
            int iR0 = R0(dVar, parcel.readString());
            parcel2.writeNoException();
            parcel2.writeInt(iR0);
            return true;
        }
        if (i4 != 2) {
            if (i4 != 3) {
                return super.onTransact(i4, parcel, parcel2, i10);
            }
            M3(parcel.readInt(), parcel.createStringArray());
            return true;
        }
        IBinder strongBinder2 = parcel.readStrongBinder();
        if (strongBinder2 != null) {
            IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface(d.f1579g);
            if (iInterfaceQueryLocalInterface2 == null || !(iInterfaceQueryLocalInterface2 instanceof d)) {
                c cVar2 = new c();
                cVar2.f1576a = strongBinder2;
                dVar2 = cVar2;
            } else {
                dVar2 = (d) iInterfaceQueryLocalInterface2;
            }
        }
        a4(dVar2, parcel.readInt());
        parcel2.writeNoException();
        return true;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
