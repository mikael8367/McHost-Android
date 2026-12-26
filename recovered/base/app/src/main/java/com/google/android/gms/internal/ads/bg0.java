package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class bg0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final sf0 f6561a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final fe0 f6562b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f6563c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f6564d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f6565e;

    public bg0(sf0 sf0Var, fe0 fe0Var) {
        this.f6561a = sf0Var;
        this.f6562b = fe0Var;
    }

    public final JSONArray a() {
        JSONArray jSONArray = new JSONArray();
        synchronized (this.f6563c) {
            try {
                if (!this.f6565e) {
                    sf0 sf0Var = this.f6561a;
                    if (!sf0Var.f12818b) {
                        zf0 zf0Var = new zf0(this);
                        sf0 sf0Var2 = this.f6561a;
                        sf0Var2.getClass();
                        sf0Var2.f12821e.f10714a.a(new ka1(25, sf0Var2, zf0Var), sf0Var2.j);
                        return jSONArray;
                    }
                    b(sf0Var.b());
                }
                ArrayList arrayList = this.f6564d;
                int size = arrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj = arrayList.get(i4);
                    i4++;
                    jSONArray.put(((ag0) obj).a());
                }
                return jSONArray;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void b(List list) {
        wt wtVar;
        ee0 ee0VarB;
        ee0 ee0VarB2;
        wt wtVar2;
        synchronized (this.f6563c) {
            try {
                if (this.f6565e) {
                    return;
                }
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    nq nqVar = (nq) it.next();
                    ul ulVar = yl.Ya;
                    v7.r rVar = v7.r.f34166e;
                    String string = (!((Boolean) rVar.f34169c.a(ulVar)).booleanValue() || (ee0VarB2 = this.f6562b.b(nqVar.f10966a)) == null || (wtVar2 = ee0VarB2.f7632c) == null) ? "" : wtVar2.toString();
                    String str = string;
                    boolean z2 = ((Boolean) rVar.f34169c.a(yl.Za)).booleanValue() && (ee0VarB = this.f6562b.b(nqVar.f10966a)) != null && ee0VarB.f7633d;
                    ArrayList arrayList = this.f6564d;
                    String str2 = nqVar.f10966a;
                    ee0 ee0VarB3 = this.f6562b.b(str2);
                    arrayList.add(new ag0(str2, str, (ee0VarB3 == null || (wtVar = ee0VarB3.f7631b) == null) ? "" : wtVar.toString(), nqVar.f10967b ? 1 : 0, nqVar.f10969d, nqVar.f10968c, z2));
                }
                this.f6565e = true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
