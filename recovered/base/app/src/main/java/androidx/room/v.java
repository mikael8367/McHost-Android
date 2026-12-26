package androidx.room;

import cf.n5;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final xg.h1 f1751a;

    public v() {
        this.f1751a = xg.k.c(w3.z0.f34717b);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public void a(f1 f1Var, cg.c cVar) throws Throwable {
        u uVar;
        if (cVar instanceof u) {
            uVar = (u) cVar;
            int i4 = uVar.f1747c;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                uVar.f1747c = i4 - Integer.MIN_VALUE;
            } else {
                uVar = new u(this, cVar);
            }
        } else {
            uVar = new u(this, cVar);
        }
        Object obj = uVar.f1745a;
        bg.a aVar = bg.a.f2840a;
        int i10 = uVar.f1747c;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            throw new bb.m(18, (byte) 0);
        }
        n5.y(obj);
        uVar.f1747c = 1;
        this.f1751a.collect(f1Var, uVar);
    }

    public w3.y0 b() {
        return (w3.y0) this.f1751a.getValue();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void c(Set tableIds) {
        xg.h1 h1Var;
        Object value;
        int[] iArr;
        kotlin.jvm.internal.m.f(tableIds, "tableIds");
        if (tableIds.isEmpty()) {
            return;
        }
        do {
            h1Var = this.f1751a;
            value = h1Var.getValue();
            int[] iArr2 = (int[]) value;
            int length = iArr2.length;
            iArr = new int[length];
            for (int i4 = 0; i4 < length; i4++) {
                iArr[i4] = tableIds.contains(Integer.valueOf(i4)) ? iArr2[i4] + 1 : iArr2[i4];
            }
        } while (!h1Var.i(value, iArr));
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0027  */
    public void d(w3.y0 newState) {
        xg.h1 h1Var;
        Object value;
        w3.y0 y0Var;
        kotlin.jvm.internal.m.f(newState, "newState");
        do {
            h1Var = this.f1751a;
            value = h1Var.getValue();
            y0Var = (w3.y0) value;
            if (y0Var instanceof w3.r0 ? true : kotlin.jvm.internal.m.a(y0Var, w3.z0.f34717b)) {
                y0Var = newState;
            } else if (y0Var instanceof w3.d) {
                if (newState.f34713a > y0Var.f34713a) {
                    y0Var = newState;
                }
            } else if (!(y0Var instanceof w3.h0)) {
                throw new bb.m(false);
            }
        } while (!h1Var.i(value, y0Var));
    }

    public v(int i4) {
        this.f1751a = xg.k.c(new int[i4]);
    }
}
