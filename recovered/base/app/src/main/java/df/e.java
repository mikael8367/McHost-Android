package df;

import cf.jg;
import java.io.File;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class e implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19823a;

    public /* synthetic */ e(int i4) {
        this.f19823a = i4;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f19823a) {
            case 0:
                f fVar = v.f20223d;
                List list = v.f20224e;
                return jg.i(Integer.valueOf(list.indexOf(((g) obj).f19874b)), Integer.valueOf(list.indexOf(((g) obj2).f19874b)));
            default:
                return jg.i(((File) obj).getName(), ((File) obj2).getName());
        }
    }
}
