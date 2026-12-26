package x9;

import android.content.Context;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.text.TextUtils;
import com.google.android.gms.internal.ads.cr0;
import com.google.android.gms.internal.ads.xs;
import com.google.android.gms.internal.consent_sdk.e7;
import com.google.android.gms.internal.measurement.h6;
import com.google.android.gms.internal.measurement.i6;
import com.unity3d.ads.adplayer.DisplayRecoverer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p1 extends h6 implements h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z3 f35676a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Boolean f35677b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f35678c;

    public p1(z3 z3Var) {
        super("com.google.android.gms.measurement.internal.IMeasurementService");
        w8.z.h(z3Var);
        this.f35676a = z3Var;
        this.f35678c = null;
    }

    @Override // x9.h0
    public final void B2(e eVar, g4 g4Var) {
        w8.z.h(eVar);
        w8.z.h(eVar.f35445c);
        Z(g4Var);
        e eVar2 = new e(eVar);
        eVar2.f35443a = g4Var.f35544a;
        m0(new androidx.room.n0(16, this, eVar2, g4Var, false));
    }

    @Override // x9.h0
    public final void C0(long j, String str, String str2, String str3) {
        m0(new m1(this, str2, str3, str, j, 0));
    }

    @Override // x9.h0
    public final String C1(g4 g4Var) {
        Z(g4Var);
        z3 z3Var = this.f35676a;
        try {
            return (String) z3Var.h().F(new a6.u(z3Var, g4Var)).get(DisplayRecoverer.DEFAULT_MAX_BACKGROUND_AGE_MS, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e10) {
            z3Var.c().f35750f.g("Failed to get app instance id. appId", t0.G(g4Var.f35544a), e10);
            return null;
        }
    }

    @Override // x9.h0
    public final void F3(g4 g4Var) {
        w8.z.e(g4Var.f35544a);
        w8.z.h(g4Var.O);
        M(new l1(this, g4Var, 3));
    }

    @Override // x9.h0
    public final void I2(Bundle bundle, g4 g4Var) {
        Z(g4Var);
        String str = g4Var.f35544a;
        w8.z.h(str);
        m0(new b8.c(this, bundle, str, g4Var));
    }

    public final void M(Runnable runnable) {
        z3 z3Var = this.f35676a;
        if (z3Var.h().E()) {
            runnable.run();
        } else {
            z3Var.h().K(runnable);
        }
    }

    @Override // x9.h0
    public final void N0(c4 c4Var, g4 g4Var) {
        w8.z.h(c4Var);
        Z(g4Var);
        m0(new androidx.room.n0(19, this, c4Var, g4Var, false));
    }

    @Override // x9.h0
    public final void O1(g4 g4Var) {
        w8.z.e(g4Var.f35544a);
        w8.z.h(g4Var.O);
        M(new l1(this, g4Var, 2));
    }

    @Override // x9.h0
    public final List P0(String str, String str2, boolean z2, g4 g4Var) {
        Z(g4Var);
        String str3 = g4Var.f35544a;
        w8.z.h(str3);
        z3 z3Var = this.f35676a;
        try {
            List<d4> list = (List) z3Var.h().F(new n1(this, str3, str, str2, 0)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (d4 d4Var : list) {
                if (z2 || !e4.c0(d4Var.f35440c)) {
                    arrayList.add(new c4(d4Var));
                }
            }
            return arrayList;
        } catch (InterruptedException e10) {
            e = e10;
            z3Var.c().f35750f.g("Failed to query user properties. appId", t0.G(str3), e);
            return Collections.EMPTY_LIST;
        } catch (ExecutionException e11) {
            e = e11;
            z3Var.c().f35750f.g("Failed to query user properties. appId", t0.G(str3), e);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // x9.h0
    public final void P3(g4 g4Var, Bundle bundle, j0 j0Var) {
        Z(g4Var);
        String str = g4Var.f35544a;
        w8.z.h(str);
        this.f35676a.h().H(new e7(this, g4Var, bundle, j0Var, str, 2));
    }

    @Override // x9.h0
    public final void V0(u uVar, g4 g4Var) {
        w8.z.h(uVar);
        Z(g4Var);
        m0(new androidx.room.n0(17, this, uVar, g4Var, false));
    }

    @Override // x9.h0
    public final List V1(String str, String str2, g4 g4Var) {
        Z(g4Var);
        String str3 = g4Var.f35544a;
        w8.z.h(str3);
        z3 z3Var = this.f35676a;
        try {
            return (List) z3Var.h().F(new n1(this, str3, str, str2, 2)).get();
        } catch (InterruptedException | ExecutionException e10) {
            z3Var.c().f35750f.f(e10, "Failed to get conditional user properties");
            return Collections.EMPTY_LIST;
        }
    }

    @Override // x9.h0
    public final List W0(String str, String str2, String str3) {
        i0(str, true);
        z3 z3Var = this.f35676a;
        try {
            return (List) z3Var.h().F(new n1(this, str, str2, str3, 3)).get();
        } catch (InterruptedException | ExecutionException e10) {
            z3Var.c().f35750f.f(e10, "Failed to get conditional user properties as");
            return Collections.EMPTY_LIST;
        }
    }

    @Override // x9.h0
    public final void X0(g4 g4Var) {
        String str = g4Var.f35544a;
        w8.z.e(str);
        i0(str, false);
        m0(new k1(this, g4Var, 1));
    }

    @Override // x9.h0
    public final void Y2(g4 g4Var) {
        Z(g4Var);
        m0(new k1(this, g4Var, 0));
    }

    public final void Z(g4 g4Var) {
        w8.z.h(g4Var);
        String str = g4Var.f35544a;
        w8.z.e(str);
        i0(str, false);
        this.f35676a.k0().E(g4Var.f35546b);
    }

    @Override // x9.h0
    public final byte[] Z2(String str, u uVar) {
        w8.z.e(str);
        w8.z.h(uVar);
        i0(str, true);
        z3 z3Var = this.f35676a;
        xs xsVar = z3Var.c().I;
        j1 j1Var = z3Var.H;
        p0 p0Var = j1Var.F;
        String str2 = uVar.f35758a;
        xsVar.f(p0Var.a(str2), "Log and bundle. event");
        z3Var.f().getClass();
        long jNanoTime = System.nanoTime() / 1000000;
        try {
            byte[] bArr = (byte[]) z3Var.h().G(new h8.n(this, uVar, str)).get();
            if (bArr == null) {
                z3Var.c().f35750f.f(t0.G(str), "Log and bundle returned null. appId");
                bArr = new byte[0];
            }
            z3Var.f().getClass();
            z3Var.c().I.h("Log and bundle processed. event, size, time_ms", j1Var.F.a(str2), Integer.valueOf(bArr.length), Long.valueOf((System.nanoTime() / 1000000) - jNanoTime));
            return bArr;
        } catch (InterruptedException e10) {
            e = e10;
            z3Var.c().f35750f.h("Failed to log and bundle. appId, event, error", t0.G(str), j1Var.F.a(str2), e);
            return null;
        } catch (ExecutionException e11) {
            e = e11;
            z3Var.c().f35750f.h("Failed to log and bundle. appId, event, error", t0.G(str), j1Var.F.a(str2), e);
            return null;
        }
    }

    @Override // x9.h0
    public final void a2(g4 g4Var, d dVar) {
        Z(g4Var);
        m0(new androidx.room.n0(20, this, g4Var, dVar));
    }

    @Override // x9.h0
    public final void c1(g4 g4Var) {
        Z(g4Var);
        m0(new l1(this, g4Var, 0));
    }

    @Override // x9.h0
    public final List d0(String str, String str2, String str3, boolean z2) {
        i0(str, true);
        z3 z3Var = this.f35676a;
        try {
            List<d4> list = (List) z3Var.h().F(new n1(this, str, str2, str3, 1)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (d4 d4Var : list) {
                if (z2 || !e4.c0(d4Var.f35440c)) {
                    arrayList.add(new c4(d4Var));
                }
            }
            return arrayList;
        } catch (InterruptedException e10) {
            e = e10;
            z3Var.c().f35750f.g("Failed to get user properties as. appId", t0.G(str), e);
            return Collections.EMPTY_LIST;
        } catch (ExecutionException e11) {
            e = e11;
            z3Var.c().f35750f.g("Failed to get user properties as. appId", t0.G(str), e);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // x9.h0
    public final void d4(g4 g4Var) {
        w8.z.e(g4Var.f35544a);
        w8.z.h(g4Var.O);
        M(new k1(this, g4Var, 2));
    }

    @Override // x9.h0
    public final void g4(g4 g4Var) {
        Z(g4Var);
        m0(new l1(this, g4Var, 1));
    }

    public final void i0(String str, boolean z2) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        z3 z3Var = this.f35676a;
        if (zIsEmpty) {
            z3Var.c().f35750f.e("Measurement Service called without app package");
            throw new SecurityException("Measurement Service called without app package");
        }
        if (z2) {
            try {
                if (this.f35677b == null) {
                    boolean z8 = true;
                    if (!"com.google.android.gms".equals(this.f35678c) && !b9.b.j(z3Var.H.f35593a, Binder.getCallingUid()) && !v8.j.a(z3Var.H.f35593a).b(Binder.getCallingUid())) {
                        z8 = false;
                    }
                    this.f35677b = Boolean.valueOf(z8);
                }
                if (this.f35677b.booleanValue()) {
                    return;
                }
            } catch (SecurityException e10) {
                z3Var.c().f35750f.f(t0.G(str), "Measurement Service called with invalid calling package. appId");
                throw e10;
            }
        }
        if (this.f35678c == null) {
            Context context = z3Var.H.f35593a;
            int callingUid = Binder.getCallingUid();
            int i4 = v8.i.f34215e;
            if (b9.b.o(callingUid, context, str)) {
                this.f35678c = str;
            }
        }
        if (str.equals(this.f35678c)) {
            return;
        }
        throw new SecurityException("Unknown calling package name '" + str + "'.");
    }

    @Override // com.google.android.gms.internal.measurement.h6
    public final boolean m(int i4, Parcel parcel, Parcel parcel2) {
        List list;
        z3 z3Var = this.f35676a;
        ArrayList arrayList = null;
        j0 i0Var = null;
        l0 k0Var = null;
        boolean z2 = false;
        int i10 = 1;
        switch (i4) {
            case 1:
                u uVar = (u) i6.a(parcel, u.CREATOR);
                g4 g4Var = (g4) i6.a(parcel, g4.CREATOR);
                i6.d(parcel);
                V0(uVar, g4Var);
                parcel2.writeNoException();
                return true;
            case 2:
                c4 c4Var = (c4) i6.a(parcel, c4.CREATOR);
                g4 g4Var2 = (g4) i6.a(parcel, g4.CREATOR);
                i6.d(parcel);
                N0(c4Var, g4Var2);
                parcel2.writeNoException();
                return true;
            case 3:
            case 8:
            case 22:
            case 23:
            case 28:
            default:
                return false;
            case 4:
                g4 g4Var3 = (g4) i6.a(parcel, g4.CREATOR);
                i6.d(parcel);
                Y2(g4Var3);
                parcel2.writeNoException();
                return true;
            case 5:
                u uVar2 = (u) i6.a(parcel, u.CREATOR);
                String string = parcel.readString();
                parcel.readString();
                i6.d(parcel);
                w8.z.h(uVar2);
                w8.z.e(string);
                i0(string, true);
                m0(new androidx.room.n0(18, this, uVar2, string, false));
                parcel2.writeNoException();
                return true;
            case 6:
                g4 g4Var4 = (g4) i6.a(parcel, g4.CREATOR);
                i6.d(parcel);
                g4(g4Var4);
                parcel2.writeNoException();
                return true;
            case 7:
                g4 g4Var5 = (g4) i6.a(parcel, g4.CREATOR);
                z2 = parcel.readInt() != 0;
                i6.d(parcel);
                Z(g4Var5);
                String str = g4Var5.f35544a;
                w8.z.h(str);
                try {
                    List<d4> list2 = (List) z3Var.h().F(new a6.u(17, this, str)).get();
                    ArrayList arrayList2 = new ArrayList(list2.size());
                    for (d4 d4Var : list2) {
                        if (z2 || !e4.c0(d4Var.f35440c)) {
                            arrayList2.add(new c4(d4Var));
                        }
                        break;
                    }
                    arrayList = arrayList2;
                } catch (InterruptedException e10) {
                    e = e10;
                    z3Var.c().f35750f.g("Failed to get user properties. appId", t0.G(str), e);
                } catch (ExecutionException e11) {
                    e = e11;
                    z3Var.c().f35750f.g("Failed to get user properties. appId", t0.G(str), e);
                }
                parcel2.writeNoException();
                parcel2.writeTypedList(arrayList);
                return true;
            case 9:
                u uVar3 = (u) i6.a(parcel, u.CREATOR);
                String string2 = parcel.readString();
                i6.d(parcel);
                byte[] bArrZ2 = Z2(string2, uVar3);
                parcel2.writeNoException();
                parcel2.writeByteArray(bArrZ2);
                return true;
            case 10:
                long j = parcel.readLong();
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                String string5 = parcel.readString();
                i6.d(parcel);
                C0(j, string3, string4, string5);
                parcel2.writeNoException();
                return true;
            case 11:
                g4 g4Var6 = (g4) i6.a(parcel, g4.CREATOR);
                i6.d(parcel);
                String strC1 = C1(g4Var6);
                parcel2.writeNoException();
                parcel2.writeString(strC1);
                return true;
            case 12:
                e eVar = (e) i6.a(parcel, e.CREATOR);
                g4 g4Var7 = (g4) i6.a(parcel, g4.CREATOR);
                i6.d(parcel);
                B2(eVar, g4Var7);
                parcel2.writeNoException();
                return true;
            case 13:
                e eVar2 = (e) i6.a(parcel, e.CREATOR);
                i6.d(parcel);
                w8.z.h(eVar2);
                w8.z.h(eVar2.f35445c);
                w8.z.e(eVar2.f35443a);
                i0(eVar2.f35443a, true);
                m0(new cr0(29, this, new e(eVar2), z2));
                parcel2.writeNoException();
                return true;
            case 14:
                String string6 = parcel.readString();
                String string7 = parcel.readString();
                ClassLoader classLoader = i6.f17318a;
                boolean z8 = parcel.readInt() != 0;
                g4 g4Var8 = (g4) i6.a(parcel, g4.CREATOR);
                i6.d(parcel);
                List listP0 = P0(string6, string7, z8, g4Var8);
                parcel2.writeNoException();
                parcel2.writeTypedList(listP0);
                return true;
            case 15:
                String string8 = parcel.readString();
                String string9 = parcel.readString();
                String string10 = parcel.readString();
                ClassLoader classLoader2 = i6.f17318a;
                boolean z10 = parcel.readInt() != 0;
                i6.d(parcel);
                List listD0 = d0(string8, string9, string10, z10);
                parcel2.writeNoException();
                parcel2.writeTypedList(listD0);
                return true;
            case 16:
                String string11 = parcel.readString();
                String string12 = parcel.readString();
                g4 g4Var9 = (g4) i6.a(parcel, g4.CREATOR);
                i6.d(parcel);
                List listV1 = V1(string11, string12, g4Var9);
                parcel2.writeNoException();
                parcel2.writeTypedList(listV1);
                return true;
            case 17:
                String string13 = parcel.readString();
                String string14 = parcel.readString();
                String string15 = parcel.readString();
                i6.d(parcel);
                List listW0 = W0(string13, string14, string15);
                parcel2.writeNoException();
                parcel2.writeTypedList(listW0);
                return true;
            case 18:
                g4 g4Var10 = (g4) i6.a(parcel, g4.CREATOR);
                i6.d(parcel);
                X0(g4Var10);
                parcel2.writeNoException();
                return true;
            case 19:
                Bundle bundle = (Bundle) i6.a(parcel, Bundle.CREATOR);
                g4 g4Var11 = (g4) i6.a(parcel, g4.CREATOR);
                i6.d(parcel);
                I2(bundle, g4Var11);
                parcel2.writeNoException();
                return true;
            case 20:
                g4 g4Var12 = (g4) i6.a(parcel, g4.CREATOR);
                i6.d(parcel);
                O1(g4Var12);
                parcel2.writeNoException();
                return true;
            case 21:
                g4 g4Var13 = (g4) i6.a(parcel, g4.CREATOR);
                i6.d(parcel);
                i iVarX2 = x2(g4Var13);
                parcel2.writeNoException();
                if (iVarX2 == null) {
                    parcel2.writeInt(0);
                    return true;
                }
                parcel2.writeInt(1);
                iVarX2.writeToParcel(parcel2, 1);
                return true;
            case 24:
                g4 g4Var14 = (g4) i6.a(parcel, g4.CREATOR);
                Bundle bundle2 = (Bundle) i6.a(parcel, Bundle.CREATOR);
                i6.d(parcel);
                Z(g4Var14);
                String str2 = g4Var14.f35544a;
                w8.z.h(str2);
                if (!z3Var.e0().K(null, e0.T0)) {
                    try {
                        list = (List) z3Var.h().F(new o1(this, g4Var14, bundle2, i10)).get();
                    } catch (InterruptedException | ExecutionException e12) {
                        z3Var.c().f35750f.g("Failed to get trigger URIs. appId", t0.G(str2), e12);
                        list = Collections.EMPTY_LIST;
                    }
                    break;
                } else {
                    try {
                        list = (List) z3Var.h().G(new o1(this, g4Var14, bundle2, z2 ? 1 : 0)).get(10000L, TimeUnit.MILLISECONDS);
                    } catch (InterruptedException | ExecutionException | TimeoutException e13) {
                        z3Var.c().f35750f.g("Failed to get trigger URIs. appId", t0.G(str2), e13);
                        list = Collections.EMPTY_LIST;
                    }
                    break;
                }
                parcel2.writeNoException();
                parcel2.writeTypedList(list);
                return true;
            case 25:
                g4 g4Var15 = (g4) i6.a(parcel, g4.CREATOR);
                i6.d(parcel);
                F3(g4Var15);
                parcel2.writeNoException();
                return true;
            case 26:
                g4 g4Var16 = (g4) i6.a(parcel, g4.CREATOR);
                i6.d(parcel);
                d4(g4Var16);
                parcel2.writeNoException();
                return true;
            case 27:
                g4 g4Var17 = (g4) i6.a(parcel, g4.CREATOR);
                i6.d(parcel);
                c1(g4Var17);
                parcel2.writeNoException();
                return true;
            case 29:
                g4 g4Var18 = (g4) i6.a(parcel, g4.CREATOR);
                s3 s3Var = (s3) i6.a(parcel, s3.CREATOR);
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IUploadBatchesCallback");
                    k0Var = iInterfaceQueryLocalInterface instanceof l0 ? (l0) iInterfaceQueryLocalInterface : new k0(strongBinder, "com.google.android.gms.measurement.internal.IUploadBatchesCallback", 1);
                }
                i6.d(parcel);
                n3(g4Var18, s3Var, k0Var);
                parcel2.writeNoException();
                return true;
            case 30:
                g4 g4Var19 = (g4) i6.a(parcel, g4.CREATOR);
                d dVar = (d) i6.a(parcel, d.CREATOR);
                i6.d(parcel);
                a2(g4Var19, dVar);
                parcel2.writeNoException();
                return true;
            case 31:
                g4 g4Var20 = (g4) i6.a(parcel, g4.CREATOR);
                Bundle bundle3 = (Bundle) i6.a(parcel, Bundle.CREATOR);
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.measurement.internal.ITriggerUrisCallback");
                    i0Var = iInterfaceQueryLocalInterface2 instanceof j0 ? (j0) iInterfaceQueryLocalInterface2 : new i0(strongBinder2, "com.google.android.gms.measurement.internal.ITriggerUrisCallback", 1);
                }
                i6.d(parcel);
                P3(g4Var20, bundle3, i0Var);
                parcel2.writeNoException();
                return true;
        }
    }

    public final void m0(Runnable runnable) {
        z3 z3Var = this.f35676a;
        if (z3Var.h().E()) {
            runnable.run();
        } else {
            z3Var.h().H(runnable);
        }
    }

    @Override // x9.h0
    public final void n3(g4 g4Var, s3 s3Var, l0 l0Var) {
        Z(g4Var);
        String str = g4Var.f35544a;
        w8.z.h(str);
        this.f35676a.h().H(new b8.c(this, str, s3Var, l0Var, 8));
    }

    @Override // x9.h0
    public final i x2(g4 g4Var) {
        Z(g4Var);
        String str = g4Var.f35544a;
        w8.z.e(str);
        z3 z3Var = this.f35676a;
        try {
            return (i) z3Var.h().G(new a6.u(18, this, g4Var)).get(10000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e10) {
            z3Var.c().f35750f.g("Failed to get consent. appId", t0.G(str), e10);
            return new i(null);
        }
    }
}
