package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k6 implements y41 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ k6 f9696b = new k6(2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ k6 f9697c = new k6(3);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ k6 f9698d = new k6(4);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ k6 f9699e = new k6(5);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ k6 f9700f = new k6(6);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ k6 f9701g = new k6(7);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ k6 f9702h = new k6(8);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ k6 f9703i = new k6(9);
    public static final /* synthetic */ k6 j = new k6(10);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ k6 f9704k = new k6(11);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ k6 f9705l = new k6(12);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ k6 f9706m = new k6(13);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ k6 f9707n = new k6(14);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ k6 f9708o = new k6(15);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ k6 f9709p = new k6(16);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ k6 f9710q = new k6(17);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ k6 f9711r = new k6(18);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ k6 f9712s = new k6(20);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ k6 f9713t = new k6(21);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final /* synthetic */ k6 f9714u = new k6(22);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ k6 f9715v = new k6(23);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final /* synthetic */ k6 f9716w = new k6(24);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final /* synthetic */ k6 f9717x = new k6(25);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final /* synthetic */ k6 f9718y = new k6(26);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final /* synthetic */ k6 f9719z = new k6(27);
    public static final /* synthetic */ k6 A = new k6(28);
    public static final /* synthetic */ k6 B = new k6(29);

    public /* synthetic */ k6(int i4) {
        this.f9720a = i4;
    }

    @Override // com.google.android.gms.internal.ads.y41
    public final Object apply(Object obj) {
        switch (this.f9720a) {
            case 0:
                x6 x6Var = (x6) obj;
                if (x6Var == null) {
                    return null;
                }
                return x6Var;
            case 1:
                x6 x6Var2 = (x6) obj;
                if (x6Var2 == null) {
                    return null;
                }
                return x6Var2;
            case 2:
                Throwable th2 = (Throwable) obj;
                np npVar = sp.f12872a;
                if (((Boolean) bn.f6612i.o()).booleanValue()) {
                    u7.k.C.f33314h.d("prepareClickUrl.attestation1", th2);
                }
                return "failure_click_attok";
            case 3:
                List list = zw.f15795l;
                return null;
            case 4:
                return "failure_click_attok";
            case 5:
                e61 e61Var = b60.f6483a;
                return Integer.valueOf(((f50) obj).f7898p);
            case 6:
                return new t50((q50) obj);
            case 7:
                return new t50((List) obj);
            case 8:
                ArrayList arrayList = new ArrayList();
                for (vn vnVar : (List) obj) {
                    if (vnVar != null) {
                        arrayList.add(vnVar);
                    }
                }
                return arrayList;
            case 9:
                ArrayList arrayList2 = new ArrayList();
                for (sc0 sc0Var : (List) obj) {
                    if (sc0Var != null) {
                        arrayList2.add(sc0Var);
                    }
                }
                return arrayList2;
            case 10:
                return Collections.singletonList(r41.f((db0) obj));
            case 11:
                return new IndexOutOfBoundsException((String) obj);
            case 12:
                return new StringIndexOutOfBoundsException((String) obj);
            case 13:
                return new StringIndexOutOfBoundsException((String) obj);
            case 14:
                ArrayList arrayList3 = (ArrayList) obj;
                return new mm0(1, true != arrayList3.isEmpty() ? arrayList3 : null);
            case 15:
                n8.b bVar = (n8.b) obj;
                return new um0(bVar.f28412a, bVar.f28413b, 0);
            case 16:
                return new im0((String) obj, 5);
            case 17:
                return new nm0(4, (Bundle) obj);
            case 18:
                return new im0((String) obj, 6);
            case 19:
                return null;
            case 20:
                return (np0) obj;
            case 21:
                String str = ((oq0) obj).f11384b;
                if (TextUtils.isEmpty(str)) {
                    return "";
                }
                return a8.j.c() ? "fakeForAdDebugLog" : str;
            case 22:
                String str2 = ((oq0) obj).f11383a;
                if (TextUtils.isEmpty(str2)) {
                    return "";
                }
                return a8.j.c() ? "fakeForAdDebugLog" : str2;
            case 23:
                return null;
            case 24:
                return null;
            case 25:
                return Boolean.FALSE;
            case 26:
                return h21.f8513a;
            case 27:
                return Boolean.FALSE;
            case 28:
                return null;
            default:
                return h21.f8515c;
        }
    }
}
