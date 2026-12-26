package gf;

import cf.je;
import cf.ke;
import cf.xd;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class r extends cg.c {
    public int C;
    public boolean D;
    public /* synthetic */ Object E;
    public final /* synthetic */ u F;
    public int G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f22725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f22726b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ke f22727c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public xd f22728d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public cf.i1 f22729e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public je f22730f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(u uVar, cg.c cVar) {
        super(cVar);
        this.F = uVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.E = obj;
        this.G |= Integer.MIN_VALUE;
        return u.a(this.F, null, null, 0, this);
    }
}
