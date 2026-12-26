package com.google.android.gms.internal.ads;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f6751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6752b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6753c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f6754d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f6755e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f6756f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f6757g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f6758h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f6759i;
    public final int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f6760k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f6761l;

    public c2(ArrayList arrayList, int i4, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, float f10, String str) {
        this.f6751a = arrayList;
        this.f6752b = i4;
        this.f6753c = i10;
        this.f6754d = i11;
        this.f6755e = i12;
        this.f6756f = i13;
        this.f6757g = i14;
        this.f6758h = i15;
        this.f6759i = i16;
        this.j = i17;
        this.f6760k = f10;
        this.f6761l = str;
    }

    public static c2 a(bn0 bn0Var) throws ra {
        String str;
        int i4;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        float f10;
        int i15;
        int i16;
        try {
            bn0Var.G(4);
            int iK = (bn0Var.K() & 3) + 1;
            if (iK == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int iK2 = bn0Var.K() & 31;
            for (int i17 = 0; i17 < iK2; i17++) {
                int iL = bn0Var.L();
                int i18 = bn0Var.f6618b;
                bn0Var.G(iL);
                byte[] bArr = bn0Var.f6617a;
                byte[] bArr2 = eb0.f7605a;
                byte[] bArr3 = new byte[iL + 4];
                System.arraycopy(eb0.f7605a, 0, bArr3, 0, 4);
                System.arraycopy(bArr, i18, bArr3, 4, iL);
                arrayList.add(bArr3);
            }
            int iK3 = bn0Var.K();
            for (int i19 = 0; i19 < iK3; i19++) {
                int iL2 = bn0Var.L();
                int i20 = bn0Var.f6618b;
                bn0Var.G(iL2);
                byte[] bArr4 = bn0Var.f6617a;
                byte[] bArr5 = eb0.f7605a;
                byte[] bArr6 = new byte[iL2 + 4];
                System.arraycopy(eb0.f7605a, 0, bArr6, 0, 4);
                System.arraycopy(bArr4, i20, bArr6, 4, iL2);
                arrayList.add(bArr6);
            }
            if (iK2 > 0) {
                k41 k41VarF = iz.F((byte[]) arrayList.get(0), 5, ((byte[]) arrayList.get(0)).length);
                int i21 = k41VarF.f9676e;
                int i22 = k41VarF.f9677f;
                int i23 = k41VarF.f9679h + 8;
                int i24 = k41VarF.f9680i + 8;
                int i25 = k41VarF.j;
                int i26 = k41VarF.f9681k;
                int i27 = k41VarF.f9682l;
                int i28 = k41VarF.f9683m;
                float f11 = k41VarF.f9678g;
                int i29 = k41VarF.f9672a;
                int i30 = k41VarF.f9673b;
                int i31 = k41VarF.f9674c;
                byte[] bArr7 = eb0.f7605a;
                str = String.format("avc1.%02X%02X%02X", Integer.valueOf(i29), Integer.valueOf(i30), Integer.valueOf(i31));
                i12 = i26;
                i13 = i27;
                i14 = i28;
                f10 = f11;
                i10 = i22;
                i11 = i23;
                i15 = i24;
                i16 = i25;
                i4 = i21;
            } else {
                str = null;
                i4 = -1;
                i10 = -1;
                i11 = -1;
                i12 = -1;
                i13 = -1;
                i14 = 16;
                f10 = 1.0f;
                i15 = -1;
                i16 = -1;
            }
            return new c2(arrayList, iK, i4, i10, i11, i15, i16, i12, i13, i14, f10, str);
        } catch (ArrayIndexOutOfBoundsException e10) {
            throw ra.a(e10, "Error parsing AVC config");
        }
    }
}
