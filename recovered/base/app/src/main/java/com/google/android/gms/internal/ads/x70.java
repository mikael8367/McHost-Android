package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class x70 implements f90 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ x70 f14472b = new x70(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ x70 f14473c = new x70(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ x70 f14474d = new x70(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ x70 f14475e = new x70(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ x70 f14476f = new x70(4);
    public static final /* synthetic */ x70 C = new x70(5);
    public static final /* synthetic */ x70 D = new x70(6);
    public static final /* synthetic */ x70 E = new x70(7);
    public static final /* synthetic */ x70 F = new x70(8);
    public static final /* synthetic */ x70 G = new x70(9);
    public static final /* synthetic */ x70 H = new x70(10);
    public static final /* synthetic */ x70 I = new x70(11);
    public static final /* synthetic */ x70 J = new x70(12);
    public static final /* synthetic */ x70 K = new x70(13);
    public static final /* synthetic */ x70 L = new x70(14);
    public static final /* synthetic */ x70 M = new x70(15);
    public static final /* synthetic */ x70 N = new x70(16);
    public static final /* synthetic */ x70 O = new x70(17);
    public static final /* synthetic */ x70 P = new x70(18);
    public static final /* synthetic */ x70 Q = new x70(19);
    public static final /* synthetic */ x70 R = new x70(20);
    public static final /* synthetic */ x70 S = new x70(21);
    public static final /* synthetic */ x70 T = new x70(22);
    public static final /* synthetic */ x70 U = new x70(23);
    public static final /* synthetic */ x70 V = new x70(24);
    public static final /* synthetic */ x70 W = new x70(26);
    public static final /* synthetic */ x70 X = new x70(27);
    public static final /* synthetic */ x70 Y = new x70(28);
    public static final /* synthetic */ x70 Z = new x70(29);

    public /* synthetic */ x70(int i4) {
        this.f14477a = i4;
    }

    @Override // com.google.android.gms.internal.ads.f90
    /* JADX INFO: renamed from: zza */
    public final void mo38zza(Object obj) {
        int i4;
        int i10;
        switch (this.f14477a) {
            case 0:
                ((k70) obj).j();
                return;
            case 1:
                ((k70) obj).zze();
                return;
            case 2:
                ((k70) obj).zzf();
                return;
            case 3:
                ((k70) obj).t();
                return;
            case 4:
                ((b80) obj).zzg();
                return;
            case 5:
                ((l8.a) obj).f();
                return;
            case 6:
                ((h80) obj).zzl();
                return;
            case 7:
                ((y7.k) obj).z1();
                return;
            case 8:
                ((y7.k) obj).Z();
                return;
            case 9:
                ((y7.k) obj).u0();
                return;
            case 10:
                ((y7.k) obj).i0();
                return;
            case 11:
                ((y7.k) obj).g1();
                return;
            case 12:
                ((y7.k) obj).M1();
                return;
            case 13:
                ((y7.k) obj).m0();
                return;
            case 14:
                ((y7.k) obj).J0();
                return;
            case 15:
                ((y7.k) obj).O3();
                return;
            case 16:
                ((y7.k) obj).zzh();
                return;
            case 17:
                ((m80) obj).zzk();
                return;
            case 18:
                ql0 ql0Var = (ql0) ((n80) obj);
                synchronized (ql0Var) {
                    hp0 hp0Var = ql0Var.f12088b;
                    if (hp0Var.d()) {
                        hp0Var.c();
                        return;
                    }
                    a90 a90Var = hp0Var.j;
                    o80 o80Var = hp0Var.f8722h;
                    synchronized (a90Var) {
                        i4 = a90Var.f6189b;
                    }
                    o80Var.B1(i4);
                    return;
                }
            case 19:
                ql0 ql0Var2 = (ql0) ((n80) obj);
                synchronized (ql0Var2) {
                    try {
                        if (!ql0Var2.f12088b.d()) {
                            hp0 hp0Var2 = ql0Var2.f12088b;
                            a90 a90Var2 = hp0Var2.j;
                            o80 o80Var2 = hp0Var2.f8722h;
                            synchronized (a90Var2) {
                                i10 = a90Var2.f6188a;
                            }
                            o80Var2.A1(i10);
                            return;
                        }
                        qq0 qq0Var = ql0Var2.f12092f;
                        v7.e3 e3VarN = qq0Var.f12126b;
                        w40 w40Var = ql0Var2.E;
                        if (w40Var != null && qq0Var.f12140q) {
                            e3VarN = bp1.n(ql0Var2.f12087a, Collections.singletonList(w40Var.f14074o));
                        }
                        synchronized (ql0Var2) {
                            qq0 qq0Var2 = ql0Var2.f12092f;
                            qq0Var2.f12126b = e3VarN;
                            qq0Var2.f12140q = ql0Var2.f12091e.J;
                            qq0Var.f12139p = true;
                            try {
                                ql0Var2.i4(qq0Var.f12125a);
                            } catch (RemoteException unused) {
                                int i11 = z7.z.f37050b;
                                a8.m.f("Failed to refresh the banner ad.");
                            }
                            ql0Var2.f12092f.f12139p = false;
                            break;
                        }
                        return;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    throw th2;
                }
            case 20:
                ((v80) obj).c();
                return;
            case 21:
                ((x80) obj).k();
                return;
            case 22:
                ((x80) obj).w();
                return;
            case 23:
                ((c90) obj).k();
                return;
            case 24:
                ((e90) obj).c();
                return;
            case 25:
                ((k90) obj).zzd("MalformedJson");
                return;
            case 26:
                ((k90) obj).zze();
                return;
            case 27:
                ((k90) obj).zzf();
                return;
            case 28:
                ((l90) obj).zzg();
                return;
            default:
                ((l90) obj).zzh();
                return;
        }
    }
}
