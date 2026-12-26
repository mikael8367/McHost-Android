package d6;

import androidx.work.impl.workers.ConstraintTrackingWorker;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f19405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ConstraintTrackingWorker f19406b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f19407c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(ConstraintTrackingWorker constraintTrackingWorker, cg.c cVar) {
        super(cVar);
        this.f19406b = constraintTrackingWorker;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f19405a = obj;
        this.f19407c |= Integer.MIN_VALUE;
        return ConstraintTrackingWorker.a(this.f19406b, null, null, null, this);
    }
}
