package q2;

import bf.a3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f30253b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(s sVar, int i4) {
        super(1);
        this.f30252a = i4;
        this.f30253b = sVar;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        switch (this.f30252a) {
            case 0:
                s sVar = this.f30253b;
                sVar.show();
                return new a3(sVar, 7);
            default:
                s sVar2 = this.f30253b;
                if (sVar2.f30300e.f30293a) {
                    sVar2.f30299d.invoke();
                }
                return vf.r.f34459a;
        }
    }
}
