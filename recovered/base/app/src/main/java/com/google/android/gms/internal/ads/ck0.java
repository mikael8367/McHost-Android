package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ck0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final za1 f6902c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public kk0 f6905f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f6907h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f6908i;
    public final jk0 j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public hq0 f6909k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f6900a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f6901b = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f6903d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashSet f6904e = new HashSet();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f6906g = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f6910l = false;

    public ck0(nq0 nq0Var, jk0 jk0Var, za1 za1Var) {
        this.f6908i = ((jq0) nq0Var.f10971b.f8822c).f9482r;
        this.j = jk0Var;
        this.f6902c = za1Var;
        this.f6907h = nk0.a(nq0Var);
        List list = (List) nq0Var.f10971b.f8821b;
        for (int i4 = 0; i4 < list.size(); i4++) {
            this.f6900a.put((hq0) list.get(i4), Integer.valueOf(i4));
        }
        this.f6901b.addAll(list);
    }

    public final synchronized hq0 a() {
        try {
            if (d()) {
                int i4 = 0;
                while (true) {
                    ArrayList arrayList = this.f6901b;
                    if (i4 >= arrayList.size()) {
                        break;
                    }
                    hq0 hq0Var = (hq0) arrayList.get(i4);
                    String str = hq0Var.f8765t0;
                    HashSet hashSet = this.f6904e;
                    if (!hashSet.contains(str)) {
                        if (hq0Var.f8769v0) {
                            this.f6910l = true;
                        }
                        if (!TextUtils.isEmpty(str)) {
                            hashSet.add(str);
                        }
                        this.f6903d.add(hq0Var);
                        return (hq0) arrayList.remove(i4);
                    }
                    i4++;
                }
            }
            return null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void b(kk0 kk0Var, hq0 hq0Var) {
        boolean z2;
        z2 = false;
        this.f6910l = false;
        this.f6903d.remove(hq0Var);
        synchronized (this) {
        }
        if (this.f6902c.isDone()) {
            kk0Var.zzm();
            return;
        }
        Integer num = (Integer) this.f6900a.get(hq0Var);
        int iIntValue = num != null ? num.intValue() : Integer.MAX_VALUE;
        if (iIntValue > this.f6906g) {
            this.j.c(hq0Var);
            return;
        }
        if (this.f6905f != null) {
            this.j.c(this.f6909k);
        }
        this.f6906g = iIntValue;
        this.f6905f = kk0Var;
        this.f6909k = hq0Var;
        synchronized (this) {
            try {
                if (e(true)) {
                    z2 = true;
                } else {
                    synchronized (this) {
                        try {
                            ArrayList arrayList = this.f6903d;
                            int size = arrayList.size();
                            int i4 = 0;
                            while (true) {
                                if (i4 < size) {
                                    Object obj = arrayList.get(i4);
                                    i4++;
                                    Integer num2 = (Integer) this.f6900a.get((hq0) obj);
                                    if ((num2 != null ? num2.intValue() : Integer.MAX_VALUE) < this.f6906g) {
                                        z2 = true;
                                    }
                                }
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                if (z2) {
                    return;
                }
                f();
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public final synchronized void c(hq0 hq0Var) {
        boolean z2;
        z2 = false;
        this.f6910l = false;
        this.f6903d.remove(hq0Var);
        this.f6904e.remove(hq0Var.f8765t0);
        synchronized (this) {
        }
        if (!this.f6902c.isDone()) {
            synchronized (this) {
                try {
                    if (e(true)) {
                        z2 = true;
                    } else {
                        synchronized (this) {
                            try {
                                ArrayList arrayList = this.f6903d;
                                int size = arrayList.size();
                                int i4 = 0;
                                while (true) {
                                    if (i4 < size) {
                                        Object obj = arrayList.get(i4);
                                        i4++;
                                        Integer num = (Integer) this.f6900a.get((hq0) obj);
                                        if ((num != null ? num.intValue() : Integer.MAX_VALUE) < this.f6906g) {
                                            z2 = true;
                                        }
                                    }
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                    if (!z2) {
                        f();
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    public final synchronized boolean d() {
        if (this.f6910l) {
            return false;
        }
        ArrayList arrayList = this.f6901b;
        if (!arrayList.isEmpty() && ((hq0) arrayList.get(0)).f8769v0 && !this.f6903d.isEmpty()) {
            return false;
        }
        synchronized (this) {
            if (!this.f6902c.isDone()) {
                ArrayList arrayList2 = this.f6903d;
                if (arrayList2.size() < this.f6908i && e(false)) {
                    return true;
                }
            }
            return false;
        }
    }

    public final synchronized boolean e(boolean z2) {
        try {
            ArrayList arrayList = this.f6901b;
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                hq0 hq0Var = (hq0) obj;
                Integer num = (Integer) this.f6900a.get(hq0Var);
                int iIntValue = num != null ? num.intValue() : Integer.MAX_VALUE;
                if (z2 || !this.f6904e.contains(hq0Var.f8765t0)) {
                    int i10 = this.f6906g;
                    if (iIntValue < i10) {
                        return true;
                    }
                    if (iIntValue > i10) {
                        break;
                    }
                }
            }
            return false;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void f() {
        jk0 jk0Var = this.j;
        hq0 hq0Var = this.f6909k;
        synchronized (jk0Var) {
            try {
                jk0Var.f9412a.getClass();
                jk0Var.f9419h = SystemClock.elapsedRealtime() - jk0Var.f9420i;
                if (hq0Var != null) {
                    jk0Var.f9417f.a(hq0Var);
                }
                jk0Var.f9418g = true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        kk0 kk0Var = this.f6905f;
        if (kk0Var != null) {
            this.f6902c.d(kk0Var);
        } else {
            this.f6902c.f(new mk0(3, this.f6907h));
        }
    }
}
