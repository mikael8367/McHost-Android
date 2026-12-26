package yh;

import java.io.Serializable;
import java.nio.file.attribute.FileTime;
import java.util.Arrays;
import java.util.Date;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.zip.ZipException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class a0 implements k0, Cloneable, Serializable {
    public static final v0 D = new v0(21589);
    public t0 C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte f36659a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f36660b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f36661c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f36662d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public t0 f36663e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public t0 f36664f;

    public static t0 i(FileTime fileTime) {
        int i4 = ci.g.f5515a;
        long j = fileTime.to(TimeUnit.SECONDS);
        if (-2147483648L > j || j > 2147483647L) {
            throw new IllegalArgumentException(com.google.android.recaptcha.internal.a.j(j, "X5455 timestamps must fit in a signed 32 bit integer: "));
        }
        return new t0(j);
    }

    public static Date l(t0 t0Var) {
        if (t0Var != null) {
            return new Date(((long) ((int) t0Var.f36761a)) * 1000);
        }
        return null;
    }

    @Override // yh.k0
    public final v0 b() {
        return D;
    }

    @Override // yh.k0
    public final v0 c() {
        int i4 = 0;
        int i10 = (this.f36660b ? 4 : 0) + 1 + ((!this.f36661c || this.f36664f == null) ? 0 : 4);
        if (this.f36662d && this.C != null) {
            i4 = 4;
        }
        return new v0(i10 + i4);
    }

    public final Object clone() {
        return super.clone();
    }

    @Override // yh.k0
    public final void d(byte[] bArr, int i4, int i10) throws ZipException {
        int i11;
        int i12;
        j((byte) 0);
        this.f36663e = null;
        this.f36664f = null;
        this.C = null;
        if (i10 < 1) {
            throw new ZipException(s.f0.n("X5455_ExtendedTimestamp too short, only ", i10, " bytes"));
        }
        int i13 = i10 + i4;
        int i14 = i4 + 1;
        j(bArr[i4]);
        if (!this.f36660b || (i12 = i4 + 5) > i13) {
            this.f36660b = false;
        } else {
            this.f36663e = new t0(bArr, i14);
            i14 = i12;
        }
        if (!this.f36661c || (i11 = i14 + 4) > i13) {
            this.f36661c = false;
        } else {
            this.f36664f = new t0(bArr, i14);
            i14 = i11;
        }
        if (!this.f36662d || i14 + 4 > i13) {
            this.f36662d = false;
        } else {
            this.C = new t0(bArr, i14);
        }
    }

    @Override // yh.k0
    public final byte[] e() {
        t0 t0Var;
        t0 t0Var2;
        byte[] bArr = new byte[c().f36774a];
        bArr[0] = 0;
        int i4 = 1;
        if (this.f36660b) {
            bArr[0] = (byte) 1;
            System.arraycopy(t0.b(this.f36663e.f36761a), 0, bArr, 1, 4);
            i4 = 5;
        }
        if (this.f36661c && (t0Var2 = this.f36664f) != null) {
            bArr[0] = (byte) (bArr[0] | 2);
            System.arraycopy(t0.b(t0Var2.f36761a), 0, bArr, i4, 4);
            i4 += 4;
        }
        if (this.f36662d && (t0Var = this.C) != null) {
            bArr[0] = (byte) (bArr[0] | 4);
            System.arraycopy(t0.b(t0Var.f36761a), 0, bArr, i4, 4);
        }
        return bArr;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a0) {
            a0 a0Var = (a0) obj;
            if ((this.f36659a & 7) == (a0Var.f36659a & 7) && Objects.equals(this.f36663e, a0Var.f36663e) && Objects.equals(this.f36664f, a0Var.f36664f) && Objects.equals(this.C, a0Var.C)) {
                return true;
            }
        }
        return false;
    }

    @Override // yh.k0
    public final byte[] f() {
        return Arrays.copyOf(e(), g().f36774a);
    }

    @Override // yh.k0
    public final v0 g() {
        return new v0((this.f36660b ? 4 : 0) + 1);
    }

    @Override // yh.k0
    public final void h(byte[] bArr, int i4, int i10) throws ZipException {
        j((byte) 0);
        this.f36663e = null;
        this.f36664f = null;
        this.C = null;
        d(bArr, i4, i10);
    }

    public final int hashCode() {
        int iRotateLeft = (this.f36659a & 7) * (-123);
        t0 t0Var = this.f36663e;
        if (t0Var != null) {
            iRotateLeft ^= (int) t0Var.f36761a;
        }
        t0 t0Var2 = this.f36664f;
        if (t0Var2 != null) {
            iRotateLeft ^= Integer.rotateLeft((int) t0Var2.f36761a, 11);
        }
        t0 t0Var3 = this.C;
        return t0Var3 != null ? iRotateLeft ^ Integer.rotateLeft((int) t0Var3.f36761a, 22) : iRotateLeft;
    }

    public final void j(byte b10) {
        this.f36659a = b10;
        this.f36660b = (b10 & 1) == 1;
        this.f36661c = (b10 & 2) == 2;
        this.f36662d = (b10 & 4) == 4;
    }

    public final String toString() {
        t0 t0Var;
        t0 t0Var2;
        t0 t0Var3;
        StringBuilder sb2 = new StringBuilder("0x5455 Zip Extra Field: Flags=");
        sb2.append(Integer.toBinaryString(x0.f(this.f36659a)));
        sb2.append(" ");
        if (this.f36660b && (t0Var3 = this.f36663e) != null) {
            Date dateL = l(t0Var3);
            sb2.append(" Modify:[");
            sb2.append(dateL);
            sb2.append("] ");
        }
        if (this.f36661c && (t0Var2 = this.f36664f) != null) {
            Date dateL2 = l(t0Var2);
            sb2.append(" Access:[");
            sb2.append(dateL2);
            sb2.append("] ");
        }
        if (this.f36662d && (t0Var = this.C) != null) {
            Date dateL3 = l(t0Var);
            sb2.append(" Create:[");
            sb2.append(dateL3);
            sb2.append("] ");
        }
        return sb2.toString();
    }
}
