package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i7 extends j7 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final byte[] f8934o = {79, 112, 117, 115, 72, 101, 97, 100};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final byte[] f8935p = {79, 112, 117, 115, 84, 97, 103, 115};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f8936n;

    public static boolean e(bn0 bn0Var, byte[] bArr) {
        if (bn0Var.B() < 8) {
            return false;
        }
        int i4 = bn0Var.f6618b;
        byte[] bArr2 = new byte[8];
        bn0Var.H(bArr2, 0, 8);
        bn0Var.E(i4);
        return Arrays.equals(bArr2, bArr);
    }

    @Override // com.google.android.gms.internal.ads.j7
    public final void a(boolean z2) {
        super.a(z2);
        if (z2) {
            this.f8936n = false;
        }
    }

    @Override // com.google.android.gms.internal.ads.j7
    public final long b(bn0 bn0Var) {
        byte[] bArr = bn0Var.f6617a;
        return (((long) this.f9306i) * tt.G(bArr[0], bArr.length > 1 ? bArr[1] : (byte) 0)) / 1000000;
    }

    @Override // com.google.android.gms.internal.ads.j7
    public final boolean c(bn0 bn0Var, long j, zu zuVar) {
        if (e(bn0Var, f8934o)) {
            byte[] bArrCopyOf = Arrays.copyOf(bn0Var.f6617a, bn0Var.f6619c);
            int i4 = bArrCopyOf[9] & 255;
            ArrayList arrayListI = tt.i(bArrCopyOf);
            if (((jy1) zuVar.f15778a) == null) {
                nx1 nx1Var = new nx1();
                nx1Var.d("audio/ogg");
                nx1Var.e("audio/opus");
                nx1Var.G = i4;
                nx1Var.I = 48000;
                nx1Var.f11040q = arrayListI;
                zuVar.f15778a = new jy1(nx1Var);
                return true;
            }
        } else {
            if (!e(bn0Var, f8935p)) {
                ((jy1) zuVar.f15778a).getClass();
                return false;
            }
            ((jy1) zuVar.f15778a).getClass();
            if (!this.f8936n) {
                this.f8936n = true;
                bn0Var.G(8);
                d8 d8VarA = n3.a(v61.o((String[]) yv0.s(bn0Var, false, false).f8039b));
                if (d8VarA != null) {
                    jy1 jy1Var = (jy1) zuVar.f15778a;
                    jy1Var.getClass();
                    nx1 nx1Var2 = new nx1(jy1Var);
                    nx1Var2.f11034k = d8VarA.b(((jy1) zuVar.f15778a).f9557l);
                    zuVar.f15778a = new jy1(nx1Var2);
                    return true;
                }
            }
        }
        return true;
    }
}
