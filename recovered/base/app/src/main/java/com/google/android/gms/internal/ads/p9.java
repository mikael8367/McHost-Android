package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l3 f11562a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f11563b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f11564c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11565d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f11566e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f11567f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f11568g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f11569h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f11570i;
    public boolean j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f11571k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f11572l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f11573m;

    public p9(l3 l3Var) {
        this.f11562a = l3Var;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void a(int i4) {
        long j = this.f11572l;
        if (j != -9223372036854775807L) {
            long j10 = this.f11563b;
            long j11 = this.f11571k;
            if (j10 == j11) {
                return;
            }
            int i10 = (int) (j10 - j11);
            this.f11562a.e(j, this.f11573m ? 1 : 0, i10, i4, null);
        }
    }
}
