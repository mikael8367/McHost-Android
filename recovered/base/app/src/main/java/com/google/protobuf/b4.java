package com.google.protobuf;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b4 extends androidx.datastore.preferences.protobuf.c1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ z3 f18408c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b4(z3 z3Var) {
        super(z3Var, 6);
        this.f18408c = z3Var;
    }

    @Override // androidx.datastore.preferences.protobuf.c1, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new a4(this.f18408c);
    }
}
