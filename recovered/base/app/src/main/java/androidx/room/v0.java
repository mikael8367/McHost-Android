package androidx.room;

import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v0 implements h5.e, h5.d {
    public static final TreeMap E = new TreeMap();
    public final int[] C;
    public int D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile String f1753b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long[] f1754c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final double[] f1755d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String[] f1756e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[][] f1757f;

    public v0(int i4) {
        this.f1752a = i4;
        int i10 = i4 + 1;
        this.C = new int[i10];
        this.f1754c = new long[i10];
        this.f1755d = new double[i10];
        this.f1756e = new String[i10];
        this.f1757f = new byte[i10][];
    }

    public static final v0 Q(int i4, String query) {
        kotlin.jvm.internal.m.f(query, "query");
        TreeMap treeMap = E;
        synchronized (treeMap) {
            Map.Entry entryCeilingEntry = treeMap.ceilingEntry(Integer.valueOf(i4));
            if (entryCeilingEntry == null) {
                v0 v0Var = new v0(i4);
                v0Var.f1753b = query;
                v0Var.D = i4;
                return v0Var;
            }
            treeMap.remove(entryCeilingEntry.getKey());
            v0 v0Var2 = (v0) entryCeilingEntry.getValue();
            v0Var2.getClass();
            v0Var2.f1753b = query;
            v0Var2.D = i4;
            return v0Var2;
        }
    }

    @Override // h5.d
    public final void H(int i4, byte[] bArr) {
        this.C[i4] = 5;
        this.f1757f[i4] = bArr;
    }

    @Override // h5.e
    public final String I() {
        String str = this.f1753b;
        if (str != null) {
            return str;
        }
        throw new IllegalStateException("Required value was null.");
    }

    public final void X() {
        TreeMap treeMap = E;
        synchronized (treeMap) {
            treeMap.put(Integer.valueOf(this.f1752a), this);
            if (treeMap.size() > 15) {
                int size = treeMap.size() - 10;
                Iterator it = treeMap.descendingKeySet().iterator();
                kotlin.jvm.internal.m.e(it, "iterator(...)");
                while (true) {
                    int i4 = size - 1;
                    if (size <= 0) {
                        break;
                    }
                    it.next();
                    it.remove();
                    size = i4;
                }
            }
        }
    }

    @Override // h5.d
    public final void b(int i4, double d10) {
        this.C[i4] = 3;
        this.f1755d[i4] = d10;
    }

    @Override // h5.d
    public final void e(int i4, long j) {
        this.C[i4] = 2;
        this.f1754c[i4] = j;
    }

    @Override // h5.d
    public final void f(int i4) {
        this.C[i4] = 1;
    }

    @Override // h5.e
    public final void k(h5.d dVar) {
        int i4 = this.D;
        if (1 > i4) {
            return;
        }
        int i10 = 1;
        while (true) {
            int i11 = this.C[i10];
            if (i11 == 1) {
                dVar.f(i10);
            } else if (i11 == 2) {
                dVar.e(i10, this.f1754c[i10]);
            } else if (i11 == 3) {
                dVar.b(i10, this.f1755d[i10]);
            } else if (i11 == 4) {
                String str = this.f1756e[i10];
                if (str == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                dVar.o(i10, str);
            } else if (i11 == 5) {
                byte[] bArr = this.f1757f[i10];
                if (bArr == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                dVar.H(i10, bArr);
            }
            if (i10 == i4) {
                return;
            } else {
                i10++;
            }
        }
    }

    @Override // h5.d
    public final void o(int i4, String value) {
        kotlin.jvm.internal.m.f(value, "value");
        this.C[i4] = 4;
        this.f1756e[i4] = value;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
