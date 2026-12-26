package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d7 extends j7 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public u2 f7170n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public e6 f7171o;

    @Override // com.google.android.gms.internal.ads.j7
    public final void a(boolean z2) {
        super.a(z2);
        if (z2) {
            this.f7170n = null;
            this.f7171o = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.j7
    public final long b(bn0 bn0Var) {
        byte[] bArr = bn0Var.f6617a;
        if (bArr[0] != -1) {
            return -1L;
        }
        int i4 = (bArr[2] & 255) >> 4;
        if (i4 == 6) {
            bn0Var.G(4);
            bn0Var.o();
        } else if (i4 == 7) {
            i4 = 7;
            bn0Var.G(4);
            bn0Var.o();
        }
        int iW = iz.w(i4, bn0Var);
        bn0Var.E(0);
        return iW;
    }

    @Override // com.google.android.gms.internal.ads.j7
    public final boolean c(bn0 bn0Var, long j, zu zuVar) {
        byte[] bArr = bn0Var.f6617a;
        u2 u2Var = this.f7170n;
        if (u2Var == null) {
            u2 u2Var2 = new u2(bArr, 17);
            this.f7170n = u2Var2;
            nx1 nx1Var = new nx1(u2Var2.b(Arrays.copyOfRange(bArr, 9, bn0Var.f6619c), null));
            nx1Var.d("audio/ogg");
            zuVar.f15778a = new jy1(nx1Var);
            return true;
        }
        byte b10 = bArr[0];
        if ((b10 & 127) != 3) {
            if (b10 != -1) {
                return true;
            }
            e6 e6Var = this.f7171o;
            if (e6Var != null) {
                e6Var.f7563a = j;
                zuVar.f15779b = e6Var;
            }
            ((jy1) zuVar.f15778a).getClass();
            return false;
        }
        zu zuVarC = s80.C(bn0Var);
        u2 u2Var3 = new u2(u2Var.f13416a, u2Var.f13417b, u2Var.f13418c, u2Var.f13419d, u2Var.f13420e, u2Var.f13422g, u2Var.f13423h, u2Var.j, zuVarC, u2Var.f13426l);
        this.f7170n = u2Var3;
        e6 e6Var2 = new e6();
        e6Var2.f7565c = u2Var3;
        e6Var2.f7566d = zuVarC;
        e6Var2.f7563a = -1L;
        e6Var2.f7564b = -1L;
        this.f7171o = e6Var2;
        return true;
    }
}
