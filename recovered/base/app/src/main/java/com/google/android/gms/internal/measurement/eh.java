package com.google.android.gms.internal.measurement;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class eh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f17158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Class f17159b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f17160c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f17161d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f17162e;

    public eh(String str, Class cls, boolean z2, boolean z8) {
        char cCharAt = str.charAt(0);
        if ((cCharAt < 'a' || cCharAt > 'z') && (cCharAt < 'A' || cCharAt > 'Z')) {
            throw new IllegalArgumentException("identifier must start with an ASCII letter: ".concat(str));
        }
        for (int i4 = 1; i4 < str.length(); i4++) {
            char cCharAt2 = str.charAt(i4);
            if ((cCharAt2 < 'a' || cCharAt2 > 'z') && ((cCharAt2 < 'A' || cCharAt2 > 'Z') && ((cCharAt2 < '0' || cCharAt2 > '9') && cCharAt2 != '_'))) {
                throw new IllegalArgumentException("identifier must contain only ASCII letters, digits or underscore: ".concat(str));
            }
        }
        this.f17158a = str;
        this.f17159b = cls;
        this.f17160c = z2;
        this.f17161d = z8;
        int iIdentityHashCode = System.identityHashCode(this);
        long j = 0;
        for (int i10 = 0; i10 < 5; i10++) {
            j |= 1 << (iIdentityHashCode & 63);
            iIdentityHashCode >>>= 6;
        }
        this.f17162e = j;
    }

    public void a(Iterator it, qh qhVar) {
        while (it.hasNext()) {
            b(it.next(), qhVar);
        }
    }

    public void b(Object obj, qh qhVar) {
        qhVar.a(obj, this.f17158a);
    }

    public final String toString() {
        String name = getClass().getName();
        String name2 = this.f17159b.getName();
        int length = name.length();
        int length2 = name2.length();
        String str = this.f17158a;
        StringBuilder sb2 = new StringBuilder(str.length() + length + 1 + 1 + length2 + 1);
        a4.a.u(sb2, name, "/", str, "[");
        return l.c.n(sb2, name2, "]");
    }
}
