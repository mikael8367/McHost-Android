package com.google.android.gms.internal.ads;

import java.util.Comparator;
import java.util.Objects;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class x51 extends s51 implements SortedMap {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public SortedSet f14446e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n71 f14447f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x51(n71 n71Var, SortedMap sortedMap) {
        super(n71Var, sortedMap);
        Objects.requireNonNull(n71Var);
        this.f14447f = n71Var;
    }

    public SortedSet c() {
        return new y51(this.f14447f, e());
    }

    @Override // java.util.SortedMap
    public final Comparator comparator() {
        return e().comparator();
    }

    @Override // com.google.android.gms.internal.ads.s51, java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public SortedSet keySet() {
        SortedSet sortedSet = this.f14446e;
        if (sortedSet != null) {
            return sortedSet;
        }
        SortedSet sortedSetC = c();
        this.f14446e = sortedSetC;
        return sortedSetC;
    }

    public SortedMap e() {
        return (SortedMap) this.f12664c;
    }

    @Override // java.util.SortedMap
    public final Object firstKey() {
        return e().firstKey();
    }

    public SortedMap headMap(Object obj) {
        return new x51(this.f14447f, e().headMap(obj));
    }

    @Override // java.util.SortedMap
    public final Object lastKey() {
        return e().lastKey();
    }

    public SortedMap subMap(Object obj, Object obj2) {
        return new x51(this.f14447f, e().subMap(obj, obj2));
    }

    public SortedMap tailMap(Object obj) {
        return new x51(this.f14447f, e().tailMap(obj));
    }
}
