package com.google.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m2 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18536a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Iterator f18537b;

    public /* synthetic */ m2() {
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f18536a) {
            case 0:
                break;
        }
        return this.f18537b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f18536a) {
            case 0:
                Map.Entry entry = (Map.Entry) this.f18537b.next();
                if (!(entry.getValue() instanceof LazyField)) {
                    return entry;
                }
                l2 l2Var = new l2();
                l2Var.f18532a = entry;
                return l2Var;
            default:
                return (String) this.f18537b.next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f18536a) {
            case 0:
                this.f18537b.remove();
                return;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public m2(Iterator it) {
        this.f18537b = it;
    }
}
