package com.google.android.gms.internal.measurement;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final la.i f17056d = la.i.j(new Object[]{"_syn", "_err", "_el"}, 3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f17057a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f17058b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f17059c;

    public b(String str, long j, HashMap map) {
        this.f17057a = str;
        this.f17058b = j;
        HashMap map2 = new HashMap();
        this.f17059c = map2;
        if (map != null) {
            map2.putAll(map);
        }
    }

    public static Object b(String str, Object obj, Object obj2) {
        if (f17056d.contains(str) && (obj2 instanceof Double)) {
            return Long.valueOf(Math.round(((Double) obj2).doubleValue()));
        }
        if (str.startsWith("_")) {
            if (!(obj instanceof String) && obj != null) {
                return obj;
            }
        } else if (!(obj instanceof Double)) {
            if (obj instanceof Long) {
                return Long.valueOf(Math.round(((Double) obj2).doubleValue()));
            }
            if (obj instanceof String) {
                return obj2.toString();
            }
        }
        return obj2;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final b clone() {
        return new b(this.f17057a, this.f17058b, new HashMap(this.f17059c));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f17058b == bVar.f17058b && this.f17057a.equals(bVar.f17057a)) {
            return this.f17059c.equals(bVar.f17059c);
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f17057a.hashCode() * 31;
        long j = this.f17058b;
        return this.f17059c.hashCode() + ((iHashCode + ((int) (j ^ (j >>> 32)))) * 31);
    }

    public final String toString() {
        String str = this.f17057a;
        String string = this.f17059c.toString();
        int length = String.valueOf(str).length();
        long j = this.f17058b;
        StringBuilder sb2 = new StringBuilder(a4.a.b(length, 25, String.valueOf(j).length(), 9, string.length()) + 1);
        sb2.append("Event{name='");
        sb2.append(str);
        sb2.append("', timestamp=");
        sb2.append(j);
        sb2.append(", params=");
        sb2.append(string);
        sb2.append("}");
        return sb2.toString();
    }
}
