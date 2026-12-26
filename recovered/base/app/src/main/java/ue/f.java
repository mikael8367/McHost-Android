package ue;

import cf.dj;
import cf.z6;
import dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder;
import dagger.hilt.android.internal.builders.ServiceComponentBuilder;
import dagger.hilt.android.internal.modules.ApplicationContextModule;
import java.util.Set;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ApplicationContextModule f33445a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f33446b = this;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final sf.c f33447c = s.f0.u(this, 1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final sf.c f33448d = s.f0.u(this, 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final sf.c f33449e = s.f0.u(this, 2);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final sf.c f33450f = s.f0.u(this, 4);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final sf.c f33451g = s.f0.u(this, 5);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final sf.c f33452h = s.f0.u(this, 3);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final sf.c f33453i = s.f0.u(this, 6);
    public final sf.c j = s.f0.u(this, 8);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final sf.c f33454k = s.f0.u(this, 9);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final sf.c f33455l = s.f0.u(this, 10);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final sf.c f33456m = s.f0.u(this, 7);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final sf.c f33457n = s.f0.u(this, 12);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final sf.c f33458o = s.f0.u(this, 13);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final sf.c f33459p = s.f0.u(this, 15);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final sf.c f33460q = s.f0.u(this, 16);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final sf.c f33461r = s.f0.u(this, 17);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final sf.c f33462s = s.f0.u(this, 14);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final sf.c f33463t = s.f0.u(this, 11);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final sf.c f33464u = s.f0.u(this, 18);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final sf.c f33465v = s.f0.u(this, 20);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final sf.c f33466w = s.f0.u(this, 21);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final sf.c f33467x = s.f0.u(this, 19);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final sf.c f33468y = s.f0.u(this, 22);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final sf.c f33469z = s.f0.u(this, 23);
    public final sf.c A = s.f0.u(this, 24);
    public final sf.c B = s.f0.u(this, 26);
    public final sf.c C = s.f0.u(this, 25);
    public final sf.c D = s.f0.u(this, 27);
    public final sf.c E = s.f0.u(this, 28);
    public final sf.c F = s.f0.u(this, 29);
    public final sf.c G = s.f0.u(this, 30);
    public final sf.c H = s.f0.u(this, 31);

    public f(ApplicationContextModule applicationContextModule) {
        this.f33445a = applicationContextModule;
    }

    public final z6 a() {
        return new z6((OkHttpClient) this.f33449e.get(), b());
    }

    public final dj b() {
        return new dj((OkHttpClient) this.f33449e.get());
    }

    @Override // dagger.hilt.android.flags.FragmentGetContextFix.FragmentGetContextFixEntryPoint
    public final Set getDisableFragmentGetContextFix() {
        int i4 = la.i.f26569c;
        return la.y.F;
    }

    @Override // dagger.hilt.android.internal.managers.ActivityRetainedComponentManager.ActivityRetainedComponentBuilderEntryPoint
    public final ActivityRetainedComponentBuilder retainedComponentBuilder() {
        return new s1.v(this.f33446b);
    }

    @Override // dagger.hilt.android.internal.managers.ServiceComponentManager.ServiceComponentBuilderEntryPoint
    public final ServiceComponentBuilder serviceComponentBuilder() {
        return new u0.m(this.f33446b);
    }
}
