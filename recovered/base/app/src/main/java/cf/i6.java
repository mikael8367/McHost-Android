package cf;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class i6 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Set f3968b = wf.l.W(new String[]{"fabric", "forge", "neoforge", "quilt"});

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o6 f3969a;

    public i6(o6 o6Var) {
        this.f3969a = o6Var;
        wf.d0.H(f3968b, hj.r("quilt"));
        wf.m.S0(p7.f4573d);
    }

    public final String a(q7 loader, String minecraft, String str) {
        kotlin.jvm.internal.m.f(loader, "loader");
        kotlin.jvm.internal.m.f(minecraft, "minecraft");
        o6 o6Var = this.f3969a;
        if (!o6Var.f4491b.equals("arm64-v8a")) {
            return "Android ARM64 is required.";
        }
        Integer numX = jg.x(minecraft, loader);
        if (numX == null) {
            return "Minecraft version has no verified Java mapping.";
        }
        int iIntValue = numX.intValue();
        if (!o6Var.f4490a.contains(numX)) {
            return s.f0.n("Java ", iIntValue, " runtime is not available.");
        }
        int iOrdinal = loader.ordinal();
        if (iOrdinal == 0) {
            if (o5.g(minecraft, str)) {
                return null;
            }
            return "This NeoForge generation is not provisioned.";
        }
        if (iOrdinal == 1) {
            if (o5.a(minecraft, str)) {
                return null;
            }
            return "This Forge generation is not provisioned.";
        }
        if (iOrdinal == 2) {
            if (str == null || x8.b.f("[0-9]+\\.[0-9]+\\.[0-9]+", "compile(...)", str)) {
                return null;
            }
            return "Unsupported Fabric loader version.";
        }
        if (iOrdinal == 3) {
            if (d.f(minecraft, str)) {
                return null;
            }
            return "This Quilt generation is not publicly provisioned.";
        }
        return loader.name() + " is not supported.";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i6) && kotlin.jvm.internal.m.a(this.f3969a, ((i6) obj).f3969a);
    }

    public final int hashCode() {
        return this.f3969a.hashCode();
    }

    public final String toString() {
        return "ModpackCapabilities(device=" + this.f3969a + ')';
    }
}
