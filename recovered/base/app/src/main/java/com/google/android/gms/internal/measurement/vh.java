package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class vh {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final th f17734e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final uh f17735f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f17736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f17737b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final th f17738c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public uh f17739d;

    static {
        int i4 = 0;
        f17734e = new th(i4);
        f17735f = new uh(i4);
    }

    public vh(vh vhVar) {
        HashMap map = new HashMap();
        this.f17736a = map;
        HashMap map2 = new HashMap();
        this.f17737b = map2;
        map.putAll(vhVar.f17736a);
        map2.putAll(vhVar.f17737b);
        this.f17738c = vhVar.f17738c;
        this.f17739d = vhVar.f17739d;
    }

    public void a(eh ehVar, Object obj, qh qhVar) {
        th thVar = (th) this.f17736a.get(ehVar);
        if (thVar != null) {
            thVar.a(ehVar, obj, qhVar);
        } else {
            this.f17738c.a(ehVar, obj, qhVar);
        }
    }

    public void b(eh ehVar, Iterator it, qh qhVar) {
        uh uhVar = (uh) this.f17737b.get(ehVar);
        if (uhVar != null) {
            uhVar.a(ehVar, it, qhVar);
            return;
        }
        uh uhVar2 = this.f17739d;
        if (uhVar2 != null && !this.f17736a.containsKey(ehVar)) {
            uhVar2.a(ehVar, it, qhVar);
        } else {
            while (it.hasNext()) {
                a(ehVar, it.next(), qhVar);
            }
        }
    }

    public /* synthetic */ vh() {
        this.f17736a = new HashMap();
        this.f17737b = new HashMap();
        this.f17739d = null;
        this.f17738c = qg.f17588a;
    }
}
