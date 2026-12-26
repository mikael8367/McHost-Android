package ue;

import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.t0;
import com.fatfrog.mchost.R;
import com.google.android.gms.internal.ads.ng0;
import com.mcdroid.MainActivity;
import ug.b2;
import xg.h1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f33428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f33429b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p7.h f33430c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f33431d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final qf.q f33432e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h1 f33433f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final h1 f33434g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final f5.c f33435h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b2 f33436i;
    public final /* synthetic */ MainActivity j;

    public c0(MainActivity mainActivity, p7.g gVar) {
        this.j = mainActivity;
        this.f33428a = gVar.f29742a;
        this.f33429b = gVar.f29743b;
        p7.h hVar = new p7.h(mainActivity);
        hVar.setAdSize(gVar);
        hVar.setAdUnitId(mainActivity.getString(R.string.admob_banner_ad_unit_id));
        this.f33430c = hVar;
        this.f33432e = new qf.q();
        this.f33433f = xg.k.c(0);
        this.f33434g = xg.k.c(Boolean.FALSE);
        f5.c cVar = new f5.c(this, 2);
        this.f33435h = cVar;
        hVar.setAdListener(new ng0(this));
        hVar.setOnPaidEventListener(new lb.a(16));
        this.f33436i = ug.e0.D(t0.h(mainActivity), null, null, new z(mainActivity, this, null, 1), 3);
        mainActivity.getLifecycle().a(cVar);
    }

    public final void a() {
        this.f33431d = true;
        this.f33436i.cancel(null);
        this.j.getLifecycle().c(this.f33435h);
        b0 b0Var = new b0();
        p7.h hVar = this.f33430c;
        hVar.setAdListener(b0Var);
        ViewParent parent = hVar.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(hVar);
        }
        hVar.a();
    }
}
