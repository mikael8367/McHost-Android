package yg;

import androidx.room.f1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class i extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f1 f36631a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f36632b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f36633c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f1 f36634d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f36635e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(f1 f1Var, ag.c cVar) {
        super(cVar);
        this.f36634d = f1Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f36633c = obj;
        this.f36635e |= Integer.MIN_VALUE;
        return this.f36634d.emit(null, this);
    }
}
