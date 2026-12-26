package gf;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class d0 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public File f22370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f22371b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e0 f22372c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f22373d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(e0 e0Var, ag.c cVar) {
        super(cVar);
        this.f22372c = e0Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f22371b = obj;
        this.f22373d |= Integer.MIN_VALUE;
        return this.f22372c.s(null, null, this);
    }
}
