package xi;

import hj.i;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import q5.j;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final j f36261d = new j(d.class.getPackage().getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f36262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Class f36263b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f36264c;

    public d(Class cls, i iVar, Class cls2) {
        Map map = Collections.EMPTY_MAP;
        Set set = Collections.EMPTY_SET;
        this.f36262a = cls;
        this.f36264c = iVar;
        this.f36263b = cls2;
    }

    public final String toString() {
        return "TypeDescription for " + this.f36262a + " (tag='" + this.f36264c + "')";
    }
}
