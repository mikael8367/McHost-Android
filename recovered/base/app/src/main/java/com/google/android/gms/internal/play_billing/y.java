package com.google.android.gms.internal.play_billing;

import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class y extends s implements Set {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient v f18148b;

    @Override // com.google.android.gms.internal.play_billing.s
    public v e() {
        v vVar = this.f18148b;
        if (vVar != null) {
            return vVar;
        }
        v vVarH = h();
        this.f18148b = vVarH;
        return vVarH;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this || obj == this) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                return size() == set.size() && containsAll(set);
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    public v h() {
        Object[] array = toArray(s.f18089a);
        t tVar = v.f18118b;
        return v.i(array, array.length);
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        Iterator it = iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object next = it.next();
            iHashCode += next != null ? next.hashCode() : 0;
        }
        return iHashCode;
    }
}
