package com.unity3d.ads.core.data.model;

import cf.j3;
import cf.n5;
import dg.a;
import java.util.Locale;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.m;
import vf.h;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public enum AdRevenueAdFormat {
    BANNER,
    MREC,
    INTERSTITIAL,
    REWARDED,
    NATIVE;

    private static final /* synthetic */ a $ENTRIES = j3.h(values());
    public static final Companion Companion = new Companion(null);

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Companion {
        public /* synthetic */ Companion(g gVar) {
            this();
        }

        public final AdRevenueAdFormat fromString(String str) {
            Object objI;
            if (str == null) {
                return null;
            }
            try {
                String upperCase = str.toUpperCase(Locale.ROOT);
                m.e(upperCase, "toUpperCase(...)");
                objI = AdRevenueAdFormat.valueOf(upperCase);
            } catch (Throwable th2) {
                objI = n5.i(th2);
            }
            return (AdRevenueAdFormat) (objI instanceof h ? null : objI);
        }

        private Companion() {
        }
    }

    public static a getEntries() {
        return $ENTRIES;
    }
}
