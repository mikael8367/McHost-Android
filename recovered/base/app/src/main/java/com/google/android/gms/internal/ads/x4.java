package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f14423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i2 f14424b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v1 f14425c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t6 f14426d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final z f14427e;

    static {
        s61 s61Var = v61.f13811b;
        r71 r71Var = r71.f12346e;
        List list = Collections.EMPTY_LIST;
        k3 k3Var = k3.f9657a;
        new z();
        t6 t6Var = t6.C;
        String str = zr0.f15760a;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
        Integer.toString(5, 36);
    }

    public /* synthetic */ x4(String str, z zVar, i2 i2Var, v1 v1Var, t6 t6Var) {
        k3 k3Var = k3.f9657a;
        this.f14423a = str;
        this.f14424b = i2Var;
        this.f14425c = v1Var;
        this.f14426d = t6Var;
        this.f14427e = zVar;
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
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x4)) {
            return false;
        }
        x4 x4Var = (x4) obj;
        if (!this.f14423a.equals(x4Var.f14423a) || !this.f14427e.equals(x4Var.f14427e) || !Objects.equals(this.f14424b, x4Var.f14424b) || !this.f14425c.equals(x4Var.f14425c) || !Objects.equals(this.f14426d, x4Var.f14426d)) {
            return false;
        }
        k3 k3Var = k3.f9657a;
        return k3Var.equals(k3Var);
    }

    public final int hashCode() {
        int iHashCode = this.f14423a.hashCode() * 31;
        i2 i2Var = this.f14424b;
        return (this.f14426d.hashCode() + ((this.f14427e.hashCode() + ((this.f14425c.hashCode() + ((iHashCode + (i2Var != null ? i2Var.hashCode() : 0)) * 31)) * 31)) * 31)) * 31;
    }
}
