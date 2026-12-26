package r5;

import java.util.Set;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final UUID f31463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a6.r f31464b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set f31465c;

    public i0(UUID id2, a6.r workSpec, Set tags) {
        kotlin.jvm.internal.m.f(id2, "id");
        kotlin.jvm.internal.m.f(workSpec, "workSpec");
        kotlin.jvm.internal.m.f(tags, "tags");
        this.f31463a = id2;
        this.f31464b = workSpec;
        this.f31465c = tags;
    }
}
