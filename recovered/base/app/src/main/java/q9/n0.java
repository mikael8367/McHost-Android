package q9;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n0 extends t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j0 f30427a;

    public n0(j0 j0Var) {
        this.f30427a = j0Var;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        t0 t0Var = (t0) obj;
        int iZza = t0Var.zza();
        int iC = t0.c((byte) 64);
        if (iC != iZza) {
            return iC - t0Var.zza();
        }
        j0 j0Var = ((n0) t0Var).f30427a;
        j0 j0Var2 = this.f30427a;
        byte[] bArr = j0Var2.f30414b;
        int length = bArr.length;
        byte[] bArr2 = j0Var.f30414b;
        if (length != bArr2.length) {
            return bArr.length - bArr2.length;
        }
        return g0.f30402a.compare(j0Var2.j(), j0Var.j());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && n0.class == obj.getClass()) {
            return this.f30427a.equals(((n0) obj).f30427a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(t0.c((byte) 64)), this.f30427a});
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        a0 a0Var;
        int i4;
        boolean z2;
        b0 b0Var = d0.f30390d;
        d0 b0Var2 = b0Var.f30393c;
        if (b0Var2 == null) {
            a0 a0Var2 = b0Var.f30391a;
            char[] cArr = a0Var2.f30380b;
            int i10 = 0;
            while (true) {
                if (i10 >= cArr.length) {
                    a0Var = a0Var2;
                    break;
                }
                char c10 = cArr[i10];
                if (c10 >= 'a' && c10 <= 'z') {
                    int i11 = 0;
                    while (true) {
                        if (i11 >= cArr.length) {
                            z2 = false;
                            break;
                        }
                        char c11 = cArr[i11];
                        if (c11 >= 'A' && c11 <= 'Z') {
                            z2 = true;
                            break;
                        }
                        i11++;
                    }
                    if (!z2) {
                        char[] cArr2 = new char[cArr.length];
                        for (int i12 = 0; i12 < cArr.length; i12++) {
                            char c12 = cArr[i12];
                            if (c12 >= 97 && c12 <= 122) {
                                c12 ^= 32;
                            }
                            cArr2[i12] = (char) c12;
                        }
                        a0Var = new a0(a0Var2.f30379a.concat(".upperCase()"), cArr2);
                        byte[] bArr = a0Var.f30385g;
                        if (!a0Var2.f30386h || a0Var.f30386h) {
                            break;
                            break;
                        }
                        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                        for (i4 = 65; i4 <= 90; i4++) {
                            int i13 = i4 | 32;
                            byte b10 = bArr[i4];
                            byte b11 = bArr[i13];
                            if (b10 == -1) {
                                bArrCopyOf[i4] = b11;
                            } else {
                                char c13 = (char) i4;
                                char c14 = (char) i13;
                                if (b11 != -1) {
                                    throw new IllegalStateException(a.c("Can't ignoreCase() since '%s' and '%s' encode different values", Character.valueOf(c13), Character.valueOf(c14)));
                                }
                                bArrCopyOf[i13] = b10;
                            }
                        }
                        a0Var = new a0(a0Var.f30379a.concat(".ignoreCase()"), a0Var.f30380b, bArrCopyOf, true);
                        break;
                    }
                    throw new IllegalStateException("Cannot call upperCase() on a mixed-case alphabet");
                }
                i10++;
            }
            b0Var2 = a0Var == a0Var2 ? b0Var : new b0(a0Var);
            b0Var.f30393c = b0Var2;
        }
        byte[] bArrJ = this.f30427a.j();
        return s.f0.o("h'", b0Var2.c(bArrJ.length, bArrJ), "'");
    }

    @Override // q9.t0
    public final int zza() {
        return t0.c((byte) 64);
    }
}
