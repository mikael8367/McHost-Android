package qf;

import android.app.Activity;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class b2 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Activity f30534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f30535b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f30536c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f30537d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p2 f30538e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f30539f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(p2 p2Var, cg.c cVar) {
        super(cVar);
        this.f30538e = p2Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f30537d = obj;
        this.f30539f |= Integer.MIN_VALUE;
        return this.f30538e.i(null, null, null, this);
    }
}
