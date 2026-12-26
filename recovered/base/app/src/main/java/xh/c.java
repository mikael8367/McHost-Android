package xh;

import ci.f;
import com.google.android.gms.internal.ads.rh0;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.UnsupportedCharsetException;
import java.nio.file.attribute.FileTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;
import oi.p;
import yh.j0;
import yh.k;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class c extends FilterInputStream {
    public long C;
    public long D;
    public ArrayList E;
    public int F;
    public b G;
    public final k H;
    public HashMap I;
    public final ArrayList J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f36236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f36237b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f36238c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f36239d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f36240e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f36241f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(p pVar) {
        super(pVar);
        int i4 = di.a.f20333a;
        Charset charsetDefaultCharset = Charset.defaultCharset();
        this.f36236a = new byte[1];
        if (charsetDefaultCharset == null) {
            Charset.defaultCharset();
        }
        this.f36238c = new byte[256];
        this.I = new HashMap();
        this.J = new ArrayList();
        k kVar = j0.f36714a;
        Charset charsetDefaultCharset2 = Charset.defaultCharset();
        try {
            charsetDefaultCharset2 = Charset.defaultCharset();
        } catch (UnsupportedCharsetException unused) {
        }
        Charset charsetDefaultCharset3 = Charset.defaultCharset();
        try {
            int i10 = di.a.f20333a;
            charsetDefaultCharset3 = Charset.defaultCharset();
        } catch (UnsupportedCharsetException unused2) {
        }
        String strName = charsetDefaultCharset3.name();
        this.H = new k(charsetDefaultCharset2, j0.b(strName == null ? Charset.defaultCharset().name() : strName));
        this.f36239d = new byte[512];
        this.f36240e = 10240;
    }

    public final void I() throws IOException {
        List<d> list;
        this.F = -1;
        this.E = new ArrayList();
        b bVar = this.G;
        List list2 = bVar.f36230e;
        if (list2 == null || list2.isEmpty()) {
            list = Collections.EMPTY_LIST;
        } else {
            list = (List) bVar.f36230e.stream().filter(new f(3)).sorted(Comparator.comparingLong(new a(0))).collect(Collectors.toList());
            int size = list.size();
            int i4 = 0;
            while (i4 < size) {
                d dVar = (d) list.get(i4);
                i4++;
                if (i4 < size && dVar.f36242a + dVar.f36243b > ((d) list.get(i4)).f36242a) {
                    throw new IOException(l.c.n(new StringBuilder("Corrupted TAR archive. Sparse blocks for "), bVar.f36226a, " overlap each other."));
                }
                if (dVar.f36242a + dVar.f36243b < 0) {
                    throw new IOException(l.c.n(new StringBuilder("Unreadable TAR archive. Offset and numbytes for sparse block in "), bVar.f36226a, " too large."));
                }
            }
            if (!list.isEmpty()) {
                d dVar2 = (d) list.get(size - 1);
                if (dVar2.f36242a + dVar2.f36243b > (!bVar.d() ? bVar.f36228c : bVar.f36232g)) {
                    throw new IOException("Corrupted TAR archive. Sparse block extends beyond real size of the entry");
                }
            }
        }
        rh0 rh0Var = new rh0(1);
        long j = 0;
        for (d dVar3 : list) {
            long j10 = dVar3.f36242a - j;
            if (j10 < 0) {
                throw new IOException("Corrupted struct sparse detected");
            }
            if (j10 > 0) {
                this.E.add(new ci.b(rh0Var, j10));
            }
            if (dVar3.f36243b > 0) {
                this.E.add(new ci.b(((FilterInputStream) this).in, dVar3.f36243b));
            }
            j = dVar3.f36242a + dVar3.f36243b;
        }
        if (this.E.isEmpty()) {
            return;
        }
        this.F = 0;
    }

    public final void Q(long j) {
        if (j != -1) {
            this.f36237b += j;
        }
    }

    public final byte[] X() throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            byte[] bArr = this.f36238c;
            int i4 = read(bArr);
            if (i4 < 0) {
                break;
            }
            byteArrayOutputStream.write(bArr, 0, i4);
        }
        l0();
        if (this.G == null) {
            return null;
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        int length = byteArray.length;
        while (length > 0 && byteArray[length - 1] == 0) {
            length--;
        }
        return length != byteArray.length ? Arrays.copyOf(byteArray, length) : byteArray;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() {
        if (n0()) {
            return 0;
        }
        b bVar = this.G;
        long j = (!bVar.d() ? bVar.f36228c : bVar.f36232g) - this.D;
        if (j > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) j;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        ArrayList arrayList = this.E;
        if (arrayList != null) {
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                ((InputStream) obj).close();
            }
        }
        ((FilterInputStream) this).in.close();
    }

    public final void k(HashMap map, ArrayList arrayList) throws IOException {
        b bVar = this.G;
        bVar.getClass();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            str.getClass();
            switch (str) {
                case "SCHILY.devmajor":
                    int iD = ci.d.d(str2);
                    if (iD < 0) {
                        throw new IOException("Corrupted TAR archive. Dev-Major is negative");
                    }
                    if (iD < 0) {
                        throw new IllegalArgumentException(l.c.e(iD, "Major device number is out of range: "));
                    }
                    break;
                    break;
                case "SCHILY.devminor":
                    int iD2 = ci.d.d(str2);
                    if (iD2 < 0) {
                        throw new IOException("Corrupted TAR archive. Dev-Minor is negative");
                    }
                    if (iD2 < 0) {
                        throw new IllegalArgumentException(l.c.e(iD2, "Minor device number is out of range: "));
                    }
                    break;
                    break;
                case "GNU.sparse.realsize":
                    bVar.f36233h = true;
                    bVar.f36234i = true;
                    if (map.containsKey("GNU.sparse.name")) {
                        bVar.f36226a = (String) map.get("GNU.sparse.name");
                    }
                    if (!map.containsKey("GNU.sparse.realsize")) {
                        break;
                    } else {
                        bVar.f36232g = ci.d.d((String) map.get("GNU.sparse.realsize"));
                        break;
                    }
                    break;
                case "GNU.sparse.size":
                    bVar.f36233h = true;
                    bVar.f36232g = ci.d.d((String) map.get("GNU.sparse.size"));
                    if (!map.containsKey("GNU.sparse.name")) {
                        break;
                    } else {
                        bVar.f36226a = (String) map.get("GNU.sparse.name");
                        break;
                    }
                    break;
                case "gid":
                    ci.d.e(str2);
                    break;
                case "uid":
                    ci.d.e(str2);
                    break;
                case "path":
                    bVar.g(str2);
                    break;
                case "size":
                    long jE = ci.d.e(str2);
                    if (jE < 0) {
                        throw new IOException("Corrupted TAR archive. Entry size is negative");
                    }
                    if (jE < 0) {
                        throw new IllegalArgumentException(com.google.android.recaptcha.internal.a.j(jE, "Size is out of range: "));
                    }
                    bVar.f36228c = jE;
                    break;
                    break;
                case "atime":
                    FileTime.from(b.e(str2));
                    break;
                case "ctime":
                    FileTime.from(b.e(str2));
                    break;
                case "gname":
                case "uname":
                case "linkpath":
                    break;
                case "mtime":
                    Objects.requireNonNull(FileTime.from(b.e(str2)), "time");
                    break;
                case "LIBARCHIVE.creationtime":
                    FileTime.from(b.e(str2));
                    break;
                case "SCHILY.filetype":
                    if (!"sparse".equals(str2)) {
                        break;
                    } else {
                        bVar.j = true;
                        if (map.containsKey("SCHILY.realsize")) {
                            bVar.f36232g = ci.d.e((String) map.get("SCHILY.realsize"));
                        }
                        break;
                    }
                    break;
                default:
                    bVar.f36235k.put(str, str2);
                    break;
            }
        }
        this.G.f36230e = arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:44:0x00da  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:55:0x0105  */
    /* JADX WARN: Code duplicated, block: B:57:0x0108 A[Catch: NumberFormatException -> 0x010c, TryCatch #1 {NumberFormatException -> 0x010c, blocks: (B:49:0x00f4, B:57:0x0108, B:60:0x010e, B:62:0x0116), top: B:88:0x00f4 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x010e A[Catch: NumberFormatException -> 0x010c, TryCatch #1 {NumberFormatException -> 0x010c, blocks: (B:49:0x00f4, B:57:0x0108, B:60:0x010e, B:62:0x0116), top: B:88:0x00f4 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0116 A[Catch: NumberFormatException -> 0x010c, TRY_LEAVE, TryCatch #1 {NumberFormatException -> 0x010c, blocks: (B:49:0x00f4, B:57:0x0108, B:60:0x010e, B:62:0x0116), top: B:88:0x00f4 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0125  */
    /* JADX WARN: Code duplicated, block: B:67:0x0129 A[LOOP:0: B:67:0x0129->B:91:?, LOOP_START] */
    /* JADX WARN: Code duplicated, block: B:69:0x012f  */
    /* JADX WARN: Code duplicated, block: B:71:0x0140  */
    /* JADX WARN: Code duplicated, block: B:72:0x0142  */
    /* JADX WARN: Code duplicated, block: B:89:0x014d A[SYNTHETIC] */
    public final b l0() throws IOException {
        byte b10;
        boolean z2;
        b bVar;
        byte[] bArrM0;
        boolean z8;
        byte[] bArrX;
        String strA;
        if (!this.f36241f) {
            if (this.G != null) {
                di.c.a(this, Long.MAX_VALUE, new ci.e(0));
                if (!n0()) {
                    long j = this.C;
                    if (j > 0 && j % ((long) this.f36239d.length) != 0) {
                        long jAvailable = ((FilterInputStream) this).in.available();
                        long j10 = this.C;
                        byte[] bArr = this.f36239d;
                        long length = (((j10 / ((long) bArr.length)) + 1) * ((long) bArr.length)) - j10;
                        long jA = di.c.a(((FilterInputStream) this).in, length, new ci.e(0));
                        if (((FilterInputStream) this).in instanceof FileInputStream) {
                            jA = Math.min(jA, jAvailable);
                        }
                        if (jA != length) {
                            throw new IOException("Truncated TAR archive");
                        }
                        Q(jA);
                    }
                }
            }
            byte[] bArrM1 = m0();
            if (bArrM1 == null) {
                this.G = null;
                return null;
            }
            try {
                b bVar2 = new b(this.I, bArrM1, this.H);
                this.G = bVar2;
                this.D = 0L;
                this.C = bVar2.f36228c;
                if (bVar2.f36229d != 75) {
                    if (this.G.f36229d == 76) {
                        bArrX = X();
                        if (bArrX != null) {
                            strA = this.H.a(bArrX);
                            this.G.g(strA);
                            if (this.G.b() && !strA.endsWith("/")) {
                                this.G.g(strA.concat("/"));
                            }
                        }
                    }
                    if (this.G.f36229d == 103) {
                        this.I = e.e(this, this.J, this.I, this.C);
                        l0();
                        if (this.G == null) {
                            throw new IOException("Error detected parsing the pax header");
                        }
                    }
                    try {
                        b10 = this.G.f36229d;
                        if (b10 != 120 || b10 == 88) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            o0();
                        } else if (!this.I.isEmpty()) {
                            k(this.I, this.J);
                        }
                        bVar = this.G;
                        if (bVar.f36229d == 83) {
                            if (bVar.f36231f) {
                                do {
                                    bArrM0 = m0();
                                    if (bArrM0 != null) {
                                        throw new IOException("premature end of tar archive. Didn't find extended_header after header with extended flag.");
                                    }
                                    ArrayList arrayList = new ArrayList(e.g(bArrM0, 0, 21));
                                    if (bArrM0[504] == 1) {
                                        z8 = true;
                                    } else {
                                        z8 = false;
                                    }
                                    this.G.f36230e.addAll(arrayList);
                                } while (z8);
                            }
                            I();
                        }
                        b bVar3 = this.G;
                        this.C = bVar3.f36228c;
                        return bVar3;
                    } catch (NumberFormatException e10) {
                        throw new IOException("Error detected parsing the pax header", e10);
                    }
                }
                byte[] bArrX2 = X();
                if (bArrX2 != null) {
                    b bVar4 = this.G;
                    this.H.a(bArrX2);
                    bVar4.getClass();
                    if (this.G.f36229d == 76) {
                        bArrX = X();
                        if (bArrX != null) {
                            strA = this.H.a(bArrX);
                            this.G.g(strA);
                            if (this.G.b()) {
                                this.G.g(strA.concat("/"));
                            }
                        }
                    }
                    if (this.G.f36229d == 103) {
                        this.I = e.e(this, this.J, this.I, this.C);
                        l0();
                        if (this.G == null) {
                            throw new IOException("Error detected parsing the pax header");
                        }
                    }
                    b10 = this.G.f36229d;
                    if (b10 != 120) {
                        z2 = true;
                    } else {
                        z2 = true;
                    }
                    if (z2) {
                        o0();
                    } else if (!this.I.isEmpty()) {
                        k(this.I, this.J);
                    }
                    bVar = this.G;
                    if (bVar.f36229d == 83) {
                        if (bVar.f36231f) {
                            do {
                                bArrM0 = m0();
                                if (bArrM0 != null) {
                                    throw new IOException("premature end of tar archive. Didn't find extended_header after header with extended flag.");
                                }
                                ArrayList arrayList2 = new ArrayList(e.g(bArrM0, 0, 21));
                                if (bArrM0[504] == 1) {
                                    z8 = true;
                                } else {
                                    z8 = false;
                                }
                                this.G.f36230e.addAll(arrayList2);
                            } while (z8);
                        }
                        I();
                    }
                    b bVar5 = this.G;
                    this.C = bVar5.f36228c;
                    return bVar5;
                }
            } catch (IllegalArgumentException e11) {
                throw new IOException("Error detected parsing the header", e11);
            }
        }
        return null;
    }

    public final byte[] m0() throws IOException {
        boolean z2;
        byte[] bArrP0 = p0();
        boolean z8 = false;
        if (bArrP0 == null) {
            z2 = true;
            break;
        }
        int length = this.f36239d.length;
        int i4 = 0;
        while (true) {
            if (i4 >= length) {
                z2 = true;
                break;
            }
            if (bArrP0[i4] != 0) {
                z2 = false;
                break;
            }
            i4++;
        }
        this.f36241f = z2;
        if (!z2 || bArrP0 == null) {
            return bArrP0;
        }
        boolean zMarkSupported = ((FilterInputStream) this).in.markSupported();
        if (zMarkSupported) {
            ((FilterInputStream) this).in.mark(this.f36239d.length);
        }
        try {
            byte[] bArrP1 = p0();
            if (bArrP1 == null) {
                z8 = true;
                break;
            }
            int length2 = this.f36239d.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length2) {
                    z8 = true;
                    break;
                }
                if (bArrP1[i10] != 0) {
                    break;
                }
                i10++;
            }
            if (!z8 && zMarkSupported) {
                this.f36237b -= (long) this.f36239d.length;
                ((FilterInputStream) this).in.reset();
            }
            long j = this.f36237b % ((long) this.f36240e);
            if (j <= 0) {
                return null;
            }
            Q(di.c.a(((FilterInputStream) this).in, ((long) this.f36240e) - j, new ci.e(0)));
            return null;
        } catch (Throwable th2) {
            if (zMarkSupported) {
                this.f36237b -= (long) this.f36239d.length;
                ((FilterInputStream) this).in.reset();
            }
            throw th2;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void mark(int i4) {
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return false;
    }

    public final boolean n0() {
        b bVar = this.G;
        return bVar != null && bVar.b();
    }

    public final void o0() throws IOException {
        ArrayList arrayList = new ArrayList();
        HashMap mapE = e.e(this, arrayList, this.I, this.C);
        char c10 = 0;
        char c11 = 1;
        if (mapE.containsKey("GNU.sparse.map")) {
            String str = (String) mapE.get("GNU.sparse.map");
            ArrayList arrayList2 = new ArrayList();
            String[] strArrSplit = str.split(",");
            if (strArrSplit.length % 2 == 1) {
                throw new IOException("Corrupted TAR archive. Bad format in GNU.sparse.map PAX Header");
            }
            for (int i4 = 0; i4 < strArrSplit.length; i4 += 2) {
                long jE = ci.d.e(strArrSplit[i4]);
                if (jE < 0) {
                    throw new IOException("Corrupted TAR archive. Sparse struct offset contains negative value");
                }
                long jE2 = ci.d.e(strArrSplit[i4 + 1]);
                if (jE2 < 0) {
                    throw new IOException("Corrupted TAR archive. Sparse struct numbytes contains negative value");
                }
                arrayList2.add(new d(jE, jE2));
            }
            arrayList = new ArrayList(Collections.unmodifiableList(arrayList2));
        }
        l0();
        if (this.G == null) {
            throw new IOException("premature end of tar archive. Didn't find any entry after PAX header.");
        }
        k(mapE, arrayList);
        if (this.G.f36234i) {
            InputStream inputStream = ((FilterInputStream) this).in;
            int length = this.f36239d.length;
            ArrayList arrayList3 = new ArrayList();
            long[] jArrF = e.f(inputStream);
            long j = jArrF[0];
            if (j < 0) {
                throw new IOException("Corrupted TAR archive. Negative value in sparse headers block");
            }
            long j10 = jArrF[1];
            while (true) {
                long j11 = j - 1;
                if (j > 0) {
                    long[] jArrF2 = e.f(inputStream);
                    long j12 = jArrF2[c10];
                    if (j12 < 0) {
                        throw new IOException("Corrupted TAR archive. Sparse header block offset contains negative value");
                    }
                    long j13 = j10 + jArrF2[c11];
                    long[] jArrF3 = e.f(inputStream);
                    char c12 = c10;
                    char c13 = c11;
                    long j14 = jArrF3[c12];
                    if (j14 < 0) {
                        throw new IOException("Corrupted TAR archive. Sparse header block numbytes contains negative value");
                    }
                    j10 = j13 + jArrF3[c13];
                    arrayList3.add(new d(j12, j14));
                    j = j11;
                    c10 = c12;
                    c11 = c13;
                } else {
                    long j15 = length;
                    di.c.a(inputStream, j15 - (j10 % j15), new ci.e(3));
                    this.G.f36230e = arrayList3;
                }
            }
        }
        I();
    }

    public final byte[] p0() throws IOException {
        int i4;
        InputStream inputStream = ((FilterInputStream) this).in;
        byte[] bArr = this.f36239d;
        int length = bArr.length;
        if (length < 0 || length > bArr.length || length < 0) {
            throw new IndexOutOfBoundsException();
        }
        byte[] bArr2 = di.c.f20336a;
        if (length == 0) {
            i4 = 0;
        } else {
            Objects.requireNonNull(inputStream);
            if (length < 0) {
                throw new IllegalArgumentException(l.c.e(length, "Length must not be negative: "));
            }
            int i10 = length;
            while (i10 > 0) {
                int i11 = inputStream.read(bArr, length - i10, i10);
                if (-1 == i11) {
                    break;
                }
                i10 -= i11;
            }
            i4 = length - i10;
        }
        Q(i4);
        byte[] bArr3 = this.f36239d;
        if (i4 != bArr3.length) {
            return null;
        }
        return bArr3;
    }

    public final int q0(byte[] bArr, int i4, int i10) throws IOException {
        ArrayList arrayList = this.E;
        if (arrayList == null || arrayList.isEmpty()) {
            return ((FilterInputStream) this).in.read(bArr, i4, i10);
        }
        if (this.F >= this.E.size()) {
            return -1;
        }
        int i11 = ((InputStream) this.E.get(this.F)).read(bArr, i4, i10);
        if (this.F == this.E.size() - 1) {
            return i11;
        }
        if (i11 == -1) {
            this.F++;
            return q0(bArr, i4, i10);
        }
        if (i11 >= i10) {
            return i11;
        }
        this.F++;
        int iQ0 = q0(bArr, i4 + i11, i10 - i11);
        return iQ0 == -1 ? i11 : i11 + iQ0;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() {
        byte[] bArr = this.f36236a;
        if (read(bArr, 0, 1) == -1) {
            return -1;
        }
        return bArr[0] & 255;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void reset() {
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j) throws IOException {
        long jSkip = 0;
        if (j > 0 && !n0()) {
            long jAvailable = ((FilterInputStream) this).in.available();
            b bVar = this.G;
            long jMin = Math.min(j, (!bVar.d() ? bVar.f36228c : bVar.f36232g) - this.D);
            if (this.G.d()) {
                ArrayList arrayList = this.E;
                if (arrayList == null || arrayList.isEmpty()) {
                    jSkip = ((FilterInputStream) this).in.skip(jMin);
                } else {
                    while (jSkip < jMin && this.F < this.E.size()) {
                        jSkip += ((InputStream) this.E.get(this.F)).skip(jMin - jSkip);
                        if (jSkip < jMin) {
                            this.F++;
                        }
                    }
                }
            } else {
                jSkip = di.c.a(((FilterInputStream) this).in, jMin, new ci.e(0));
                if (((FilterInputStream) this).in instanceof FileInputStream) {
                    jSkip = Math.min(jSkip, jAvailable);
                }
                if (jSkip != jMin) {
                    throw new IOException("Truncated TAR archive");
                }
            }
            Q(jSkip);
            this.D += jSkip;
        }
        return jSkip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i4, int i10) throws IOException {
        long j;
        int iQ0;
        if (i10 == 0) {
            return 0;
        }
        if (!this.f36241f && !n0()) {
            b bVar = this.G;
            if (bVar != null) {
                long j10 = this.D;
                if (!bVar.d()) {
                    j = bVar.f36228c;
                } else {
                    j = bVar.f36232g;
                }
                if (j10 < j) {
                    int iMin = Math.min(i10, available());
                    if (this.G.d()) {
                        iQ0 = q0(bArr, i4, iMin);
                    } else {
                        iQ0 = ((FilterInputStream) this).in.read(bArr, i4, iMin);
                    }
                    if (iQ0 == -1) {
                        if (iMin <= 0) {
                            this.f36241f = true;
                            return iQ0;
                        }
                        throw new IOException("Truncated TAR archive");
                    }
                    long j11 = iQ0;
                    Q(j11);
                    this.D += j11;
                    return iQ0;
                }
            } else {
                throw new IllegalStateException("No current tar entry");
            }
        }
        return -1;
    }
}
