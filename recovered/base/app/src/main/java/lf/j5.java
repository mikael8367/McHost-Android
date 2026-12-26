package lf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class j5 implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27083a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f27084b;

    public /* synthetic */ j5() {
        this.f27083a = 1;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        switch (this.f27083a) {
            case 0:
                String text = (String) obj;
                kotlin.jvm.internal.m.f(text, "text");
                ((t1.h) ((t1.y0) this.f27084b)).a(new a2.g(6, text, null));
                return vf.r.f34459a;
            case 1:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                n1.u uVar = (n1.u) this.f27084b;
                if (uVar != null) {
                    uVar.f28346c = zBooleanValue;
                }
                return vf.r.f34459a;
            default:
                ug.m mVar = (ug.m) this.f27084b;
                vf.r rVar = vf.r.f34459a;
                mVar.resumeWith(rVar);
                return rVar;
        }
    }

    public /* synthetic */ j5(Object obj, int i4) {
        this.f27083a = i4;
        this.f27084b = obj;
    }
}
