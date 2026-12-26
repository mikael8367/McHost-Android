package mi;

import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class q implements y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y f28227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a f28228b;

    public q(y yVar, a aVar) {
        this.f28227a = yVar;
        this.f28228b = aVar;
    }

    @Override // mi.y
    public final Set c() {
        return this.f28227a.c();
    }

    @Override // mi.y
    public final Object d(List list) {
        return this.f28227a.d(list);
    }

    public final boolean h() {
        return !this.f28228b.f28185a.isEmpty();
    }

    @Override // mi.y
    public final Set keySet() {
        return this.f28227a.keySet();
    }
}
