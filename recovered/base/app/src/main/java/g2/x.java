package g2;

import android.graphics.Rect;
import android.view.Choreographer;
import android.view.View;
import androidx.lifecycle.h0;
import cf.j5;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f21882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k9.e f21883b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y f21884c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f21885d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public kotlin.jvm.internal.n f21886e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public kotlin.jvm.internal.n f21887f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public u f21888g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public m f21889h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f21890i;
    public final Object j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Rect f21891k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final f f21892l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final n0.f f21893m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public h0 f21894n;

    public x(View view, t1.s sVar) {
        k9.e eVar = new k9.e(view);
        y yVar = new y(Choreographer.getInstance());
        this.f21882a = view;
        this.f21883b = eVar;
        this.f21884c = yVar;
        this.f21886e = e.f21829d;
        this.f21887f = e.f21830e;
        this.f21888g = new u("", a2.a0.f50b, 4);
        this.f21889h = m.f21855c;
        this.f21890i = new ArrayList();
        this.j = j5.y(vf.e.f34443b, new a2.a(this, 13));
        this.f21892l = new f(sVar, eVar);
        this.f21893m = new n0.f(new w[16]);
    }

    public final void a(w wVar) {
        this.f21893m.b(wVar);
        if (this.f21894n == null) {
            h0 h0Var = new h0(this, 7);
            this.f21884c.execute(h0Var);
            this.f21894n = h0Var;
        }
    }
}
