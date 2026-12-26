package yh;

import java.nio.file.attribute.FileTime;
import java.time.Instant;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class x implements k0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final v0 f36778d = new v0(10);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final v0 f36779e = new v0(1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final v0 f36780f = new v0(24);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h0 f36781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public h0 f36782b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public h0 f36783c;

    public x() {
        h0 h0Var = h0.f36704b;
        this.f36781a = h0Var;
        this.f36782b = h0Var;
        this.f36783c = h0Var;
    }

    public static h0 a(FileTime fileTime) {
        int i4 = gi.a.f22904b;
        Instant instant = fileTime.toInstant();
        return new h0(Math.subtractExact((instant.getEpochSecond() * gi.a.f22903a) + ((long) (instant.getNano() / 100)), -116444736000000000L));
    }

    public static FileTime i(h0 h0Var) {
        if (h0Var == null || h0.f36704b.equals(h0Var)) {
            return null;
        }
        long jLongValue = h0Var.f36705a.longValue();
        int i4 = gi.a.f22904b;
        long jAddExact = Math.addExact(jLongValue, -116444736000000000L);
        long j = gi.a.f22903a;
        return FileTime.from(Instant.ofEpochSecond(Math.floorDiv(jAddExact, j), Math.floorMod(jAddExact, j) * 100));
    }

    @Override // yh.k0
    public final v0 b() {
        return f36778d;
    }

    @Override // yh.k0
    public final v0 c() {
        return new v0(32);
    }

    @Override // yh.k0
    public final void d(byte[] bArr, int i4, int i10) {
        int i11 = i10 + i4;
        int i12 = i4 + 4;
        while (i12 + 4 <= i11) {
            int i13 = i12 + 2;
            if (new v0(bArr, i12).equals(f36779e)) {
                if (i11 - i13 >= 26) {
                    if (f36780f.equals(new v0(bArr, i13))) {
                        this.f36781a = new h0(bArr, i12 + 4);
                        this.f36782b = new h0(bArr, i12 + 12);
                        this.f36783c = new h0(bArr, i12 + 20);
                        return;
                    }
                    return;
                }
                return;
            }
            i12 = new v0(bArr, i13).f36774a + 2 + i13;
        }
    }

    @Override // yh.k0
    public final byte[] e() {
        byte[] bArr = new byte[32];
        System.arraycopy(f36779e.b(), 0, bArr, 4, 2);
        System.arraycopy(f36780f.b(), 0, bArr, 6, 2);
        System.arraycopy(this.f36781a.a(), 0, bArr, 8, 8);
        System.arraycopy(this.f36782b.a(), 0, bArr, 16, 8);
        System.arraycopy(this.f36783c.a(), 0, bArr, 24, 8);
        return bArr;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof x) {
            x xVar = (x) obj;
            if (Objects.equals(this.f36781a, xVar.f36781a) && Objects.equals(this.f36782b, xVar.f36782b) && Objects.equals(this.f36783c, xVar.f36783c)) {
                return true;
            }
        }
        return false;
    }

    @Override // yh.k0
    public final byte[] f() {
        return e();
    }

    @Override // yh.k0
    public final v0 g() {
        return c();
    }

    @Override // yh.k0
    public final void h(byte[] bArr, int i4, int i10) {
        h0 h0Var = h0.f36704b;
        this.f36781a = h0Var;
        this.f36782b = h0Var;
        this.f36783c = h0Var;
        d(bArr, i4, i10);
    }

    public final int hashCode() {
        h0 h0Var = this.f36781a;
        int iHashCode = h0Var != null ? (-123) ^ h0Var.f36705a.hashCode() : -123;
        h0 h0Var2 = this.f36782b;
        if (h0Var2 != null) {
            iHashCode ^= Integer.rotateLeft(h0Var2.f36705a.hashCode(), 11);
        }
        h0 h0Var3 = this.f36783c;
        return h0Var3 != null ? Integer.rotateLeft(h0Var3.f36705a.hashCode(), 22) ^ iHashCode : iHashCode;
    }

    public final String toString() {
        return "0x000A Zip Extra Field: Modify:[" + i(this.f36781a) + "]  Access:[" + i(this.f36782b) + "]  Create:[" + i(this.f36783c) + "] ";
    }
}
