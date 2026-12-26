package yh;

import java.nio.file.attribute.FileTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.zip.ZipEntry;
import java.util.zip.ZipException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class p0 extends ZipEntry {
    public s C;
    public String D;
    public byte[] E;
    public i F;
    public long G;
    public long H;
    public long I;
    public boolean J;
    public long K;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f36740a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f36741b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f36742c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f36743d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f36744e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public k0[] f36745f;

    static {
        new LinkedList();
    }

    public final boolean b(Object obj) {
        byte[] bArr = ci.d.f5512a;
        if (this == obj) {
            return true;
        }
        if (obj == null || p0.class != obj.getClass()) {
            return false;
        }
        p0 p0Var = (p0) obj;
        if (!Objects.equals(getName(), p0Var.getName())) {
            return false;
        }
        String comment = getComment();
        String comment2 = p0Var.getComment();
        if (comment == null) {
            comment = "";
        }
        if (comment2 == null) {
            comment2 = "";
        }
        if (!Objects.equals(getLastModifiedTime(), p0Var.getLastModifiedTime()) || !Objects.equals(getLastAccessTime(), p0Var.getLastAccessTime()) || !Objects.equals(getCreationTime(), p0Var.getCreationTime()) || !comment.equals(comment2) || this.f36742c != p0Var.f36742c || this.f36743d != p0Var.f36743d || this.f36744e != p0Var.f36744e || this.f36740a != p0Var.f36740a || this.f36741b != p0Var.f36741b || getCrc() != p0Var.getCrc() || getCompressedSize() != p0Var.getCompressedSize() || !Arrays.equals(d(), p0Var.d())) {
            return false;
        }
        byte[] extra = getExtra();
        if (extra == null) {
            extra = bArr;
        }
        byte[] extra2 = p0Var.getExtra();
        if (extra2 != null) {
            bArr = extra2;
        }
        return Arrays.equals(extra, bArr) && this.G == p0Var.G && this.H == p0Var.H && this.F.equals(p0Var.F);
    }

    public final k0[] c() {
        k0[] k0VarArr = this.f36745f;
        if (k0VarArr == null) {
            s sVar = this.C;
            return sVar == null ? h.f36703b : new k0[]{sVar};
        }
        if (this.C == null) {
            return k0VarArr;
        }
        k0[] k0VarArr2 = (k0[]) Arrays.copyOf(k0VarArr, k0VarArr.length + 1);
        k0VarArr2[this.f36745f.length] = this.C;
        return k0VarArr2;
    }

    @Override // java.util.zip.ZipEntry
    public final Object clone() {
        p0 p0Var = (p0) super.clone();
        p0Var.f36742c = this.f36742c;
        p0Var.f36744e = this.f36744e;
        p0Var.l(c());
        return p0Var;
    }

    public final byte[] d() {
        byte[] bArrF;
        k0[] k0VarArrC = c();
        ConcurrentHashMap concurrentHashMap = h.f36702a;
        int length = k0VarArrC.length;
        boolean z2 = length > 0 && (k0VarArrC[length + (-1)] instanceof s);
        int i4 = z2 ? length - 1 : length;
        int i10 = i4 * 4;
        for (k0 k0Var : k0VarArrC) {
            i10 += k0Var.g().f36774a;
        }
        byte[] bArr = new byte[i10];
        int length2 = 0;
        for (int i11 = 0; i11 < i4; i11++) {
            System.arraycopy(k0VarArrC[i11].b().b(), 0, bArr, length2, 2);
            System.arraycopy(k0VarArrC[i11].g().b(), 0, bArr, length2 + 2, 2);
            length2 += 4;
            byte[] bArrF2 = k0VarArrC[i11].f();
            if (bArrF2 != null) {
                System.arraycopy(bArrF2, 0, bArr, length2, bArrF2.length);
                length2 += bArrF2.length;
            }
        }
        if (z2 && (bArrF = k0VarArrC[length - 1].f()) != null) {
            System.arraycopy(bArrF, 0, bArr, length2, bArrF.length);
        }
        return bArr;
    }

    public final k0 e(v0 v0Var) {
        k0[] k0VarArr = this.f36745f;
        if (k0VarArr == null) {
            return null;
        }
        for (k0 k0Var : k0VarArr) {
            if (v0Var.equals(k0Var.b())) {
                return k0Var;
            }
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (b(obj)) {
            p0 p0Var = (p0) obj;
            if (this.G == p0Var.G && this.H == p0Var.H && this.I == p0Var.I) {
                return true;
            }
        }
        return false;
    }

    public final int f() {
        return getName().hashCode();
    }

    public final void g(k0 k0Var) {
        if (k0Var instanceof s) {
            this.C = (s) k0Var;
            return;
        }
        if (this.f36745f == null) {
            this.f36745f = new k0[]{k0Var};
            return;
        }
        if (e(k0Var.b()) != null) {
            h(k0Var.b());
        }
        k0[] k0VarArr = this.f36745f;
        k0[] k0VarArr2 = (k0[]) Arrays.copyOf(k0VarArr, k0VarArr.length + 1);
        k0VarArr2[k0VarArr2.length - 1] = k0Var;
        this.f36745f = k0VarArr2;
    }

    @Override // java.util.zip.ZipEntry
    public final int getMethod() {
        return this.f36740a;
    }

    @Override // java.util.zip.ZipEntry
    public final String getName() {
        String str = this.D;
        return str == null ? super.getName() : str;
    }

    @Override // java.util.zip.ZipEntry
    public final long getSize() {
        return this.f36741b;
    }

    @Override // java.util.zip.ZipEntry
    public final long getTime() {
        if (this.J) {
            return getLastModifiedTime().toMillis();
        }
        long j = this.K;
        return j != -1 ? j : super.getTime();
    }

    public final void h(v0 v0Var) {
        if (this.f36745f == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (k0 k0Var : this.f36745f) {
            if (!v0Var.equals(k0Var.b())) {
                arrayList.add(k0Var);
            }
        }
        if (this.f36745f.length == arrayList.size()) {
            return;
        }
        this.f36745f = (k0[]) arrayList.toArray(h.f36703b);
    }

    @Override // java.util.zip.ZipEntry
    public final int hashCode() {
        int iF = f() * 3;
        long j = this.G;
        return iF + ((int) j) + ((int) (j >> 32));
    }

    public final void i(k0[] k0VarArr, boolean z2) {
        if (this.f36745f == null) {
            l(k0VarArr);
            return;
        }
        for (k0 k0Var : k0VarArr) {
            k0 k0VarE = k0Var instanceof s ? this.C : e(k0Var.b());
            if (k0VarE == null) {
                g(k0Var);
            } else {
                byte[] bArrE = z2 ? k0Var.e() : k0Var.f();
                if (z2) {
                    try {
                        k0VarE.d(bArrE, 0, bArrE.length);
                    } catch (ZipException unused) {
                        t tVar = new t();
                        tVar.f36758a = k0VarE.b();
                        if (z2) {
                            tVar.f36759b = x0.a(bArrE);
                            tVar.f36760c = x0.a(k0VarE.f());
                        } else {
                            tVar.f36759b = x0.a(k0VarE.e());
                            tVar.f36760c = x0.a(bArrE);
                        }
                        h(k0VarE.b());
                        g(tVar);
                    }
                } else {
                    k0VarE.h(bArrE, 0, bArrE.length);
                }
            }
        }
        j();
    }

    @Override // java.util.zip.ZipEntry
    public final boolean isDirectory() {
        return getName().endsWith("/");
    }

    public final void j() {
        FileTime fileTimeFrom;
        FileTime fileTimeFrom2;
        byte[] bArrE;
        k0[] k0VarArrC = c();
        ConcurrentHashMap concurrentHashMap = h.f36702a;
        int length = k0VarArrC.length;
        boolean z2 = length > 0 && (k0VarArrC[length + (-1)] instanceof s);
        int i4 = z2 ? length - 1 : length;
        int i10 = i4 * 4;
        for (k0 k0Var : k0VarArrC) {
            i10 += k0Var.c().f36774a;
        }
        byte[] bArr = new byte[i10];
        int length2 = 0;
        for (int i11 = 0; i11 < i4; i11++) {
            System.arraycopy(k0VarArrC[i11].b().b(), 0, bArr, length2, 2);
            System.arraycopy(k0VarArrC[i11].c().b(), 0, bArr, length2 + 2, 2);
            length2 += 4;
            byte[] bArrE2 = k0VarArrC[i11].e();
            if (bArrE2 != null) {
                System.arraycopy(bArrE2, 0, bArr, length2, bArrE2.length);
                length2 += bArrE2.length;
            }
        }
        if (z2 && (bArrE = k0VarArrC[length - 1].e()) != null) {
            System.arraycopy(bArrE, 0, bArr, length2, bArrE.length);
        }
        super.setExtra(bArr);
        k0 k0VarE = e(a0.D);
        if (k0VarE instanceof a0) {
            a0 a0Var = (a0) k0VarE;
            FileTime fileTimeFrom3 = null;
            if (a0Var.f36660b) {
                t0 t0Var = a0Var.f36663e;
                if (t0Var != null) {
                    long j = (int) t0Var.f36761a;
                    int i12 = ci.g.f5515a;
                    fileTimeFrom2 = FileTime.from(j, TimeUnit.SECONDS);
                } else {
                    fileTimeFrom2 = null;
                }
                if (fileTimeFrom2 != null) {
                    super.setLastModifiedTime(fileTimeFrom2);
                    this.K = fileTimeFrom2.toMillis();
                    this.J = true;
                }
            }
            if (a0Var.f36661c) {
                t0 t0Var2 = a0Var.f36664f;
                if (t0Var2 != null) {
                    long j10 = (int) t0Var2.f36761a;
                    int i13 = ci.g.f5515a;
                    fileTimeFrom = FileTime.from(j10, TimeUnit.SECONDS);
                } else {
                    fileTimeFrom = null;
                }
                if (fileTimeFrom != null) {
                    super.setLastAccessTime(fileTimeFrom);
                }
            }
            if (a0Var.f36662d) {
                t0 t0Var3 = a0Var.C;
                if (t0Var3 != null) {
                    long j11 = (int) t0Var3.f36761a;
                    int i14 = ci.g.f5515a;
                    fileTimeFrom3 = FileTime.from(j11, TimeUnit.SECONDS);
                }
                if (fileTimeFrom3 != null) {
                    super.setCreationTime(fileTimeFrom3);
                }
            }
        }
        k0 k0VarE2 = e(x.f36778d);
        if (k0VarE2 instanceof x) {
            x xVar = (x) k0VarE2;
            FileTime fileTimeI = x.i(xVar.f36781a);
            if (fileTimeI != null) {
                super.setLastModifiedTime(fileTimeI);
                this.K = fileTimeI.toMillis();
                this.J = true;
            }
            FileTime fileTimeI2 = x.i(xVar.f36782b);
            if (fileTimeI2 != null) {
                super.setLastAccessTime(fileTimeI2);
            }
            FileTime fileTimeI3 = x.i(xVar.f36783c);
            if (fileTimeI3 != null) {
                super.setCreationTime(fileTimeI3);
            }
        }
    }

    public final void l(k0[] k0VarArr) {
        this.C = null;
        ArrayList arrayList = new ArrayList();
        if (k0VarArr != null) {
            for (k0 k0Var : k0VarArr) {
                if (k0Var instanceof s) {
                    this.C = (s) k0Var;
                } else {
                    arrayList.add(k0Var);
                }
            }
        }
        this.f36745f = (k0[]) arrayList.toArray(h.f36703b);
        j();
    }

    public final void m() {
        v0 v0Var = a0.D;
        if (e(v0Var) != null) {
            h(v0Var);
        }
        v0 v0Var2 = x.f36778d;
        if (e(v0Var2) != null) {
            h(v0Var2);
        }
        if ((getLastAccessTime() == null && getCreationTime() == null) ? this.J : true) {
            FileTime lastModifiedTime = getLastModifiedTime();
            FileTime lastAccessTime = getLastAccessTime();
            FileTime creationTime = getCreationTime();
            int i4 = ci.g.f5515a;
            long j = lastModifiedTime != null ? lastModifiedTime.to(TimeUnit.SECONDS) : 0L;
            boolean z2 = false;
            if (-2147483648L <= j && j <= 2147483647L) {
                long j10 = lastAccessTime != null ? lastAccessTime.to(TimeUnit.SECONDS) : 0L;
                if (-2147483648L <= j10 && j10 <= 2147483647L) {
                    long j11 = creationTime != null ? creationTime.to(TimeUnit.SECONDS) : 0L;
                    if (-2147483648L <= j11 && j11 <= 2147483647L) {
                        z2 = true;
                    }
                }
            }
            if (z2) {
                a0 a0Var = new a0();
                if (lastModifiedTime != null) {
                    t0 t0VarI = a0.i(lastModifiedTime);
                    a0Var.f36660b = true;
                    a0Var.f36659a = (byte) (a0Var.f36659a | 1);
                    a0Var.f36663e = t0VarI;
                }
                if (lastAccessTime != null) {
                    t0 t0VarI2 = a0.i(lastAccessTime);
                    a0Var.f36661c = true;
                    a0Var.f36659a = (byte) (a0Var.f36659a | 2);
                    a0Var.f36664f = t0VarI2;
                }
                if (creationTime != null) {
                    t0 t0VarI3 = a0.i(creationTime);
                    a0Var.f36662d = true;
                    a0Var.f36659a = (byte) (a0Var.f36659a | 4);
                    a0Var.C = t0VarI3;
                }
                g(a0Var);
            }
            x xVar = new x();
            if (lastModifiedTime != null) {
                xVar.f36781a = x.a(lastModifiedTime);
            }
            if (lastAccessTime != null) {
                xVar.f36782b = x.a(lastAccessTime);
            }
            if (creationTime != null) {
                xVar.f36783c = x.a(creationTime);
            }
            g(xVar);
        }
        j();
    }

    public final void n(String str) {
        if (str != null && this.f36743d == 0 && !str.contains("/")) {
            str = str.replace('\\', '/');
        }
        this.D = str;
    }

    @Override // java.util.zip.ZipEntry
    public final ZipEntry setCreationTime(FileTime fileTime) {
        super.setCreationTime(fileTime);
        m();
        return this;
    }

    @Override // java.util.zip.ZipEntry
    public final void setExtra(byte[] bArr) {
        try {
            i(h.b(bArr, true, f0.f36690b), true);
        } catch (ZipException e10) {
            throw new IllegalArgumentException("Error parsing extra fields for entry: " + getName() + " - " + e10.getMessage(), e10);
        }
    }

    @Override // java.util.zip.ZipEntry
    public final ZipEntry setLastAccessTime(FileTime fileTime) {
        super.setLastAccessTime(fileTime);
        m();
        return this;
    }

    @Override // java.util.zip.ZipEntry
    public final ZipEntry setLastModifiedTime(FileTime fileTime) {
        super.setLastModifiedTime(fileTime);
        this.K = fileTime.toMillis();
        this.J = true;
        m();
        return this;
    }

    @Override // java.util.zip.ZipEntry
    public final void setMethod(int i4) {
        if (i4 < 0) {
            throw new IllegalArgumentException(l.c.e(i4, "ZIP compression method can not be negative: "));
        }
        this.f36740a = i4;
    }

    @Override // java.util.zip.ZipEntry
    public final void setSize(long j) {
        if (j < 0) {
            throw new IllegalArgumentException("Invalid entry size");
        }
        this.f36741b = j;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x005b, code lost:
    
        if (r0 != 2162688) goto L12;
     */
    @Override // java.util.zip.ZipEntry
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setTime(long r7) {
        /*
            r6 = this;
            r0 = 4036608000000(0x3abd8960000, double:1.994349338528E-311)
            int r0 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r0 > 0) goto L69
            long r0 = yh.x0.f36784a
            int r0 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r0 == 0) goto L5d
            java.time.Instant r0 = java.time.Instant.ofEpochMilli(r7)
            java.time.ZoneId r1 = java.time.ZoneId.systemDefault()
            java.time.LocalDateTime r0 = java.time.LocalDateTime.ofInstant(r0, r1)
            int r1 = r0.getYear()
            r2 = 2162688(0x210000, double:1.06851E-317)
            r4 = 1980(0x7bc, float:2.775E-42)
            if (r1 >= r4) goto L28
            r0 = r2
            goto L59
        L28:
            int r1 = r0.getYear()
            int r1 = r1 - r4
            int r1 = r1 << 25
            int r4 = r0.getMonthValue()
            int r4 = r4 << 21
            r1 = r1 | r4
            int r4 = r0.getDayOfMonth()
            int r4 = r4 << 16
            r1 = r1 | r4
            int r4 = r0.getHour()
            int r4 = r4 << 11
            r1 = r1 | r4
            int r4 = r0.getMinute()
            int r4 = r4 << 5
            r1 = r1 | r4
            int r0 = r0.getSecond()
            int r0 = r0 >> 1
            r0 = r0 | r1
            long r0 = (long) r0
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r4
        L59:
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L6b
        L5d:
            super.setTime(r7)
            r6.K = r7
            r7 = 0
            r6.J = r7
            r6.m()
            return
        L69:
            int r0 = yh.x0.f36785b
        L6b:
            java.nio.file.attribute.FileTime r7 = java.nio.file.attribute.FileTime.fromMillis(r7)
            r6.setLastModifiedTime(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: yh.p0.setTime(long):void");
    }
}
