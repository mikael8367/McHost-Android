package y;

import cf.jg;
import com.google.android.gms.common.api.internal.j0;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36285a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j0 f36286b;

    public /* synthetic */ i(j0 j0Var, int i4) {
        this.f36285a = i4;
        this.f36286b = j0Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f36285a) {
            case 0:
                Object obj3 = ((r) obj).j;
                j0 j0Var = this.f36286b;
                return jg.i(Integer.valueOf(j0Var.a(obj3)), Integer.valueOf(j0Var.a(((r) obj2).j)));
            default:
                Object obj4 = ((r) obj2).j;
                j0 j0Var2 = this.f36286b;
                return jg.i(Integer.valueOf(j0Var2.a(obj4)), Integer.valueOf(j0Var2.a(((r) obj).j)));
        }
    }
}
