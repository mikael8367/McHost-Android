package com.google.android.gms.internal.ads;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class fe0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f7995a = new HashMap();

    public final synchronized void a(String str, ar0 ar0Var) {
        wt wtVarQ;
        if (this.f7995a.containsKey(str)) {
            return;
        }
        wt wtVarQ3 = null;
        if (ar0Var == null) {
            wtVarQ = null;
        } else {
            try {
                wtVarQ = ar0Var.f6316a.Q();
            } catch (Throwable th2) {
                try {
                    throw new uq0(th2);
                } catch (uq0 unused) {
                }
            }
        }
        if (ar0Var != null) {
            try {
                wtVarQ3 = ar0Var.f6316a.Q3();
            } catch (Throwable th3) {
                try {
                    throw new uq0(th3);
                } catch (uq0 unused2) {
                }
            }
        }
        boolean z2 = true;
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.Za)).booleanValue()) {
            if (ar0Var == null) {
                z2 = false;
            } else {
                try {
                    ar0Var.a();
                } catch (uq0 unused3) {
                    z2 = false;
                }
            }
        }
        this.f7995a.put(str, new ee0(str, wtVarQ, wtVarQ3, z2));
    }

    public final synchronized ee0 b(String str) {
        return (ee0) this.f7995a.get(str);
    }
}
