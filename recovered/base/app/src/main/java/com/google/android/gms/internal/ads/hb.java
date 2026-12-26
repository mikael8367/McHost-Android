package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class hb implements Comparable {
    public Integer C;
    public ib D;
    public boolean E;
    public ya F;
    public hx G;
    public final q3 H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final mb f8600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8601b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f8602c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f8603d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f8604e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final jb f8605f;

    public hb(int i4, String str, jb jbVar) {
        Uri uri;
        String host;
        this.f8600a = mb.f10532c ? new mb() : null;
        this.f8604e = new Object();
        int iHashCode = 0;
        this.E = false;
        this.F = null;
        this.f8601b = i4;
        this.f8602c = str;
        this.f8605f = jbVar;
        q3 q3Var = new q3(2, (byte) 0);
        q3Var.f11887b = UnityAdsConstants.RequestPolicy.RETRY_MAX_INTERVAL;
        this.H = q3Var;
        if (!TextUtils.isEmpty(str) && (uri = Uri.parse(str)) != null && (host = uri.getHost()) != null) {
            iHashCode = host.hashCode();
        }
        this.f8603d = iHashCode;
    }

    public final void a(String str) {
        if (mb.f10532c) {
            this.f8600a.a(Thread.currentThread().getId(), str);
        }
    }

    public final void b(String str) {
        ib ibVar = this.D;
        if (ibVar != null) {
            HashSet hashSet = (HashSet) ibVar.f8973b;
            synchronized (hashSet) {
                hashSet.remove(this);
            }
            ArrayList arrayList = (ArrayList) ibVar.f8980i;
            synchronized (arrayList) {
                Iterator it = arrayList.iterator();
                if (it.hasNext()) {
                    if (it.next() != null) {
                        throw new ClassCastException();
                    }
                    throw null;
                }
            }
            ibVar.c();
        }
        if (mb.f10532c) {
            long id2 = Thread.currentThread().getId();
            if (Looper.myLooper() != Looper.getMainLooper()) {
                new Handler(Looper.getMainLooper()).post(new u1(this, str, id2));
                return;
            }
            mb mbVar = this.f8600a;
            mbVar.a(id2, str);
            mbVar.b(toString());
        }
    }

    public final void c() {
        ib ibVar = this.D;
        if (ibVar != null) {
            ibVar.c();
        }
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return this.C.intValue() - ((hb) obj).C.intValue();
    }

    public final String d() {
        int i4 = this.f8601b;
        String str = this.f8602c;
        if (i4 == 0) {
            return str;
        }
        String string = Integer.toString(1);
        return a4.a.j(new StringBuilder(String.valueOf(string).length() + 1 + String.valueOf(str).length()), string, "-", str);
    }

    public Map e() {
        return Collections.EMPTY_MAP;
    }

    public byte[] f() {
        return null;
    }

    public final boolean g() {
        boolean z2;
        synchronized (this.f8604e) {
            z2 = this.E;
        }
        return z2;
    }

    public abstract com.google.android.gms.common.api.internal.z h(fb fbVar);

    public abstract void i(Object obj);

    public final void j(com.google.android.gms.common.api.internal.z zVar) {
        hx hxVar;
        List list;
        synchronized (this.f8604e) {
            hxVar = this.G;
        }
        if (hxVar != null) {
            ya yaVar = (ya) zVar.f6058c;
            if (yaVar != null) {
                if (yaVar.f14808e >= System.currentTimeMillis()) {
                    String strD = d();
                    synchronized (hxVar) {
                        list = (List) ((HashMap) hxVar.f8821b).remove(strD);
                    }
                    if (list != null) {
                        if (nb.f10833a) {
                            nb.a("Releasing %d waiting requests for cacheKey=%s.", Integer.valueOf(list.size()), strD);
                        }
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            ((wy0) hxVar.f8824e).i((hb) it.next(), zVar, null);
                        }
                        return;
                    }
                    return;
                }
            }
            hxVar.n(this);
        }
    }

    public final void k() {
        hx hxVar;
        synchronized (this.f8604e) {
            hxVar = this.G;
        }
        if (hxVar != null) {
            hxVar.n(this);
        }
    }

    public final String toString() {
        String strValueOf = String.valueOf(Integer.toHexString(this.f8603d));
        synchronized (this.f8604e) {
        }
        Integer num = this.C;
        String str = this.f8602c;
        int length = String.valueOf(str).length();
        int length2 = String.valueOf(num).length();
        String strConcat = "0x".concat(strValueOf);
        StringBuilder sb2 = new StringBuilder(strConcat.length() + length + 5 + 8 + length2);
        a4.a.u(sb2, "[ ] ", str, " ", strConcat);
        sb2.append(" NORMAL ");
        sb2.append(num);
        return sb2.toString();
    }
}
