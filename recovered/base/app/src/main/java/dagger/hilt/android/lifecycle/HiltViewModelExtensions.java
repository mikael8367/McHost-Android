package dagger.hilt.android.lifecycle;

import dagger.hilt.android.internal.lifecycle.HiltViewModelFactory;
import kotlin.jvm.internal.m;
import l4.b;
import l4.c;
import l4.d;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class HiltViewModelExtensions {
    public static final <VMF> c addCreationCallback(d dVar, kg.c callback) {
        m.f(dVar, "<this>");
        m.f(callback, "callback");
        b CREATION_CALLBACK_KEY = HiltViewModelFactory.CREATION_CALLBACK_KEY;
        m.e(CREATION_CALLBACK_KEY, "CREATION_CALLBACK_KEY");
        dVar.f26538a.put(CREATION_CALLBACK_KEY, new HiltViewModelExtensions$addCreationCallback$1$1(callback));
        return dVar;
    }

    public static final <VMF> c withCreationCallback(c cVar, kg.c callback) {
        m.f(cVar, "<this>");
        m.f(callback, "callback");
        return addCreationCallback(new d(cVar), callback);
    }
}
