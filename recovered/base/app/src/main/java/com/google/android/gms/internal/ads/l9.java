package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l3 f10067a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f10068b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f10069c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f10070d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10071e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10072f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f10073g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f10074h;

    public l9(l3 l3Var) {
        this.f10067a = l3Var;
    }

    public final void a(byte[] bArr, int i4, int i10) {
        if (this.f10069c) {
            int i11 = this.f10072f;
            int i12 = (i4 + 1) - i11;
            if (i12 >= i10) {
                this.f10072f = (i10 - i4) + i11;
            } else {
                this.f10070d = ((bArr[i12] & 192) >> 6) == 0;
                this.f10069c = false;
            }
        }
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
    public final void b(int i4, long j, boolean z2) {
        iz.N(this.f10074h != -9223372036854775807L);
        if (this.f10071e == 182 && z2 && this.f10068b) {
            long j10 = j - this.f10073g;
            this.f10067a.e(this.f10074h, this.f10070d ? 1 : 0, (int) j10, i4, null);
        }
        if (this.f10071e != 179) {
            this.f10073g = j;
        }
    }
}
