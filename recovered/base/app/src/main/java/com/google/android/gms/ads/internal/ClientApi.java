package com.google.android.gms.ads.internal;

import android.app.Activity;
import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.eq0;
import com.google.android.gms.internal.ads.f30;
import com.google.android.gms.internal.ads.fp0;
import com.google.android.gms.internal.ads.fq0;
import com.google.android.gms.internal.ads.hf1;
import com.google.android.gms.internal.ads.hp0;
import com.google.android.gms.internal.ads.hq;
import com.google.android.gms.internal.ads.hu0;
import com.google.android.gms.internal.ads.if0;
import com.google.android.gms.internal.ads.is;
import com.google.android.gms.internal.ads.iu;
import com.google.android.gms.internal.ads.j30;
import com.google.android.gms.internal.ads.jw;
import com.google.android.gms.internal.ads.k20;
import com.google.android.gms.internal.ads.ko;
import com.google.android.gms.internal.ads.ks;
import com.google.android.gms.internal.ads.mn0;
import com.google.android.gms.internal.ads.mt1;
import com.google.android.gms.internal.ads.nn1;
import com.google.android.gms.internal.ads.ob0;
import com.google.android.gms.internal.ads.og0;
import com.google.android.gms.internal.ads.oi0;
import com.google.android.gms.internal.ads.ol0;
import com.google.android.gms.internal.ads.ot1;
import com.google.android.gms.internal.ads.p60;
import com.google.android.gms.internal.ads.pb0;
import com.google.android.gms.internal.ads.q20;
import com.google.android.gms.internal.ads.ql0;
import com.google.android.gms.internal.ads.qu;
import com.google.android.gms.internal.ads.rl0;
import com.google.android.gms.internal.ads.se0;
import com.google.android.gms.internal.ads.sp0;
import com.google.android.gms.internal.ads.tx;
import com.google.android.gms.internal.ads.uh;
import com.google.android.gms.internal.ads.ul0;
import com.google.android.gms.internal.ads.vh;
import com.google.android.gms.internal.ads.w20;
import com.google.android.gms.internal.ads.wy0;
import com.google.android.gms.internal.ads.x30;
import com.google.android.gms.internal.ads.yv0;
import com.google.android.gms.internal.ads.zu;
import e9.a;
import e9.b;
import h8.i;
import java.util.HashMap;
import u7.j;
import v7.e3;
import v7.g0;
import v7.g1;
import v7.k0;
import v7.s0;
import v7.t1;
import v7.x0;
import y7.d;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class ClientApi extends uh implements x0 {
    public ClientApi() {
        super("com.google.android.gms.ads.internal.client.IClientApi");
    }

    @Override // v7.x0
    public final t1 A0(a aVar, ks ksVar, int i4) {
        return (og0) q20.a((Context) b.G1(aVar), ksVar, i4).B.zzb();
    }

    @Override // v7.x0
    public final k0 I1(a aVar, e3 e3Var, String str, ks ksVar, int i4) {
        Context context = (Context) b.G1(aVar);
        q20 q20Var = q20.a(context, ksVar, i4).f11837b;
        str.getClass();
        context.getClass();
        ot1 ot1VarA = ot1.a(context);
        ot1 ot1VarA2 = ot1.a(str);
        mt1 mt1Var = q20Var.L0;
        sp0 sp0Var = new sp0(ot1VarA, mt1Var, q20Var.M0, 0);
        mt1 mt1VarA = mt1.a(new mn0(mt1Var, 10));
        mt1 mt1Var2 = q20Var.f11839c;
        ot1 ot1Var = q20Var.J;
        k20 k20Var = q20Var.f11848h;
        return (fp0) mt1.a(new p60(ot1Var, ot1VarA, ot1VarA2, mt1.a(new x30(ot1VarA, mt1Var2, ot1Var, sp0Var, mt1VarA, k20Var)), mt1VarA, k20Var, q20Var.f11856m)).zzb();
    }

    @Override // v7.x0
    public final k0 K0(a aVar, e3 e3Var, String str, ks ksVar, int i4) {
        Context context = (Context) b.G1(aVar);
        q20 q20Var = q20.a(context, ksVar, i4).f11837b;
        context.getClass();
        e3Var.getClass();
        str.getClass();
        ot1 ot1VarA = ot1.a(context);
        ot1 ot1VarA2 = ot1.a(e3Var);
        mt1 mt1Var = q20Var.f11856m;
        mt1 mt1VarA = mt1.a(new j30(mt1Var, 27));
        hp0 hp0Var = (hp0) mt1.a(new p60(ot1VarA, q20Var.f11839c, ot1VarA2, q20Var.J, mt1VarA, mt1.a(hf1.E), mt1.a(yv0.f15401e0))).zzb();
        rl0 rl0Var = (rl0) mt1VarA.zzb();
        a8.a aVar2 = q20Var.f11835a.f6099a;
        nn1.c(aVar2);
        return new ql0(context, e3Var, str, hp0Var, rl0Var, aVar2, (se0) mt1Var.zzb());
    }

    @Override // v7.x0
    public final jw N3(a aVar, String str, ks ksVar, int i4) {
        Context context = (Context) b.G1(aVar);
        q20 q20Var = q20.a(context, ksVar, i4).f11837b;
        context.getClass();
        return (eq0) ((mt1) new zu(q20Var, context, str).f15779b).zzb();
    }

    @Override // v7.x0
    public final g1 Q0(a aVar, int i4) {
        return (f30) q20.a((Context) b.G1(aVar), null, i4).H.zzb();
    }

    @Override // v7.x0
    public final iu T1(a aVar, ks ksVar, int i4) {
        return (oi0) q20.a((Context) b.G1(aVar), ksVar, i4).P.zzb();
    }

    @Override // v7.x0
    public final tx f1(a aVar, ks ksVar, int i4) {
        return (i) q20.a((Context) b.G1(aVar), ksVar, i4).T.zzb();
    }

    @Override // com.google.android.gms.internal.ads.uh
    public final boolean h4(int i4, Parcel parcel, Parcel parcel2) {
        hq hqVar = null;
        switch (i4) {
            case 1:
                a aVarZ1 = b.z1(parcel.readStrongBinder());
                e3 e3Var = (e3) vh.b(parcel, e3.CREATOR);
                String string = parcel.readString();
                ks ksVarI4 = is.i4(parcel.readStrongBinder());
                int i10 = parcel.readInt();
                vh.f(parcel);
                k0 k0VarK0 = K0(aVarZ1, e3Var, string, ksVarI4, i10);
                parcel2.writeNoException();
                vh.e(parcel2, k0VarK0);
                return true;
            case 2:
                a aVarZ2 = b.z1(parcel.readStrongBinder());
                e3 e3Var2 = (e3) vh.b(parcel, e3.CREATOR);
                String string2 = parcel.readString();
                ks ksVarI5 = is.i4(parcel.readStrongBinder());
                int i11 = parcel.readInt();
                vh.f(parcel);
                k0 k0VarO0 = o0(aVarZ2, e3Var2, string2, ksVarI5, i11);
                parcel2.writeNoException();
                vh.e(parcel2, k0VarO0);
                return true;
            case 3:
                a aVarZ3 = b.z1(parcel.readStrongBinder());
                String string3 = parcel.readString();
                ks ksVarI6 = is.i4(parcel.readStrongBinder());
                int i12 = parcel.readInt();
                vh.f(parcel);
                g0 g0VarN0 = n0(aVarZ3, string3, ksVarI6, i12);
                parcel2.writeNoException();
                vh.e(parcel2, g0VarN0);
                return true;
            case 4:
                b.z1(parcel.readStrongBinder());
                vh.f(parcel);
                parcel2.writeNoException();
                parcel2.writeStrongBinder(null);
                return true;
            case 5:
                a aVarZ4 = b.z1(parcel.readStrongBinder());
                a aVarZ5 = b.z1(parcel.readStrongBinder());
                vh.f(parcel);
                ko koVarJ0 = j0(aVarZ4, aVarZ5);
                parcel2.writeNoException();
                vh.e(parcel2, koVarJ0);
                return true;
            case 6:
                a aVarZ6 = b.z1(parcel.readStrongBinder());
                ks ksVarI7 = is.i4(parcel.readStrongBinder());
                int i13 = parcel.readInt();
                vh.f(parcel);
                Context context = (Context) b.G1(aVarZ6);
                q20 q20Var = q20.a(context, ksVarI7, i13).f11837b;
                context.getClass();
                fq0 fq0Var = (fq0) ((mt1) new zu(q20Var, context, (String) null).f15778a).zzb();
                parcel2.writeNoException();
                vh.e(parcel2, fq0Var);
                return true;
            case 7:
                b.z1(parcel.readStrongBinder());
                vh.f(parcel);
                parcel2.writeNoException();
                parcel2.writeStrongBinder(null);
                return true;
            case 8:
                a aVarZ7 = b.z1(parcel.readStrongBinder());
                vh.f(parcel);
                qu quVarZzf = zzf(aVarZ7);
                parcel2.writeNoException();
                vh.e(parcel2, quVarZzf);
                return true;
            case 9:
                a aVarZ8 = b.z1(parcel.readStrongBinder());
                int i14 = parcel.readInt();
                vh.f(parcel);
                g1 g1VarQ0 = Q0(aVarZ8, i14);
                parcel2.writeNoException();
                vh.e(parcel2, g1VarQ0);
                return true;
            case 10:
                a aVarZ9 = b.z1(parcel.readStrongBinder());
                e3 e3Var3 = (e3) vh.b(parcel, e3.CREATOR);
                String string4 = parcel.readString();
                int i15 = parcel.readInt();
                vh.f(parcel);
                j jVar = new j((Context) b.G1(aVarZ9), e3Var3, string4, new a8.a(ModuleDescriptor.MODULE_VERSION, i15, 0, true, false));
                parcel2.writeNoException();
                vh.e(parcel2, jVar);
                return true;
            case 11:
                a aVarZ10 = b.z1(parcel.readStrongBinder());
                a aVarZ11 = b.z1(parcel.readStrongBinder());
                a aVarZ12 = b.z1(parcel.readStrongBinder());
                vh.f(parcel);
                ob0 ob0Var = new ob0((View) b.G1(aVarZ10), (HashMap) b.G1(aVarZ11), (HashMap) b.G1(aVarZ12));
                parcel2.writeNoException();
                vh.e(parcel2, ob0Var);
                return true;
            case 12:
                a aVarZ13 = b.z1(parcel.readStrongBinder());
                String string5 = parcel.readString();
                ks ksVarI8 = is.i4(parcel.readStrongBinder());
                int i16 = parcel.readInt();
                vh.f(parcel);
                jw jwVarN3 = N3(aVarZ13, string5, ksVarI8, i16);
                parcel2.writeNoException();
                vh.e(parcel2, jwVarN3);
                return true;
            case 13:
                a aVarZ14 = b.z1(parcel.readStrongBinder());
                e3 e3Var4 = (e3) vh.b(parcel, e3.CREATOR);
                String string6 = parcel.readString();
                ks ksVarI9 = is.i4(parcel.readStrongBinder());
                int i17 = parcel.readInt();
                vh.f(parcel);
                k0 k0VarI1 = I1(aVarZ14, e3Var4, string6, ksVarI9, i17);
                parcel2.writeNoException();
                vh.e(parcel2, k0VarI1);
                return true;
            case 14:
                a aVarZ15 = b.z1(parcel.readStrongBinder());
                ks ksVarI10 = is.i4(parcel.readStrongBinder());
                int i18 = parcel.readInt();
                vh.f(parcel);
                tx txVarF1 = f1(aVarZ15, ksVarI10, i18);
                parcel2.writeNoException();
                vh.e(parcel2, txVarF1);
                return true;
            case 15:
                a aVarZ16 = b.z1(parcel.readStrongBinder());
                ks ksVarI11 = is.i4(parcel.readStrongBinder());
                int i19 = parcel.readInt();
                vh.f(parcel);
                iu iuVarT1 = T1(aVarZ16, ksVarI11, i19);
                parcel2.writeNoException();
                vh.e(parcel2, iuVarT1);
                return true;
            case 16:
                a aVarZ17 = b.z1(parcel.readStrongBinder());
                ks ksVarI12 = is.i4(parcel.readStrongBinder());
                int i20 = parcel.readInt();
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.h5.client.IH5AdsEventListener");
                    hqVar = iInterfaceQueryLocalInterface instanceof hq ? (hq) iInterfaceQueryLocalInterface : new hq(strongBinder, "com.google.android.gms.ads.internal.h5.client.IH5AdsEventListener", 0);
                }
                vh.f(parcel);
                Context context2 = (Context) b.G1(aVarZ17);
                q20 q20Var2 = q20.a(context2, ksVarI12, i20).f11837b;
                context2.getClass();
                hqVar.getClass();
                if0 if0Var = (if0) new w20(q20Var2, context2, hqVar).f14046e.zzb();
                parcel2.writeNoException();
                vh.e(parcel2, if0Var);
                return true;
            case 17:
                a aVarZ18 = b.z1(parcel.readStrongBinder());
                ks ksVarI13 = is.i4(parcel.readStrongBinder());
                int i21 = parcel.readInt();
                vh.f(parcel);
                t1 t1VarA0 = A0(aVarZ18, ksVarI13, i21);
                parcel2.writeNoException();
                vh.e(parcel2, t1VarA0);
                return true;
            case 18:
                a aVarZ19 = b.z1(parcel.readStrongBinder());
                ks ksVarI14 = is.i4(parcel.readStrongBinder());
                int i22 = parcel.readInt();
                vh.f(parcel);
                s0 s0VarT0 = t0(aVarZ19, ksVarI14, i22);
                parcel2.writeNoException();
                vh.e(parcel2, s0VarT0);
                return true;
            default:
                return false;
        }
    }

    @Override // v7.x0
    public final ko j0(a aVar, a aVar2) {
        return new pb0((FrameLayout) b.G1(aVar), (FrameLayout) b.G1(aVar2));
    }

    @Override // v7.x0
    public final g0 n0(a aVar, String str, ks ksVar, int i4) {
        Context context = (Context) b.G1(aVar);
        return new ol0(q20.a(context, ksVar, i4), context, str);
    }

    @Override // v7.x0
    public final k0 o0(a aVar, e3 e3Var, String str, ks ksVar, int i4) {
        Context context = (Context) b.G1(aVar);
        q20 q20Var = q20.a(context, ksVar, i4).f11837b;
        context.getClass();
        e3Var.getClass();
        str.getClass();
        return (ul0) ((mt1) new wy0(q20Var, context, str, e3Var).f14356b).zzb();
    }

    @Override // v7.x0
    public final s0 t0(a aVar, ks ksVar, int i4) {
        return (hu0) q20.a((Context) b.G1(aVar), ksVar, i4).I.zzb();
    }

    @Override // v7.x0
    public final qu zzf(a aVar) {
        Activity activity = (Activity) b.G1(aVar);
        AdOverlayInfoParcel adOverlayInfoParcelE = AdOverlayInfoParcel.e(activity.getIntent());
        if (adOverlayInfoParcelE == null) {
            return new d(activity, 4);
        }
        int i4 = adOverlayInfoParcelE.G;
        if (i4 == 1) {
            return new d(activity, 3);
        }
        if (i4 == 2) {
            return new d(activity, 1);
        }
        if (i4 == 3) {
            return new d(activity, 2);
        }
        if (i4 != 4) {
            return i4 != 5 ? new d(activity, 4) : new d(activity, 0);
        }
        return new y7.b(activity, adOverlayInfoParcelE);
    }
}
