package qf;

import android.app.Activity;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class a2 extends cg.c {
    public /* synthetic */ Object C;
    public final /* synthetic */ p2 D;
    public int E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Activity f30499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f30500b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f30501c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public kg.c f30502d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p2 f30503e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f30504f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(p2 p2Var, cg.c cVar) {
        super(cVar);
        this.D = p2Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.C = obj;
        this.E |= Integer.MIN_VALUE;
        return this.D.h(null, null, null, null, this);
    }
}
