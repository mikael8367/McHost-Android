package com.google.android.gms.internal.ads;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class gd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f8250a;

    static {
        d71 d71Var;
        tk0 tk0Var = new tk0(11);
        tk0Var.b(sc.f12770a, -42L, -64L);
        tk0Var.b(sc.f12772b, -6L, -53L);
        tk0Var.b(sc.f12774c, -41L, -31L);
        tk0Var.b(sc.f12776d, -40L, -28L);
        tk0Var.b(sc.f12778e, -29L, -37L);
        tk0Var.b(sc.f12780f, -80L, -32L);
        tk0Var.b(sc.C, -17L, -36L);
        tk0Var.b(sc.D, -82L, -35L);
        tk0Var.b(sc.E, -63L, -52L);
        tk0Var.b(sc.F, -23L, -11L);
        tk0Var.b(sc.G, -69L, -68L);
        tk0Var.b(sc.H, -62L, -55L);
        tk0Var.b(sc.I, -78L, -25L);
        tk0Var.b(sc.J, -71L, -3L);
        tk0Var.b(sc.K, -18L, -4L);
        tk0Var.b(sc.L, -67L, -19L);
        tk0Var.b(sc.M, -58L);
        tk0Var.b(sc.N, -2L);
        tk0Var.b(sc.O, -34L);
        tk0Var.b(sc.P, -30L);
        tk0Var.b(sc.Q, -56L);
        tk0Var.b(sc.S, -57L);
        tk0Var.b(sc.T, -66L);
        tk0Var.b(sc.U, -60L);
        tk0Var.b(sc.V, -27L);
        tk0Var.b(sc.W, -26L);
        tk0Var.b(sc.X, -74L);
        tk0Var.b(sc.Y, -77L);
        tk0Var.b(sc.f12771a0, -38L);
        tk0Var.b(sc.f12775c0, -79L);
        tk0Var.b(sc.f12777d0, -7L);
        tk0Var.b(sc.f12779e0, -51L);
        tk0Var.b(sc.f12781f0, -9L);
        tk0Var.b(sc.g0, -47L);
        tk0Var.b(sc.h0, -70L);
        tk0Var.b(sc.f12782i0, -14L);
        tk0Var.b(sc.f12783j0, -5L);
        tk0Var.b(sc.f12784k0, -39L);
        tk0Var.b(sc.f12785l0, -8L);
        tk0Var.b(sc.f12786m0, -54L);
        tk0Var.b(sc.f12787n0, -15L);
        tk0Var.b(sc.f12788o0, -12L);
        tk0Var.b(sc.f12789p0, -21L);
        tk0Var.b(sc.f12790q0, -43L);
        tk0Var.b(sc.f12773b0, -20L);
        tk0Var.b(sc.Z, -81L);
        tk0Var.b(sc.f12791r0, -46L);
        tk0Var.b(sc.f12792s0, -61L);
        tk0Var.b(sc.f12793t0, -44L);
        tk0Var.b(sc.R, -59L);
        tk0Var.b(sc.f12794u0, -49L);
        tk0Var.b(sc.f12795v0, -75L);
        tk0Var.b(sc.f12796w0, -24L);
        tk0Var.b(sc.B0, -13L);
        tk0Var.b(sc.C0, -1L);
        tk0Var.b(sc.f12797x0, -33L);
        tk0Var.b(sc.f12798y0, -45L);
        tk0Var.b(sc.f12799z0, -50L);
        tk0Var.b(sc.A0, -65L);
        tk0Var.b(sc.D0, -16L);
        tk0Var.b(sc.E0, -73L);
        tk0Var.b(sc.F0, -10L);
        tk0Var.b(sc.G0, -48L);
        tk0Var.b(sc.H0, -22L);
        tk0Var.b(sc.I0, -76L);
        tk0Var.b(sc.J0, -72L);
        j61 j61Var = (j61) tk0Var.f13270b;
        if (j61Var == null) {
            d71Var = o61.C;
        } else {
            h61<Map.Entry> h61Var = new h61(j61Var, 0);
            if (h61Var.isEmpty()) {
                d71Var = o61.C;
            } else {
                ob obVar = new ob(h61Var.f8580b.size());
                int size = 0;
                for (Map.Entry entry : h61Var) {
                    Object key = entry.getKey();
                    b71 b71VarK = b71.k(((a71) entry.getValue()).h());
                    if (!b71VarK.isEmpty()) {
                        obVar.f(key, b71VarK);
                        size += b71VarK.size();
                    }
                }
                d71Var = new d71(obVar.p(true), size);
            }
        }
        c71 c71Var = d71Var.f7180f;
        if (c71Var == null) {
            c71Var = new c71(d71Var);
            d71Var.f7180f = c71Var;
        }
        e81 e81VarA = c71Var.a();
        while (e81VarA.hasNext()) {
            Map.Entry entry2 = (Map.Entry) e81VarA.next();
            if (((Long) entry2.getValue()).longValue() > -1 || ((Long) entry2.getValue()).longValue() < -82) {
                throw new bb.m(qc.a("DkWkogARIjm8VAqEzyEdNWdUqAjIW8EtmA==").concat(String.valueOf(entry2.getValue())), 2);
            }
        }
        HashMap map = new HashMap();
        c71 c71Var2 = d71Var.f7180f;
        if (c71Var2 == null) {
            c71Var2 = new c71(d71Var);
            d71Var.f7180f = c71Var2;
        }
        e81 e81VarA2 = c71Var2.a();
        while (e81VarA2.hasNext()) {
            Map.Entry entry3 = (Map.Entry) e81VarA2.next();
            sc scVar = (sc) entry3.getKey();
            Long l10 = (Long) entry3.getValue();
            long jLongValue = l10.longValue();
            if (map.containsKey(l10)) {
                String strValueOf = String.valueOf(map.get(l10));
                String strValueOf2 = String.valueOf(scVar);
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + String.valueOf(jLongValue).length() + 27 + 5 + strValueOf2.length());
                sb2.append(qc.a("H16u7wATM3S4Tl6egTYIeX5f+xfdXtsmmA=="));
                sb2.append(jLongValue);
                sb2.append(qc.a("cQk="));
                sb2.append(strValueOf);
                sb2.append(qc.a("a0ivq0U="));
                sb2.append(strValueOf2);
                throw new bb.m(sb2.toString(), 2);
            }
            map.put(l10, scVar);
        }
        f8250a = map;
    }
}
