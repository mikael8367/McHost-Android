package com.google.android.gms.internal.ads;

import java.util.Comparator;
import java.util.Objects;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class y51 extends t51 implements SortedSet {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n71 f14768c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y51(n71 n71Var, SortedMap sortedMap) {
        super(n71Var, sortedMap);
        Objects.requireNonNull(n71Var);
        this.f14768c = n71Var;
    }

    public SortedMap a() {
        return (SortedMap) this.f13116a;
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return a().comparator();
    }

    @Override // java.util.SortedSet
    public final Object first() {
        return a().firstKey();
    }

    public SortedSet headSet(Object obj) {
        return new y51(this.f14768c, a().headMap(obj));
    }

    @Override // java.util.SortedSet
    public final Object last() {
        return a().lastKey();
    }

    public SortedSet subSet(Object obj, Object obj2) {
        return new y51(this.f14768c, a().subMap(obj, obj2));
    }

    public SortedSet tailSet(Object obj) {
        return new y51(this.f14768c, a().tailMap(obj));
    }
}
