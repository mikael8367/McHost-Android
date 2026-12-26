package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class lw1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f10366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10367b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f10368c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final vz1 f10369d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f10370e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f10371f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ mw1 f10372g;

    public lw1(mw1 mw1Var, String str, int i4, vz1 vz1Var) {
        this.f10372g = mw1Var;
        this.f10366a = str;
        this.f10367b = i4;
        this.f10368c = vz1Var == null ? -1L : vz1Var.f14021d;
        if (vz1Var == null || !vz1Var.b()) {
            return;
        }
        this.f10369d = vz1Var;
    }

    public final boolean a(oh ohVar, oh ohVar2) {
        vz1 vz1Var;
        int i4 = this.f10367b;
        if (i4 < ohVar.a()) {
            mw1 mw1Var = this.f10372g;
            zg zgVar = mw1Var.f10704a;
            ohVar.b(i4, zgVar, 0L);
            int i10 = zgVar.f15665k;
            while (true) {
                if (i10 > zgVar.f15666l) {
                    i4 = -1;
                    break;
                }
                int iE = ohVar2.e(ohVar.f(i10));
                if (iE != -1) {
                    i4 = ohVar2.d(iE, mw1Var.f10705b, false).f11311c;
                    break;
                }
                i10++;
            }
        } else if (i4 >= ohVar2.a()) {
            i4 = -1;
            break;
        }
        this.f10367b = i4;
        return i4 != -1 && ((vz1Var = this.f10369d) == null || ohVar2.e(vz1Var.f14018a) != -1);
    }

    public final boolean b(fw1 fw1Var) {
        vz1 vz1Var = fw1Var.f8108d;
        if (vz1Var == null) {
            return this.f10367b != fw1Var.f8107c;
        }
        long j = this.f10368c;
        if (j == -1) {
            return false;
        }
        long j10 = vz1Var.f14021d;
        if (j10 > j) {
            return true;
        }
        vz1 vz1Var2 = this.f10369d;
        if (vz1Var2 == null) {
            return false;
        }
        oh ohVar = fw1Var.f8106b;
        int iE = ohVar.e(vz1Var.f14018a);
        int iE2 = ohVar.e(vz1Var2.f14018a);
        long j11 = vz1Var2.f14021d;
        int i4 = vz1Var2.f14019b;
        if (j10 < j11 || iE < iE2) {
            return false;
        }
        if (iE > iE2) {
            return true;
        }
        if (!vz1Var.b()) {
            int i10 = vz1Var.f14022e;
            return i10 == -1 || i10 > i4;
        }
        int i11 = vz1Var.f14019b;
        int i12 = vz1Var.f14020c;
        if (i11 <= i4) {
            return i11 == i4 && i12 > vz1Var2.f14020c;
        }
        return true;
    }
}
