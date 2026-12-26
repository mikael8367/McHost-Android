package d7;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q implements a7.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f19470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f19471b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r f19472c;

    public q(Set set, i iVar, r rVar) {
        this.f19470a = set;
        this.f19471b = iVar;
        this.f19472c = rVar;
    }

    public final we.d a(String str, a7.c cVar, a7.e eVar) {
        Set set = this.f19470a;
        if (!set.contains(cVar)) {
            throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", cVar, set));
        }
        return new we.d(this.f19471b, str, cVar, eVar, this.f19472c, 9);
    }
}
