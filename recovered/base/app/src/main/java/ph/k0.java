package ph;

import cf.a5;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class k0 extends n {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final y f30012e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y f30013b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n f30014c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f30015d;

    static {
        String str = y.f30042b;
        f30012e = kj.e.m("/");
    }

    public k0(y yVar, n nVar, LinkedHashMap linkedHashMap) {
        this.f30013b = yVar;
        this.f30014c = nVar;
        this.f30015d = linkedHashMap;
    }

    @Override // ph.n
    public final f0 a(y file) throws IOException {
        kotlin.jvm.internal.m.f(file, "file");
        throw new IOException("zip file systems are read-only");
    }

    @Override // ph.n
    public final void b(y source, y target) throws IOException {
        kotlin.jvm.internal.m.f(source, "source");
        kotlin.jvm.internal.m.f(target, "target");
        throw new IOException("zip file systems are read-only");
    }

    @Override // ph.n
    public final void c(y yVar) throws IOException {
        throw new IOException("zip file systems are read-only");
    }

    @Override // ph.n
    public final void d(y path) throws IOException {
        kotlin.jvm.internal.m.f(path, "path");
        throw new IOException("zip file systems are read-only");
    }

    @Override // ph.n
    public final List g(y yVar) throws IOException {
        y yVar2 = f30012e;
        yVar2.getClass();
        qh.f fVar = (qh.f) this.f30015d.get(qh.c.b(yVar2, yVar, true));
        if (fVar != null) {
            return wf.m.N0(fVar.f31204h);
        }
        throw new IOException("not a directory: " + yVar);
    }

    @Override // ph.n
    public final hb.v i(y path) throws Throwable {
        hb.v vVarF;
        Throwable th2;
        kotlin.jvm.internal.m.f(path, "path");
        y yVar = f30012e;
        yVar.getClass();
        qh.f fVar = (qh.f) this.f30015d.get(qh.c.b(yVar, path, true));
        Throwable th3 = null;
        if (fVar == null) {
            return null;
        }
        long j = fVar.f31203g;
        boolean z2 = fVar.f31198b;
        hb.v vVar = new hb.v(!z2, z2, null, z2 ? null : Long.valueOf(fVar.f31200d), null, fVar.f31202f, null);
        if (j == -1) {
            return vVar;
        }
        t tVarJ = this.f30014c.j(this.f30013b);
        try {
            b0 b0VarC = b.c(tVarJ.k(j));
            try {
                vVarF = qh.b.f(b0VarC, vVar);
                kotlin.jvm.internal.m.c(vVarF);
                try {
                    b0VarC.close();
                    th2 = null;
                } catch (Throwable th4) {
                    th2 = th4;
                }
            } catch (Throwable th5) {
                try {
                    b0VarC.close();
                } catch (Throwable th6) {
                    a5.f(th5, th6);
                }
                th2 = th5;
                vVarF = null;
            }
            if (th2 != null) {
                throw th2;
            }
            kotlin.jvm.internal.m.c(vVarF);
            try {
                tVarJ.close();
            } catch (Throwable th7) {
                th3 = th7;
            }
            if (th3 != null) {
                throw th3;
            }
            kotlin.jvm.internal.m.c(vVarF);
            return vVarF;
        } catch (Throwable th8) {
            if (tVarJ != null) {
                try {
                    tVarJ.close();
                } catch (Throwable th9) {
                    a5.f(th8, th9);
                }
            }
            vVarF = null;
            th3 = th8;
        }
    }

    @Override // ph.n
    public final t j(y yVar) {
        throw new UnsupportedOperationException("not implemented yet!");
    }

    @Override // ph.n
    public final f0 k(y file) throws IOException {
        kotlin.jvm.internal.m.f(file, "file");
        throw new IOException("zip file systems are read-only");
    }

    @Override // ph.n
    public final h0 l(y file) throws Throwable {
        Throwable th2;
        b0 b0VarC;
        kotlin.jvm.internal.m.f(file, "file");
        y yVar = f30012e;
        yVar.getClass();
        qh.f fVar = (qh.f) this.f30015d.get(qh.c.b(yVar, file, true));
        if (fVar == null) {
            throw new FileNotFoundException("no such file: " + file);
        }
        long j = fVar.f31200d;
        t tVarJ = this.f30014c.j(this.f30013b);
        try {
            b0VarC = b.c(tVarJ.k(fVar.f31203g));
            try {
                tVarJ.close();
                th2 = null;
            } catch (Throwable th3) {
                th2 = th3;
            }
        } catch (Throwable th4) {
            if (tVarJ != null) {
                try {
                    tVarJ.close();
                } catch (Throwable th5) {
                    a5.f(th4, th5);
                }
            }
            th2 = th4;
            b0VarC = null;
        }
        if (th2 != null) {
            throw th2;
        }
        kotlin.jvm.internal.m.c(b0VarC);
        qh.b.f(b0VarC, null);
        if (fVar.f31201e == 0) {
            return new qh.d(b0VarC, j, true);
        }
        return new qh.d(new s(b.c(new qh.d(b0VarC, fVar.f31199c, true)), new Inflater(true)), j, false);
    }
}
