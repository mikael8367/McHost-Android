package p0;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b extends n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Collection f29547b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(int i4, Collection collection) {
        super(1);
        this.f29546a = i4;
        this.f29547b = collection;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        switch (this.f29546a) {
            case 0:
                return Boolean.valueOf(this.f29547b.contains(obj));
            case 1:
                return Boolean.valueOf(this.f29547b.contains(obj));
            default:
                return Boolean.valueOf(((List) obj).retainAll(this.f29547b));
        }
    }
}
