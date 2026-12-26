package s;

import af.x2;
import cf.e1;
import java.util.LinkedHashMap;
import t.b1;
import t.c1;
import t.d1;
import t.h1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c1 f31777a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final t.k0 f31778b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final t.k0 f31779c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final t.k0 f31780d;

    static {
        c cVar = c.f31692e;
        c cVar2 = c.f31693f;
        c1 c1Var = d1.f32361a;
        f31777a = new c1(cVar, cVar2);
        f31778b = t.c.o(5, null);
        int i4 = m2.i.f28111c;
        Object obj = h1.f32387a;
        f31779c = t.c.o(1, new m2.i(cf.c1.a(1, 1)));
        f31780d = t.c.o(1, new m2.k(e1.a(1, 1)));
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static c0 a(b1 b1Var, int i4) {
        x0.g gVar;
        int i10 = 1;
        t.w wVarO = b1Var;
        if ((i4 & 1) != 0) {
            Object obj = h1.f32387a;
            wVarO = t.c.o(1, new m2.k(e1.a(1, 1)));
        }
        x0.f fVar = x0.b.G;
        if (fVar.equals(x0.b.E)) {
            gVar = x0.b.f35285b;
        } else {
            gVar = fVar.equals(fVar) ? x0.b.C : x0.b.f35287d;
        }
        return new c0(new n0((e0) null, (l0) null, new s(gVar, new c(i10, 9), wVarO), (x2) null, (LinkedHashMap) null, 59));
    }

    public static c0 b(b1 b1Var, int i4) {
        t.w wVarO = b1Var;
        if ((i4 & 1) != 0) {
            wVarO = t.c.o(5, null);
        }
        return new c0(new n0(new e0(wVarO), (l0) null, (s) null, (x2) null, (LinkedHashMap) null, 62));
    }

    public static d0 c(b1 b1Var, int i4) {
        t.w wVarO = b1Var;
        if ((i4 & 1) != 0) {
            wVarO = t.c.o(5, null);
        }
        return new d0(new n0(new e0(wVarO), (l0) null, (s) null, (x2) null, (LinkedHashMap) null, 62));
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static d0 d(b1 b1Var, int i4) {
        x0.g gVar;
        int i10 = 1;
        t.w wVarO = b1Var;
        if ((i4 & 1) != 0) {
            Object obj = h1.f32387a;
            wVarO = t.c.o(1, new m2.k(e1.a(1, 1)));
        }
        x0.f fVar = x0.b.G;
        if (fVar.equals(x0.b.E)) {
            gVar = x0.b.f35285b;
        } else {
            gVar = fVar.equals(fVar) ? x0.b.C : x0.b.f35287d;
        }
        return new d0(new n0((e0) null, (l0) null, new s(gVar, new c(i10, 10), wVarO), (x2) null, (LinkedHashMap) null, 59));
    }
}
