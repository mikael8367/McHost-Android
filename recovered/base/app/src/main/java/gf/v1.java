package gf;

import java.util.Set;
import kotlinx.coroutines.sync.Mutex;
import qf.w3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class v1 extends cg.c {
    public int C;
    public int D;
    public /* synthetic */ Object E;
    public final /* synthetic */ l2 F;
    public int G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f22812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f22813b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Mutex f22814c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f22815d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public w3 f22816e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f22817f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(l2 l2Var, ag.c cVar) {
        super(cVar);
        this.F = l2Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.E = obj;
        this.G |= Integer.MIN_VALUE;
        Set set = l2.Q1;
        return this.F.U(false, false, this);
    }
}
