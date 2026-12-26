package h6;

import cf.a5;
import cf.rc;
import cf.sj;
import com.google.android.gms.common.api.internal.z;
import com.unity3d.services.UnityAdsConstants;
import d6.h;
import java.io.Closeable;
import java.io.EOFException;
import java.io.Flushable;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.m;
import ph.a0;
import ph.b0;
import ph.n;
import ph.y;
import sg.i;
import sg.k;
import ug.e0;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d implements Closeable, Flushable {
    public static final i M = new i("[a-z0-9_-]{1,120}");
    public final zg.d C;
    public long D;
    public int E;
    public a0 F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public final c L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y f23116a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f23117b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y f23118c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final y f23119d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final y f23120e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinkedHashMap f23121f;

    public d(long j, n nVar, y yVar, ug.y yVar2) {
        this.f23116a = yVar;
        this.f23117b = j;
        if (j <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.f23118c = yVar.d("journal");
        this.f23119d = yVar.d("journal.tmp");
        this.f23120e = yVar.d("journal.bkp");
        this.f23121f = new LinkedHashMap(0, 0.75f, true);
        this.C = e0.b(sj.q(e0.e(), yVar2.o0(1)));
        this.L = new c(nVar);
    }

    /* JADX WARN: Code duplicated, block: B:58:0x011b A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x0011, B:11:0x0018, B:13:0x0020, B:15:0x0030, B:23:0x003e, B:25:0x0056, B:29:0x0073, B:31:0x0083, B:33:0x008a, B:26:0x005c, B:28:0x006c, B:37:0x00aa, B:39:0x00b1, B:42:0x00b6, B:44:0x00c7, B:47:0x00cc, B:52:0x0107, B:54:0x0112, B:58:0x011b, B:48:0x00e4, B:50:0x00f9, B:51:0x0104, B:36:0x009a, B:61:0x0120, B:62:0x0127), top: B:65:0x0001 }] */
    public static final void k(d dVar, z zVar, boolean z2) {
        synchronized (dVar) {
            a aVar = (a) zVar.f6057b;
            if (!m.a(aVar.f23109g, zVar)) {
                throw new IllegalStateException("Check failed.");
            }
            if (!z2 || aVar.f23108f) {
                for (int i4 = 0; i4 < 2; i4++) {
                    dVar.L.e((y) aVar.f23106d.get(i4));
                }
            } else {
                for (int i10 = 0; i10 < 2; i10++) {
                    if (((boolean[]) zVar.f6058c)[i10] && !dVar.L.f((y) aVar.f23106d.get(i10))) {
                        zVar.d(false);
                        return;
                    }
                }
                for (int i11 = 0; i11 < 2; i11++) {
                    y yVar = (y) aVar.f23106d.get(i11);
                    y yVar2 = (y) aVar.f23105c.get(i11);
                    if (dVar.L.f(yVar)) {
                        dVar.L.b(yVar, yVar2);
                    } else {
                        c cVar = dVar.L;
                        y yVar3 = (y) aVar.f23105c.get(i11);
                        if (!cVar.f(yVar3)) {
                            t6.e.a(cVar.k(yVar3));
                        }
                    }
                    long j = aVar.f23104b[i11];
                    Long l10 = (Long) dVar.L.h(yVar2).f23349e;
                    long jLongValue = l10 != null ? l10.longValue() : 0L;
                    aVar.f23104b[i11] = jLongValue;
                    dVar.D = (dVar.D - j) + jLongValue;
                }
            }
            aVar.f23109g = null;
            if (aVar.f23108f) {
                dVar.q0(aVar);
                return;
            }
            dVar.E++;
            a0 a0Var = dVar.F;
            m.c(a0Var);
            if (z2 || aVar.f23107e) {
                aVar.f23107e = true;
                a0Var.L("CLEAN");
                a0Var.writeByte(32);
                a0Var.L(aVar.f23103a);
                for (long j10 : aVar.f23104b) {
                    a0Var.writeByte(32);
                    a0Var.I(j10);
                }
                a0Var.writeByte(10);
            } else {
                dVar.f23121f.remove(aVar.f23103a);
                a0Var.L("REMOVE");
                a0Var.writeByte(32);
                a0Var.L(aVar.f23103a);
                a0Var.writeByte(10);
            }
            a0Var.flush();
            if (dVar.D > dVar.f23117b) {
                dVar.l0();
            } else if (dVar.E >= 2000) {
                dVar.l0();
            }
        }
    }

    public static void s0(String str) {
        if (!M.e(str)) {
            throw new IllegalArgumentException(a4.a.f('\"', "keys must match regex [a-z0-9_-]{1,120}: \"", str).toString());
        }
    }

    public final synchronized z I(String str) {
        if (this.I) {
            throw new IllegalStateException("cache is closed");
        }
        s0(str);
        X();
        a aVar = (a) this.f23121f.get(str);
        if ((aVar != null ? aVar.f23109g : null) != null) {
            return null;
        }
        if (aVar != null && aVar.f23110h != 0) {
            return null;
        }
        if (!this.J && !this.K) {
            a0 a0Var = this.F;
            m.c(a0Var);
            a0Var.L("DIRTY");
            a0Var.writeByte(32);
            a0Var.L(str);
            a0Var.writeByte(10);
            a0Var.flush();
            if (this.G) {
                return null;
            }
            if (aVar == null) {
                aVar = new a(this, str);
                this.f23121f.put(str, aVar);
            }
            z zVar = new z(this, aVar);
            aVar.f23109g = zVar;
            return zVar;
        }
        l0();
        return null;
    }

    public final synchronized b Q(String str) {
        b bVarA;
        if (this.I) {
            throw new IllegalStateException("cache is closed");
        }
        s0(str);
        X();
        a aVar = (a) this.f23121f.get(str);
        if (aVar != null && (bVarA = aVar.a()) != null) {
            boolean z2 = true;
            this.E++;
            a0 a0Var = this.F;
            m.c(a0Var);
            a0Var.L("READ");
            a0Var.writeByte(32);
            a0Var.L(str);
            a0Var.writeByte(10);
            if (this.E < 2000) {
                z2 = false;
            }
            if (z2) {
                l0();
            }
            return bVarA;
        }
        return null;
    }

    public final synchronized void X() {
        try {
            if (this.H) {
                return;
            }
            this.L.e(this.f23119d);
            if (this.L.f(this.f23120e)) {
                if (this.L.f(this.f23118c)) {
                    this.L.e(this.f23120e);
                } else {
                    this.L.b(this.f23120e, this.f23118c);
                }
            }
            if (this.L.f(this.f23118c)) {
                try {
                    o0();
                    n0();
                    this.H = true;
                    return;
                } catch (IOException unused) {
                    try {
                        close();
                        rc.j(this.L, this.f23116a);
                        this.I = false;
                        t0();
                        this.H = true;
                    } catch (Throwable th2) {
                        this.I = false;
                        throw th2;
                    }
                }
            }
            t0();
            this.H = true;
        } catch (Throwable th3) {
            throw th3;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            if (this.H && !this.I) {
                for (a aVar : (a[]) this.f23121f.values().toArray(new a[0])) {
                    z zVar = aVar.f23109g;
                    if (zVar != null) {
                        a aVar2 = (a) zVar.f6057b;
                        if (m.a(aVar2.f23109g, zVar)) {
                            aVar2.f23108f = true;
                        }
                    }
                }
                r0();
                e0.j(this.C, null);
                a0 a0Var = this.F;
                m.c(a0Var);
                a0Var.close();
                this.F = null;
                this.I = true;
                return;
            }
            this.I = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // java.io.Flushable
    public final synchronized void flush() {
        if (this.H) {
            if (this.I) {
                throw new IllegalStateException("cache is closed");
            }
            r0();
            a0 a0Var = this.F;
            m.c(a0Var);
            a0Var.flush();
        }
    }

    public final void l0() {
        e0.D(this.C, null, null, new h(this, null, 6), 3);
    }

    public final a0 m0() {
        c cVar = this.L;
        cVar.getClass();
        y file = this.f23118c;
        m.f(file, "file");
        return ph.b.b(new e(cVar.a(file), new b0.d(this, 9)));
    }

    public final void n0() {
        Iterator it = this.f23121f.values().iterator();
        long j = 0;
        while (it.hasNext()) {
            a aVar = (a) it.next();
            int i4 = 0;
            if (aVar.f23109g == null) {
                while (i4 < 2) {
                    j += aVar.f23104b[i4];
                    i4++;
                }
            } else {
                aVar.f23109g = null;
                while (i4 < 2) {
                    y yVar = (y) aVar.f23105c.get(i4);
                    c cVar = this.L;
                    cVar.e(yVar);
                    cVar.e((y) aVar.f23106d.get(i4));
                    i4++;
                }
                it.remove();
            }
        }
        this.D = j;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c4  */
    public final void o0() throws Throwable {
        r rVar;
        b0 b0VarC = ph.b.c(this.L.l(this.f23118c));
        Throwable th2 = null;
        try {
            String strA = b0VarC.A(Long.MAX_VALUE);
            String strA2 = b0VarC.A(Long.MAX_VALUE);
            String strA3 = b0VarC.A(Long.MAX_VALUE);
            String strA4 = b0VarC.A(Long.MAX_VALUE);
            String strA5 = b0VarC.A(Long.MAX_VALUE);
            if (!"libcore.io.DiskLruCache".equals(strA) || !UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION.equals(strA2) || !m.a(String.valueOf(1), strA3) || !m.a(String.valueOf(2), strA4) || strA5.length() > 0) {
                throw new IOException("unexpected journal header: [" + strA + ", " + strA2 + ", " + strA3 + ", " + strA4 + ", " + strA5 + ']');
            }
            int i4 = 0;
            while (true) {
                try {
                    p0(b0VarC.A(Long.MAX_VALUE));
                    i4++;
                } catch (EOFException unused) {
                    this.E = i4 - this.f23121f.size();
                    if (b0VarC.k()) {
                        this.F = m0();
                    } else {
                        t0();
                    }
                    rVar = r.f34459a;
                    try {
                        b0VarC.close();
                    } catch (Throwable th3) {
                        th2 = th3;
                    }
                    if (th2 == null) {
                        throw th2;
                    }
                    m.c(rVar);
                }
            }
        } catch (Throwable th4) {
            try {
                b0VarC.close();
            } catch (Throwable th5) {
                a5.f(th4, th5);
            }
            th2 = th4;
            rVar = null;
            if (th2 == null) {
                throw th2;
            }
            m.c(rVar);
        }
    }

    public final void p0(String str) throws IOException {
        String strSubstring;
        int iP0 = k.p0(str, ' ', 0, 6);
        if (iP0 == -1) {
            throw new IOException("unexpected journal line: ".concat(str));
        }
        int i4 = iP0 + 1;
        int iP1 = k.p0(str, ' ', i4, 4);
        LinkedHashMap linkedHashMap = this.f23121f;
        if (iP1 == -1) {
            strSubstring = str.substring(i4);
            m.e(strSubstring, "substring(...)");
            if (iP0 == 6 && sg.r.Y(str, "REMOVE", false)) {
                linkedHashMap.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i4, iP1);
            m.e(strSubstring, "substring(...)");
        }
        Object aVar = linkedHashMap.get(strSubstring);
        if (aVar == null) {
            aVar = new a(this, strSubstring);
            linkedHashMap.put(strSubstring, aVar);
        }
        a aVar2 = (a) aVar;
        if (iP1 == -1 || iP0 != 5 || !sg.r.Y(str, "CLEAN", false)) {
            if (iP1 == -1 && iP0 == 5 && sg.r.Y(str, "DIRTY", false)) {
                aVar2.f23109g = new z(this, aVar2);
                return;
            } else {
                if (iP1 != -1 || iP0 != 4 || !sg.r.Y(str, "READ", false)) {
                    throw new IOException("unexpected journal line: ".concat(str));
                }
                return;
            }
        }
        String strSubstring2 = str.substring(iP1 + 1);
        m.e(strSubstring2, "substring(...)");
        List listG0 = k.G0(strSubstring2, new char[]{' '}, 6);
        aVar2.f23107e = true;
        aVar2.f23109g = null;
        if (listG0.size() != 2) {
            throw new IOException("unexpected journal line: " + listG0);
        }
        try {
            int size = listG0.size();
            for (int i10 = 0; i10 < size; i10++) {
                aVar2.f23104b[i10] = Long.parseLong((String) listG0.get(i10));
            }
        } catch (NumberFormatException unused) {
            throw new IOException("unexpected journal line: " + listG0);
        }
    }

    public final void q0(a aVar) {
        a0 a0Var;
        int i4 = aVar.f23110h;
        String str = aVar.f23103a;
        if (i4 > 0 && (a0Var = this.F) != null) {
            a0Var.L("DIRTY");
            a0Var.writeByte(32);
            a0Var.L(str);
            a0Var.writeByte(10);
            a0Var.flush();
        }
        if (aVar.f23110h > 0 || aVar.f23109g != null) {
            aVar.f23108f = true;
            return;
        }
        for (int i10 = 0; i10 < 2; i10++) {
            this.L.e((y) aVar.f23105c.get(i10));
            long j = this.D;
            long[] jArr = aVar.f23104b;
            this.D = j - jArr[i10];
            jArr[i10] = 0;
        }
        this.E++;
        a0 a0Var2 = this.F;
        if (a0Var2 != null) {
            a0Var2.L("REMOVE");
            a0Var2.writeByte(32);
            a0Var2.L(str);
            a0Var2.writeByte(10);
        }
        this.f23121f.remove(str);
        if (this.E >= 2000) {
            l0();
        }
    }

    public final void r0() {
        while (this.D > this.f23117b) {
            for (a aVar : this.f23121f.values()) {
                if (!aVar.f23108f) {
                    q0(aVar);
                }
            }
            return;
        }
        this.J = false;
    }

    public final synchronized void t0() {
        r rVar;
        try {
            a0 a0Var = this.F;
            if (a0Var != null) {
                a0Var.close();
            }
            a0 a0VarB = ph.b.b(this.L.k(this.f23119d));
            Throwable th2 = null;
            try {
                a0VarB.L("libcore.io.DiskLruCache");
                a0VarB.writeByte(10);
                a0VarB.L(UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
                a0VarB.writeByte(10);
                a0VarB.I(1);
                a0VarB.writeByte(10);
                a0VarB.I(2);
                a0VarB.writeByte(10);
                a0VarB.writeByte(10);
                for (a aVar : this.f23121f.values()) {
                    if (aVar.f23109g != null) {
                        a0VarB.L("DIRTY");
                        a0VarB.writeByte(32);
                        a0VarB.L(aVar.f23103a);
                        a0VarB.writeByte(10);
                    } else {
                        a0VarB.L("CLEAN");
                        a0VarB.writeByte(32);
                        a0VarB.L(aVar.f23103a);
                        for (long j : aVar.f23104b) {
                            a0VarB.writeByte(32);
                            a0VarB.I(j);
                        }
                        a0VarB.writeByte(10);
                    }
                }
                rVar = r.f34459a;
                try {
                    a0VarB.close();
                } catch (Throwable th3) {
                    th2 = th3;
                }
            } catch (Throwable th4) {
                try {
                    a0VarB.close();
                } catch (Throwable th5) {
                    a5.f(th4, th5);
                }
                rVar = null;
                th2 = th4;
            }
            if (th2 != null) {
                throw th2;
            }
            m.c(rVar);
            if (this.L.f(this.f23118c)) {
                this.L.b(this.f23118c, this.f23120e);
                this.L.b(this.f23119d, this.f23118c);
                this.L.e(this.f23120e);
            } else {
                this.L.b(this.f23119d, this.f23118c);
            }
            this.F = m0();
            this.E = 0;
            this.G = false;
            this.K = false;
        } catch (Throwable th6) {
            throw th6;
        }
    }
}
