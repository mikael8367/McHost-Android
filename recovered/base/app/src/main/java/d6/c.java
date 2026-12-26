package d6;

import androidx.work.impl.workers.ConstraintTrackingWorker;
import r5.u;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ConstraintTrackingWorker f19408a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public u f19409b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f19410c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ConstraintTrackingWorker f19411d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f19412e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(ConstraintTrackingWorker constraintTrackingWorker, cg.c cVar) {
        super(cVar);
        this.f19411d = constraintTrackingWorker;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f19410c = obj;
        this.f19412e |= Integer.MIN_VALUE;
        return ConstraintTrackingWorker.b(this.f19411d, this);
    }
}
