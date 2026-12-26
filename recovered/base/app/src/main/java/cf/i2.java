package cf;

import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class i2 extends cg.i implements kg.e {
    public final /* synthetic */ h0 C;
    public final /* synthetic */ Set D;
    public final /* synthetic */ File E;
    public final /* synthetic */ v2 F;
    public final /* synthetic */ Mutex G;
    public final /* synthetic */ kotlin.jvm.internal.b0 H;
    public final /* synthetic */ kotlin.jvm.internal.a0 I;
    public final /* synthetic */ kg.h J;
    public final /* synthetic */ long K;
    public final /* synthetic */ List L;
    public final /* synthetic */ Map M;
    public final /* synthetic */ File N;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public File f3956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public w2 f3957b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public File f3958c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3959d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ dh.d f3960e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Map f3961f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i2(dh.d dVar, Map map, h0 h0Var, Set set, File file, v2 v2Var, Mutex mutex, kotlin.jvm.internal.b0 b0Var, kotlin.jvm.internal.a0 a0Var, kg.h hVar, long j, List list, Map map2, File file2, ag.c cVar) {
        super(2, cVar);
        this.f3960e = dVar;
        this.f3961f = map;
        this.C = h0Var;
        this.D = set;
        this.E = file;
        this.F = v2Var;
        this.G = mutex;
        this.H = b0Var;
        this.I = a0Var;
        this.J = hVar;
        this.K = j;
        this.L = list;
        this.M = map2;
        this.N = file2;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        return new i2(this.f3960e, this.f3961f, this.C, this.D, this.E, this.F, this.G, this.H, this.I, this.J, this.K, this.L, this.M, this.N, cVar);
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((i2) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 6101. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    @Override // cg.a
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instruction units count: 610
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.i2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
