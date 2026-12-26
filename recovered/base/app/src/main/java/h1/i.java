package h1;

import android.graphics.Path;
import cf.j5;
import com.unity3d.services.UnityAdsConstants;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i extends d0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d1.q f22990b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f22991c = 1.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List f22992d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f22993e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f22994f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public d1.q f22995g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f22996h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f22997i;
    public float j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f22998k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f22999l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f23000m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f23001n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f23002o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f23003p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public f1.h f23004q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final d1.i f23005r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public d1.i f23006s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Object f23007t;

    public i() {
        int i4 = i0.f23008a;
        this.f22992d = wf.t.f35060a;
        this.f22993e = 1.0f;
        this.f22996h = 0;
        this.f22997i = 0;
        this.j = 4.0f;
        this.f22999l = 1.0f;
        this.f23001n = true;
        this.f23002o = true;
        d1.i iVarH = d1.h0.h();
        this.f23005r = iVarH;
        this.f23006s = iVarH;
        this.f23007t = j5.y(vf.e.f34443b, h.f22981b);
    }

    @Override // h1.d0
    public final void a(f1.d dVar) {
        f1.h hVar;
        if (this.f23001n) {
            b.c(this.f22992d, this.f23005r);
            e();
        } else if (this.f23003p) {
            e();
        }
        this.f23001n = false;
        this.f23003p = false;
        d1.q qVar = this.f22990b;
        if (qVar != null) {
            f1.d.m0(dVar, this.f23006s, qVar, this.f22991c, null, 56);
        }
        d1.q qVar2 = this.f22995g;
        if (qVar2 != null) {
            f1.h hVar2 = this.f23004q;
            if (this.f23002o || hVar2 == null) {
                f1.h hVar3 = new f1.h(this.f22994f, this.j, this.f22996h, this.f22997i, null, 16);
                this.f23004q = hVar3;
                this.f23002o = false;
                hVar = hVar3;
            } else {
                hVar = hVar2;
            }
            f1.d.m0(dVar, this.f23006s, qVar2, this.f22993e, hVar, 48);
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [java.lang.Object, vf.d] */
    public final void e() {
        float f10 = this.f22998k;
        d1.i iVar = this.f23005r;
        if (f10 == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && this.f22999l == 1.0f) {
            this.f23006s = iVar;
            return;
        }
        if (kotlin.jvm.internal.m.a(this.f23006s, iVar)) {
            this.f23006s = d1.h0.h();
        } else {
            int i4 = this.f23006s.f19316a.getFillType() == Path.FillType.EVEN_ODD ? 1 : 0;
            this.f23006s.f19316a.rewind();
            this.f23006s.f(i4);
        }
        ?? r7 = this.f23007t;
        ((d1.k) r7.getValue()).f19326a.setPath(iVar != null ? iVar.f19316a : null, false);
        float length = ((d1.k) r7.getValue()).f19326a.getLength();
        float f11 = this.f22998k;
        float f12 = this.f23000m;
        float f13 = ((f11 + f12) % 1.0f) * length;
        float f14 = ((this.f22999l + f12) % 1.0f) * length;
        if (f13 <= f14) {
            ((d1.k) r7.getValue()).a(f13, f14, this.f23006s);
        } else {
            ((d1.k) r7.getValue()).a(f13, length, this.f23006s);
            ((d1.k) r7.getValue()).a(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f14, this.f23006s);
        }
    }

    public final String toString() {
        return this.f23005r.toString();
    }
}
