package com.unity3d.ads.core.data.model;

import com.google.android.recaptcha.internal.a;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class TokenCounters {
    private int seq;
    private int starts;
    private int wins;

    public TokenCounters(int i4, int i10, int i11) {
        this.seq = i4;
        this.wins = i10;
        this.starts = i11;
    }

    public static /* synthetic */ TokenCounters copy$default(TokenCounters tokenCounters, int i4, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i4 = tokenCounters.seq;
        }
        if ((i12 & 2) != 0) {
            i10 = tokenCounters.wins;
        }
        if ((i12 & 4) != 0) {
            i11 = tokenCounters.starts;
        }
        return tokenCounters.copy(i4, i10, i11);
    }

    public final int component1() {
        return this.seq;
    }

    public final int component2() {
        return this.wins;
    }

    public final int component3() {
        return this.starts;
    }

    public final TokenCounters copy(int i4, int i10, int i11) {
        return new TokenCounters(i4, i10, i11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TokenCounters)) {
            return false;
        }
        TokenCounters tokenCounters = (TokenCounters) obj;
        return this.seq == tokenCounters.seq && this.wins == tokenCounters.wins && this.starts == tokenCounters.starts;
    }

    public final int getSeq() {
        return this.seq;
    }

    public final int getStarts() {
        return this.starts;
    }

    public final int getWins() {
        return this.wins;
    }

    public int hashCode() {
        return Integer.hashCode(this.starts) + a.u(this.wins, Integer.hashCode(this.seq) * 31, 31);
    }

    public final void setSeq(int i4) {
        this.seq = i4;
    }

    public final void setStarts(int i4) {
        this.starts = i4;
    }

    public final void setWins(int i4) {
        this.wins = i4;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("TokenCounters(seq=");
        sb2.append(this.seq);
        sb2.append(", wins=");
        sb2.append(this.wins);
        sb2.append(", starts=");
        return a.n(sb2, this.starts, ')');
    }
}
