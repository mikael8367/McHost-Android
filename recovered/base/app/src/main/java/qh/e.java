package qh;

import cf.j5;
import hb.v;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.internal.m;
import ph.f0;
import ph.h0;
import ph.n;
import ph.t;
import ph.u;
import ph.y;
import sg.r;
import vf.k;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class e extends n {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final y f31193e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ClassLoader f31194b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n f31195c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f31196d;

    static {
        String str = y.f30042b;
        f31193e = kj.e.m("/");
    }

    public e(ClassLoader classLoader) {
        u systemFileSystem = n.f30022a;
        m.f(systemFileSystem, "systemFileSystem");
        this.f31194b = classLoader;
        this.f31195c = systemFileSystem;
        this.f31196d = j5.z(new a2.a(this, 28));
    }

    @Override // ph.n
    public final f0 a(y file) throws IOException {
        m.f(file, "file");
        throw new IOException(this + " is read-only");
    }

    @Override // ph.n
    public final void b(y source, y target) throws IOException {
        m.f(source, "source");
        m.f(target, "target");
        throw new IOException(this + " is read-only");
    }

    @Override // ph.n
    public final void c(y yVar) throws IOException {
        throw new IOException(this + " is read-only");
    }

    @Override // ph.n
    public final void d(y path) throws IOException {
        m.f(path, "path");
        throw new IOException(this + " is read-only");
    }

    @Override // ph.n
    public final List g(y yVar) throws FileNotFoundException {
        y yVar2 = f31193e;
        yVar2.getClass();
        String strQ = c.b(yVar2, yVar, true).c(yVar2).f30043a.q();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        boolean z2 = false;
        for (vf.g gVar : (List) this.f31196d.getValue()) {
            n nVar = (n) gVar.f34445a;
            y yVar3 = (y) gVar.f34446b;
            try {
                List listG = nVar.g(yVar3.d(strQ));
                ArrayList arrayList = new ArrayList();
                for (Object obj : listG) {
                    if (kj.e.h((y) obj)) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(wf.n.T(arrayList, 10));
                int size = arrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj2 = arrayList.get(i4);
                    i4++;
                    y yVar4 = (y) obj2;
                    m.f(yVar4, "<this>");
                    arrayList2.add(yVar2.d(r.U(sg.k.B0(yVar4.f30043a.q(), yVar3.f30043a.q()), '\\', '/')));
                }
                wf.r.Y(arrayList2, linkedHashSet);
                z2 = true;
            } catch (IOException unused) {
            }
        }
        if (z2) {
            return wf.m.N0(linkedHashSet);
        }
        throw new FileNotFoundException("file not found: " + yVar);
    }

    @Override // ph.n
    public final v i(y path) {
        m.f(path, "path");
        if (!kj.e.h(path)) {
            return null;
        }
        y yVar = f31193e;
        yVar.getClass();
        String strQ = c.b(yVar, path, true).c(yVar).f30043a.q();
        for (vf.g gVar : (List) this.f31196d.getValue()) {
            v vVarI = ((n) gVar.f34445a).i(((y) gVar.f34446b).d(strQ));
            if (vVarI != null) {
                return vVarI;
            }
        }
        return null;
    }

    @Override // ph.n
    public final t j(y yVar) throws FileNotFoundException {
        if (!kj.e.h(yVar)) {
            throw new FileNotFoundException("file not found: " + yVar);
        }
        y yVar2 = f31193e;
        yVar2.getClass();
        String strQ = c.b(yVar2, yVar, true).c(yVar2).f30043a.q();
        for (vf.g gVar : (List) this.f31196d.getValue()) {
            try {
                return ((n) gVar.f34445a).j(((y) gVar.f34446b).d(strQ));
            } catch (FileNotFoundException unused) {
            }
        }
        throw new FileNotFoundException("file not found: " + yVar);
    }

    @Override // ph.n
    public final f0 k(y file) throws IOException {
        m.f(file, "file");
        throw new IOException(this + " is read-only");
    }

    @Override // ph.n
    public final h0 l(y file) throws FileNotFoundException {
        m.f(file, "file");
        if (!kj.e.h(file)) {
            throw new FileNotFoundException("file not found: " + file);
        }
        y yVar = f31193e;
        yVar.getClass();
        InputStream resourceAsStream = this.f31194b.getResourceAsStream(c.b(yVar, file, false).c(yVar).f30043a.q());
        if (resourceAsStream != null) {
            return ph.b.j(resourceAsStream);
        }
        throw new FileNotFoundException("file not found: " + file);
    }
}
