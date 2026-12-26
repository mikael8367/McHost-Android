package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class st1 implements nt1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f12923c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f12924a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f12925b;

    static {
        ot1.a(Collections.EMPTY_SET);
    }

    public /* synthetic */ st1(List list, List list2) {
        this.f12924a = list;
        this.f12925b = list2;
    }

    public static cf.dk a(int i4, int i10) {
        return new cf.dk(i4, i10);
    }

    @Override // com.google.android.gms.internal.ads.rt1
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Set zzb() {
        List list = this.f12924a;
        int size = list.size();
        List list2 = this.f12925b;
        ArrayList arrayList = new ArrayList(list2.size());
        int size2 = list2.size();
        for (int i4 = 0; i4 < size2; i4++) {
            Collection collection = (Collection) ((rt1) list2.get(i4)).zzb();
            size += collection.size();
            arrayList.add(collection);
        }
        HashSet hashSet = new HashSet(size < 3 ? size + 1 : size < 1073741824 ? (int) ((size / 0.75f) + 1.0f) : Integer.MAX_VALUE);
        int size3 = list.size();
        for (int i10 = 0; i10 < size3; i10++) {
            Object objZzb = ((rt1) list.get(i10)).zzb();
            objZzb.getClass();
            hashSet.add(objZzb);
        }
        int size4 = arrayList.size();
        for (int i11 = 0; i11 < size4; i11++) {
            for (Object obj : (Collection) arrayList.get(i11)) {
                obj.getClass();
                hashSet.add(obj);
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }
}
