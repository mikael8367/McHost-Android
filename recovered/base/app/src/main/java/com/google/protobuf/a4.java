package com.google.protobuf;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a4 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f18398a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Iterator f18399b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ z3 f18400c;

    public a4(z3 z3Var) {
        this.f18400c = z3Var;
        this.f18398a = z3Var.f18687b.size();
    }

    public final Iterator a() {
        if (this.f18399b == null) {
            this.f18399b = this.f18400c.f18691f.entrySet().iterator();
        }
        return this.f18399b;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i4 = this.f18398a;
        return (i4 > 0 && i4 <= this.f18400c.f18687b.size()) || a().hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (a().hasNext()) {
            return (Map.Entry) a().next();
        }
        List list = this.f18400c.f18687b;
        int i4 = this.f18398a - 1;
        this.f18398a = i4;
        return (Map.Entry) list.get(i4);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
