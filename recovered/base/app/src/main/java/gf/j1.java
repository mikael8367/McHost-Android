package gf;

import java.util.Set;
import qf.w3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class j1 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public w3 f22507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f22508b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f22509c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f22510d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l2 f22511e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f22512f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(l2 l2Var, cg.c cVar) {
        super(cVar);
        this.f22511e = l2Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f22510d = obj;
        this.f22512f |= Integer.MIN_VALUE;
        Set set = l2.Q1;
        return this.f22511e.k(null, null, this);
    }
}
