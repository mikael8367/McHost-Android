package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class co1 extends AbstractMap implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public bo1 f6948a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6949b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6950c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final bo1 f6951d = new bo1();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ao1 f6952e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ao1 f6953f;

    public final bo1 a(Object obj, boolean z2) {
        int iCompareTo;
        bo1 bo1Var;
        bo1 bo1Var2 = this.f6948a;
        if (bo1Var2 != null) {
            Comparable comparable = (Comparable) obj;
            while (true) {
                iCompareTo = comparable.compareTo(bo1Var2.f6640f);
                if (iCompareTo == 0) {
                    return bo1Var2;
                }
                bo1 bo1Var3 = iCompareTo < 0 ? bo1Var2.f6636b : bo1Var2.f6637c;
                if (bo1Var3 == null) {
                    break;
                }
                bo1Var2 = bo1Var3;
            }
        } else {
            iCompareTo = 0;
        }
        if (!z2) {
            return null;
        }
        bo1 bo1Var4 = this.f6951d;
        if (bo1Var2 != null) {
            bo1 bo1Var5 = new bo1(bo1Var2, obj, bo1Var4, bo1Var4.f6639e);
            if (iCompareTo < 0) {
                bo1Var2.f6636b = bo1Var5;
            } else {
                bo1Var2.f6637c = bo1Var5;
            }
            e(bo1Var2, true);
            bo1Var = bo1Var5;
        } else {
            if (!(obj instanceof Comparable)) {
                throw new ClassCastException(obj.getClass().getName().concat(" is not Comparable"));
            }
            bo1Var = new bo1(null, obj, bo1Var4, bo1Var4.f6639e);
            this.f6948a = bo1Var;
        }
        this.f6949b++;
        this.f6950c++;
        return bo1Var;
    }

    public final void c(bo1 bo1Var, boolean z2) {
        bo1 bo1Var2;
        bo1 bo1Var3;
        int i4;
        if (z2) {
            bo1 bo1Var4 = bo1Var.f6639e;
            bo1Var4.f6638d = bo1Var.f6638d;
            bo1Var.f6638d.f6639e = bo1Var4;
        }
        bo1 bo1Var5 = bo1Var.f6636b;
        bo1 bo1Var6 = bo1Var.f6637c;
        bo1 bo1Var7 = bo1Var.f6635a;
        int i10 = 0;
        if (bo1Var5 == null || bo1Var6 == null) {
            if (bo1Var5 != null) {
                d(bo1Var, bo1Var5);
                bo1Var.f6636b = null;
            } else if (bo1Var6 != null) {
                d(bo1Var, bo1Var6);
                bo1Var.f6637c = null;
            } else {
                d(bo1Var, null);
            }
            e(bo1Var7, false);
            this.f6949b--;
            this.f6950c++;
            return;
        }
        if (bo1Var5.D > bo1Var6.D) {
            do {
                bo1Var3 = bo1Var5;
                bo1Var5 = bo1Var5.f6637c;
            } while (bo1Var5 != null);
        } else {
            do {
                bo1Var2 = bo1Var6;
                bo1Var6 = bo1Var6.f6636b;
            } while (bo1Var6 != null);
            bo1Var3 = bo1Var2;
        }
        c(bo1Var3, false);
        bo1 bo1Var8 = bo1Var.f6636b;
        if (bo1Var8 != null) {
            i4 = bo1Var8.D;
            bo1Var3.f6636b = bo1Var8;
            bo1Var8.f6635a = bo1Var3;
            bo1Var.f6636b = null;
        } else {
            i4 = 0;
        }
        bo1 bo1Var9 = bo1Var.f6637c;
        if (bo1Var9 != null) {
            i10 = bo1Var9.D;
            bo1Var3.f6637c = bo1Var9;
            bo1Var9.f6635a = bo1Var3;
            bo1Var.f6637c = null;
        }
        bo1Var3.D = Math.max(i4, i10) + 1;
        d(bo1Var, bo1Var3);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.f6948a = null;
        this.f6949b = 0;
        this.f6950c++;
        bo1 bo1Var = this.f6951d;
        bo1Var.f6639e = bo1Var;
        bo1Var.f6638d = bo1Var;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        bo1 bo1VarA = null;
        if (obj != null) {
            try {
                bo1VarA = a(obj, false);
            } catch (ClassCastException unused) {
            }
        }
        return bo1VarA != null;
    }

    public final void d(bo1 bo1Var, bo1 bo1Var2) {
        bo1 bo1Var3 = bo1Var.f6635a;
        bo1Var.f6635a = null;
        if (bo1Var2 != null) {
            bo1Var2.f6635a = bo1Var3;
        }
        if (bo1Var3 == null) {
            this.f6948a = bo1Var2;
        } else if (bo1Var3.f6636b == bo1Var) {
            bo1Var3.f6636b = bo1Var2;
        } else {
            bo1Var3.f6637c = bo1Var2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:60:0x0084 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x0084 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x0080 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x0080 A[SYNTHETIC] */
    public final void e(bo1 bo1Var, boolean z2) {
        while (bo1Var != null) {
            bo1 bo1Var2 = bo1Var.f6636b;
            bo1 bo1Var3 = bo1Var.f6637c;
            boolean z8 = false;
            int i4 = bo1Var2 != null ? bo1Var2.D : 0;
            int i10 = bo1Var3 != null ? bo1Var3.D : 0;
            int i11 = i4 - i10;
            boolean z10 = true;
            if (i11 == -2) {
                bo1 bo1Var4 = bo1Var3.f6636b;
                bo1 bo1Var5 = bo1Var3.f6637c;
                int i12 = (bo1Var4 != null ? bo1Var4.D : 0) - (bo1Var5 != null ? bo1Var5.D : 0);
                if (i12 != -1) {
                    if (i12 == 0) {
                        if (!z2) {
                        }
                        if (z10) {
                            return;
                        }
                    } else {
                        z10 = z2;
                    }
                    g(bo1Var3);
                    f(bo1Var);
                    if (z10) {
                        return;
                    }
                } else {
                    z8 = z2;
                }
                f(bo1Var);
                z10 = z8;
                if (z10) {
                    return;
                }
            } else if (i11 == 2) {
                bo1 bo1Var6 = bo1Var2.f6636b;
                bo1 bo1Var7 = bo1Var2.f6637c;
                int i13 = (bo1Var6 != null ? bo1Var6.D : 0) - (bo1Var7 != null ? bo1Var7.D : 0);
                if (i13 != 1) {
                    if (i13 == 0) {
                        if (!z2) {
                        }
                        if (z10) {
                            return;
                        }
                    } else {
                        z10 = z2;
                    }
                    f(bo1Var2);
                    g(bo1Var);
                    if (z10) {
                        return;
                    }
                } else {
                    z8 = z2;
                }
                g(bo1Var);
                z10 = z8;
                if (z10) {
                    return;
                }
            } else if (i11 == 0) {
                bo1Var.D = i4 + 1;
                if (z2) {
                    return;
                }
            } else {
                bo1Var.D = Math.max(i4, i10) + 1;
                if (!z2) {
                    return;
                }
            }
            bo1Var = bo1Var.f6635a;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        ao1 ao1Var = this.f6952e;
        if (ao1Var != null) {
            return ao1Var;
        }
        ao1 ao1Var2 = new ao1(this, 0);
        this.f6952e = ao1Var2;
        return ao1Var2;
    }

    public final void f(bo1 bo1Var) {
        bo1 bo1Var2 = bo1Var.f6636b;
        bo1 bo1Var3 = bo1Var.f6637c;
        bo1 bo1Var4 = bo1Var3.f6636b;
        bo1 bo1Var5 = bo1Var3.f6637c;
        bo1Var.f6637c = bo1Var4;
        if (bo1Var4 != null) {
            bo1Var4.f6635a = bo1Var;
        }
        d(bo1Var, bo1Var3);
        bo1Var3.f6636b = bo1Var;
        bo1Var.f6635a = bo1Var3;
        int iMax = Math.max(bo1Var2 != null ? bo1Var2.D : 0, bo1Var4 != null ? bo1Var4.D : 0) + 1;
        bo1Var.D = iMax;
        bo1Var3.D = Math.max(iMax, bo1Var5 != null ? bo1Var5.D : 0) + 1;
    }

    public final void g(bo1 bo1Var) {
        bo1 bo1Var2 = bo1Var.f6636b;
        bo1 bo1Var3 = bo1Var.f6637c;
        bo1 bo1Var4 = bo1Var2.f6636b;
        bo1 bo1Var5 = bo1Var2.f6637c;
        bo1Var.f6636b = bo1Var5;
        if (bo1Var5 != null) {
            bo1Var5.f6635a = bo1Var;
        }
        d(bo1Var, bo1Var2);
        bo1Var2.f6637c = bo1Var;
        bo1Var.f6635a = bo1Var2;
        int iMax = Math.max(bo1Var3 != null ? bo1Var3.D : 0, bo1Var5 != null ? bo1Var5.D : 0) + 1;
        bo1Var.D = iMax;
        bo1Var2.D = Math.max(iMax, bo1Var4 != null ? bo1Var4.D : 0) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        bo1 bo1VarA;
        if (obj != null) {
            try {
                bo1VarA = a(obj, false);
            } catch (ClassCastException unused) {
                bo1VarA = null;
            }
        } else {
            bo1VarA = null;
        }
        if (bo1VarA != null) {
            return bo1VarA.C;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        ao1 ao1Var = this.f6953f;
        if (ao1Var != null) {
            return ao1Var;
        }
        ao1 ao1Var2 = new ao1(this, 1);
        this.f6953f = ao1Var2;
        return ao1Var2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("key == null");
        }
        if (obj2 == null) {
            throw new NullPointerException("value == null");
        }
        bo1 bo1VarA = a(obj, true);
        Object obj3 = bo1VarA.C;
        bo1VarA.C = obj2;
        return obj3;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        bo1 bo1VarA;
        if (obj != null) {
            try {
                bo1VarA = a(obj, false);
            } catch (ClassCastException unused) {
                bo1VarA = null;
            }
        } else {
            bo1VarA = null;
        }
        if (bo1VarA != null) {
            c(bo1VarA, true);
        }
        if (bo1VarA != null) {
            return bo1VarA.C;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f6949b;
    }
}
