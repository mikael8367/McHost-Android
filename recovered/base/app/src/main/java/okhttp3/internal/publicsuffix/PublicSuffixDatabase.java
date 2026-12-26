package okhttp3.internal.publicsuffix;

import cf.th;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.m;
import okhttp3.internal.Util;
import okhttp3.internal.platform.Platform;
import ph.b;
import ph.b0;
import ph.r;
import rg.d;
import rg.e;
import rg.j;
import rg.l;
import s.f0;
import sg.k;
import v6.a;
import wf.t;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class PublicSuffixDatabase {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Companion f29442e = new Companion(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final byte[] f29443f = {42};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final List f29444g = th.E("*");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final PublicSuffixDatabase f29445h = new PublicSuffixDatabase();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f29446a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CountDownLatch f29447b = new CountDownLatch(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f29448c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f29449d;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Companion {
        public /* synthetic */ Companion(int i4) {
            this();
        }

        public static final String a(Companion companion, byte[] bArr, byte[][] bArr2, int i4) {
            int i10;
            boolean z2;
            int i11;
            int i12;
            companion.getClass();
            int length = bArr.length;
            int i13 = 0;
            while (i13 < length) {
                int i14 = (i13 + length) / 2;
                while (i14 > -1 && bArr[i14] != 10) {
                    i14--;
                }
                int i15 = i14 + 1;
                int i16 = 1;
                while (true) {
                    i10 = i15 + i16;
                    if (bArr[i10] == 10) {
                        break;
                    }
                    i16++;
                }
                int i17 = i10 - i15;
                int i18 = i4;
                boolean z8 = false;
                int i19 = 0;
                int i20 = 0;
                while (true) {
                    if (z8) {
                        i11 = 46;
                        z2 = false;
                    } else {
                        byte b10 = bArr2[i18][i19];
                        byte[] bArr3 = Util.f29067a;
                        int i21 = b10 & 255;
                        z2 = z8;
                        i11 = i21;
                    }
                    byte b11 = bArr[i15 + i20];
                    byte[] bArr4 = Util.f29067a;
                    i12 = i11 - (b11 & 255);
                    if (i12 != 0) {
                        break;
                    }
                    i20++;
                    i19++;
                    if (i20 == i17) {
                        break;
                    }
                    if (bArr2[i18].length != i19) {
                        z8 = z2;
                    } else {
                        if (i18 == bArr2.length - 1) {
                            break;
                        }
                        i18++;
                        i19 = -1;
                        z8 = true;
                    }
                }
                if (i12 >= 0) {
                    if (i12 <= 0) {
                        int i22 = i17 - i20;
                        int length2 = bArr2[i18].length - i19;
                        int length3 = bArr2.length;
                        for (int i23 = i18 + 1; i23 < length3; i23++) {
                            length2 += bArr2[i23].length;
                        }
                        if (length2 >= i22) {
                            if (length2 <= i22) {
                                Charset UTF_8 = StandardCharsets.UTF_8;
                                m.e(UTF_8, "UTF_8");
                                return new String(bArr, i15, i17, UTF_8);
                            }
                        }
                    }
                    i13 = i10 + 1;
                }
                length = i14;
            }
            return null;
        }

        private Companion() {
        }
    }

    public static List c(String str) {
        List listG0 = k.G0(str, new char[]{'.'}, 6);
        return m.a(wf.m.t0(listG0), "") ? wf.m.h0(1, listG0) : listG0;
    }

    public final String a(String str) {
        String strA;
        String strA2;
        String strA3;
        int size;
        int size2;
        String unicodeDomain = IDN.toUnicode(str);
        m.e(unicodeDomain, "unicodeDomain");
        List listC = c(unicodeDomain);
        List listG0 = t.f35060a;
        if (this.f29446a.get() || !this.f29446a.compareAndSet(false, true)) {
            try {
                this.f29447b.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        } else {
            boolean z2 = false;
            while (true) {
                try {
                    try {
                        b();
                        break;
                    } catch (InterruptedIOException unused2) {
                        Thread.interrupted();
                        z2 = true;
                    } catch (IOException e10) {
                        Platform.f29412a.getClass();
                        Platform.f29413b.getClass();
                        Platform.i(5, "Failed to read public suffix list", e10);
                        if (z2) {
                        }
                    }
                } catch (Throwable th2) {
                    if (z2) {
                        Thread.currentThread().interrupt();
                    }
                    throw th2;
                }
            }
            if (z2) {
                Thread.currentThread().interrupt();
            }
        }
        if (this.f29448c == null) {
            throw new IllegalStateException("Unable to load publicsuffixes.gz resource from the classpath.");
        }
        int size3 = listC.size();
        byte[][] bArr = new byte[size3][];
        for (int i4 = 0; i4 < size3; i4++) {
            String str2 = (String) listC.get(i4);
            Charset UTF_8 = StandardCharsets.UTF_8;
            m.e(UTF_8, "UTF_8");
            byte[] bytes = str2.getBytes(UTF_8);
            m.e(bytes, "this as java.lang.String).getBytes(charset)");
            bArr[i4] = bytes;
        }
        int i10 = 0;
        while (true) {
            if (i10 >= size3) {
                strA = null;
                break;
            }
            Companion companion = f29442e;
            byte[] bArr2 = this.f29448c;
            if (bArr2 == null) {
                m.l("publicSuffixListBytes");
                throw null;
            }
            strA = Companion.a(companion, bArr2, bArr, i10);
            if (strA != null) {
                break;
            }
            i10++;
        }
        if (size3 <= 1) {
            strA2 = null;
            break;
        }
        byte[][] bArr3 = (byte[][]) bArr.clone();
        int length = bArr3.length - 1;
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                strA2 = null;
                break;
            }
            bArr3[i11] = f29443f;
            Companion companion2 = f29442e;
            byte[] bArr4 = this.f29448c;
            if (bArr4 == null) {
                m.l("publicSuffixListBytes");
                throw null;
            }
            strA2 = Companion.a(companion2, bArr4, bArr3, i11);
            if (strA2 != null) {
                break;
            }
            i11++;
        }
        if (strA2 == null) {
            strA3 = null;
            break;
        }
        int i12 = size3 - 1;
        int i13 = 0;
        while (true) {
            if (i13 >= i12) {
                strA3 = null;
                break;
            }
            Companion companion3 = f29442e;
            byte[] bArr5 = this.f29449d;
            if (bArr5 == null) {
                m.l("publicSuffixExceptionListBytes");
                throw null;
            }
            strA3 = Companion.a(companion3, bArr5, bArr, i13);
            if (strA3 != null) {
                break;
            }
            i13++;
        }
        if (strA3 != null) {
            listG0 = k.G0("!".concat(strA3), new char[]{'.'}, 6);
        } else if (strA == null && strA2 == null) {
            listG0 = f29444g;
        } else {
            List listG1 = strA != null ? k.G0(strA, new char[]{'.'}, 6) : listG0;
            if (strA2 != null) {
                listG0 = k.G0(strA2, new char[]{'.'}, 6);
            }
            if (listG1.size() > listG0.size()) {
                listG0 = listG1;
            }
        }
        if (listC.size() == listG0.size() && ((String) listG0.get(0)).charAt(0) != '!') {
            return null;
        }
        if (((String) listG0.get(0)).charAt(0) == '!') {
            size = listC.size();
            size2 = listG0.size();
        } else {
            size = listC.size();
            size2 = listG0.size() + 1;
        }
        int i14 = size - size2;
        j jVarC0 = wf.m.c0(c(str));
        if (i14 < 0) {
            throw new IllegalArgumentException(f0.n("Requested element count ", i14, " is less than zero.").toString());
        }
        if (i14 != 0) {
            jVarC0 = jVarC0 instanceof e ? ((e) jVarC0).b(i14) : new d(jVarC0, i14, 0);
        }
        return l.F(jVarC0, ".");
    }

    public final void b() {
        try {
            InputStream resourceAsStream = PublicSuffixDatabase.class.getResourceAsStream("publicsuffixes.gz");
            if (resourceAsStream != null) {
                b0 b0VarC = b.c(new r(b.j(resourceAsStream)));
                try {
                    long j = b0VarC.readInt();
                    b0VarC.d0(j);
                    byte[] bArrS0 = b0VarC.f29968b.s0(j);
                    long j10 = b0VarC.readInt();
                    b0VarC.d0(j10);
                    byte[] bArrS1 = b0VarC.f29968b.s0(j10);
                    b0VarC.close();
                    synchronized (this) {
                        this.f29448c = bArrS0;
                        this.f29449d = bArrS1;
                    }
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        a.e(b0VarC, th2);
                        throw th3;
                    }
                }
            }
            this.f29447b.countDown();
        } catch (Throwable th4) {
            this.f29447b.countDown();
            throw th4;
        }
    }
}
