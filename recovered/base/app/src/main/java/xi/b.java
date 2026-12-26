package xi;

import bb.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public enum b {
    DOUBLE_QUOTED('\"'),
    SINGLE_QUOTED('\''),
    LITERAL('|'),
    FOLDED('>'),
    /* JADX INFO: Fake field, exist only in values array */
    JSON_SCALAR_STYLE('J'),
    PLAIN(null);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Character f36256a;

    b(Character ch2) {
        this.f36256a = ch2;
    }

    public static b a(Character ch2) {
        char cCharValue = ch2.charValue();
        if (cCharValue == '\"') {
            return DOUBLE_QUOTED;
        }
        if (cCharValue == '\'') {
            return SINGLE_QUOTED;
        }
        if (cCharValue == '>') {
            return FOLDED;
        }
        if (cCharValue == '|') {
            return LITERAL;
        }
        throw new m("Unknown scalar style character: " + ch2, 1);
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "Scalar style: '" + this.f36256a + "'";
    }
}
