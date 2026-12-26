package d0;

import android.content.res.Configuration;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19139a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f19140b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n(l0.t0 t0Var, int i4) {
        super(1);
        this.f19139a = i4;
        this.f19140b = t0Var;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        switch (this.f19139a) {
            case 0:
                this.f19140b.setValue((List) obj);
                return vf.r.f34459a;
            case 1:
                this.f19140b.setValue((a2.y) obj);
                return vf.r.f34459a;
            case 2:
                ((kg.c) this.f19140b.getValue()).invoke(new c1.c(((c1.c) obj).f2940a));
                return vf.r.f34459a;
            case 3:
                this.f19140b.setValue((f0.s) obj);
                return vf.r.f34459a;
            case 4:
                this.f19140b.setValue(new Configuration((Configuration) obj));
                return vf.r.f34459a;
            default:
                return (Float) ((kg.c) this.f19140b.getValue()).invoke(Float.valueOf(((Number) obj).floatValue()));
        }
    }
}
