package ph;

import java.io.FileNotFoundException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u f30022a;

    static {
        u uVar;
        try {
            Class.forName("java.nio.file.Files");
            uVar = new v();
        } catch (ClassNotFoundException unused) {
            uVar = new u();
        }
        f30022a = uVar;
        String str = y.f30042b;
        String property = System.getProperty("java.io.tmpdir");
        kotlin.jvm.internal.m.e(property, "getProperty(...)");
        kj.e.m(property);
        ClassLoader classLoader = qh.e.class.getClassLoader();
        kotlin.jvm.internal.m.e(classLoader, "getClassLoader(...)");
        new qh.e(classLoader);
    }

    public abstract f0 a(y yVar);

    public abstract void b(y yVar, y yVar2);

    public abstract void c(y yVar);

    public abstract void d(y yVar);

    public final void e(y path) {
        kotlin.jvm.internal.m.f(path, "path");
        d(path);
    }

    public final boolean f(y path) {
        kotlin.jvm.internal.m.f(path, "path");
        return i(path) != null;
    }

    public abstract List g(y yVar);

    public final hb.v h(y path) throws FileNotFoundException {
        kotlin.jvm.internal.m.f(path, "path");
        hb.v vVarI = i(path);
        if (vVarI != null) {
            return vVarI;
        }
        throw new FileNotFoundException("no such file: " + path);
    }

    public abstract hb.v i(y yVar);

    public abstract t j(y yVar);

    public abstract f0 k(y yVar);

    public abstract h0 l(y yVar);
}
