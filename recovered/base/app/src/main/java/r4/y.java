package r4;

import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j0 f31397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f31398b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f31399c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f31400d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashMap f31401e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k0 f31402f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f31403g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f31404h;

    public y(k0 provider, String startDestination) {
        kotlin.jvm.internal.m.f(provider, "provider");
        kotlin.jvm.internal.m.f(startDestination, "startDestination");
        this.f31397a = provider.b(g.e(z.class));
        this.f31398b = -1;
        this.f31399c = new LinkedHashMap();
        this.f31400d = new ArrayList();
        this.f31401e = new LinkedHashMap();
        this.f31404h = new ArrayList();
        this.f31402f = provider;
        this.f31403g = startDestination;
    }
}
