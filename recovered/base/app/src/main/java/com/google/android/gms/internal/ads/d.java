package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7067a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ d f7062b = new d(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ d f7063c = new d(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ d f7064d = new d(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ d f7065e = new d(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ d f7066f = new d(4);
    public static final /* synthetic */ d C = new d(5);
    public static final /* synthetic */ d D = new d(6);
    public static final /* synthetic */ d E = new d(7);
    public static final /* synthetic */ d F = new d(8);
    public static final /* synthetic */ d G = new d(9);
    public static final /* synthetic */ d H = new d(10);
    public static final /* synthetic */ d I = new d(11);
    public static final /* synthetic */ d J = new d(12);
    public static final /* synthetic */ d K = new d(13);
    public static final /* synthetic */ d L = new d(14);
    public static final /* synthetic */ d M = new d(19);
    public static final /* synthetic */ d N = new d(20);

    public /* synthetic */ d(int i4) {
        this.f7067a = i4;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int length;
        int i4 = 0;
        switch (this.f7067a) {
            case 0:
                return Integer.compare(((jy1) obj2).j, ((jy1) obj).j);
            case 1:
                return ((e) Collections.max((List) obj)).compareTo((e) Collections.max((List) obj2));
            case 2:
                return Integer.compare(((h) ((List) obj).get(0)).f8466f, ((h) ((List) obj2).get(0)).f8466f);
            case 3:
                return ((l) ((List) obj).get(0)).compareTo((l) ((List) obj2).get(0));
            case 4:
                List list = (List) obj2;
                List list2 = (List) obj;
                return l61.f(p.b((p) Collections.max(list2, H), (p) Collections.max(list, D))).b(list2.size(), list.size()).a((p) Collections.max(list2, E), (p) Collections.max(list, F), G).e();
            case 5:
                Integer num = (Integer) obj2;
                Integer num2 = (Integer) obj;
                if (num2.intValue() == -1) {
                    return num.intValue() == -1 ? 0 : -1;
                }
                if (num.intValue() == -1) {
                    return 1;
                }
                return num2.intValue() - num.intValue();
            case 6:
                return p.b((p) obj, (p) obj2);
            case 7:
                return p.c((p) obj, (p) obj2);
            case 8:
                return p.c((p) obj, (p) obj2);
            case 9:
                return p.c((p) obj, (p) obj2);
            case 10:
                return p.b((p) obj, (p) obj2);
            case 11:
                return Float.compare(((h0) obj).f8469c, ((h0) obj2).f8469c);
            case 12:
                return ((h0) obj).f8467a - ((h0) obj2).f8467a;
            case 13:
                return Integer.compare(((u8) obj).f13505a.f13824b, ((u8) obj2).f13505a.f13824b);
            case 14:
                return Long.compare(((t8) obj).f13156b, ((t8) obj2).f13156b);
            case 15:
                return ((byte[]) obj).length - ((byte[]) obj2).length;
            case 16:
                rc rcVar = (rc) obj;
                rc rcVar2 = (rc) obj2;
                int i10 = 0;
                while (true) {
                    length = rcVar.f12374a.length;
                    if (i4 < length && i10 < rcVar2.f12374a.length) {
                        int iCompare = Integer.compare(rc.f(rcVar.b(i4)), rc.f(rcVar2.b(i10)));
                        if (iCompare != 0) {
                            return iCompare;
                        }
                        i4++;
                        i10++;
                    }
                }
                return Integer.compare(length, rcVar2.f12374a.length);
            case 17:
                si siVar = (si) obj;
                si siVar2 = (si) obj2;
                int i11 = siVar.f12851c - siVar2.f12851c;
                return i11 != 0 ? i11 : Long.compare(siVar.f12849a, siVar2.f12849a);
            case 18:
                pi piVar = (pi) obj;
                pi piVar2 = (pi) obj2;
                float f10 = piVar.f11657b;
                float f11 = piVar2.f11657b;
                if (f10 < f11) {
                    return -1;
                }
                if (f10 <= f11) {
                    float f12 = piVar.f11656a;
                    float f13 = piVar2.f11656a;
                    if (f12 < f13) {
                        return -1;
                    }
                    if (f12 <= f13) {
                        float f14 = (piVar.f11659d - f10) * (piVar.f11658c - f12);
                        float f15 = (piVar2.f11659d - f11) * (piVar2.f11658c - f13);
                        if (f14 > f15) {
                            return -1;
                        }
                        if (f14 >= f15) {
                            return 0;
                        }
                    }
                }
                return 1;
            case 19:
                lu0 lu0Var = (lu0) obj2;
                lu0 lu0Var2 = (lu0) obj;
                int iCompare2 = Double.compare(lu0Var.f10318e, lu0Var2.f10318e);
                return iCompare2 == 0 ? Long.compare(lu0Var2.f10315b, lu0Var.f10315b) : iCompare2;
            default:
                return Integer.bitCount(((Integer) obj2).intValue()) - Integer.bitCount(((Integer) obj).intValue());
        }
    }
}
