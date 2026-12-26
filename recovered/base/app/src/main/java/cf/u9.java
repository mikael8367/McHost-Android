package cf;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class u9 extends cg.c {
    public File C;
    public /* synthetic */ Object D;
    public final /* synthetic */ wa E;
    public int F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public xe.g f4995a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ag.h f4996b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public File f4997c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d f4998d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public xe.g f4999e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public File f5000f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u9(wa waVar, cg.c cVar) {
        super(cVar);
        this.E = waVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.D = obj;
        this.F |= Integer.MIN_VALUE;
        return wa.a(this.E, null, this);
    }
}
