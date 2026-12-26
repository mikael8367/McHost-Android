package com.google.android.gms.internal.ads;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ht1 extends AbstractList {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ft1 f8790c = ft1.e(ht1.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f8791a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final et1 f8792b;

    public ht1(ArrayList arrayList, et1 et1Var) {
        this.f8791a = arrayList;
        this.f8792b = et1Var;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i4) {
        List list = this.f8791a;
        if (list.size() > i4) {
            return list.get(i4);
        }
        et1 et1Var = this.f8792b;
        if (!et1Var.hasNext()) {
            throw new NoSuchElementException();
        }
        list.add(et1Var.next());
        return get(i4);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new gt1(this, 0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        ft1 ft1Var = f8790c;
        ft1Var.b("potentially expensive size() call");
        ft1Var.b("blowup running");
        while (true) {
            et1 et1Var = this.f8792b;
            boolean zHasNext = et1Var.hasNext();
            List list = this.f8791a;
            if (!zHasNext) {
                return list.size();
            }
            list.add(et1Var.next());
        }
    }
}
