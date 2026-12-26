package p6;

import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import androidx.lifecycle.v;
import androidx.room.g0;
import cf.pc;
import java.util.LinkedHashMap;
import java.util.List;
import okhttp3.Headers;
import ug.y;
import wf.t;
import wf.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f29661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f29662b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f29663c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public r6.a f29664d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public q6.d f29665e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f29666f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public s6.e f29667g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Headers.Builder f29668h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final LinkedHashMap f29669i;
    public final boolean j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f29670k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final g0 f29671l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public q6.h f29672m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public q6.f f29673n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public androidx.lifecycle.p f29674o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public q6.h f29675p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public q6.f f29676q;

    public h(Context context) {
        this.f29661a = context;
        this.f29662b = t6.d.f32837a;
        this.f29663c = null;
        this.f29664d = null;
        this.f29665e = null;
        this.f29666f = t.f35060a;
        this.f29667g = null;
        this.f29668h = null;
        this.f29669i = null;
        this.j = true;
        this.f29670k = true;
        this.f29671l = null;
        this.f29672m = null;
        this.f29673n = null;
        this.f29674o = null;
        this.f29675p = null;
        this.f29676q = null;
    }

    public final i a() {
        q6.h hVar;
        Object obj = this.f29663c;
        if (obj == null) {
            obj = k.f29702a;
        }
        Object obj2 = obj;
        r6.a aVar = this.f29664d;
        c cVar = this.f29662b;
        Bitmap.Config config = cVar.f29648g;
        q6.d dVar = this.f29665e;
        if (dVar == null) {
            dVar = cVar.f29647f;
        }
        q6.d dVar2 = dVar;
        s6.e eVar = this.f29667g;
        if (eVar == null) {
            eVar = cVar.f29646e;
        }
        s6.e eVar2 = eVar;
        Headers.Builder builder = this.f29668h;
        Headers headersD = builder != null ? builder.d() : null;
        if (headersD == null) {
            headersD = t6.e.f32840c;
        } else {
            Bitmap.Config[] configArr = t6.e.f32838a;
        }
        Headers headers = headersD;
        LinkedHashMap linkedHashMap = this.f29669i;
        p pVar = linkedHashMap != null ? new p(pc.v(linkedHashMap)) : null;
        if (pVar == null) {
            pVar = p.f29726b;
        }
        p pVar2 = pVar;
        c cVar2 = this.f29662b;
        boolean z2 = cVar2.f29649h;
        cVar2.getClass();
        c cVar3 = this.f29662b;
        b bVar = cVar3.f29650i;
        b bVar2 = cVar3.j;
        b bVar3 = cVar3.f29651k;
        y yVar = cVar3.f29642a;
        y yVar2 = cVar3.f29643b;
        y yVar3 = cVar3.f29644c;
        y yVar4 = cVar3.f29645d;
        androidx.lifecycle.p lifecycle = this.f29674o;
        Context context = this.f29661a;
        if (lifecycle == null) {
            Object baseContext = context;
            while (true) {
                if (baseContext instanceof v) {
                    lifecycle = ((v) baseContext).getLifecycle();
                    break;
                }
                if (!(baseContext instanceof ContextWrapper)) {
                    lifecycle = null;
                    break;
                }
                baseContext = ((ContextWrapper) baseContext).getBaseContext();
            }
            if (lifecycle == null) {
                lifecycle = g.f29659b;
            }
        }
        androidx.lifecycle.p pVar3 = lifecycle;
        q6.h hVar2 = this.f29672m;
        if (hVar2 == null) {
            q6.h cVar4 = this.f29675p;
            if (cVar4 == null) {
                cVar4 = new q6.c(context);
            }
            hVar = cVar4;
        } else {
            hVar = hVar2;
        }
        q6.f fVar = this.f29673n;
        if (fVar == null && (fVar = this.f29676q) == null) {
            if ((hVar2 instanceof q6.i ? (q6.i) hVar2 : null) != null) {
                throw null;
            }
            fVar = q6.f.f30360b;
        }
        q6.f fVar2 = fVar;
        g0 g0Var = this.f29671l;
        n nVar = g0Var != null ? new n(pc.v(g0Var.f1618a)) : null;
        if (nVar == null) {
            nVar = n.f29717b;
        }
        return new i(context, obj2, aVar, config, dVar2, this.f29666f, eVar2, headers, pVar2, this.j, z2, false, this.f29670k, bVar, bVar2, bVar3, yVar, yVar2, yVar3, yVar4, pVar3, hVar, fVar2, nVar, new d(this.f29672m, this.f29673n, this.f29667g, this.f29665e), this.f29662b);
    }

    public h(i iVar, Context context) {
        this.f29661a = context;
        this.f29662b = iVar.f29701z;
        this.f29663c = iVar.f29678b;
        this.f29664d = iVar.f29679c;
        d dVar = iVar.f29700y;
        this.f29665e = dVar.f29655d;
        this.f29666f = iVar.f29682f;
        this.f29667g = dVar.f29654c;
        this.f29668h = iVar.f29684h.e();
        this.f29669i = z.z0(iVar.f29685i.f29727a);
        this.j = iVar.j;
        this.f29670k = iVar.f29688m;
        n nVar = iVar.f29699x;
        g0 g0Var = new g0();
        g0Var.f1618a = z.z0(nVar.f29718a);
        this.f29671l = g0Var;
        this.f29672m = dVar.f29652a;
        this.f29673n = dVar.f29653b;
        if (iVar.f29677a == context) {
            this.f29674o = iVar.f29696u;
            this.f29675p = iVar.f29697v;
            this.f29676q = iVar.f29698w;
        } else {
            this.f29674o = null;
            this.f29675p = null;
            this.f29676q = null;
        }
    }
}
