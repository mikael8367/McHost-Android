package cf;

import java.io.File;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class xk implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5311a;

    public /* synthetic */ xk(int i4) {
        this.f5311a = i4;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f5311a) {
            case 0:
                return jg.i(Boolean.valueOf(!kotlin.jvm.internal.m.a((String) obj, "world")), Boolean.valueOf(!kotlin.jvm.internal.m.a((String) obj2, "world")));
            default:
                return jg.i(((File) obj).getName(), ((File) obj2).getName());
        }
    }
}
