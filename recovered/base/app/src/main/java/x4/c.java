package x4;

import af.w;
import android.adservices.measurement.MeasurementManager;
import android.net.Uri;
import android.view.InputEvent;
import cf.hj;
import kotlin.jvm.internal.m;
import ug.e0;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MeasurementManager f35332a;

    public c(MeasurementManager mMeasurementManager) {
        m.f(mMeasurementManager, "mMeasurementManager");
        this.f35332a = mMeasurementManager;
    }

    public static Object b(c cVar, a aVar, ag.c cVar2) {
        new ug.m(1, hj.l(cVar2)).s();
        MeasurementManager measurementManager = cVar.f35332a;
        throw null;
    }

    public static Object d(c cVar, ag.c cVar2) {
        ug.m mVar = new ug.m(1, hj.l(cVar2));
        mVar.s();
        cVar.f35332a.getMeasurementApiStatus(new i3.d(0), new a3.d(mVar));
        Object objR = mVar.r();
        bg.a aVar = bg.a.f2840a;
        return objR;
    }

    public static Object g(c cVar, Uri uri, InputEvent inputEvent, ag.c cVar2) {
        ug.m mVar = new ug.m(1, hj.l(cVar2));
        mVar.s();
        cVar.f35332a.registerSource(uri, inputEvent, new i3.d(0), new a3.d(mVar));
        Object objR = mVar.r();
        return objR == bg.a.f2840a ? objR : r.f34459a;
    }

    public static Object h(c cVar, d dVar, ag.c cVar2) {
        Object objM = e0.m(new w(cVar, null, 25), cVar2);
        return objM == bg.a.f2840a ? objM : r.f34459a;
    }

    public static Object j(c cVar, Uri uri, ag.c cVar2) {
        ug.m mVar = new ug.m(1, hj.l(cVar2));
        mVar.s();
        cVar.f35332a.registerTrigger(uri, new i3.d(0), new a3.d(mVar));
        Object objR = mVar.r();
        return objR == bg.a.f2840a ? objR : r.f34459a;
    }

    public static Object l(c cVar, e eVar, ag.c cVar2) {
        new ug.m(1, hj.l(cVar2)).s();
        MeasurementManager measurementManager = cVar.f35332a;
        throw null;
    }

    public static Object n(c cVar, f fVar, ag.c cVar2) {
        new ug.m(1, hj.l(cVar2)).s();
        MeasurementManager measurementManager = cVar.f35332a;
        throw null;
    }

    public Object a(a aVar, ag.c cVar) {
        return b(this, aVar, cVar);
    }

    public Object c(ag.c cVar) {
        return d(this, cVar);
    }

    public Object e(Uri uri, InputEvent inputEvent, ag.c cVar) {
        return g(this, uri, inputEvent, cVar);
    }

    public Object f(d dVar, ag.c cVar) {
        return h(this, dVar, cVar);
    }

    public Object i(Uri uri, ag.c cVar) {
        return j(this, uri, cVar);
    }

    public Object k(e eVar, ag.c cVar) {
        return l(this, eVar, cVar);
    }

    public Object m(f fVar, ag.c cVar) {
        return n(this, fVar, cVar);
    }
}
