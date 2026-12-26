package v7;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.internal.ads.is;
import com.google.android.gms.internal.ads.ks;
import com.google.android.gms.internal.ads.qq;
import com.google.android.gms.internal.ads.rq;
import com.google.android.gms.internal.ads.uh;
import com.google.android.gms.internal.ads.vh;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class f1 extends uh implements g1 {
    public f1() {
        super("com.google.android.gms.ads.internal.client.IMobileAdsSettingManager");
    }

    @Override // com.google.android.gms.internal.ads.uh
    public final boolean h4(int i4, Parcel parcel, Parcel parcel2) {
        rq qqVar = null;
        o1 m1Var = null;
        switch (i4) {
            case 1:
                zze();
                parcel2.writeNoException();
                return true;
            case 2:
                float f10 = parcel.readFloat();
                vh.f(parcel);
                M0(f10);
                parcel2.writeNoException();
                return true;
            case 3:
                String string = parcel.readString();
                vh.f(parcel);
                X2(string);
                parcel2.writeNoException();
                return true;
            case 4:
                boolean zA = vh.a(parcel);
                vh.f(parcel);
                F(zA);
                parcel2.writeNoException();
                return true;
            case 5:
                e9.a aVarZ1 = e9.b.z1(parcel.readStrongBinder());
                String string2 = parcel.readString();
                vh.f(parcel);
                j2(aVarZ1, string2);
                parcel2.writeNoException();
                return true;
            case 6:
                String string3 = parcel.readString();
                e9.a aVarZ2 = e9.b.z1(parcel.readStrongBinder());
                vh.f(parcel);
                i3(aVarZ2, string3);
                parcel2.writeNoException();
                return true;
            case 7:
                float fZzk = zzk();
                parcel2.writeNoException();
                parcel2.writeFloat(fZzk);
                return true;
            case 8:
                boolean zZzl = zzl();
                parcel2.writeNoException();
                ClassLoader classLoader = vh.f13893a;
                parcel2.writeInt(zZzl ? 1 : 0);
                return true;
            case 9:
                String strZzm = zzm();
                parcel2.writeNoException();
                parcel2.writeString(strZzm);
                return true;
            case 10:
                String string4 = parcel.readString();
                vh.f(parcel);
                A(string4);
                parcel2.writeNoException();
                return true;
            case 11:
                ks ksVarI4 = is.i4(parcel.readStrongBinder());
                vh.f(parcel);
                Y1(ksVarI4);
                parcel2.writeNoException();
                return true;
            case 12:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.initialization.IInitializationCallback");
                    qqVar = iInterfaceQueryLocalInterface instanceof rq ? (rq) iInterfaceQueryLocalInterface : new qq(strongBinder, "com.google.android.gms.ads.internal.initialization.IInitializationCallback", 0);
                }
                vh.f(parcel);
                f4(qqVar);
                parcel2.writeNoException();
                return true;
            case 13:
                List listA = a();
                parcel2.writeNoException();
                parcel2.writeTypedList(listA);
                return true;
            case 14:
                w2 w2Var = (w2) vh.b(parcel, w2.CREATOR);
                vh.f(parcel);
                U3(w2Var);
                parcel2.writeNoException();
                return true;
            case 15:
                zzs();
                parcel2.writeNoException();
                return true;
            case 16:
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.client.IOnAdInspectorClosedListener");
                    m1Var = iInterfaceQueryLocalInterface2 instanceof o1 ? (o1) iInterfaceQueryLocalInterface2 : new m1(strongBinder2, "com.google.android.gms.ads.internal.client.IOnAdInspectorClosedListener", 0);
                }
                vh.f(parcel);
                S2(m1Var);
                parcel2.writeNoException();
                return true;
            case 17:
                boolean zA2 = vh.a(parcel);
                vh.f(parcel);
                f0(zA2);
                parcel2.writeNoException();
                return true;
            case 18:
                String string5 = parcel.readString();
                vh.f(parcel);
                y(string5);
                parcel2.writeNoException();
                return true;
            case 19:
                z();
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
