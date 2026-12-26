package e2;

import java.util.HashMap;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.f0;
import wf.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final oc.b f20513a = new oc.b(23);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f20514b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashSet f20515c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f20516d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f20517e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f20518f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f20519g;

    public b(int i4) {
        if (i4 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.f20517e = i4;
        this.f20514b = new HashMap(0, 0.75f);
        this.f20515c = new LinkedHashSet();
    }

    public final Object a(Object obj) {
        synchronized (this.f20513a) {
            Object obj2 = this.f20514b.get(obj);
            if (obj2 == null) {
                this.f20519g++;
                return null;
            }
            this.f20515c.remove(obj);
            this.f20515c.add(obj);
            this.f20518f++;
            return obj2;
        }
    }

    public final Object b(Object obj, Object obj2) {
        Object objPut;
        Object objJ0;
        Object obj3;
        if (obj == null) {
            throw null;
        }
        synchronized (this.f20513a) {
            try {
                this.f20516d = d() + 1;
                objPut = this.f20514b.put(obj, obj2);
                if (objPut != null) {
                    this.f20516d = d() - 1;
                }
                if (this.f20515c.contains(obj)) {
                    this.f20515c.remove(obj);
                }
                this.f20515c.add(obj);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        int i4 = this.f20517e;
        while (true) {
            synchronized (this.f20513a) {
                try {
                    if (d() >= 0 && (!this.f20514b.isEmpty() || d() == 0)) {
                        if (this.f20514b.isEmpty() != this.f20515c.isEmpty()) {
                            break;
                        }
                        if (d() <= i4 || this.f20514b.isEmpty()) {
                            objJ0 = null;
                            obj3 = null;
                        } else {
                            objJ0 = m.j0(this.f20515c);
                            obj3 = this.f20514b.get(objJ0);
                            if (obj3 == null) {
                                throw new IllegalStateException("inconsistent state");
                            }
                            f0.b(this.f20514b).remove(objJ0);
                            f0.a(this.f20515c).remove(objJ0);
                            int iD = d();
                            kotlin.jvm.internal.m.c(objJ0);
                            this.f20516d = iD - 1;
                        }
                    } else {
                        break;
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            if (objJ0 == null && obj3 == null) {
                return objPut;
            }
            kotlin.jvm.internal.m.c(objJ0);
            kotlin.jvm.internal.m.c(obj3);
        }
        throw new IllegalStateException("map/keySet size inconsistency");
    }

    public final Object c(Object obj) {
        Object objRemove;
        synchronized (this.f20513a) {
            objRemove = this.f20514b.remove(obj);
            this.f20515c.remove(obj);
            if (objRemove != null) {
                this.f20516d = d() - 1;
            }
        }
        return objRemove;
    }

    public final int d() {
        int i4;
        synchronized (this.f20513a) {
            i4 = this.f20516d;
        }
        return i4;
    }

    public final String toString() {
        String str;
        synchronized (this.f20513a) {
            try {
                int i4 = this.f20518f;
                int i10 = this.f20519g + i4;
                str = "LruCache[maxSize=" + this.f20517e + ",hits=" + this.f20518f + ",misses=" + this.f20519g + ",hitRate=" + (i10 != 0 ? (i4 * 100) / i10 : 0) + "%]";
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return str;
    }
}
