package w5;

import a6.r;
import kotlin.jvm.internal.m;
import r5.v;
import ug.b2;
import ug.e0;
import ug.y;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f34732a;

    static {
        String strG = v.g("WorkConstraintsTracker");
        m.e(strG, "tagWithPrefix(\"WorkConstraintsTracker\")");
        f34732a = strG;
    }

    public static final b2 a(h1.g gVar, r rVar, y dispatcher, f listener) {
        m.f(gVar, "<this>");
        m.f(dispatcher, "dispatcher");
        m.f(listener, "listener");
        return e0.D(e0.b(dispatcher), null, null, new v.c(gVar, rVar, listener, null, 12), 3);
    }
}
