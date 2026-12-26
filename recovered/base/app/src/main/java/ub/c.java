package ub;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f33389b;

    public c(String str, Map map) {
        this.f33388a = str;
        this.f33389b = map;
    }

    public static c a(String str) {
        return new c(str, Collections.EMPTY_MAP);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f33388a.equals(cVar.f33388a) && this.f33389b.equals(cVar.f33389b);
    }

    public final int hashCode() {
        return this.f33389b.hashCode() + (this.f33388a.hashCode() * 31);
    }

    public final String toString() {
        return "FieldDescriptor{name=" + this.f33388a + ", properties=" + this.f33389b.values() + "}";
    }
}
