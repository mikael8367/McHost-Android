package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public enum oh {
    /* JADX INFO: Fake field, exist only in values array */
    STRING('s', 1, "-#", true),
    /* JADX INFO: Fake field, exist only in values array */
    BOOLEAN('b', 2, "-", true),
    /* JADX INFO: Fake field, exist only in values array */
    CHAR('c', 3, "-", true),
    /* JADX INFO: Fake field, exist only in values array */
    DECIMAL('d', 4, "-0+ ,(", false),
    /* JADX INFO: Fake field, exist only in values array */
    OCTAL('o', 4, "-#0(", false),
    HEX('x', 4, "-#0(", true),
    /* JADX INFO: Fake field, exist only in values array */
    FLOAT('f', 5, "-#0+ ,(", false),
    /* JADX INFO: Fake field, exist only in values array */
    EXPONENT('e', 5, "-#0+ (", true),
    /* JADX INFO: Fake field, exist only in values array */
    GENERAL('g', 5, "-0+ ,(", true),
    /* JADX INFO: Fake field, exist only in values array */
    EXPONENT_HEX('a', 5, "-#0+ ", true);


    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final oh[] f17528f = new oh[26];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final char f17529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f17530b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f17531c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f17532d;

    static {
        for (oh ohVar : values()) {
            f17528f[(ohVar.f17529a | ' ') - 97] = ohVar;
        }
    }

    oh(char c10, int i4, String str, boolean z2) {
        this.f17529a = c10;
        this.f17530b = i4;
        ph phVar = ph.f17557e;
        int i10 = true != z2 ? 0 : 128;
        for (int i11 = 0; i11 < str.length(); i11++) {
            int iCharAt = ((int) ((ph.f17556d >>> ((str.charAt(i11) - ' ') * 3)) & 7)) - 1;
            if (iCharAt < 0) {
                throw new IllegalArgumentException("invalid flags: ".concat(str));
            }
            i10 |= 1 << iCharAt;
        }
        this.f17531c = i10;
        this.f17532d = l.c.m(new StringBuilder(String.valueOf(c10).length() + 1), "%", c10);
    }
}
