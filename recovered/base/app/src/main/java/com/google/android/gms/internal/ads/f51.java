package com.google.android.gms.internal.ads;

import java.util.regex.Matcher;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f51 extends h51 {
    public final /* synthetic */ int D;
    public final /* synthetic */ Object E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f51(b1.p pVar, CharSequence charSequence, Object obj, int i4) {
        super(pVar, charSequence);
        this.D = i4;
        this.E = obj;
    }

    @Override // com.google.android.gms.internal.ads.h51
    public final int a(int i4) {
        switch (this.D) {
            case 0:
                CharSequence charSequence = this.f8545c;
                int length = charSequence.length();
                iz.W(i4, length);
                while (i4 < length) {
                    if (((u41) this.E).a(charSequence.charAt(i4))) {
                        return i4;
                    }
                    i4++;
                }
                return -1;
            default:
                Matcher matcher = (Matcher) ((ps0) this.E).f11737b;
                if (matcher.find(i4)) {
                    return matcher.start();
                }
                return -1;
        }
    }

    @Override // com.google.android.gms.internal.ads.h51
    public final int b(int i4) {
        switch (this.D) {
            case 0:
                return i4 + 1;
            default:
                return ((Matcher) ((ps0) this.E).f11737b).end();
        }
    }
}
