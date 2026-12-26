package yh;

import java.util.Arrays;
import java.util.function.Supplier;
import java.util.zip.ZipException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public class f0 implements f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d0 f36690b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ f0[] f36691c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f36692a;

    static {
        g gVar = g.f36695d;
        d0 d0Var = new d0("BEST_EFFORT", 0, gVar);
        f36690b = d0Var;
        f0 f0Var = new f0("STRICT_FOR_KNOW_EXTRA_FIELDS", 1, gVar);
        g gVar2 = g.f36694c;
        f36691c = new f0[]{d0Var, f0Var, new e0("ONLY_PARSEABLE_LENIENT", 2, gVar2), new f0("ONLY_PARSEABLE_STRICT", 3, gVar2), new f0("DRACONIC", 4, g.f36693b)};
    }

    public f0(String str, int i4, g gVar) {
        super(str, i4);
        this.f36692a = gVar;
    }

    public static k0 d(k0 k0Var, byte[] bArr, int i4, int i10, boolean z2) {
        try {
            h.a(k0Var, bArr, i4, i10, z2);
            return k0Var;
        } catch (ZipException unused) {
            t tVar = new t();
            tVar.f36758a = k0Var.b();
            if (z2) {
                tVar.f36759b = x0.a(Arrays.copyOfRange(bArr, i4, i10 + i4));
            } else {
                tVar.f36760c = x0.a(Arrays.copyOfRange(bArr, i4, i10 + i4));
            }
            return tVar;
        }
    }

    public static f0 valueOf(String str) {
        return (f0) Enum.valueOf(f0.class, str);
    }

    public static f0[] values() {
        return (f0[]) f36691c.clone();
    }

    public k0 a(k0 k0Var, byte[] bArr, int i4, int i10, boolean z2) throws ZipException {
        h.a(k0Var, bArr, i4, i10, z2);
        return k0Var;
    }

    @Override // yh.r
    public final k0 b(int i4, int i10, int i11, boolean z2, byte[] bArr) {
        return this.f36692a.b(i4, i10, i11, z2, bArr);
    }

    @Override // yh.f
    public final k0 c(v0 v0Var) {
        Supplier supplier = (Supplier) h.f36702a.get(v0Var);
        k0 k0Var = supplier != null ? (k0) supplier.get() : null;
        if (k0Var != null) {
            return k0Var;
        }
        t tVar = new t();
        tVar.f36758a = v0Var;
        return tVar;
    }
}
