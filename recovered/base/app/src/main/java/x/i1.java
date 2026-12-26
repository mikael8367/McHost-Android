package x;

import android.os.Build;
import android.view.View;
import com.fatfrog.mchost.R;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i1 {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final WeakHashMap f35183v = new WeakHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f35184a = b.b(4, "captionBar");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f35185b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f35186c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f35187d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f35188e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f35189f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f35190g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f35191h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a f35192i;
    public final g1 j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final d1 f35193k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final g1 f35194l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final g1 f35195m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final g1 f35196n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final g1 f35197o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final g1 f35198p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final g1 f35199q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final g1 f35200r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f35201s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f35202t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final h0 f35203u;

    public i1(View view) {
        a aVarB = b.b(128, "displayCutout");
        this.f35185b = aVarB;
        a aVarB2 = b.b(8, "ime");
        this.f35186c = aVarB2;
        a aVarB3 = b.b(32, "mandatorySystemGestures");
        this.f35187d = aVarB3;
        this.f35188e = b.b(2, "navigationBars");
        this.f35189f = b.b(1, "statusBars");
        a aVarB4 = b.b(7, "systemBars");
        this.f35190g = aVarB4;
        a aVarB5 = b.b(16, "systemGestures");
        this.f35191h = aVarB5;
        a aVarB6 = b.b(64, "tappableElement");
        this.f35192i = aVarB6;
        g1 g1Var = new g1(new k0(0, 0, 0, 0), "waterfall");
        this.j = g1Var;
        this.f35193k = new d1(new d1(aVarB4, aVarB2), aVarB);
        new d1(new d1(new d1(aVarB6, aVarB3), aVarB5), g1Var);
        this.f35194l = b.d(4, "captionBarIgnoringVisibility");
        this.f35195m = b.d(2, "navigationBarsIgnoringVisibility");
        this.f35196n = b.d(1, "statusBarsIgnoringVisibility");
        this.f35197o = b.d(7, "systemBarsIgnoringVisibility");
        this.f35198p = b.d(64, "tappableElementIgnoringVisibility");
        this.f35199q = b.d(8, "imeAnimationTarget");
        this.f35200r = b.d(8, "imeAnimationSource");
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        Object tag = view2 != null ? view2.getTag(R.id.consume_window_insets_tag) : null;
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        this.f35201s = bool != null ? bool.booleanValue() : true;
        this.f35203u = new h0(this);
    }

    public static void a(i1 i1Var, e3.z0 z0Var) {
        boolean z2 = false;
        i1Var.f35184a.f(z0Var, 0);
        i1Var.f35186c.f(z0Var, 0);
        i1Var.f35185b.f(z0Var, 0);
        i1Var.f35188e.f(z0Var, 0);
        i1Var.f35189f.f(z0Var, 0);
        i1Var.f35190g.f(z0Var, 0);
        i1Var.f35191h.f(z0Var, 0);
        i1Var.f35192i.f(z0Var, 0);
        i1Var.f35187d.f(z0Var, 0);
        i1Var.f35194l.f(v6.a.t(z0Var.f20619a.g(4)));
        i1Var.f35195m.f(v6.a.t(z0Var.f20619a.g(2)));
        i1Var.f35196n.f(v6.a.t(z0Var.f20619a.g(1)));
        i1Var.f35197o.f(v6.a.t(z0Var.f20619a.g(7)));
        i1Var.f35198p.f(v6.a.t(z0Var.f20619a.g(64)));
        e3.d dVarE = z0Var.f20619a.e();
        if (dVarE != null) {
            i1Var.j.f(v6.a.t(Build.VERSION.SDK_INT >= 30 ? x2.c.c(a3.a.d(dVarE.f20539a)) : x2.c.f35313e));
        }
        synchronized (v0.m.f33947b) {
            n0.b bVar = ((v0.b) v0.m.f33954i.get()).f33904h;
            if (bVar != null && bVar.e()) {
                z2 = true;
            }
        }
        if (z2) {
            v0.m.a();
        }
    }
}
