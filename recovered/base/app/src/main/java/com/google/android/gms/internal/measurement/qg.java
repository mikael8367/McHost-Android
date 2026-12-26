package com.google.android.gms.internal.measurement;

import android.net.Uri;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class qg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final th f17588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final uh f17589b;

    static {
        int i4 = 1;
        f17588a = new th(i4);
        f17589b = new uh(i4);
    }

    public static vh a(Set set) {
        vh vhVar = new vh();
        vhVar.f17739d = f17589b;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            eh ehVar = (eh) it.next();
            za.b(ehVar, "key");
            boolean z2 = ehVar.f17160c;
            HashMap map = vhVar.f17737b;
            HashMap map2 = vhVar.f17736a;
            if (!z2) {
                map.remove(ehVar);
                map2.put(ehVar, vh.f17734e);
            } else {
                if (!z2) {
                    throw new IllegalArgumentException("key must be repeating");
                }
                map2.remove(ehVar);
                map.put(ehVar, vh.f17735f);
            }
        }
        return vhVar;
    }

    public static final File b(Uri uri) throws androidx.datastore.preferences.protobuf.l {
        if (!uri.getScheme().equals("file")) {
            throw new androidx.datastore.preferences.protobuf.l("Scheme must be 'file'");
        }
        if (!TextUtils.isEmpty(uri.getQuery())) {
            throw new androidx.datastore.preferences.protobuf.l("Did not expect uri to have query");
        }
        if (TextUtils.isEmpty(uri.getAuthority())) {
            return new File(uri.getPath());
        }
        throw new androidx.datastore.preferences.protobuf.l("Did not expect uri to have authority");
    }

    public static void c(String str, int i4, List list) {
        if (list.size() == i4) {
            return;
        }
        throw new IllegalArgumentException(str + " operation requires " + i4 + " parameters found " + list.size());
    }

    public static /* synthetic */ boolean e(int i4, ah ahVar, StringBuilder sb2) {
        if (i4 - 1 != 0 || ahVar == ah.f17055a) {
            return false;
        }
        sb2.append(ahVar.a());
        sb2.append('.');
        sb2.append(ahVar.b());
        sb2.append(':');
        sb2.append(ahVar.c());
        return true;
    }

    public static void f(String str, int i4, List list) {
        if (list.size() >= i4) {
            return;
        }
        throw new IllegalArgumentException(str + " operation requires at least " + i4 + " parameters found " + list.size());
    }

    public static void g(int i4, String str, ArrayList arrayList) {
        if (arrayList.size() <= i4) {
            return;
        }
        throw new IllegalArgumentException(str + " operation requires at most " + i4 + " parameters found " + arrayList.size());
    }

    public static boolean h(x5 x5Var) {
        if (x5Var == null) {
            return false;
        }
        Double dZzd = x5Var.zzd();
        return !dZzd.isNaN() && dZzd.doubleValue() >= 0.0d && dZzd.equals(Double.valueOf(Math.floor(dZzd.doubleValue())));
    }

    public static g6 i(String str) {
        g6 g6Var = null;
        if (str != null && !str.isEmpty()) {
            g6Var = (g6) g6.H0.get(Integer.valueOf(Integer.parseInt(str)));
        }
        if (g6Var != null) {
            return g6Var;
        }
        throw new IllegalArgumentException(l.c.h("Unsupported commandId ", str));
    }

    public static boolean j(x5 x5Var, x5 x5Var2) {
        if (!x5Var.getClass().equals(x5Var2.getClass())) {
            return false;
        }
        if ((x5Var instanceof b6) || (x5Var instanceof v5)) {
            return true;
        }
        if (x5Var instanceof k3) {
            if (Double.isNaN(x5Var.zzd().doubleValue()) || Double.isNaN(x5Var2.zzd().doubleValue())) {
                return false;
            }
            return x5Var.zzd().equals(x5Var2.zzd());
        }
        if (x5Var instanceof a6) {
            return x5Var.zzc().equals(x5Var2.zzc());
        }
        if (x5Var instanceof z1) {
            return x5Var.zze().equals(x5Var2.zze());
        }
        return x5Var == x5Var2;
    }

    public static int k(double d10) {
        if (Double.isNaN(d10) || Double.isInfinite(d10) || d10 == 0.0d) {
            return 0;
        }
        return (int) ((((double) (d10 > 0.0d ? 1 : -1)) * Math.floor(Math.abs(d10))) % 4.294967296E9d);
    }

    public static double l(double d10) {
        if (Double.isNaN(d10)) {
            return 0.0d;
        }
        if (Double.isInfinite(d10) || d10 == 0.0d || d10 == 0.0d) {
            return d10;
        }
        return ((double) (d10 > 0.0d ? 1 : -1)) * Math.floor(Math.abs(d10));
    }

    public static Object m(x5 x5Var) {
        if (x5.f17788q.equals(x5Var)) {
            return null;
        }
        if (x5.f17787p.equals(x5Var)) {
            return "";
        }
        if (x5Var instanceof u5) {
            return n((u5) x5Var);
        }
        if (!(x5Var instanceof j1)) {
            return !x5Var.zzd().isNaN() ? x5Var.zzd() : x5Var.zzc();
        }
        ArrayList arrayList = new ArrayList();
        j1 j1Var = (j1) x5Var;
        int i4 = 0;
        while (i4 < j1Var.h()) {
            if (i4 >= j1Var.h()) {
                throw new NoSuchElementException(s.f0.m(i4, "Out of bounds index: ", new StringBuilder(String.valueOf(i4).length() + 21)));
            }
            int i10 = i4 + 1;
            Object objM = m(j1Var.j(i4));
            if (objM != null) {
                arrayList.add(objM);
            }
            i4 = i10;
        }
        return arrayList;
    }

    public static HashMap n(u5 u5Var) {
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList(u5Var.f17683a.keySet());
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            String str = (String) obj;
            Object objM = m(u5Var.m(str));
            if (objM != null) {
                map.put(str, objM);
            }
        }
        return map;
    }

    public static void o(w7 w7Var) {
        int iK = k(w7Var.h("runtime.counter").zzd().doubleValue() + 1.0d);
        if (iK > 1000000) {
            throw new IllegalStateException("Instructions allowed exceeded");
        }
        w7Var.f("runtime.counter", new k3(Double.valueOf(iK)));
    }

    public abstract void d(byte[] bArr, int i4, int i10);
}
