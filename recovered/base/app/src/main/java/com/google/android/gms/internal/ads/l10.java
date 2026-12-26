package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l10 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m10 f10008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f10009b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f10010c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f10011d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f10012e;

    public /* synthetic */ l10(m10 m10Var, int i4, int i10, boolean z2, boolean z8) {
        this.f10008a = m10Var;
        this.f10009b = i4;
        this.f10010c = i10;
        this.f10011d = z2;
        this.f10012e = z8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v8 */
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
    @Override // java.lang.Runnable
    public final void run() {
        int i4;
        ?? r10;
        ?? r7;
        v7.b2 b2Var;
        v7.b2 b2Var2;
        v7.b2 b2Var3;
        m10 m10Var = this.f10008a;
        int i10 = this.f10009b;
        int i11 = this.f10010c;
        boolean z2 = this.f10011d;
        boolean z8 = this.f10012e;
        synchronized (m10Var.f10430b) {
            try {
                boolean z10 = m10Var.C;
                if (z10 || i11 != 1) {
                    i4 = i11;
                    r10 = false;
                } else {
                    i11 = 1;
                    i4 = 1;
                    r10 = true;
                }
                ?? r11 = i10 != i11;
                if (r11 == true && i4 == 1) {
                    r7 = true;
                    i4 = 1;
                } else {
                    r7 = false;
                }
                ?? r12 = r11 == true && i4 == 2;
                ?? r13 = r11 == true && i4 == 3;
                m10Var.C = z10 || r10 == true;
                if (r10 != false) {
                    try {
                        v7.b2 b2Var4 = m10Var.f10434f;
                        if (b2Var4 != null) {
                            b2Var4.zze();
                        }
                    } catch (RemoteException e10) {
                        a8.m.i("#007 Could not call remote method.", e10);
                    }
                }
                if (r7 != false && (b2Var3 = m10Var.f10434f) != null) {
                    b2Var3.G1(b2Var3.g1(), 2);
                }
                if (r12 != false && (b2Var2 = m10Var.f10434f) != null) {
                    b2Var2.zzg();
                }
                if (r13 != false) {
                    v7.b2 b2Var5 = m10Var.f10434f;
                    if (b2Var5 != null) {
                        b2Var5.zzh();
                    }
                    m10Var.f10429a.d();
                }
                if (z2 != z8 && (b2Var = m10Var.f10434f) != null) {
                    Parcel parcelG1 = b2Var.g1();
                    ClassLoader classLoader = vh.f13893a;
                    parcelG1.writeInt(z8 ? 1 : 0);
                    b2Var.G1(parcelG1, 5);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
