package gf;

import java.util.Set;
import qf.k3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class x1 extends cg.c {
    public int C;
    public /* synthetic */ Object D;
    public final /* synthetic */ l2 E;
    public int F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f22835a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f22836b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f22837c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f22838d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public l2 f22839e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public k3 f22840f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(l2 l2Var, cg.c cVar) {
        super(cVar);
        this.E = l2Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.D = obj;
        this.F |= Integer.MIN_VALUE;
        Set set = l2.Q1;
        return this.E.a0(this, null, false, false, false);
    }
}
