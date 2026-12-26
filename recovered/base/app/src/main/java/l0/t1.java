package l0;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t1 implements Iterable, lg.a {
    public int C;
    public HashMap E;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f26429b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f26431d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f26432e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f26433f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f26428a = new int[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f26430c = new Object[0];
    public ArrayList D = new ArrayList();

    public final int a(c cVar) {
        if (this.f26433f) {
            p.z("Use active SlotWriter to determine anchor location instead");
            throw null;
        }
        int i4 = cVar.f26240a;
        if (i4 != Integer.MIN_VALUE) {
            return i4;
        }
        throw new IllegalArgumentException("Anchor refers to a group that was removed");
    }

    public final s1 d() {
        if (this.f26433f) {
            throw new IllegalStateException("Cannot read while a writer is pending");
        }
        this.f26432e++;
        return new s1(this);
    }

    public final w1 e() {
        if (this.f26433f) {
            p.z("Cannot start a writer when another writer is pending");
            throw null;
        }
        if (this.f26432e > 0) {
            p.z("Cannot start a writer when a reader is pending");
            throw null;
        }
        this.f26433f = true;
        this.C++;
        return new w1(this);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new g0(this, 0, this.f26429b);
    }
}
