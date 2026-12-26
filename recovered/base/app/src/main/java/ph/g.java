package ph;

import java.io.Closeable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class g implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h f29995a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f29996b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c0 f29997c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f29999e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f29998d = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f30000f = -1;
    public int C = -1;

    public final int I(long j) {
        h hVar = this.f29995a;
        if (hVar == null) {
            throw new IllegalStateException("not attached to a buffer");
        }
        if (j >= -1) {
            long j10 = hVar.f30003b;
            if (j <= j10) {
                if (j == -1 || j == j10) {
                    this.f29997c = null;
                    this.f29998d = j;
                    this.f29999e = null;
                    this.f30000f = -1;
                    this.C = -1;
                    return -1;
                }
                c0 c0Var = hVar.f30002a;
                c0 c0Var2 = this.f29997c;
                long j11 = 0;
                if (c0Var2 != null) {
                    long j12 = this.f29998d - ((long) (this.f30000f - c0Var2.f29974b));
                    if (j12 > j) {
                        c0Var2 = c0Var;
                        c0Var = c0Var2;
                        j10 = j12;
                    } else {
                        j11 = j12;
                    }
                } else {
                    c0Var2 = c0Var;
                }
                if (j10 - j > j - j11) {
                    while (true) {
                        kotlin.jvm.internal.m.c(c0Var2);
                        long j13 = ((long) (c0Var2.f29975c - c0Var2.f29974b)) + j11;
                        if (j < j13) {
                            break;
                        }
                        c0Var2 = c0Var2.f29978f;
                        j11 = j13;
                    }
                } else {
                    while (j10 > j) {
                        kotlin.jvm.internal.m.c(c0Var);
                        c0Var = c0Var.f29979g;
                        kotlin.jvm.internal.m.c(c0Var);
                        j10 -= (long) (c0Var.f29975c - c0Var.f29974b);
                    }
                    c0Var2 = c0Var;
                    j11 = j10;
                }
                if (this.f29996b) {
                    kotlin.jvm.internal.m.c(c0Var2);
                    if (c0Var2.f29976d) {
                        byte[] bArr = c0Var2.f29973a;
                        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                        kotlin.jvm.internal.m.e(bArrCopyOf, "copyOf(...)");
                        c0 c0Var3 = new c0(bArrCopyOf, c0Var2.f29974b, c0Var2.f29975c, false, true);
                        if (hVar.f30002a == c0Var2) {
                            hVar.f30002a = c0Var3;
                        }
                        c0Var2.b(c0Var3);
                        c0 c0Var4 = c0Var3.f29979g;
                        kotlin.jvm.internal.m.c(c0Var4);
                        c0Var4.a();
                        c0Var2 = c0Var3;
                    }
                }
                this.f29997c = c0Var2;
                this.f29998d = j;
                kotlin.jvm.internal.m.c(c0Var2);
                this.f29999e = c0Var2.f29973a;
                int i4 = c0Var2.f29974b + ((int) (j - j11));
                this.f30000f = i4;
                int i10 = c0Var2.f29975c;
                this.C = i10;
                return i10 - i4;
            }
        }
        throw new ArrayIndexOutOfBoundsException("offset=" + j + " > size=" + hVar.f30003b);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f29995a == null) {
            throw new IllegalStateException("not attached to a buffer");
        }
        this.f29995a = null;
        this.f29997c = null;
        this.f29998d = -1L;
        this.f29999e = null;
        this.f30000f = -1;
        this.C = -1;
    }

    public final void k(long j) {
        h hVar = this.f29995a;
        if (hVar == null) {
            throw new IllegalStateException("not attached to a buffer");
        }
        if (!this.f29996b) {
            throw new IllegalStateException("resizeBuffer() only permitted for read/write buffers");
        }
        long j10 = hVar.f30003b;
        if (j <= j10) {
            if (j < 0) {
                throw new IllegalArgumentException(com.google.android.recaptcha.internal.a.j(j, "newSize < 0: ").toString());
            }
            long j11 = j10 - j;
            while (j11 > 0) {
                c0 c0Var = hVar.f30002a;
                kotlin.jvm.internal.m.c(c0Var);
                c0 c0Var2 = c0Var.f29979g;
                kotlin.jvm.internal.m.c(c0Var2);
                int i4 = c0Var2.f29975c;
                long j12 = i4 - c0Var2.f29974b;
                if (j12 > j11) {
                    c0Var2.f29975c = i4 - ((int) j11);
                    break;
                } else {
                    hVar.f30002a = c0Var2.a();
                    d0.a(c0Var2);
                    j11 -= j12;
                }
            }
            this.f29997c = null;
            this.f29998d = j;
            this.f29999e = null;
            this.f30000f = -1;
            this.C = -1;
        } else if (j > j10) {
            long j13 = j - j10;
            int i10 = 1;
            boolean z2 = true;
            for (long j14 = 0; j13 > j14; j14 = 0) {
                c0 c0VarW0 = hVar.w0(i10);
                int iMin = (int) Math.min(j13, 8192 - c0VarW0.f29975c);
                int i11 = c0VarW0.f29975c + iMin;
                c0VarW0.f29975c = i11;
                j13 -= (long) iMin;
                if (z2) {
                    this.f29997c = c0VarW0;
                    this.f29998d = j10;
                    this.f29999e = c0VarW0.f29973a;
                    this.f30000f = i11 - iMin;
                    this.C = i11;
                    z2 = false;
                }
                i10 = 1;
            }
        }
        hVar.f30003b = j;
    }
}
