package com.google.android.gms.internal.ads;

import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class yq0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Pattern f15357a;

    public yq0() {
        Pattern patternCompile;
        try {
            patternCompile = Pattern.compile((String) v7.r.f34166e.f34169c.a(yl.f14915b8));
        } catch (PatternSyntaxException unused) {
            patternCompile = null;
        }
        this.f15357a = patternCompile;
    }
}
