package com.google.android.gms.internal.ads;

import java.io.EOFException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o3 implements p2 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int[] f11140l = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int[] f11141m = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final byte[] f11142n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final byte[] f11143o;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f11145b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f11146c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11147d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11148e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public r2 f11150g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public l3 f11151h;
    public t2 j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f11153k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f11144a = new byte[1];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11149f = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public l3 f11152i = new n2();

    static {
        String str = zr0.f15760a;
        Charset charset = StandardCharsets.UTF_8;
        f11142n = "#!AMR\n".getBytes(charset);
        f11143o = "#!AMR-WB\n".getBytes(charset);
    }

    public final boolean a(q2 q2Var) {
        q2Var.zzl();
        byte[] bArr = f11142n;
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        q2Var.i(bArr2, 0, length);
        if (Arrays.equals(bArr2, bArr)) {
            this.f11145b = false;
            q2Var.e(bArr.length);
            return true;
        }
        q2Var.zzl();
        byte[] bArr3 = f11143o;
        int length2 = bArr3.length;
        byte[] bArr4 = new byte[length2];
        q2Var.i(bArr4, 0, length2);
        if (!Arrays.equals(bArr4, bArr3)) {
            return false;
        }
        this.f11145b = true;
        q2Var.e(bArr3.length);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final boolean c(q2 q2Var) {
        return a(q2Var);
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final void d(r2 r2Var) {
        this.f11150g = r2Var;
        l3 l3VarB = r2Var.b(0, 1);
        this.f11151h = l3VarB;
        this.f11152i = l3VarB;
        r2Var.z();
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final void e(long j, long j10) {
        this.f11146c = 0L;
        this.f11147d = 0;
        this.f11148e = 0;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0094  */
    /* JADX WARN: Code duplicated, block: B:36:0x0096  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:55:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:59:0x0105  */
    /* JADX WARN: Code duplicated, block: B:62:0x010e  */
    @Override // com.google.android.gms.internal.ads.p2
    public final int f(q2 q2Var, cf.e4 e4Var) throws ra {
        byte b10;
        int iD;
        int i4;
        this.f11151h.getClass();
        String str = zr0.f15760a;
        if (q2Var.zzn() == 0 && !a(q2Var)) {
            throw ra.a(null, "Could not find AMR header.");
        }
        boolean z2 = this.f11153k;
        int[] iArr = f11140l;
        int[] iArr2 = f11141m;
        if (!z2) {
            this.f11153k = true;
            boolean z8 = this.f11145b;
            String str2 = true != z8 ? "audio/amr" : "audio/amr-wb";
            String str3 = true != z8 ? "audio/3gpp" : "audio/amr-wb";
            int i10 = true != z8 ? 8000 : 16000;
            int i11 = z8 ? iArr2[8] : iArr[7];
            l3 l3Var = this.f11151h;
            nx1 nx1Var = new nx1();
            nx1Var.d(str2);
            nx1Var.e(str3);
            nx1Var.f11038o = i11;
            nx1Var.G = 1;
            nx1Var.I = i10;
            l3Var.b(new jy1(nx1Var));
        }
        int i12 = this.f11148e;
        if (i12 == 0) {
            try {
                q2Var.zzl();
                byte[] bArr = this.f11144a;
                q2Var.i(bArr, 0, 1);
                byte b11 = bArr[0];
                if ((b11 & 131) > 0) {
                    StringBuilder sb2 = new StringBuilder(String.valueOf((int) b11).length() + 38);
                    sb2.append("Invalid padding bits for frame header ");
                    sb2.append((int) b11);
                    throw ra.a(null, sb2.toString());
                }
                boolean z10 = this.f11145b;
                int i13 = (b11 >> 3) & 15;
                if (!z10) {
                    if (!z10) {
                        if (i13 >= 12 && i13 <= 14) {
                        }
                    }
                    String str4 = true != z10 ? "NB" : "WB";
                    StringBuilder sb3 = new StringBuilder(String.valueOf(i13).length() + 26);
                    sb3.append("Illegal AMR ");
                    sb3.append(str4);
                    sb3.append(" frame type ");
                    sb3.append(i13);
                    throw ra.a(null, sb3.toString());
                }
                if (i13 >= 10 && i13 <= 13) {
                    if (!z10) {
                        if (i13 >= 12) {
                        }
                    }
                    if (true != z10) {
                    }
                    StringBuilder sb4 = new StringBuilder(String.valueOf(i13).length() + 26);
                    sb4.append("Illegal AMR ");
                    sb4.append(str4);
                    sb4.append(" frame type ");
                    sb4.append(i13);
                    throw ra.a(null, sb4.toString());
                }
                i12 = z10 ? iArr2[i13] : iArr[i13];
                this.f11147d = i12;
                this.f11148e = i12;
                if (this.f11149f == -1) {
                    this.f11149f = i12;
                }
                iD = this.f11152i.d(q2Var, i12, true);
                if (iD == -1) {
                    b10 = -1;
                } else {
                    i4 = this.f11148e - iD;
                    this.f11148e = i4;
                    if (i4 <= 0) {
                        this.f11152i.e(this.f11146c, 1, this.f11147d, 0, null);
                        this.f11146c += 20000;
                    }
                    b10 = 0;
                }
            } catch (EOFException unused) {
            }
        } else {
            iD = this.f11152i.d(q2Var, i12, true);
            if (iD == -1) {
                b10 = -1;
            } else {
                i4 = this.f11148e - iD;
                this.f11148e = i4;
                if (i4 <= 0) {
                    this.f11152i.e(this.f11146c, 1, this.f11147d, 0, null);
                    this.f11146c += 20000;
                }
                b10 = 0;
            }
        }
        if (this.j == null) {
            t2 t2Var = new t2(-9223372036854775807L, 0L);
            this.j = t2Var;
            this.f11150g.A(t2Var);
        }
        return b10 == -1 ? -1 : 0;
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final void zzf() {
    }
}
