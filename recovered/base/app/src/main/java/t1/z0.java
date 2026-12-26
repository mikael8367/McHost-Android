package t1;

import android.graphics.Matrix;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z0 extends kotlin.jvm.internal.n implements kg.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final z0 f32754b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final z0 f32755c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final z0 f32756d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32757a;

    static {
        int i4 = 2;
        f32754b = new z0(i4, 0);
        f32755c = new z0(i4, 1);
        f32756d = new z0(i4, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z0(int i4, int i10) {
        super(i4);
        this.f32757a = i10;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f32757a) {
            case 0:
                l0.o oVar = (l0.o) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && oVar.E()) {
                    oVar.Q();
                }
                break;
            case 1:
                ((e1) obj).I((Matrix) obj2);
                break;
            default:
                ((Matrix) obj2).set(((View) obj).getMatrix());
                break;
        }
        return vf.r.f34459a;
    }
}
