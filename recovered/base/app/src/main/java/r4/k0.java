package r4;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final LinkedHashMap f31344b = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f31345a = new LinkedHashMap();

    public final void a(j0 navigator) {
        kotlin.jvm.internal.m.f(navigator, "navigator");
        String strE = g.e(navigator.getClass());
        if (strE.length() <= 0) {
            throw new IllegalArgumentException("navigator name cannot be an empty string");
        }
        LinkedHashMap linkedHashMap = this.f31345a;
        j0 j0Var = (j0) linkedHashMap.get(strE);
        if (kotlin.jvm.internal.m.a(j0Var, navigator)) {
            return;
        }
        if (j0Var != null && j0Var.f31337b) {
            throw new IllegalStateException(("Navigator " + navigator + " is replacing an already attached " + j0Var).toString());
        }
        if (!navigator.f31337b) {
            return;
        }
        throw new IllegalStateException(("Navigator " + navigator + " is already attached to another NavController").toString());
    }

    public final j0 b(String name) {
        kotlin.jvm.internal.m.f(name, "name");
        if (name.length() <= 0) {
            throw new IllegalArgumentException("navigator name cannot be an empty string");
        }
        j0 j0Var = (j0) this.f31345a.get(name);
        if (j0Var != null) {
            return j0Var;
        }
        throw new IllegalStateException(s.f0.o("Could not find Navigator with name \"", name, "\". You must call NavController.addNavigator() for each navigation type."));
    }
}
