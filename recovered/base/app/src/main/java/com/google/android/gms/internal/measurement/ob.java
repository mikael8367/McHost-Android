package com.google.android.gms.internal.measurement;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class ob {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q.e f17518a = new q.e(0);

    public static synchronized void a() {
        q.e eVar = f17518a;
        Iterator it = ((q.d) eVar.values()).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            throw null;
        }
        eVar.clear();
    }
}
