package com.google.android.gms.internal.ads;

import android.util.SparseArray;
import com.google.protobuf.CodedOutputStream;
import java.io.EOFException;
import java.io.InterruptedIOException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z9 implements p2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f15602e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f15603f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f15604g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f15605h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public b4 f15606i;
    public r2 j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f15607k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final xq0 f15598a = new xq0();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final bn0 f15600c = new bn0(CodedOutputStream.DEFAULT_BUFFER_SIZE);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SparseArray f15599b = new SparseArray();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final x9 f15601d = new x9(0);

    static {
        int i4 = bp1.L;
    }

    public final void a() {
        int i4 = 0;
        while (true) {
            SparseArray sparseArray = this.f15599b;
            if (i4 >= sparseArray.size()) {
                return;
            }
            ((y9) sparseArray.valueAt(i4)).f14796a.zzm();
            i4++;
        }
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final boolean c(q2 q2Var) throws EOFException, InterruptedIOException {
        byte[] bArr = new byte[14];
        k2 k2Var = (k2) q2Var;
        k2Var.l(bArr, 0, 14, false);
        if ((((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) == 442 && (bArr[4] & 196) == 68 && (bArr[6] & 4) == 4 && (bArr[8] & 4) == 4 && (bArr[9] & 1) == 1 && (bArr[12] & 3) == 3) {
            k2Var.b(bArr[13] & 7, false);
            k2Var.l(bArr, 0, 3, false);
            if ((((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8) | (bArr[2] & 255)) == 1) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final void d(r2 r2Var) {
        this.j = r2Var;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0021  */
    @Override // com.google.android.gms.internal.ads.p2
    public final void e(long j, long j10) {
        long j11;
        xq0 xq0Var = this.f15598a;
        synchronized (xq0Var) {
            j11 = xq0Var.f14619b;
        }
        if (j11 != -9223372036854775807L) {
            long jA = xq0Var.a();
            if (jA != -9223372036854775807L && jA != 0 && jA != j10) {
                xq0Var.b(j10);
            }
        } else {
            xq0Var.b(j10);
        }
        b4 b4Var = this.f15606i;
        if (b4Var != null) {
            b4Var.a(j10);
        }
        int i4 = 0;
        while (true) {
            SparseArray sparseArray = this.f15599b;
            if (i4 >= sparseArray.size()) {
                return;
            }
            y9 y9Var = (y9) sparseArray.valueAt(i4);
            y9Var.f14802g = false;
            y9Var.f14796a.zza();
            i4++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:152:0x0359  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.gms.internal.ads.p2
    public final int f(q2 q2Var, cf.e4 e4Var) {
        ?? r7;
        int i4;
        h9 j9Var;
        long j;
        r2 r2Var = this.j;
        r2Var.getClass();
        long jZzo = q2Var.zzo();
        long j10 = -9223372036854775807L;
        x9 x9Var = this.f15601d;
        if (jZzo != -1) {
            boolean z2 = x9Var.f14493c;
            bn0 bn0Var = x9Var.f14492b;
            if (!z2) {
                if (!x9Var.f14495e) {
                    long jZzo2 = q2Var.zzo();
                    int iMin = (int) Math.min(20000L, jZzo2);
                    long j11 = jZzo2 - ((long) iMin);
                    if (q2Var.zzn() != j11) {
                        e4Var.f3573a = j11;
                        return 1;
                    }
                    bn0Var.y(iMin);
                    q2Var.zzl();
                    q2Var.i(bn0Var.f6617a, 0, iMin);
                    int i10 = bn0Var.f6618b;
                    for (int i11 = bn0Var.f6619c - 4; i11 >= i10; i11--) {
                        if (x9.c(bn0Var.f6617a, i11) == 442) {
                            bn0Var.E(i11 + 4);
                            long jA = x9.a(bn0Var);
                            if (jA != -9223372036854775807L) {
                                j10 = jA;
                                break;
                            }
                        }
                    }
                    x9Var.f14497g = j10;
                    x9Var.f14495e = true;
                    return 0;
                }
                if (x9Var.f14497g == -9223372036854775807L) {
                    byte[] bArr = zr0.f15761b;
                    int length = bArr.length;
                    bn0Var.z(0, bArr);
                    x9Var.f14493c = true;
                    q2Var.zzl();
                    return 0;
                }
                if (x9Var.f14494d) {
                    long j12 = x9Var.f14496f;
                    if (j12 == -9223372036854775807L) {
                        byte[] bArr2 = zr0.f15761b;
                        int length2 = bArr2.length;
                        bn0Var.z(0, bArr2);
                        x9Var.f14493c = true;
                        q2Var.zzl();
                        return 0;
                    }
                    xq0 xq0Var = x9Var.f14491a;
                    x9Var.f14498h = xq0Var.d(x9Var.f14497g) - xq0Var.c(j12);
                    byte[] bArr3 = zr0.f15761b;
                    int length3 = bArr3.length;
                    bn0Var.z(0, bArr3);
                    x9Var.f14493c = true;
                    q2Var.zzl();
                    return 0;
                }
                int iMin2 = (int) Math.min(20000L, q2Var.zzo());
                if (q2Var.zzn() != 0) {
                    e4Var.f3573a = 0L;
                    return 1;
                }
                bn0Var.y(iMin2);
                q2Var.zzl();
                q2Var.i(bn0Var.f6617a, 0, iMin2);
                int i12 = bn0Var.f6619c;
                for (int i13 = bn0Var.f6618b; i13 < i12 - 3; i13++) {
                    if (x9.c(bn0Var.f6617a, i13) == 442) {
                        bn0Var.E(i13 + 4);
                        long jA2 = x9.a(bn0Var);
                        if (jA2 != -9223372036854775807L) {
                            j = jA2;
                            x9Var.f14496f = j;
                            x9Var.f14494d = true;
                            return 0;
                        }
                    }
                }
                j = -9223372036854775807L;
                x9Var.f14496f = j;
                x9Var.f14494d = true;
                return 0;
            }
        }
        if (this.f15607k) {
            r7 = 1;
        } else {
            this.f15607k = true;
            long j13 = x9Var.f14498h;
            if (j13 != -9223372036854775807L) {
                xq0 xq0Var2 = x9Var.f14491a;
                bc1 bc1Var = new bc1(10);
                zu zuVar = new zu();
                zuVar.f15778a = xq0Var2;
                zuVar.f15779b = new bn0();
                b4 b4Var = new b4(bc1Var, zuVar, j13, j13 + 1, 0L, jZzo, 188L, 1000);
                this.f15606i = b4Var;
                this.j.A(b4Var.f6456a);
                r7 = 1;
            } else {
                r7 = 1;
                r2Var.A(new t2(j13, 0L));
            }
        }
        b4 b4Var2 = this.f15606i;
        if (b4Var2 != null && b4Var2.f6458c != null) {
            return b4Var2.b(q2Var, e4Var);
        }
        q2Var.zzl();
        long jZzm = jZzo != -1 ? jZzo - q2Var.zzm() : -1L;
        if (jZzm != -1 && jZzm < 4) {
            a();
            return -1;
        }
        bn0 bn0Var2 = this.f15600c;
        int i14 = 0;
        if (!q2Var.l(bn0Var2.f6617a, 0, 4, r7)) {
            a();
            return -1;
        }
        bn0Var2.E(0);
        int iB = bn0Var2.b();
        if (iB == 441) {
            a();
            return -1;
        }
        if (iB == 442) {
            q2Var.i(bn0Var2.f6617a, 0, 10);
            bn0Var2.E(9);
            q2Var.e((bn0Var2.K() & 7) + 14);
            return 0;
        }
        if (iB == 443) {
            q2Var.i(bn0Var2.f6617a, 0, 2);
            bn0Var2.E(0);
            q2Var.e(bn0Var2.L() + 6);
            return 0;
        }
        if ((iB >> 8) != r7) {
            q2Var.e(r7);
            return 0;
        }
        int i15 = iB & 255;
        SparseArray sparseArray = this.f15599b;
        y9 y9Var = (y9) sparseArray.get(i15);
        if (!this.f15602e) {
            if (y9Var == null) {
                h9 h9Var = null;
                if (i15 == 189) {
                    a9 a9Var = new a9(null, 0, 0, "video/mp2p");
                    this.f15603f = r7;
                    this.f15605h = q2Var.zzn();
                    h9Var = a9Var;
                } else {
                    if ((iB & 224) == 192) {
                        j9Var = new t9(null, 0, "video/mp2p");
                        this.f15603f = r7;
                        this.f15605h = q2Var.zzn();
                    } else if ((iB & 240) == 224) {
                        j9Var = new j9(null, "video/mp2p");
                        this.f15604g = r7;
                        this.f15605h = q2Var.zzn();
                    }
                    h9Var = j9Var;
                }
                if (h9Var != null) {
                    h9Var.a(this.j, new ga(Integer.MIN_VALUE, i15, 256));
                    y9Var = new y9(h9Var, this.f15598a, i15 == 189 ? r7 : 0);
                    sparseArray.put(i15, y9Var);
                }
            }
            long j14 = 1048576;
            if (this.f15603f && this.f15604g) {
                j14 = 8192 + this.f15605h;
            }
            if (q2Var.zzn() > j14) {
                this.f15602e = r7;
                this.j.z();
            }
        }
        q2Var.i(bn0Var2.f6617a, 0, 2);
        bn0Var2.E(0);
        int iL = bn0Var2.L() + 6;
        if (y9Var == null) {
            q2Var.e(iL);
            return 0;
        }
        bn0Var2.y(iL);
        q2Var.d(bn0Var2.f6617a, 0, iL);
        bn0Var2.E(6);
        xq0 xq0Var3 = y9Var.f14797b;
        gl0 gl0Var = y9Var.f14798c;
        bn0Var2.H(gl0Var.f8314a, 0, 3);
        gl0Var.d(0);
        gl0Var.f(8);
        y9Var.f14800e = gl0Var.g();
        y9Var.f14801f = gl0Var.g();
        gl0Var.f(6);
        bn0Var2.H(gl0Var.f8314a, 0, gl0Var.h(8));
        gl0Var.d(0);
        y9Var.f14803h = 0L;
        if (y9Var.f14800e) {
            gl0Var.f(4);
            long jH = gl0Var.h(3);
            gl0Var.f(r7);
            int iH = gl0Var.h(15) << 15;
            gl0Var.f(r7);
            long jH2 = gl0Var.h(15);
            gl0Var.f(r7);
            if (!y9Var.f14802g && y9Var.f14801f) {
                gl0Var.f(4);
                long jH3 = ((long) gl0Var.h(3)) << 30;
                gl0Var.f(r7);
                int iH2 = gl0Var.h(15) << 15;
                gl0Var.f(r7);
                long jH4 = gl0Var.h(15);
                gl0Var.f(r7);
                xq0Var3.c(((long) iH2) | jH3 | jH4);
                y9Var.f14802g = r7;
            }
            y9Var.f14803h = xq0Var3.c((jH << 30) | ((long) iH) | jH2);
        } else {
            i14 = 0;
        }
        if (y9Var.f14799d) {
            i4 = 4;
            if (bn0Var2.B() >= 4) {
                int I = bn0Var2.I();
                if ((I < 128 || I > 143) && (I < 160 || I > 167)) {
                    i4 = 4;
                } else {
                    i4 = 4;
                    bn0Var2.G(4);
                }
            }
        } else {
            i4 = 4;
        }
        h9 h9Var2 = y9Var.f14796a;
        h9Var2.b(i4, y9Var.f14803h);
        h9Var2.c(bn0Var2);
        h9Var2.zzf();
        bn0Var2.C(bn0Var2.f6617a.length);
        return i14;
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final void zzf() {
    }
}
