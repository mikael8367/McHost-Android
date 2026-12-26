package com.google.android.gms.internal.ads;

import com.unity3d.ads.core.domain.AndroidGetIsModulesInitEnabled;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ct implements c8.v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f6990a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f6991b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6992c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final xn f6993d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f6995f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f6994e = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f6996g = new HashMap();

    public ct(HashSet hashSet, boolean z2, int i4, xn xnVar, List list, boolean z8) {
        this.f6990a = hashSet;
        this.f6991b = z2;
        this.f6992c = i4;
        this.f6993d = xnVar;
        this.f6995f = z8;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (str.startsWith("custom:")) {
                    String[] strArrSplit = str.split(":", 3);
                    if (strArrSplit.length == 3) {
                        String str2 = strArrSplit[2];
                        if (AndroidGetIsModulesInitEnabled.ENABLE_MODULES_INIT_VALUE.equals(str2)) {
                            this.f6996g.put(strArrSplit[1], Boolean.TRUE);
                        } else if ("false".equals(str2)) {
                            this.f6996g.put(strArrSplit[1], Boolean.FALSE);
                        }
                    }
                } else {
                    this.f6994e.add(str);
                }
            }
        }
    }

    @Override // c8.f
    public final int a() {
        return this.f6992c;
    }

    @Override // c8.f
    public final boolean b() {
        return this.f6995f;
    }

    @Override // c8.f
    public final boolean c() {
        return this.f6991b;
    }

    @Override // c8.f
    public final Set d() {
        return this.f6990a;
    }
}
